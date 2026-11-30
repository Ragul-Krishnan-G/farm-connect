import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

interface Livestock {
  id?: number;
  name: string;
  species: string;
  tagNumber: string;
  ageMonths: number;
  healthStatus: string;
}

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <header class="topbar">
      <div class="brand">🌱 FarmConnect</div>
      <span>Livestock & Farm Operations</span>
    </header>
    <main class="container">
      <section class="intro">
        <div>
          <p class="eyebrow">FARM MANAGEMENT DASHBOARD</p>
          <h1>Manage your farm, simply.</h1>
          <p class="muted">Track livestock records and keep farm operations organized.</p>
        </div>
        <div class="stat"><strong>{{ animals.length }}</strong><span>Livestock records</span></div>
      </section>

      <section class="panel">
        <div class="panel-heading">
          <div><h2>Livestock</h2><p class="muted">Add and maintain animal records.</p></div>
        </div>
        <form (ngSubmit)="saveAnimal()" #animalForm="ngForm" class="form-grid">
          <label>Animal name<input name="name" [(ngModel)]="form.name" required placeholder="e.g. Daisy"></label>
          <label>Species<input name="species" [(ngModel)]="form.species" required placeholder="e.g. Cow"></label>
          <label>Tag number<input name="tagNumber" [(ngModel)]="form.tagNumber" required placeholder="e.g. FC-001"></label>
          <label>Age (months)<input name="ageMonths" type="number" min="0" [(ngModel)]="form.ageMonths" required></label>
          <label>Health status
            <select name="healthStatus" [(ngModel)]="form.healthStatus" required>
              <option>Healthy</option><option>Under Observation</option><option>Needs Attention</option>
            </select>
          </label>
          <div class="actions">
            <button type="submit" [disabled]="animalForm.invalid || saving">{{ saving ? 'Saving...' : 'Add livestock' }}</button>
            <button type="button" class="secondary" (click)="resetForm()">Clear</button>
          </div>
        </form>
        <p class="message" *ngIf="message" [class.error]="isError">{{ message }}</p>
        <div class="table-wrap">
          <table>
            <thead><tr><th>Name</th><th>Species</th><th>Tag</th><th>Age</th><th>Health</th><th></th></tr></thead>
            <tbody>
              <tr *ngFor="let animal of animals">
                <td>{{ animal.name }}</td><td>{{ animal.species }}</td><td>{{ animal.tagNumber }}</td>
                <td>{{ animal.ageMonths }} months</td><td><span class="pill">{{ animal.healthStatus }}</span></td>
                <td><button class="danger" (click)="deleteAnimal(animal.id!)">Delete</button></td>
              </tr>
              <tr *ngIf="animals.length === 0"><td colspan="6" class="empty">No livestock records yet. Add your first record above.</td></tr>
            </tbody>
          </table>
        </div>
      </section>
      <footer>FarmConnect Training Project · Spring Boot API · MySQL</footer>
    </main>
  `
})
export class AppComponent implements OnInit {
  private http = inject(HttpClient);
  private api = 'http://localhost:8080/api/livestock';
  animals: Livestock[] = [];
  saving = false;
  message = '';
  isError = false;
  form: Livestock = this.emptyForm();

  ngOnInit(): void { this.loadAnimals(); }

  emptyForm(): Livestock {
    return { name: '', species: '', tagNumber: '', ageMonths: 0, healthStatus: 'Healthy' };
  }

  loadAnimals(): void {
    this.http.get<Livestock[]>(this.api).subscribe({
      next: data => { this.animals = data; },
      error: () => this.showMessage('Could not load records. Check that the backend is running.', true)
    });
  }

  saveAnimal(): void {
    this.saving = true;
    this.message = '';
    this.http.post<Livestock>(this.api, this.form).subscribe({
      next: () => {
        this.showMessage('Livestock record added successfully.', false);
        this.resetForm();
        this.loadAnimals();
        this.saving = false;
      },
      error: err => {
        this.showMessage(err?.error?.message || 'Unable to save record. Please try again.', true);
        this.saving = false;
      }
    });
  }

  deleteAnimal(id: number): void {
    if (!confirm('Delete this livestock record?')) return;
    this.http.delete(`${this.api}/${id}`).subscribe({
      next: () => { this.showMessage('Record deleted.', false); this.loadAnimals(); },
      error: () => this.showMessage('Unable to delete record.', true)
    });
  }

  resetForm(): void { this.form = this.emptyForm(); }

  private showMessage(message: string, error: boolean): void {
    this.message = message;
    this.isError = error;
  }
}
