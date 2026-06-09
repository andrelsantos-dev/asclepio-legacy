import { Component, OnInit, TemplateRef, ViewChild, Input, OnDestroy, ChangeDetectorRef } from '@angular/core';
import { Prescricao } from 'src/app/models/prescricao.model';
import { NgbModal, NgbModalRef } from '@ng-bootstrap/ng-bootstrap';
import { PrescricaoService } from 'src/app/services/prescricao.service';
import { Subscription } from 'rxjs';
import { Consulta } from 'src/app/models/consulta.model';

@Component({
  selector: 'icl-prescricao-historico',
  templateUrl: './prescricao-historico.component.html',
  styleUrls: ['./prescricao-historico.component.css']
})
export class PrescricaoHistoricoComponent implements OnInit, OnDestroy {
  private subscription: Subscription;
  private consulta: Consulta;
  @Input() prescricaoID: number;
  prescricoes: Prescricao[];
  prescricaoSelecionada: Prescricao;
  @ViewChild('modalContent') modalContent: TemplateRef<any>;
  modalRef: NgbModalRef;
  @Input() exibirTextoSemDados = false;

  constructor(private modalService: NgbModal,
    private prescricaoService: PrescricaoService,
    private cdr: ChangeDetectorRef) { }

  ngOnInit() {
    this.subscription = this.prescricaoService.refresh.subscribe(
      value => {
        this.consulta = value;
        this.atualizarLista();
      }
    );
  }

  atualizarLista() {
    this.prescricaoService
            .getPrescricaoPorMedicoPaciente(this.consulta.paciente, this.consulta.medico)
            .subscribe(
              data => {
                if (data.success) {
                  this.prescricoes = data.result;
                  this.cdr.detectChanges();
                }
              }
            );
  }

  exibirDados(prescricao: Prescricao) {
    this.prescricaoSelecionada = prescricao;
    this.modalRef = this.modalService.open(
      this.modalContent,
       {backdropClass: 'light-blue-backdrop', size: 'lg'}
    );

  }

  isExibirHistorico() {
    return this.prescricoes && this.prescricoes.length !== 0;
  }
  ngOnDestroy() {
    this.subscription.unsubscribe();
  }
}
