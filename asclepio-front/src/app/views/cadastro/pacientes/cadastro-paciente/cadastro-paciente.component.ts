import { Component, OnInit } from '@angular/core';
import { FormGroup } from '@angular/forms';
import { Paciente } from 'src/app/models/paciente.model';
import { Router } from '@angular/router';
import { Pacienteservice } from 'src/app/services/paciente.service';

@Component({
  selector: 'icl-cadastro-paciente',
  templateUrl: './cadastro-paciente.component.html'
})
export class CadastroPacienteComponent implements OnInit {
  pacienteForm: FormGroup;
  submitted = false;

  constructor(private pacienteService: Pacienteservice, private router: Router) { }

  ngOnInit() {
    this.pacienteForm = new FormGroup({});
  }

  onSubmit() {
    if (this.pacienteForm.invalid) {
        return;
    }

    const paciente: Paciente = this.pacienteForm.value;
    this.pacienteService.adicionar(paciente)
    .subscribe( data => {
      this.router.navigate(['/cadastro/paciente']);
    }, error => { console.log(error); });
  }

}
