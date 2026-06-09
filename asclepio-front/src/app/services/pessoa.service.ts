import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ApiResponse } from '../models/api.response';
import { Pessoa } from '../models/pessoa.model';
import { Constantes } from '../models/select.values';

@Injectable({
  providedIn: 'root'
})
export class PessoaService {
  baseRecepcionista = Constantes.baseUrl + 'receptionist/';
  baseAdministrador = Constantes.baseUrl + 'administrator/';

  constructor(private http: HttpClient) { }

  private getBase(isAdministrador: boolean): string {
    return isAdministrador ? this.baseAdministrador : this.baseRecepcionista;
  }

  get(isAdministrador: boolean): Observable<ApiResponse> {
    return this.http.get<ApiResponse>(this.getBase(isAdministrador));
  }

  getPeloId(id: number, isAdministrador: boolean): Observable<ApiResponse> {
    return this.http.get<ApiResponse>(this.getBase(isAdministrador) + id);
  }

  adicionar(pessoa: Pessoa, isAdministrador: boolean): Observable<ApiResponse> {
    return this.http.post<ApiResponse>(this.getBase(isAdministrador), pessoa);
  }

  atualizar(pessoa: Pessoa,  id: number, isAdministrador: boolean): Observable<ApiResponse> {
    return this.http.put<ApiResponse>(this.getBase(isAdministrador), pessoa);
  }

  remover(id: number, isAdministrador: boolean): Observable<ApiResponse> {
    return this.http.delete<ApiResponse>(this.getBase(isAdministrador) + id);
  }



}
