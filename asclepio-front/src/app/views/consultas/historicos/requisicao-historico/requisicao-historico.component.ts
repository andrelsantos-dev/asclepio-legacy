import {
  Component,
  OnInit,
  OnDestroy,
  Input,
  ChangeDetectorRef,
  TemplateRef,
  ViewChild
} from '@angular/core';
import { Subscription } from 'rxjs';
import { Consulta } from 'src/app/models/consulta.model';
import { RequisicaoExame, ItemRequisicaoExame } from 'src/app/models/requisicao_exame.model';
import { NgbModal, NgbModalRef } from '@ng-bootstrap/ng-bootstrap';
import { RequisicaoExameService } from 'src/app/services/requisicao_exame.service';
import { ToastrService } from 'ngx-toastr';

@Component({
  selector: 'icl-requisicao-historico',
  templateUrl: './requisicao-historico.component.html',
  styleUrls: ['./requisicao-historico.component.css']
})
export class RequisicaoHistoricoComponent implements OnInit, OnDestroy {
  private subscription: Subscription;
  private consulta: Consulta;
  @Input() requisicaoID: number;
  @Input() exibirTextoSemDados = false;
  requisicoes: RequisicaoExame[];

  requisicaoSelecionada: RequisicaoExame;
  @ViewChild('modalContent') modalContent: TemplateRef<any>;
  modalRef: NgbModalRef;


  itemSelecionado: ItemRequisicaoExame;
  @ViewChild('modalContentLaudo') modalContentLaudo: TemplateRef<any>;
  modalRefLaudo: NgbModalRef;
  laudo: string;

  constructor(private modalService: NgbModal,
    private requisicaoService: RequisicaoExameService,
    private toastr: ToastrService,
    private cdr: ChangeDetectorRef) { }

  ngOnInit() {
    this.subscription = this.requisicaoService.refresh.subscribe(
      value => {
        this.consulta = value;
        this.atualizarLista();
      }
    );
  }

  atualizarLista() {
    this.requisicaoService
      .getRequisicaoExamePorMedicoPaciente(this.consulta.paciente, this.consulta.medico)
      .subscribe(
        data => {
          if (data.success) {
            this.requisicoes = data.result;
            this.cdr.detectChanges();
          }
        }
      );
  }

  exibirDados(requisicao: RequisicaoExame) {
    this.requisicaoSelecionada = requisicao;
    this.modalRef = this.modalService.open(
      this.modalContent,
      { backdropClass: 'light-blue-backdrop', size: 'lg' }
    );

  }

  exibirLaudo(item: ItemRequisicaoExame) {
    this.itemSelecionado = item;
    this.laudo = item.laudo;
    this.modalRefLaudo = this.modalService.open(
      this.modalContentLaudo,
      { backdropClass: 'light-blue-backdrop', size: 'lg' }
    );

  }

  salvarLaudo() {
    this.itemSelecionado.laudo = this.laudo;
    this.modalRefLaudo.close();

    this.requisicaoService.atualizarRequisicaoExame(this.requisicaoSelecionada)
    .subscribe(
      data => {
        if (data.success) {
          this.toastr.success('Laudo adicionado com sucesso salva com sucesso');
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

  isExibirHistorico() {
    return this.requisicoes && this.requisicoes.length !== 0;
  }
  ngOnDestroy() {
    this.subscription.unsubscribe();
  }
}
