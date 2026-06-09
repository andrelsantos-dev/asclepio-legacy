import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { ApiResponse } from '../models/api.response';
import { Constantes } from '../models/select.values';
import { Observable, Subject } from 'rxjs';
import { Consulta } from '../models/consulta.model';
import { RequisicaoExame } from '../models/requisicao_exame.model';

@Injectable({
    providedIn: 'root'
  })
export class RequisicaoExameService {
    private baseConsulta = Constantes.baseUrl + 'appointment/examRequest';
    private _refresh: Subject<Consulta> = new Subject();


    constructor(private http: HttpClient) {}

    get refresh(): Observable<Consulta> {
      return this._refresh.asObservable();
    }

    informarRefresh(param: Consulta) {
      this._refresh.next(param);
    }

    atualizarRequisicaoExame(requisicaoExame: RequisicaoExame): Observable<ApiResponse> {
      return this.http.put<ApiResponse>(this.baseConsulta, requisicaoExame);
    }

    adicionarRequisicaoExame(requisicaoExame: RequisicaoExame): Observable<ApiResponse> {
      return this.http.post<ApiResponse>(this.baseConsulta, requisicaoExame);
    }

    getRequisicaoExamePorConsulta(consultaID: number): Observable<ApiResponse> {
      const params = new HttpParams().set('appointment', consultaID + '');
      return this.http.get<ApiResponse>(this.baseConsulta, {params});
    }

    getRequisicaoExamePorMedicoPaciente(pacienteID: number, medicoID: number): Observable<ApiResponse> {
      let params = new HttpParams().set('patientID', pacienteID + '');
          params = params.set('doctorID', medicoID + '');
      return this.http.get<ApiResponse>(this.baseConsulta, {params});
    }

}
