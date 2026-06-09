import { NgbDateAdapter, NgbDateStruct } from '@ng-bootstrap/ng-bootstrap';
import { Injectable } from '@angular/core';
import { NgbDateCustomParserFormatter } from './ngb-date-formatter.formatter';

@Injectable({
  providedIn: 'root'
})
  export class NgbCustomDateAdapter implements NgbDateAdapter<string> {
    constructor(private format: NgbDateCustomParserFormatter) {}

    fromModel(value: string): NgbDateStruct {
        return this.format.parse(value);
    }

    toModel(date: NgbDateStruct): string {
        return this.format.format(date);
    }
  }
