import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MultiV2 } from './multi-v2';

describe('MultiV2', () => {
  let component: MultiV2;
  let fixture: ComponentFixture<MultiV2>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MultiV2]
    })
    .compileComponents();

    fixture = TestBed.createComponent(MultiV2);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
