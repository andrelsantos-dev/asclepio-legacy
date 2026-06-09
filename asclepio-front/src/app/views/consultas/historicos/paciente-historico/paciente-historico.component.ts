import { Component, OnInit, AfterViewInit } from '@angular/core';
import { AuthService } from 'src/app/views/auth/auth.service';
import { Paciente } from 'src/app/models/paciente.model';
import { Router, ActivatedRoute, Params } from '@angular/router';
import { PrescricaoService } from 'src/app/services/prescricao.service';
import { ConsultaService } from 'src/app/services/consulta.service';
import { RequisicaoExameService } from 'src/app/services/requisicao_exame.service';

@Component({
  selector: 'icl-paciente-historico',
  templateUrl: './paciente-historico.component.html',
  styleUrls: ['./paciente-historico.component.css']
})
export class PacienteHistoricoComponent implements OnInit, AfterViewInit {
  medicoID: number;
  pacienteID: number;
  paciente: Paciente;

  constructor(private authService: AuthService,
    private consultaService: ConsultaService,
    private router: Router,
    private route: ActivatedRoute,
    private prescricaoService: PrescricaoService,
    private requisicaoService: RequisicaoExameService) { }

  ngOnInit() { }

  ngAfterViewInit() {
    if (this.authService.isMedico) {
      this.medicoID = this.authService.currentUserValue.pessoa;

      this.route.params
      .subscribe(
        (params: Params) => {
          this.pacienteID = +params['id'];
          this.prescricaoService.informarRefresh({paciente: this.pacienteID, medico: this.medicoID});
          this.consultaService.informarRefresh({paciente: this.pacienteID, medico: this.medicoID});
          this.requisicaoService.informarRefresh({paciente: this.pacienteID, medico: this.medicoID});
        }
      );
    }
  }

}
