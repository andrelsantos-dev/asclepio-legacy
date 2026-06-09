import { Component, OnInit, AfterViewInit } from '@angular/core';
import { FormGroup, FormControl } from '@angular/forms';
import { Router, ActivatedRoute, Params } from '@angular/router';
import { PessoaService } from 'src/app/services/pessoa.service';
import { Pessoa } from 'src/app/models/pessoa.model';

@Component({
  selector: 'icl-cadastro-colaborador',
  templateUrl: './cadastro-colaborador.component.html'
})
export class EditarColaboradorComponent implements OnInit, AfterViewInit {
  isAdministrador = false;
  isEditar = true;
  form: FormGroup;
  private id: number;

  constructor(private pessoaService: PessoaService,
     private router: Router,
     private route: ActivatedRoute) { }

  ngOnInit() {
    this.initForm();
  }

  ngAfterViewInit() {

    this.route.params
      .subscribe(
        (params: Params) => {
          this.id = +params['id'];
          this.isAdministrador = this.router.url.includes('administrador');
            this.pessoaService.getPeloId(this.id, this.isAdministrador)
              .subscribe( data => {
                const pessoa: Pessoa = data.result;
                this.form.reset();
                this.form.patchValue(pessoa);
              });
        }
      );
  }

  private initForm() {
    this.form = new FormGroup({id: new FormControl(null)});
  }


  onSubmit() {
    const pessoa: Pessoa = this.form.value;
    this.pessoaService.atualizar(pessoa, this.id, this.isAdministrador)
    .subscribe( data => {
      this.back();
    },
    error => {
      throw error;
    });
  }

  back() {
    this.router.navigate(['../'], {relativeTo: this.route});
  }

}
