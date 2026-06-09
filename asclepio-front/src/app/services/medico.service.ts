import { HttpClient } from '@angular/common/http';
import { Constantes } from '../models/select.values';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { ApiResponse } from '../models/api.response';
import { Medico } from '../models/medico.model';

@Injectable({
  providedIn: 'root'
})
export class MedicoService {
  baseUrl = Constantes.baseUrl;
  baseMedicos = this.baseUrl + 'doctor/';

  constructor(private http: HttpClient) { }

  getMedicos(): Observable<ApiResponse> {
    return this.http.get<ApiResponse>(this.baseMedicos);
  }

  getMedicoPeloId(id: number): Observable<ApiResponse> {
    return this.http.get<ApiResponse>(this.baseMedicos + id);
  }

  adicionarMedico(medico: Medico): Observable<ApiResponse> {
    return this.http.post<ApiResponse>(this.baseMedicos, medico);
  }

  atualizarMedico(medico: Medico,  id: number): Observable<ApiResponse> {
    return this.http.put<ApiResponse>(this.baseMedicos + id, medico);
  }

  removerMedico(id: number): Observable<ApiResponse> {
    return this.http.delete<ApiResponse>(this.baseMedicos + id);
  }

}
