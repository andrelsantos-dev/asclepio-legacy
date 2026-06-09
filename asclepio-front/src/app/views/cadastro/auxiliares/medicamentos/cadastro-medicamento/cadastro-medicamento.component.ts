import { Component, OnInit, AfterViewInit } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';
import { AuxiliarService } from 'src/app/services/auxiliar.service';
import { ToastrService } from 'ngx-toastr';
import { Router, ActivatedRoute, Params } from '@angular/router';
import { Medicamento } from 'src/app/models/medicamento.model';
import { Observable } from 'rxjs';
import { ApiResponse } from 'src/app/models/api.response';

@Component({
  selector: 'icl-cadastro-medicamento',
  templateUrl: './cadastro-medicamento.component.html',
  styleUrls: ['./cadastro-medicamento.component.css']
})
export class CadastroMedicamentoComponent implements OnInit, AfterViewInit {
  medicamentoForm: FormGroup;
  id: number;

  constructor(
        private auxiliarService: AuxiliarService,
        private toastr: ToastrService,
        private router: Router,
        private activeRoute: ActivatedRoute) { }

  onSubmit() {
    if (this.medicamentoForm.valid) {
      let metodo: Observable<ApiResponse>;

      if (this.id) {
        metodo = this.auxiliarService.adicionaMedicamento(this.medicamentoForm.value);
      } else {
        metodo = this.auxiliarService.atualizarMedicamento(this.medicamentoForm.value);
      }

      metodo.subscribe(
            data => {
              if (data.success) {
                this.toastr.success('Salvo Com Sucesso');
                this.back();
              } else {
                this.toastr.error(data.message);
              }
            }
          );
    }
  }

  ngAfterViewInit() {

    this.activeRoute.params
      .subscribe(
        (params: Params) => {
          this.id = +params['id'];
          this.auxiliarService.getMedicamento(this.id)
            .subscribe(data => {
              const medicamento: Medicamento = data.result;
              this.medicamentoForm.reset();
              this.medicamentoForm.patchValue(medicamento);
            });
        }
      );
  }

  back() {
    this.router.navigate(['../'], {relativeTo: this.activeRoute});
  }
  ngOnInit() {
    this.medicamentoForm = new FormGroup({
      'id': new FormControl(null),
      'nome_generico': new FormControl(null, [Validators.required]),
      'nome_fabrica': new FormControl(null, [Validators.required]),
      'fabricante': new FormControl(null, [Validators.required])
    });
  }

}
