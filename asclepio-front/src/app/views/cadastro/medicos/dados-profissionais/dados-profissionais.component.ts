import { Component, OnInit, Input } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';
import { Constantes } from 'src/app/models/select.values';

@Component({
  selector: 'icl-dados-profissionais',
  templateUrl: './dados-profissionais.component.html'
})
export class DadosProfissionaisComponent implements OnInit {

  @Input()
  formParent: FormGroup;

  constructor() { }

  get form(): FormGroup {
    return this.formParent;
  }

  getConselhos() {
    return Constantes.conselho;
  }

  getOcupacoes() {
    return Constantes.cbo;
  }

  ngOnInit() {
    const f: FormGroup = this.formParent;
    f.addControl('conselho', new FormControl(null, [Validators.required]));
    f.addControl('registro', new FormControl(null, [Validators.required]));
    f.addControl('ocupacao', new FormControl(null, [Validators.required]));
  }

}
