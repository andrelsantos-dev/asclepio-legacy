import { Component, OnInit, Input } from '@angular/core';
import { FormGroup, FormControl } from '@angular/forms';

@Component({
  selector: 'icl-dados-basico-paciente',
  templateUrl: './dados-basico-paciente.component.html'
})
export class DadosBasicoPacienteComponent implements OnInit {

  @Input()
  formParent: FormGroup;

  constructor() { }

  get form(): FormGroup {
    return this.formParent;
  }

  ngOnInit() {
    const f: FormGroup = this.formParent;
    f.addControl('convenio', new FormControl(null));
    f.addControl('validade_convenio', new FormControl(null));
  }

}
