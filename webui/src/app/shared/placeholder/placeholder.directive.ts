import { Directive, ViewContainerRef } from '@angular/core';

@Directive({
  selector: '[storeManagerPlaceholder]',
  standalone: true,
})
export class PlaceholderDirective {

  constructor(public viewContainerRef: ViewContainerRef) {
  }

}
