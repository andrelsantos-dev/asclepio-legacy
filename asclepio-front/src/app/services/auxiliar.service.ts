import { Injectable } from '@angular/core';
import { Constantes } from '../models/select.values';
import { ApiResponse } from '../models/api.response';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Medicamento } from '../models/medicamento.model';
import { Exame } from '../models/exame.model';

@Injectable({
  providedIn: 'root'
})
export class AuxiliarService {
  private baseMedicamento = Constantes.baseUrl + 'aux/medicine/';
  private baseExame = Constantes.baseUrl + 'aux/exam/';

  constructor(private http: HttpClient) { }

  getTotalMedicamentos(): Observable<ApiResponse> {
    return this.http.get<ApiResponse>(this.baseMedicamento + 'total');
  }

  getMedicamentos(page: number, query: string): Observable<ApiResponse> {
    let params = new HttpParams();
    params = params.append('page', page + '');
    if (query) {
      params = params.append('query', query);
    }

    return this.http.get<ApiResponse>(this.baseMedicamento, {params});
  }

  getMedicamentosSelect(query: string): Observable<Medicamento[]> {
    let params = new HttpParams();
    params = params.append('query', query);

    return this.http.get<Medicamento[]>(this.baseMedicamento + 'select', {params});
  }

  getMedicamento(id: number): Observable<ApiResponse> {
    return this.http.get<ApiResponse>(this.baseMedicamento + id);
  }

  atualizarMedicamento(medicamento: Medicamento): Observable<ApiResponse> {
    return this.http.put<ApiResponse>(this.baseMedicamento, medicamento);
  }

  adicionaMedicamento(medicamento: Medicamento): Observable<ApiResponse> {
    return this.http.post<ApiResponse>(this.baseMedicamento, medicamento);
  }

  removerMedicamento(id: number): Observable<ApiResponse> {
    return this.http.delete<ApiResponse>(this.baseMedicamento + id);
  }

  getExamesSelect(query: string): Observable<Exame[]> {
    let params = new HttpParams();
    params = params.append('query', query);

    return this.http.get<Exame[]>(this.baseExame , {params});
  }

}
