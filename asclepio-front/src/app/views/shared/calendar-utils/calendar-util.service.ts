import { Injectable, ChangeDetectorRef } from '@angular/core';
import { ViewPeriod, CalendarEvent } from 'calendar-utils';
import {
  startOfDay,
  isSameMinute,
  endOfDay,
  setHours,
  addHours,
  addMinutes,
  setDate
} from 'date-fns';
import RRule from 'rrule';
import { colors } from './colors';
import {
   CalendarWeekViewBeforeRenderEvent,
   CalendarDayViewBeforeRenderEvent,
   CalendarMonthViewBeforeRenderEvent } from 'angular-calendar';
import { Reserva } from 'src/app/models/reserva.model';
import { DatePipe } from '@angular/common';


 export interface CalendarViewHelper {
    viewPeriod?: ViewPeriod;
    calendarEvents: Reserva[];
    events: Reserva[];
    cdr: ChangeDetectorRef;
  }


interface RecurringEvent {
  title: string;
  color: any;
  duration?: number;
  startHour?: number;
  rrule?: {
    freq: any;
    bymonth?: number;
    bymonthday?: number;
    byweekday?: any;
  };
}

@Injectable({
  providedIn: 'root'
})
export class CalendarUtilService {
  recurringEvents: RecurringEvent[] = [
    {
      title: 'Horario de Almoço',
      startHour: 12,
      duration: 120,
      color: colors.gray,
      rrule: {
        freq: RRule.DAILY,
      }
    }
  ];

  constructor() { }


  updateCalendarMes(
    viewRender: CalendarMonthViewBeforeRenderEvent,
    calendarHelper: CalendarViewHelper
  ): void {
    if (calendarHelper.events.length !== calendarHelper.calendarEvents.length) {
      calendarHelper.events = calendarHelper.calendarEvents.slice();
      calendarHelper.viewPeriod = null;
      calendarHelper.cdr.detectChanges();
    }
  }

  updateCalendarEvents(
    viewRender:
     | CalendarWeekViewBeforeRenderEvent
     | CalendarDayViewBeforeRenderEvent,
     calendarHelper: CalendarViewHelper
  ): void {
    if (
      !calendarHelper.viewPeriod ||
      !isSameMinute(calendarHelper.viewPeriod.start, viewRender.period.start) ||
      !isSameMinute(calendarHelper.viewPeriod.end, viewRender.period.end)
    ) {
      calendarHelper.viewPeriod = viewRender.period;
      this.recurringEvents.forEach(event => {
        const rule: RRule = new RRule({
          ...event.rrule,
          dtstart: startOfDay(viewRender.period.start),
          until: endOfDay(viewRender.period.end)
        });
        const { title, color } = event;
        calendarHelper.events = calendarHelper.calendarEvents.slice();

        rule.all().forEach(date => {
          calendarHelper.events.push({
            title,
            color,
            almoco: true,
            start: setHours(date,  event.startHour),
            end: addMinutes(setHours(date, event.startHour), event.duration)
          });
        });
      });
      calendarHelper.cdr.detectChanges();
    }
  }

  dateToString(value: Date) {
    const datePipe = new DatePipe('pt');
    const dateSTR = datePipe.transform(value, 'dd/MM/yyyy');
    return dateSTR;
  }

  timeToString(value: Date) {
    const datePipe = new DatePipe('pt');
    const dateSTR = datePipe.transform(value, 'HH:mm');
    return dateSTR;
  }

  time(value: Date) {
    const datePipe = new DatePipe('pt');
    const dateSTR = datePipe.transform(value, 'dd/MM/yyyy HH:mm');
    return dateSTR;
  }

  addHour(value: Date) {
    return addHours(value, 1);
  }

}
