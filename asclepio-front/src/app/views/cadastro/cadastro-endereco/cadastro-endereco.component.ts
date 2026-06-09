import { Component, OnInit, Input } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';
import { CepService } from 'src/app/services/cep.service';
import {Constantes} from 'src/app/models/select.values';
import { ToastrService } from 'ngx-toastr';


@Component({
  selector: 'icl-cadastro-endereco',
  templateUrl: './cadastro-endereco.component.html'
})
export class CadastroEnderecoComponent implements OnInit {
    enderecoForm: FormGroup;

    @Input()
    formParent: FormGroup;

  constructor(private cepService: CepService, private toastr: ToastrService) {  }

  ngOnInit() {
    this.enderecoForm = new FormGroup({
      'id' : new FormControl(null),
      'logradouro' : new FormControl(null),
      'numero' : new FormControl(null),
      'complemento' : new FormControl(null),
      'bairro' : new FormControl(null),
      'cidade' : new FormControl(null),
      'estado' : new FormControl(null),
      'cep' : new FormControl(null)
    });

    this.formParent.addControl('endereco', this.enderecoForm);
  }

  onBuscarCep () {
    if (this.isHabilitarBuscaCep()) {
      const cepStr = this.enderecoForm.get('cep').value;
      this.cepService.buscar(cepStr).subscribe(data => {
        this.enderecoForm.get('logradouro').setValue(data.logradouro);
        this.enderecoForm.get('bairro').setValue(data.bairro);
        this.enderecoForm.get('cidade').setValue(data.cidade);
        this.enderecoForm.get('estado').setValue(data.estado);
        if (data.erro) {
            this.toastr.error('Cep não encontrado');
        }
       });
    }
  }

  isHabilitarBuscaCep(): boolean {
    const cepStr: string = this.enderecoForm.get('cep').value;
    return cepStr && cepStr.length === 8;
  }

  getEstados() {
    return Constantes.estados;
  }

}
