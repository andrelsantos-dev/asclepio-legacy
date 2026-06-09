import { CalendarEvent, CalendarEventTimesChangedEvent, CalendarView, CalendarEventAction } from 'angular-calendar';

import { Subject } from 'rxjs';

import { NgbModal, NgbModalRef } from '@ng-bootstrap/ng-bootstrap';
import { setHours} from 'date-fns';

import {
  Component,
  OnInit,
  ChangeDetectionStrategy,
  ChangeDetectorRef,
  TemplateRef,
  ViewChild,
  AfterViewInit
} from '@angular/core';
import { BaseAgendaComponent } from '../shared/calendar-utils/BaseAgendaComponente';
import { colors } from '../shared/calendar-utils/colors';
import { CalendarUtilService } from '../shared/calendar-utils/calendar-util.service';
import { ReservaService } from 'src/app/services/reserva.service';
import { Reserva, reservaEnum } from 'src/app/models/reserva.model';
import { ActivatedRoute, Router, Params } from '@angular/router';
import { ToastrService } from 'ngx-toastr';
import { Medico } from 'src/app/models/medico.model';
import { MedicoService } from 'src/app/services/medico.service';
import { Pacienteservice } from 'src/app/services/paciente.service';
import { Paciente } from 'src/app/models/paciente.model';
import { Constantes } from 'src/app/models/select.values';
import { ConsultaService } from 'src/app/services/consulta.service';
import { Consulta } from 'src/app/models/consulta.model';
import { AuthService } from '../auth/auth.service';

@Component({
  selector: 'icl-agenda',
  changeDetection: ChangeDetectionStrategy.OnPush,
  templateUrl: './agenda.component.html',
  styleUrls: ['./agenda.component.css']
})
export class AgendaComponent extends BaseAgendaComponent implements OnInit, AfterViewInit {
  refresh: Subject<any> = new Subject();
  @ViewChild('modalContent') modalContent: TemplateRef<any>;
  CalendarView: CalendarView;
  modalSwitch = 'exibir';
  id: number;
  medico: Medico;
  pacienteID: number;
  pacientes: Paciente[];
  horarioBloqueio: {inicio: number, termino: number} = {inicio: 8, termino: 17};
  isMedico: boolean;


  ReservaEnum = reservaEnum;
  Constantes = Constantes;

  reservaSelecionada: Reserva;
  reservaSalvar: Reserva;
  private modalRef: NgbModalRef;

  calendarEvents: Reserva[];

  eventClicked(event: Reserva): void {
    this.reservaSelecionada = event;
    this.openModal('exibir');
  }

  ngAfterViewInit() {
    if (this.isMedico) {
      this.id = this.authService.currentUserValue.pessoa;
      this.view = CalendarView.Week;
      this.medicoService.getMedicoPeloId(this.id)
              .subscribe(data => {
                this.medico = data.result;
              });
              this.atualizarListaReservas();
    } else {
      this.route.params
        .subscribe(
          (params: Params) => {
            this.id = +params['id'];
            this.medicoService.getMedicoPeloId(this.id)
              .subscribe(data => {
                this.medico = data.result;
              });
              this.atualizarListaReservas();
          }
        );

    }

  }

getHoras() {
  return Constantes.horas;
}
  handleEvent(opcao: reservaEnum, event: Reserva): void {
    switch (opcao) {
      case reservaEnum.CREATE:
            this.exibirCriarReserva(event);
        break;
      default:
        break;
    }


    this.reservaSelecionada = event;
    this.openModal('exibir');
  }

  exibirCriarReserva(event: Reserva) {

  }

  exibirRemoverReserva(event: Reserva) {
    this.agendaService.removerReserva(event).subscribe( data => {
      if (data.success) {
        this.atualizarListaReservas();
        this.toastr.success('Reserva Cancelada com sucesso');
        this.modalRef.close();
      } else {
        this.toastr.error(data.message);
      }
    }, error => {
      this.toastr.error('Falha de comunicação com o servidor');
    });

  }

  iniciarAtendimento(event: Reserva) {
    this.modalRef.close();
    this.consultaService.adicionaConsultaPorReserva((<string>event.id))
        .subscribe(
          data => {
            if (data.success) {
              const consulta: Consulta = data.result;
              this.router.navigate(['atendimento', 'consulta' , consulta.id]);
            } else {
              this.toastr.error(data.message);
            }
          }, error => {
            console.log(error);
            this.toastr.error('Falha de comunicação com o servidor');
          }
        );
  }

  exibirReserva(event: Reserva) {
    if (!event.almoco) {
      this.reservaSelecionada = event;
      this.openModal('exibir');
    }
  }

  validarBloqueio(): boolean {
    let retorno = true;
    if (this.reservaSelecionada && this.reservaSelecionada.bloqueio) {
          if (!this.horarioBloqueio.inicio || !this.horarioBloqueio.termino) {
            this.toastr.error('Horario do bloqueio deve ser informado');
            retorno = false;
          } else if (this.horarioBloqueio.inicio > this.horarioBloqueio.termino) {
            this.toastr.error('Horario Término deve ser maior que o inicial');
            retorno = false;
          } else {
            this.reservaSelecionada.start =
                setHours(this.reservaSelecionada.start, this.horarioBloqueio.inicio );
                this.reservaSelecionada.end =
                setHours(this.reservaSelecionada.start, this.horarioBloqueio.termino );
          }
      }

      return retorno;
  }



  constructor(
    private cdr: ChangeDetectorRef,
    private modalService: NgbModal,
    private agendaService: ReservaService,
    private calendarService: CalendarUtilService,
    private medicoService: MedicoService,
    private pacienteService: Pacienteservice,
    private consultaService: ConsultaService,
    private router: Router,
    private route: ActivatedRoute,
    private authService: AuthService,
    private toastr: ToastrService) {
    super(cdr, calendarService);
  }

  ngOnInit() {
    this.isMedico = this.authService.isMedico();
    this.pacienteService.getPacientes()
    .subscribe(data => {
      this.pacientes = data.result.map(
        (i: Paciente) => { i.nome_exibicao = i.nome + ' - ' + i.dataNascimento; return i; });
    });
  }

  getEventoNome(): string {
    let nome = 'Evento Não Especificado';

    if (this.reservaSelecionada) {
      if ( this.reservaSelecionada.bloqueio) {
        nome = 'Bloqueio de Horário';
      } else if (this.reservaSelecionada.paciente && this.pacientes) {
        const p = this.pacientes.find(x => x.id === this.reservaSelecionada.paciente);
        nome = p ? p.nome : '';
      }
    }
    return nome;
  }

  addEvent(event: Date): void {
    const start = event;
    const end = this.calendarService.addHour(start);
    const data = this.calendarService.dateToString(start);
    const inicio = this.calendarService.timeToString(start);
    const fim = this.calendarService.timeToString(end);

    this.reservaSelecionada = {
      'title': '',
      'start': start,
      'end' : end,
      'inicio': inicio,
      'fim': fim,
      'inicioTime': this.calendarService.time(start),
      'fimTime': this.calendarService.time(end),
      'data': data,
      'color': colors.red,
      'draggable': true,
      'medico': this.id
    };

    this.openModal('adicionar');
  }

  adicionar(): void {
    this.reservaSelecionada.title = this.getEventoNome();
    if (!this.validarBloqueio()) { return; }

      this.agendaService.adicionarReserva(this.reservaSelecionada)
      .subscribe( data => {
        if (data.success) {
          this.atualizarListaReservas();
          this.toastr.success('Adicionado com sucesso');
          this.modalRef.close();
        } else {
          this.toastr.error(data.message);
        }
      }, error => {
        this.toastr.error('Falha de comunicação com o servidor');
      });

  }


  openModal(modalSwitch: string) {

    this.modalSwitch = modalSwitch;
    this.cdr.detectChanges();
    this.modalRef = this.modalService.open(
      this.modalContent,
       {backdropClass: 'light-blue-backdrop', size: 'lg'}
    );
  }

  private atualizarListaReservas(): void {
    this.agendaService.getReservasPorMedico(this.id)
    .subscribe(data => {
      this.calendarEvents = data.result.map(
        (r: Reserva) => {
          r.start = new Date(r.start);
          r.end = new Date(r.end);
          r.color = r.bloqueio ? colors.red : colors.blue;
          return r; }
      );
      this.calendarHelper.events = this.calendarEvents.slice();
      this.calendarHelper.calendarEvents = this.calendarHelper.events;
      this.reservaSelecionada = null;
      this.refresh.next(null);
      this.cdr.detectChanges();
    });
  }
}
