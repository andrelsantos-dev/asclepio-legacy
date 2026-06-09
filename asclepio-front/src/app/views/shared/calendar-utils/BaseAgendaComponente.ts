import { ViewPeriod, DAYS_OF_WEEK } from 'calendar-utils';
import { ChangeDetectorRef } from '@angular/core';
import { CalendarViewHelper, CalendarUtilService } from './calendar-util.service';
import { CalendarView,
     CalendarMonthViewBeforeRenderEvent,
      CalendarWeekViewBeforeRenderEvent,
       CalendarDayViewBeforeRenderEvent } from 'angular-calendar';

export class BaseAgendaComponent {
    private service: CalendarUtilService;
    view = CalendarView.Month;
    locale = 'pt';
    viewDate: Date = new Date();
    viewPeriod: ViewPeriod;
    calendarHelper: CalendarViewHelper;
    weekStartsOn: number = DAYS_OF_WEEK.MONDAY;
    excludeDays: number[] = [];
    clickedDate: Date;

    constructor(cdr: ChangeDetectorRef, service: CalendarUtilService) {
        this.service = service;
        this.calendarHelper = {
            cdr: cdr,
            calendarEvents: [],
            events: [],
            viewPeriod : null
          };
    }

    updateCalendarioMonth(
        viewRender: CalendarMonthViewBeforeRenderEvent
      ): void {
        this.service.updateCalendarMes(viewRender, this.calendarHelper);
      }

    updateCalendarEvents(
    viewRender:
        | CalendarWeekViewBeforeRenderEvent
        | CalendarDayViewBeforeRenderEvent
    ): void {
    this.service.updateCalendarEvents(viewRender, this.calendarHelper);
    }

}
