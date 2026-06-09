import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { ApiResponse } from '../models/api.response';
import { Reserva } from '../models/reserva.model';
import { startOfHour, subHours } from 'date-fns';
import { colors } from '../views/shared/calendar-utils/colors';
import { HttpClient } from '@angular/common/http';
import { Constantes } from '../models/select.values';

@Injectable({
  providedIn: 'root'
})
export class ReservaService {
  baseReservas = Constantes.baseUrl + 'booking/';

  constructor(private http: HttpClient) { }

  adicionarReserva(reserva: Reserva): Observable<ApiResponse> {
    return this.http.post<ApiResponse>(this.baseReservas, reserva);
  }

  removerReserva(reserva: Reserva): Observable<ApiResponse> {
    return this.http.delete<ApiResponse>(this.baseReservas +  reserva.id);
  }

  getReservasPorMedico(medicoID: number): Observable<ApiResponse> {
    return this.http.get<ApiResponse>(this.baseReservas + 'doctor/' + medicoID);
  }

  getReserva(id: number): Observable<ApiResponse> {
    return this.http.get<ApiResponse>(this.baseReservas + id);
  }

}
