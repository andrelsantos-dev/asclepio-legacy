import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { ApiResponse } from '../models/api.response';
import { Constantes } from '../models/select.values';
import { Prescricao } from '../models/prescricao.model';
import { Observable, Subject } from 'rxjs';
import { Consulta } from '../models/consulta.model';

@Injectable({
    providedIn: 'root'
  })
export class PrescricaoService {
    private baseConsulta = Constantes.baseUrl + 'appointment/prescription';
    private _refresh: Subject<Consulta> = new Subject();


    constructor(private http: HttpClient) {}

    get refresh(): Observable<Consulta> {
      return this._refresh.asObservable();
    }

    informarRefresh(param: Consulta) {
      this._refresh.next(param);
    }

    atualizarPrescricao(prescricao: Prescricao): Observable<ApiResponse> {
      return this.http.put<ApiResponse>(this.baseConsulta, prescricao);
    }

    adicionarPrescricao(prescricao: Prescricao): Observable<ApiResponse> {
      return this.http.post<ApiResponse>(this.baseConsulta, prescricao);
    }

    getPrescricaoPorConsulta(consultaID: number): Observable<ApiResponse> {
      const params = new HttpParams().set('appointment', consultaID + '');
      return this.http.get<ApiResponse>(this.baseConsulta, {params});
    }

    getPrescricaoPorMedicoPaciente(pacienteID: number, medicoID: number): Observable<ApiResponse> {
      let params = new HttpParams().set('patientID', pacienteID + '');
          params = params.set('doctorID', medicoID + '');
      return this.http.get<ApiResponse>(this.baseConsulta, {params});
    }

}
