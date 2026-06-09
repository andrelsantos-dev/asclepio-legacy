import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { InputContainerComponent } from './input-container/input-container.component';
import { InputDateComponent } from './input-date/input-date.component';
import { NgbModule, NgbDateParserFormatter, NgbDateAdapter } from '@ng-bootstrap/ng-bootstrap';
import { ReactiveFormsModule, FormsModule } from '@angular/forms';
import { NgbDateCustomParserFormatter } from 'src/app/providers/ngb-date-formatter.formatter';
import { NgbCustomDateAdapter } from 'src/app/providers/ngb-date.adapter';
import { BotaoRemoverComponent } from './botao-remover/botao-remover.component';

@NgModule({
  declarations: [InputContainerComponent, InputDateComponent, BotaoRemoverComponent],
  imports: [
    CommonModule,
    NgbModule,
    FormsModule,
    ReactiveFormsModule
  ],
  providers: [
    {provide: NgbDateParserFormatter, useClass: NgbDateCustomParserFormatter},
    {provide: NgbDateAdapter, useClass: NgbCustomDateAdapter}
  ],
  exports: [InputContainerComponent, InputDateComponent, BotaoRemoverComponent]
})
export class SharedModule { }
