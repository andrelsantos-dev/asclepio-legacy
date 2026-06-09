import { Component, OnInit } from '@angular/core';
import { Router, ActivatedRoute } from '@angular/router';
import { Pessoa } from 'src/app/models/pessoa.model';
import { PessoaService } from 'src/app/services/pessoa.service';

@Component({
  selector: 'icl-manter-colaborador',
  templateUrl: './manter-colaborador.component.html'
})
export class ManterColaboradorComponent implements OnInit {
  pessoas: Pessoa[];
  isAdministrador = false;
  tipoPessoa: string;

  constructor(private router: Router,
     private route: ActivatedRoute,
     private pessoaService: PessoaService) { }

  ngOnInit() {
    this.isAdministrador = this.router.url.includes('administrador');
    this.tipoPessoa = this.isAdministrador ? 'Administrador' : 'Recepcionista';
    this.recarregarLista();
  }

  private recarregarLista() {
    this.pessoaService.get(this.isAdministrador)
      .subscribe( data => {
          this.pessoas = data.result;
      }, error => {throw error; });
  }

  adicionar() {
    this.router.navigate(['novo'], {relativeTo: this.route});
  }

  remover(pessoa: Pessoa) {
    this.pessoaService.remover(pessoa.id, this.isAdministrador)
    .subscribe( data => {
      this.recarregarLista();
    });
  }

  editar(pessoa: Pessoa) {
    this.router.navigate([pessoa.id], {relativeTo: this.route});
  }
}
