// import { Component } from '@angular/core';

// @Component({
//   selector: 'app-multi-v2',
//   imports: [],
//   templateUrl: './multi-v2.html',
//   styleUrl: './multi-v2.css'
// })
// export class MultiV2 {

// }


import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

interface PrintRequest {
  fileName: string;
  studentName: string;
  contact: string;
  email: string;
  numPages: string;
  egPages: string;
  numCopies: number;
  paperType: string;
  color: string;
  pageFormat: string;
  uploadResponse?: string;
  totalPages?: number;
  transactionId: string;
}

@Component({
  selector: 'app-multi-v2',
  imports: [FormsModule, CommonModule],
  templateUrl: './multi-v2.html',
  styleUrl: './multi-v2.css'
})
export class MultiV2 implements OnInit {
  private origin = location.origin;
  private apiUrl = this.origin + '/api/print';
  
  requests: PrintRequest[] = [];
  isLoading = false;
  transactionId = '';
  upiId = 'xxx@okicici';

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    // Start with one print job
    this.addNewPrint(false);
  }

  addNewPrint(isExisting: boolean): void {
    this.requests.push({
      fileName: '',
      studentName: isExisting ? this.requests[this.requests.length - 1].studentName : '',
      contact: isExisting ? this.requests[this.requests.length - 1].contact : '',
      email: isExisting ? this.requests[this.requests.length - 1].email : '',
      numPages: 'All',
      egPages: '',
      numCopies: 1,
      paperType: 'A4',
      color: 'Black & White',
      pageFormat: 'Single',
      totalPages: 0,
      transactionId: ''
    });
  }

  onFileSelected(event: Event, index: number): void {
    const input = event.target as HTMLInputElement;
    const selectedFile = input.files?.[0] || null;
    if (!selectedFile) {
      this.requests[index].uploadResponse = 'Please select a PDF or image file.';
      return;
    }
    const formData = new FormData();
    formData.append('file', selectedFile, selectedFile.name);

    this.isLoading = true;
    this.http.post(this.origin + '/api/upload/gitHub', formData).subscribe({
      next: (response: any) => {
        this.requests[index].uploadResponse = `Uploaded: ${response.fileUrl}`;
        this.requests[index].fileName = response.fileUrl;
        this.requests[index].totalPages = response.pageCount;
        this.isLoading = false;
      },
      error: (error) => {
        this.requests[index].uploadResponse = `Upload failed: ${error.error.message || error.message}`;
        this.isLoading = false;
      }
    });
  }

  calculatePagesForRequest(req: PrintRequest): number {
    if (req.numPages === 'All') {
      return req.totalPages || 0;
    }
    return this.calculateCustomPages(req.egPages);
  }

  calculateCustomPages(input: string): number {
    if (!input) return 0;
    let total = 0;
    const parts = input.split(',');
    parts.forEach(part => {
      part = part.trim();
      if (part.includes('-')) {
        const [start, end] = part.split('-').map(n => parseInt(n, 10));
        if (!isNaN(start) && !isNaN(end) && end >= start) {
          total += (end - start + 1);
        }
      } else {
        const page = parseInt(part, 10);
        if (!isNaN(page)) total += 1;
      }
    });
    return total;
  }

  getTotalPages(): number {
    return this.requests.reduce((sum, req) => {
      return sum + (this.calculatePagesForRequest(req) * req.numCopies);
    }, 0);
  }

  getTotalAmount(): number {
    let totalAmount = 0;
    this.requests.forEach(req => {
      const pricePerPage = req.color === 'Color' ? 5 : 2;
      const totalPages = this.calculatePagesForRequest(req) * req.numCopies;
      totalAmount += totalPages * pricePerPage;
    });

    // If total amount is less than 50, add delivery charge
    if (totalAmount < 50) {
      totalAmount += 10; // Add delivery charge of 10 rupees
    }
    return totalAmount;
  }

  submitAll(): void {
    if (!this.transactionId) {
      alert('Please enter Transaction ID');
      return;
    }

    for (let request of this.requests){
      request.transactionId = this.transactionId;
    }

    // Add current date to the request payload
    const currentDate = new Date().toISOString();

    this.http.post(`${this.apiUrl}/bulkRequest`, this.requests).subscribe(res => {
      alert('All print requests submitted successfully!');
    });
  }
}

