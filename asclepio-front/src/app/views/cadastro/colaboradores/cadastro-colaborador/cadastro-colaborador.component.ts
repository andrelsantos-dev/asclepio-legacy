import { Component, OnInit } from '@angular/core';
import { FormGroup } from '@angular/forms';
import { Router, ActivatedRoute } from '@angular/router';
import { PessoaService } from 'src/app/services/pessoa.service';
import { Pessoa } from 'src/app/models/pessoa.model';

@Component({
  selector: 'icl-cadastro-colaborador',
  templateUrl: './cadastro-colaborador.component.html'
})
export class CadastroColaboradorComponent implements OnInit {
  isAdministrador = false;
  isEditar = false;
  tipoPessoa: string;
  form: FormGroup;
  submitted = false;

  constructor(private pessoaService: PessoaService,
     private router: Router,
     private activeRoute: ActivatedRoute) { }

  ngOnInit() {
    this.form = new FormGroup({});
    this.isAdministrador = this.router.url.includes('administrador');

    this.tipoPessoa = this.isAdministrador ? 'Administrador' : 'Recepcionista';
  }

  onSubmit() {
    if (this.form.invalid) {
        return;
    }

    const pessoa: Pessoa = this.form.value;
    this.pessoaService.adicionar(pessoa, this.isAdministrador)
    .subscribe( data => {
      this.back();
    }, error => { console.log(error); });
  }

  back() {
    this.router.navigate(['../'], {relativeTo: this.activeRoute});
  }

}
