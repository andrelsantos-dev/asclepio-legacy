import { Component, EventEmitter, OnInit, Input, Output } from '@angular/core';
import { CalendarView } from 'angular-calendar';

@Component({
  // tslint:disable-next-line:component-selector
  selector: 'mwl-calendar-header',
  templateUrl: './calendar-header.component.html',
  styleUrls: ['./calendar-header.component.css']
})
export class CalendarHeaderComponent implements OnInit {
  @Input() view: string;

  @Input() viewDate: Date;

  @Input() locale = 'pt';

  @Output() viewChange: EventEmitter<string> = new EventEmitter();

  @Output() viewDateChange: EventEmitter<Date> = new EventEmitter();

  CalendarView = CalendarView;

  constructor() { }

  ngOnInit() {}

}
