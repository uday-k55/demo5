import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-admin',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './admin.html',
  styleUrl: './admin.css'
})
export class AdminComponent {
  lastAction = '';

  onAction(actionType: string): void {
    const formattedActions: { [key: string]: string } = {
      'add-staff': 'Add Staff',
      'add-chef': 'Add Chef',
      'add-branch': 'Add New Branch',
      'add-menu': 'Add New Menu'
    };
  }
}
