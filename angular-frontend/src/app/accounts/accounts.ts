import {Component, OnInit} from '@angular/core';
import {CommonModule} from '@angular/common';
import {HttpClient} from '@angular/common/http';

@Component({
  selector: 'app-accounts',
  imports: [CommonModule],
  templateUrl: './accounts.html',
  styleUrl: './accounts.css'
})
export class Accounts implements OnInit{
  accounts: any;

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    this.http.get("http://localhost:8888/ACCOUNT-SERVICE/accounts").subscribe({
      next: data => {
        this.accounts = data;
      },
      error: err => {
        console.log(err);
      }
    });
  }



}
