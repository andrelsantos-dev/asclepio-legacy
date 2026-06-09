import { Component, OnInit, AfterContentInit, Input, ContentChild } from '@angular/core';
import { NgModel, FormControlName } from '@angular/forms';

@Component({
  selector: 'icl-input-container',
  templateUrl: './input-container.component.html',
  styleUrls: ['./input-container.component.css']
})
export class InputContainerComponent implements OnInit, AfterContentInit {


  @Input() label: string;
  @Input() mensagemErro: string;
  erro: string;
  input: any;

  @ContentChild(NgModel) model: NgModel;
  @ContentChild(FormControlName) control: FormControlName;

  /**
   * Classe CSS
   */
  // @Input() labelClass = 'control-label';

  @Input() divClass = 'form-group';

  constructor() { }

  ngOnInit() {
    this.erro = this.mensagemErro ? this.mensagemErro : 'O Campo: ' + this.label + ' é obrigatório';
  }

  valido(): boolean {
    return this.input.valid && ( this.input.dirty || this.input.touched );
  }

  invalido(): boolean {
    return this.input.invalid && ( this.input.dirty || this.input.touched );
  }

  ngAfterContentInit() {
    this.input = this.model || this.control;
    if ( !this.input ) {
      throw new Error('O componenente input-container precisa obrigatoriamente de um input com ngModel ou formControlName dentro dele');
    }
  }

}
