import { Component, OnInit } from '@angular/core';
import { PacienteDetalhe } from 'src/app/models/paciente.model';
import { Router, ActivatedRoute } from '@angular/router';
import { Pacienteservice } from 'src/app/services/paciente.service';
import { ToastrService } from 'ngx-toastr';

@Component({
  selector: 'icl-manter-paciente',
  templateUrl: './manter-paciente.component.html',
  styleUrls: ['./manter-paciente.component.css']
})
export class ManterPacienteComponent implements OnInit {
  pacientes: PacienteDetalhe[];

  constructor(private router: Router,
     private route: ActivatedRoute,
     private pacienteService: Pacienteservice,
     private toastr: ToastrService) { }

  ngOnInit() {
    this.recarregarListaPacientes();
  }

  private recarregarListaPacientes() {
    this.pacienteService.getPacientes()
      .subscribe( data => {
          this.pacientes = data.result;
      }, error => {throw error; });
  }

  showSuccess() {
    this.router.navigate(['/cadastro/anamnese'] );
  }

  adicionarPaciente() {
    this.router.navigate(['novo'], {relativeTo: this.route});
  }

  removerPaciente(paciente: PacienteDetalhe) {
    this.pacienteService.remover(paciente.id)
    .subscribe( data => {
      this.recarregarListaPacientes();
    });
  }

  editarPaciente(paciente: PacienteDetalhe) {
    this.router.navigate([paciente.id], {relativeTo: this.route});
  }
}
