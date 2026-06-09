import { Component, OnInit, Input, AfterViewInit, OnDestroy } from '@angular/core';
import { FormGroup, FormControl } from '@angular/forms';
import { ConsultaService, ChaveAnamnese } from 'src/app/services/consulta.service';
import { AnamneseService } from 'src/app/services/anamnese.service';
import { ToastrService } from 'ngx-toastr';
import { Subscription } from 'rxjs';
import { Consulta } from 'src/app/models/consulta.model';

@Component({
  selector: 'icl-anamnese',
  templateUrl: './anamnese.component.html',
  styleUrls: ['./anamnese.component.css']
})
export class AnamneseComponent implements OnInit, AfterViewInit, OnDestroy {
  @Input() pacienteID: number;
  @Input() medicoID: number;
  @Input() isHistorico: boolean;

  private subscription: Subscription;
  private consulta: Consulta;
  anamneseForm: FormGroup;

  constructor(private consultaService: ConsultaService,
              private anamneseService: AnamneseService,
              private toastr: ToastrService) { }

  ngOnInit() {

    this.anamneseForm = new FormGroup({
        'id' : new FormControl(null),
        'medico' : new FormControl(null),
        'paciente' : new FormControl(null),
        'tratamento_dois_anos' : new FormControl(null),
        'doente_frequente' : new FormControl(null),
        'alergias' : new FormControl(null),
        'problemas_cardiacos' : new FormControl(null),
        'marcapasso' : new FormControl(null),
        'pressao' : new FormControl(null),
        'medicamentos' : new FormControl(null),
        'quadro_hemorragico' : new FormControl(null),
        'disfuncao_hormonal' : new FormControl(null),
        'doenca_congenita' : new FormControl(null),
        'convulsoes' : new FormControl(null),
        'hepatite' : new FormControl(null),
        'dor_cabeca_frequente' : new FormControl(null),
        'cigarros' : new FormControl(null),
        'alguma_droga' : new FormControl(null),
        'herpes' : new FormControl(null),
        'diabetes' : new FormControl(null),
        'febre_reumatica' : new FormControl(null),
        'asma' : new FormControl(null),
        'cancer' : new FormControl(null)
    });

    if (this.isHistorico) {
      Object.keys(this.anamneseForm.controls).forEach(key => {
        this.anamneseForm.get(key).disable();
      });

    }

  }

  onSubmit() {
    if (!this.anamneseForm.value.id) {
        this.anamneseService
        .adicionar(this.anamneseForm.value)
        .subscribe(data => {
          if (data.success) {
            this.toastr.success('Anamnese Salva com sucesso');
          } else {
            this.toastr.error(data.message);
          }
        }, error => {this.toastr.error(error); }
        );

    } else {
      this.anamneseService
        .atualizar(this.anamneseForm.value, this.anamneseForm.value.id)
        .subscribe(data => {
          if (data.success) {
            this.toastr.success('Anamnese Salva com sucesso');
            this.anamneseForm.reset();
            this.anamneseForm.patchValue(data.result);
          } else {
            this.toastr.error(data.message);
          }
        }, error => {this.toastr.error(error); }
        );
    }

  }

  ngAfterViewInit() {
    this.subscription = this.consultaService.refresh
      .subscribe(value => {
        this.consulta = value;
        this.medicoID = this.consulta.medico;
        this.pacienteID = this.consulta.paciente;
        this.carregarAnamnese();
      });

  }

  ngOnDestroy() {
    if (this.subscription) {
      this.subscription.unsubscribe();
    }
  }

  carregarAnamnese() {
      this.anamneseService
      .get(this.medicoID, this.pacienteID)
      .subscribe(
        data => {
          if (data.success) {
            this.anamneseForm.reset();
            this.anamneseForm.patchValue(data.result);
          } else {

          }
        }, error => {console.log(error); }
      );
  }

}
