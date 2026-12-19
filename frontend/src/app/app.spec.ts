import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { By } from '@angular/platform-browser';
import { NgForm } from '@angular/forms';
import { provideRouter } from '@angular/router';
import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { App } from './app';

describe('App', () => {
  let httpTestingController: HttpTestingController;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [App],
      providers: [provideHttpClient(), provideHttpClientTesting(), provideRouter([])],
    }).compileComponents();

    httpTestingController = TestBed.inject(HttpTestingController);
  });

  afterEach(() => httpTestingController.verify());

  it('renders the calculator inputs and all supported operations', () => {
    const fixture = TestBed.createComponent(App);
    fixture.detectChanges();

    const element = fixture.nativeElement as HTMLElement;
    expect(element.querySelector('h1')?.textContent).toContain('Калькулятор');
    expect(element.querySelector('#left')).not.toBeNull();
    expect(element.querySelector('#right')).not.toBeNull();
    expect(element.querySelector('#operation')).not.toBeNull();

    const options = element.querySelectorAll('#operation option');
    expect(options).toHaveLength(4);
  });

  it('sends the submitted calculation to the server and displays its result', async () => {
    const fixture = TestBed.createComponent(App);
    fixture.detectChanges();
    await fixture.whenStable();
    setFieldValue(fixture, '#left', '6');
    setFieldValue(fixture, '#right', '7');
    setFieldValue(fixture, '#operation', 'MULTIPLY');
    await fixture.whenStable();
    fixture.detectChanges();

    const form = fixture.nativeElement.querySelector('form') as HTMLFormElement;
    const formDirective = fixture.debugElement.query(By.directive(NgForm)).injector.get(NgForm);
    expect(formDirective.form.value).toEqual({ left: 6, operation: 'MULTIPLY', right: 7 });
    const submitButton = form.querySelector('button[type="submit"]') as HTMLButtonElement;
    expect(submitButton.disabled).toBe(false);
    form.dispatchEvent(new Event('submit', { bubbles: true, cancelable: true }));

    const request = httpTestingController.expectOne('/api/calculations');
    expect(request.request.method).toBe('POST');
    expect(request.request.body).toEqual({ operation: 'MULTIPLY', left: 6, right: 7 });

    request.flush({ result: 42 });
    fixture.detectChanges();

    expect(fixture.nativeElement.querySelector('output')?.textContent).toContain('42');
  });
});

function setFieldValue(fixture: ComponentFixture<App>, selector: string, value: string): void {
  const field = fixture.nativeElement.querySelector(selector) as HTMLInputElement | HTMLSelectElement;
  field.value = value;
  const eventName = field.tagName === 'SELECT' ? 'change' : 'input';
  const browserWindow = field.ownerDocument.defaultView;
  if (browserWindow === null) {
    throw new Error('The input field is not attached to a browser window.');
  }
  field.dispatchEvent(new browserWindow.Event(eventName, { bubbles: true }));
  fixture.detectChanges();
}