import { Component, OnInit, OnDestroy } from '@angular/core';
import { AuxiliarService } from 'src/app/services/auxiliar.service';
import { Medicamento } from 'src/app/models/medicamento.model';
import { Subject, concat, of, Observable, Subscription } from 'rxjs';
import { tap, distinctUntilChanged, debounceTime, switchMap, catchError, map } from 'rxjs/operators';
import { FormGroup, FormArray, FormControl, Validators, FormBuilder } from '@angular/forms';
import { ConsultaService } from 'src/app/services/consulta.service';
import { Consulta } from 'src/app/models/consulta.model';
import { PrescricaoService } from 'src/app/services/prescricao.service';
import { ToastrService } from 'ngx-toastr';
import { Prescricao, ItemPrescricao } from 'src/app/models/prescricao.model';
import { ApiResponse } from 'src/app/models/api.response';

@Component({
  selector: 'icl-prescricao',
  templateUrl: './prescricao.component.html',
  styleUrls: ['./prescricao.component.css']
})
export class PrescricaoComponent implements OnInit, OnDestroy {
  private subscription: Subscription;
  private prescricao: Prescricao;
  consulta: Consulta;
  medicamento: Medicamento;
  idMedicamento: number;
  prescricaoForm: FormGroup;
  isEdit: boolean;


  medicamentoLoading = false;
  medicamentoInput$ = new Subject<string>();
  medicamento$: Observable<any[] | Medicamento[]>;

  constructor(private consultaService: ConsultaService,
    private prescricaoService: PrescricaoService,
    private auxiliarService: AuxiliarService,
    private toastr: ToastrService,
    private formBuilder: FormBuilder) { }

  ngOnInit() {
    this.consultarItens();
    this.initForm();
  }

  private consultarItens() {
    this.medicamento$ = concat(
        of([]), // default items
        this.medicamentoInput$.pipe(
           debounceTime(200),
           distinctUntilChanged(),
           tap(() => this.medicamentoLoading = true),
           switchMap(term => this.auxiliarService.getMedicamentosSelect(term).pipe(
               catchError(() => of([])), // empty list on error
               tap(() => this.medicamentoLoading = false),
           ))
        )
    );
}

  onSelectItem(event: Medicamento) {
      this.medicamento = event;
  }

  isHabilitarAdicionar() {
    return this.medicamento ? true : false;
  }


  onAdicionarNovaEntrada() {
    (<FormArray>this.prescricaoForm.get('itens'))
        .push(this.criarItem());
  }

  onDelete(index: number) {
    (<FormArray>this.prescricaoForm.get('itens')).removeAt(index);
  }

  onSubmit() {
    const metodo: Observable<ApiResponse> = this.isEdit
    ? this.prescricaoService.atualizarPrescricao(this.prescricaoForm.value)
    :  this.prescricaoService.adicionarPrescricao(this.prescricaoForm.value);

    metodo
    .subscribe(
      data => {
        if (data.success) {
          this.toastr.success('Prescricao salva com sucesso');
          this.prescricaoService.informarRefresh(this.consulta);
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

  private initForm() {
    this.prescricao = new Prescricao();
    this.prescricaoForm = this.formBuilder
    .group({
      'id': null,
      'consulta': null,
      'descricao': null,
      'itens': this.formBuilder.array([])
    });

    this.subscription = this.consultaService.refresh.subscribe(
      value => {
        this.consulta = value;
        this.prescricaoService.informarRefresh(value);
        this.prescricaoService
        .getPrescricaoPorConsulta(value.id)
        .subscribe(
          data => {
            if (data.success) {
              this.prescricao = data.result;
              this.isEdit = this.prescricao.id ? true : false;
              this.prescricaoForm.reset();
              this.prescricaoForm.patchValue(data.result);
              const itens = this.prescricaoForm.get('itens') as FormArray;
              this.prescricao.itens.forEach(
                item => {
                  itens.push(this.criarItemEdicao(item));
                }
              );
            } else {
              this.toastr.error('Erro de acesso ao servidor');
            }
          }
          );
        }
        );
  }

  criarItemEdicao(item: ItemPrescricao): FormGroup {
    return this.formBuilder.group({
      'id': new FormControl(item.id),
      'prescricao': new FormControl(item.prescricao),
      'medicamento': new FormControl(item.medicamento),
      'medicamento_nome': new FormControl(item.medicamento_nome),
      'unidade': new FormControl(item.unidade),
      'posologia': new FormControl(item.posologia),
      'quantidade': new FormControl(item.quantidade)
    });
  }

  criarItem(): FormGroup {
    const nome = this.medicamento.nome_generico;
    const idMedicamento = this.medicamento.id;
    const prescricao = this.isEdit ? this.prescricao.id : null;

    return this.formBuilder.group({
      'id': new FormControl(null),
      'prescricao': new FormControl(prescricao),
      'medicamento': new FormControl(idMedicamento),
      'medicamento_nome': new FormControl(nome),
      'unidade': new FormControl(null),
      'posologia': new FormControl(null),
      'quantidade': new FormControl(null)
    });
  }

  get formItens() { return (<FormArray>this.prescricaoForm.get('itens')).controls; }



  ngOnDestroy() {
    this.subscription.unsubscribe();
  }

}
