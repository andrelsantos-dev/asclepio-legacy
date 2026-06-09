import { Component, OnInit, AfterViewInit } from '@angular/core';
import { FormGroup, FormControl } from '@angular/forms';
import { Router, ActivatedRoute, Params } from '@angular/router';
import { Pacienteservice } from 'src/app/services/paciente.service';
import { Paciente } from 'src/app/models/paciente.model';

@Component({
  selector: 'icl-cadastro-paciente',
  templateUrl: './cadastro-paciente.component.html'
})
export class EditarPacienteComponent implements OnInit, AfterViewInit {
  pacienteForm: FormGroup;
  private id: number;

  constructor(private pacienteService: Pacienteservice,
     private router: Router,
     private route: ActivatedRoute) { }

  ngOnInit() {
    this.initForm();
  }

  ngAfterViewInit() {

    this.route.params
      .subscribe(
        (params: Params) => {
          this.id = +params['id'];
            this.pacienteService.getPeloId(this.id)
              .subscribe( data => {
                const paciente: Paciente = data.result;
                this.pacienteForm.reset();
                this.pacienteForm.patchValue(paciente);
              });
        }
      );
  }

  private initForm() {
    this.pacienteForm = new FormGroup({id: new FormControl(null)});
  }


  onSubmit() {
    const paciente: Paciente = this.pacienteForm.value;
    this.pacienteService.atualizar(paciente, this.id)
    .subscribe( data => {
      this.router.navigate(['/cadastro/paciente']);
    },
    error => {
      throw error;
    });
  }

}
