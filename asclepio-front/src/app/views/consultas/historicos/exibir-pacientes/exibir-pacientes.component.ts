import { Component, OnInit } from '@angular/core';
import { AuthService } from 'src/app/views/auth/auth.service';
import { ActivatedRoute, Router } from '@angular/router';
import { PacienteDetalhe } from 'src/app/models/paciente.model';
import { Pacienteservice } from 'src/app/services/paciente.service';

@Component({
  selector: 'icl-exibir-pacientes',
  templateUrl: './exibir-pacientes.component.html',
  styleUrls: ['./exibir-pacientes.component.css']
})
export class ExibirPacientesComponent implements OnInit {
  pacientes: PacienteDetalhe[];
  medicoID: number;

  constructor(private authService: AuthService,
              private router: Router,
              private route: ActivatedRoute,
              private pacienteService: Pacienteservice) { }

  ngOnInit() {
    if (this.authService.isMedico) {
      this.medicoID = this.authService.currentUserValue.pessoa;
      this.recarregarListaPacientes();
    }
  }

  private recarregarListaPacientes() {
    this.pacienteService.getPacientesPorMedico(this.medicoID)
      .subscribe( data => {
          this.pacientes = data.result;
      }, error => {throw error; });
  }

  mostrarHistorico(paciente: PacienteDetalhe) {
    this.router.navigate([paciente.id],  {relativeTo: this.route} );
  }

}
