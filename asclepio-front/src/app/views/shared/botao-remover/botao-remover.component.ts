import { Component, OnInit, Input, Output, TemplateRef, ViewChild, EventEmitter } from '@angular/core';
import { NgbModal, NgbModalRef } from '@ng-bootstrap/ng-bootstrap';

@Component({
  selector: 'icl-botao-remover',
  templateUrl: './botao-remover.component.html',
  styleUrls: ['./botao-remover.component.css']
})
export class BotaoRemoverComponent implements OnInit {
  @ViewChild('modalContent') modalContent: TemplateRef<any>;
  modalRef: NgbModalRef;

  @Input() titulo = 'Remover Registro';
  @Input() texto = 'Deseja realmente excluir o registro ?';

  @Output() sim = new EventEmitter();
  @Output() nao = new EventEmitter();

  constructor(private modalService: NgbModal) { }

  ngOnInit() {
  }

  onSim() {
    this.sim.emit(null);
    this.modalRef.close();
  }

  onNao() {
    this.nao.emit(null);
    this.modalRef.close();
  }

  exibirModal() {
    this.modalRef = this.modalService.open(
      this.modalContent,
       {backdropClass: 'light-blue-backdrop', size: 'lg'}
    );
  }
}
