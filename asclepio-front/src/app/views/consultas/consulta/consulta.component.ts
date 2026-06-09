import { Component, OnInit, OnDestroy } from '@angular/core';
import { FormGroup, FormControl } from '@angular/forms';
import { Consulta } from 'src/app/models/consulta.model';
import { ConsultaService } from 'src/app/services/consulta.service';
import { Subscription } from 'rxjs';
import { ToastrService } from 'ngx-toastr';

@Component({
  selector: 'icl-consulta',
  templateUrl: './consulta.component.html',
  styleUrls: ['./consulta.component.css']
})
export class ConsultaComponent implements OnInit, OnDestroy {
  private subscription: Subscription;
  consultaForm: FormGroup;
  consulta: Consulta;

  constructor(
    private consultaService: ConsultaService,
    private toastr: ToastrService) { }

  ngOnInit() {
    this.consultaForm = new FormGroup({
      'id' : new FormControl(null),
      'reserva' : new FormControl(null),
      'paciente' : new FormControl(null),
      'medico' : new FormControl(null),
      'motivo_consulta' : new FormControl(null),
      'sintomas' : new FormControl(null),
      'consideracoes_gerais' : new FormControl(null)
    });

    this.subscription = this.consultaService.refresh.subscribe(
      value => {
        this.consulta = value;
        this.consultaForm.reset();
        this.consultaForm.patchValue(this.consulta);
      }
    );
  }

  onSubmit() {
    this.consultaService
        .atualizarConsulta(this.consultaForm.value)
        .subscribe(
          data => {
            if (data.success) {
              this.toastr.success('Consulta salva com sucesso');
            } else {
              this.toastr.error(data.message);
            }
          },
          error => {
            console.log(error);
            this.toastr.error('Erro ao acessar servidor');
          }
        );
  }

  ngOnDestroy() {
    this.subscription.unsubscribe();
  }

}
