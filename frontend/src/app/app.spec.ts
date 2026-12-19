import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { App } from './app';
import type { CalculationOperation } from './calculation-api.service';

describe('App', () => {
  let httpTestingController: HttpTestingController;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [App],
      providers: [provideHttpClient(), provideHttpClientTesting()],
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
    expect((element.querySelector('#left') as HTMLInputElement).type).toBe('text');
    expect(element.querySelector('#operation')).not.toBeNull();

    const options = element.querySelectorAll('#operation option');
    expect(options).toHaveLength(4);
  });

  it('sends the submitted calculation to the server and displays its result', async () => {
    const fixture = TestBed.createComponent(App);
    await fillCalculation(fixture, '6', '7', 'MULTIPLY');
    const form = submitForm(fixture);
    const submitButton = form.querySelector('button[type="submit"]') as HTMLButtonElement;
    expect(submitButton.disabled).toBe(false);

    const request = httpTestingController.expectOne('/api/calculations');
    expect(request.request.method).toBe('POST');
    expect(request.request.body).toEqual({ operation: 'MULTIPLY', left: '6', right: '7' });

    request.flush({ result: '42' });
    fixture.detectChanges();

    expect(fixture.nativeElement.querySelector('output')?.textContent).toContain('42');
  });

  it('submits fraction strings and displays the exact rational result', async () => {
    const fixture = TestBed.createComponent(App);
    await fillCalculation(fixture, '1/2', '1/3', 'ADD');
    submitForm(fixture);

    const request = httpTestingController.expectOne('/api/calculations');
    expect(request.request.body).toEqual({ operation: 'ADD', left: '1/2', right: '1/3' });

    request.flush({ result: '5/6' });
    fixture.detectChanges();

    expect(fixture.nativeElement.querySelector('output')?.textContent).toContain('5/6');
  });

  it('displays the validation detail returned by the calculator API', async () => {
    const fixture = TestBed.createComponent(App);
    await fillCalculation(fixture, '7', '0', 'DIVIDE');
    submitForm(fixture);

    const request = httpTestingController.expectOne('/api/calculations');
    request.flush(
      { detail: 'Division by zero is not allowed.' },
      { status: 400, statusText: 'Bad Request' },
    );
    fixture.detectChanges();

    expect(fixture.nativeElement.querySelector('[role="alert"]')?.textContent).toContain(
      'Division by zero is not allowed.',
    );
  });

  it('shows a safe fallback for API errors without a problem detail', async () => {
    const fixture = TestBed.createComponent(App);
    await fillCalculation(fixture, '6', '7', 'ADD');
    submitForm(fixture);

    const request = httpTestingController.expectOne('/api/calculations');
    request.flush('Unexpected response', { status: 500, statusText: 'Server Error' });
    fixture.detectChanges();

    expect(fixture.nativeElement.querySelector('[role="alert"]')?.textContent).toContain(
      'Перевірте з’єднання та спробуйте ще раз.',
    );
  });

  it('disables submission while a calculation is pending', async () => {
    const fixture = TestBed.createComponent(App);
    await fillCalculation(fixture, '6', '7', 'MULTIPLY');
    submitForm(fixture);
    submitForm(fixture);
    fixture.detectChanges();
    const form = fixture.nativeElement.querySelector('form') as HTMLFormElement;
    const submitButton = form.querySelector('button[type="submit"]') as HTMLButtonElement;
    const disabledWhilePending = submitButton.disabled;
    const labelWhilePending = submitButton.textContent;

    const request = httpTestingController.expectOne('/api/calculations');
    request.flush({ result: '42' });
    fixture.detectChanges();

    expect(disabledWhilePending).toBe(true);
    expect(labelWhilePending).toContain('Обчислення');
    expect(submitButton.disabled).toBe(false);
  });
});

async function fillCalculation(
  fixture: ComponentFixture<App>,
  left: string,
  right: string,
  operation: CalculationOperation,
): Promise<void> {
  fixture.detectChanges();
  await fixture.whenStable();
  setFieldValue(fixture, '#left', left);
  setFieldValue(fixture, '#right', right);
  setFieldValue(fixture, '#operation', operation);
  await fixture.whenStable();
  fixture.detectChanges();
}

function submitForm(fixture: ComponentFixture<App>): HTMLFormElement {
  const form = fixture.nativeElement.querySelector('form') as HTMLFormElement;
  const browserWindow = form.ownerDocument.defaultView;
  if (browserWindow === null) {
    throw new Error('The calculator form is not attached to a browser window.');
  }
  form.dispatchEvent(new browserWindow.Event('submit', { bubbles: true, cancelable: true }));
  return form;
}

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