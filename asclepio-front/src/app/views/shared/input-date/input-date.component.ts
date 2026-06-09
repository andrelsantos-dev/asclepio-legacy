import { Component, OnInit, Input, ViewChild } from '@angular/core';
import { FormGroup, FormControlName } from '@angular/forms';

@Component({
  selector: 'icl-input-date',
  templateUrl: './input-date.component.html',
  styleUrls: ['./input-date.component.css']
})
export class InputDateComponent implements OnInit {
// tslint:disable-next-line
datePattern = '(^(((0[1-9]|1[0-9]|2[0-8])[\/](0[1-9]|1[012]))|((29|30|31)[\/](0[13578]|1[02]))|((29|30)[\/](0[4,6,9]|11)))[\/](19|[2-9][0-9])\d\d$)|(^29[\/]02[\/](19|[2-9][0-9])(00|04|08|12|16|20|24|28|32|36|40|44|48|52|56|60|64|68|72|76|80|84|88|92|96)$)';

  @Input()
  nameField: string;

  @Input()
  form: FormGroup;

  @ViewChild(FormControlName)
  input: FormControlName;

  @Input() label: string;
  @Input() mensagemErro: string;
  erro: string;

  @Input() obrigatorio: boolean;

  constructor() { }

  ngOnInit() {
    this.erro = this.mensagemErro ? this.mensagemErro : 'O Campo: ' + this.label + ' é obrigatório';
  }

  invalido(): boolean {
    return this.obrigatorio && this.input.invalid && this.isAlterado();
  }

  isAlterado(): boolean {
    return this.input.dirty || this.input.touched;
  }

}

