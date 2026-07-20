import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';
import { TestBed } from '@angular/core/testing';
import { AppComponent } from './app.component';

describe('AppComponent', () => {
  let httpMock: HttpTestingController;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AppComponent],
      providers: [provideHttpClient(), provideHttpClientTesting()]
    }).compileComponents();

    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => {
    httpMock.verify();
  });

  it('should create the app', () => {
    const fixture = TestBed.createComponent(AppComponent);
    const app = fixture.componentInstance;
    expect(app).toBeTruthy();

    fixture.detectChanges();
    httpMock.expectOne(req => req.url.endsWith('/api/plans')).flush([]);
    httpMock.expectOne(req => req.url.endsWith('/api/metadata/cantons')).flush([]);
    httpMock.expectOne(req => req.url.endsWith('/api/metadata/plan-types')).flush([]);
  });

  it('should render the page title', () => {
    const fixture = TestBed.createComponent(AppComponent);
    fixture.detectChanges();
    httpMock.expectOne(req => req.url.endsWith('/api/plans')).flush([]);
    httpMock.expectOne(req => req.url.endsWith('/api/metadata/cantons')).flush([]);
    httpMock.expectOne(req => req.url.endsWith('/api/metadata/plan-types')).flush([]);

    const compiled = fixture.nativeElement as HTMLElement;
    expect(compiled.querySelector('h1')?.textContent).toContain("Comparateur d'Assurances Maladie Suisse");
  });

  it('should show an error message when the backend call fails', () => {
    const fixture = TestBed.createComponent(AppComponent);
    fixture.detectChanges();

    httpMock.expectOne(req => req.url.endsWith('/api/plans')).flush('error', { status: 500, statusText: 'Server Error' });
    httpMock.expectOne(req => req.url.endsWith('/api/metadata/cantons')).flush([]);
    httpMock.expectOne(req => req.url.endsWith('/api/metadata/plan-types')).flush([]);

    fixture.detectChanges();
    const app = fixture.componentInstance;
    expect(app.errorMessage).toContain('backend');
  });
});
