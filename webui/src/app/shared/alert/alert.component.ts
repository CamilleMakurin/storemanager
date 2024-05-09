import { Component, EventEmitter, Input, OnInit, Output } from '@angular/core';

@Component({
  selector: 'store-manager-alert',
  standalone: true,
  imports: [],
  templateUrl: './alert.component.html',
  styleUrl: './alert.component.scss'
})
export class AlertComponent implements OnInit {
  @Input() message: string = "";
  @Output() close = new EventEmitter<void>()

  constructor() {
  }

  ngOnInit(): void {
  }

  onClose() {
    this.close.emit()
  }

}
