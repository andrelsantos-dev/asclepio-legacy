import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { map, catchError } from 'rxjs/operators';
import { Cep } from '../models/cep';
import { ToastrService } from 'ngx-toastr';

@Injectable({
  providedIn: 'root'
})
export class CepService {
  resultado: Cep;


  constructor(private http: HttpClient) { }

  buscar(cep: string) {
    return this.http
        .get(`https://viacep.com.br/ws/${cep}/json/`)
          .pipe(
              map(data => this.resultado = this.converterRespostaParaCep(data))
          );
  }

  private converterRespostaParaCep(cepNaResposta): Cep {
      const cep = new Cep();

      cep.cep = cepNaResposta.cep;
      cep.logradouro = cepNaResposta.logradouro;
      cep.complemento = cepNaResposta.complemento;
      cep.bairro = cepNaResposta.bairro;
      cep.cidade = cepNaResposta.localidade;
      cep.estado = cepNaResposta.uf;
      cep.erro = cepNaResposta.erro;
      return cep;
  }
}
