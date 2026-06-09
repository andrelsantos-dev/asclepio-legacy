import { Component, OnInit, Input } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';

@Component({
  selector: 'icl-cadastro-pessoa',
  templateUrl: './cadastro-pessoa.component.html'
})
export class CadastroPessoaComponent implements OnInit {

  @Input()
  formParent: FormGroup;

  @Input()
  isEditar: boolean;

  constructor() { }

  get form(): FormGroup {
    return this.formParent;
  }

  ngOnInit() {
    const f: FormGroup = this.formParent;
    f.addControl('id', new FormControl(null));
    f.addControl('nome', new FormControl(null, [Validators.required]));
    f.addControl('cpf', new FormControl(null));
    f.addControl('telefoneCelular', new FormControl(null, [Validators.required]));
    f.addControl('telefoneTrabalho', new FormControl(null));
    f.addControl('telefoneCasa', new FormControl(null));
    f.addControl('email', new FormControl(null, [Validators.required, Validators.email]));
    f.addControl('observacao', new FormControl(null));
    f.addControl('dataNascimento', new FormControl(null, [Validators.required]));
  }

}
