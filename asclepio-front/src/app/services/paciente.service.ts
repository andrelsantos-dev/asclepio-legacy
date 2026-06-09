import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ApiResponse } from '../models/api.response';
import { Paciente } from '../models/paciente.model';
import { Constantes } from '../models/select.values';

@Injectable({
  providedIn: 'root'
})
export class Pacienteservice {
  basePacientes = Constantes.baseUrl + 'patient/';

  constructor(private http: HttpClient) { }

  getPacientesPorMedico(medicoID: number): Observable<ApiResponse> {
    const params = new HttpParams().set('doctorID', medicoID + '');
    return this.http.get<ApiResponse>(this.basePacientes, {params});
  }

  getPacientes(): Observable<ApiResponse> {
    return this.http.get<ApiResponse>(this.basePacientes);
  }

  getPeloId(id: number): Observable<ApiResponse> {
    return this.http.get<ApiResponse>(this.basePacientes + id);
  }

  adicionar(paciente: Paciente): Observable<ApiResponse> {
    return this.http.post<ApiResponse>(this.basePacientes, paciente);
  }

  atualizar(paciente: Paciente,  id: number): Observable<ApiResponse> {
    return this.http.put<ApiResponse>(this.basePacientes + id, paciente);
  }

  remover(id: number): Observable<ApiResponse> {
    return this.http.delete<ApiResponse>(this.basePacientes + id);
  }

}
