import { Injectable } from '@angular/core';
import { Constantes } from '../models/select.values';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ApiResponse } from '../models/api.response';
import { Anamnese } from '../models/anamnese.model';

@Injectable({
  providedIn: 'root'
})
export class AnamneseService {
  private base = Constantes.baseUrl + 'anamnese/';

  constructor(private http: HttpClient) { }

  get(medico: number, paciente: number): Observable<ApiResponse> {
    return this.http.get<ApiResponse>(this.base + medico + '/' + paciente);
  }

  atualizar(anamnese: Anamnese,  id: number): Observable<ApiResponse> {
    return this.http.put<ApiResponse>(this.base + id, anamnese);
  }

  adicionar(anamnese: Anamnese): Observable<ApiResponse> {
    return this.http.post<ApiResponse>(this.base, anamnese);
  }
}
