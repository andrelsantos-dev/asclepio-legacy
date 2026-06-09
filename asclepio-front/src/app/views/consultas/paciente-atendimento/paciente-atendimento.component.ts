import { Component, OnInit, AfterViewInit } from '@angular/core';
import { ActivatedRoute, Router, Params } from '@angular/router';
import { ConsultaService } from 'src/app/services/consulta.service';
import { ReservaService } from 'src/app/services/reserva.service';
import { Reserva, reservaEnum } from 'src/app/models/reserva.model';
import { Consulta } from 'src/app/models/consulta.model';

@Component({
  selector: 'icl-paciente-atendimento',
  templateUrl: './paciente-atendimento.component.html',
  styleUrls: ['./paciente-atendimento.component.css']
})
export class PacienteAtendimentoComponent implements OnInit, AfterViewInit {
  consultaID: number;
  consulta: Consulta;

  constructor(
    private consultaService: ConsultaService,
    private router: Router,
    private route: ActivatedRoute) { }

  ngOnInit() {
  }

  ngAfterViewInit() {

    this.route.params
      .subscribe(
        (params: Params) => {
          this.consultaID = +params['id'];
          this.getConsulta();
        }
      );
  }

  getConsulta() {
    this.consultaService.getConsulta(this.consultaID)
        .subscribe(data => {
          this.consulta = data.result;
          this.consultaService.informarRefresh(this.consulta);
        });
  }

}
