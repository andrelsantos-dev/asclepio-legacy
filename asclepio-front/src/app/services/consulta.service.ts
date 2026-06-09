import { Injectable } from '@angular/core';
import { Subject, Observable } from 'rxjs';
import { HttpClient, HttpParams } from '@angular/common/http';
import { ApiResponse } from '../models/api.response';
import { Constantes } from '../models/select.values';
import { Consulta } from '../models/consulta.model';

export interface ChaveAnamnese {
  medico: number;
  paciente: number;
}

@Injectable({
    providedIn: 'root'
  })
export class ConsultaService {
    private baseConsulta = Constantes.baseUrl + 'appointment/';
    private _refresh: Subject<Consulta> = new Subject();

    constructor(private http: HttpClient) {}

    get refresh(): Observable<Consulta> {
      return this._refresh.asObservable();
    }

    informarRefresh(param: Consulta) {
      this._refresh.next(param);
    }

    atualizarConsulta(consulta: Consulta): Observable<ApiResponse> {
      return this.http.put<ApiResponse>(this.baseConsulta, consulta);
    }

    adicionaConsultaPorReserva(reservaID: string): Observable<ApiResponse> {
      const params = new HttpParams().set('booking', reservaID);
      return this.http.post<ApiResponse>(this.baseConsulta, {}, {params});
    }

    getConsulta(id: number): Observable<ApiResponse> {
      return this.http.get<ApiResponse>(this.baseConsulta + id);
    }

}
