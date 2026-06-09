import { Component, OnInit, OnDestroy } from '@angular/core';
import { FormControl, FormGroup, FormArray, FormBuilder } from '@angular/forms';
import { ItemRequisicaoExame, RequisicaoExame } from 'src/app/models/requisicao_exame.model';
import { Exame } from 'src/app/models/exame.model';
import { concat, of, Observable, Subscription, Subject } from 'rxjs';
import { switchMap, catchError, tap, distinctUntilChanged, debounceTime } from 'rxjs/operators';
import { ApiResponse } from 'src/app/models/api.response';
import { Consulta } from 'src/app/models/consulta.model';
import { ConsultaService } from 'src/app/services/consulta.service';
import { ToastrService } from 'ngx-toastr';
import { AuxiliarService } from 'src/app/services/auxiliar.service';
import { RequisicaoExameService } from 'src/app/services/requisicao_exame.service';

@Component({
  selector: 'icl-requisicao-exame',
  templateUrl: './requisicao-exame.component.html',
  styleUrls: ['./requisicao-exame.component.css']
})
export class RequisicaoExameComponent implements OnInit, OnDestroy {
  private subscription: Subscription;
  private requisicaoExame: RequisicaoExame;
  consulta: Consulta;
  exame: Exame;
  idMedicamento: number;
  requisicaoForm: FormGroup;
  isEdit: boolean;
  exameID: any;


  exameLoading = false;
  exameInput$ = new Subject<string>();
  exame$: Observable<any[] | Exame[]>;

  constructor(private consultaService: ConsultaService,
    private requisicaoService: RequisicaoExameService,
    private auxiliarService: AuxiliarService,
    private toastr: ToastrService,
    private formBuilder: FormBuilder) { }

  ngOnInit() {
    this.consultarItens();
    this.initForm();
  }

  private consultarItens() {
    this.exame$ = concat(
        of([]), // default items
        this.exameInput$.pipe(
           debounceTime(200),
           distinctUntilChanged(),
           tap(() => this.exameLoading = true),
           switchMap(term => this.auxiliarService.getExamesSelect(term).pipe(
               catchError(() => of([])), // empty list on error
               tap(() => this.exameLoading = false),
           ))
        )
    );
}

  onSelectItem(event: Exame) {
      this.exame = event;
  }

  isHabilitarAdicionar() {
    return this.exame ? true : false;
  }


  onAdicionarNovaEntrada() {
    (<FormArray>this.requisicaoForm.get('itens'))
        .push(this.criarItem());
  }

  onDelete(index: number) {
    (<FormArray>this.requisicaoForm.get('itens')).removeAt(index);
  }

  onSubmit() {
    const metodo: Observable<ApiResponse> =
    this.isEdit
    ? this.requisicaoService.atualizarRequisicaoExame(this.requisicaoForm.value)
    :  this.requisicaoService.adicionarRequisicaoExame(this.requisicaoForm.value);

    metodo
    .subscribe(
      data => {
        if (data.success) {
          this.toastr.success('Requisicao salva com sucesso');
          this.requisicaoService.informarRefresh(this.consulta);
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
    this.requisicaoExame = new RequisicaoExame();
    this.requisicaoForm = this.formBuilder
    .group({
      'id': null,
      'consulta': null,
      'itens': this.formBuilder.array([])
    });

    this.subscription = this.consultaService.refresh.subscribe(
      value => {
        this.consulta = value;
        this.requisicaoService.informarRefresh(value);
        this.requisicaoService
        .getRequisicaoExamePorConsulta(value.id)
        .subscribe(
          data => {
            if (data.success) {
              this.requisicaoExame = data.result;
              this.isEdit = this.requisicaoExame.id ? true : false;
              this.requisicaoForm.reset();
              this.requisicaoForm.patchValue(data.result);
              const itens = this.requisicaoForm.get('itens') as FormArray;
              this.requisicaoExame.itens.forEach(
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

  criarItemEdicao(item: ItemRequisicaoExame): FormGroup {
    return this.formBuilder.group({
      'id': new FormControl(item.id),
      'requisicao_exame': new FormControl(item.requisicao_exame),
      'exame': new FormControl(item.exame),
      'exame_nome': new FormControl(item.exame_nome)
    });
  }

  criarItem(): FormGroup {
    const nome = this.exame.descricao;
    const idExame = this.exame.id;
    const requisicao = this.isEdit ? this.requisicaoExame.id : null;

    return this.formBuilder.group({
      'id': new FormControl(null),
      'requisicao_exame': new FormControl(requisicao),
      'exame': new FormControl(idExame),
      'exame_nome': new FormControl(nome)
    });
  }

  get formItens() { return (<FormArray>this.requisicaoForm.get('itens')).controls; }

  ngOnDestroy() {
    this.subscription.unsubscribe();
  }

}
