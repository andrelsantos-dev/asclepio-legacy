import { NgModule } from '@angular/core';
import { CommonModule, registerLocaleData } from '@angular/common';
import localePT from '@angular/common/locales/pt';
import { CalendarHeaderComponent } from './calendar-header/calendar-header.component';
import { FormsModule } from '@angular/forms';
import { NgbModule } from '@ng-bootstrap/ng-bootstrap';
import { adapterFactory } from 'angular-calendar/date-adapters/date-fns';
import { CalendarModule, DateAdapter } from 'angular-calendar';

registerLocaleData(localePT);

@NgModule({
  imports: [
    CommonModule,
    FormsModule,
  CalendarModule.forRoot({
    provide: DateAdapter,
    useFactory: adapterFactory
  }),
     NgbModule],
  declarations: [CalendarHeaderComponent],
exports: [CalendarHeaderComponent]
})
export class CalendarUtilModule { }
