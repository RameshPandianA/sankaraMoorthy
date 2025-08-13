import { CommonModule } from '@angular/common';
import { Component, signal, OnInit  } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-root',
  imports: [FormsModule, CommonModule, RouterOutlet],
  // imports: [RouterOutlet],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App implements OnInit {
  protected readonly title = signal('springangular');

  isMobile: boolean = false;
  isAndroid: boolean = false;
  isIphone: boolean = false;
  isInHomeScreen: boolean = false;
  showPopup: boolean = false;
  videoUrl: string = '';
  message: string = '';

  constructor() {}

  ngOnInit(): void {
    this.detectDevice();
    if (this.isMobile) {
      this.checkIfHomeScreen();
      this.configurePopup();
    }
  }

  // Detect mobile device and type (Android or iPhone)
  detectDevice() {
    const userAgent = navigator.userAgent.toLowerCase();
    this.isMobile = /iphone|ipad|ipod|android/i.test(userAgent);

    if (this.isMobile) {
      this.isAndroid = /android/i.test(userAgent);
      this.isIphone = /iphone|ipod/i.test(userAgent);
    }
  }

  // Check if the app is opened from Home Screen or Browser
  checkIfHomeScreen() {
    this.isInHomeScreen = window.matchMedia('(display-mode: standalone)').matches;

    // If it's already opened as a PWA (Home Screen), no pop-up
    if (this.isInHomeScreen) {
      this.showPopup = false;
    } else {
      this.showPopup = true;
    }
  }

  // Set the content and video based on the mobile type
  configurePopup() {
    if (this.isAndroid) {
      this.message = 'Add this app to your Home screen for a better experience on Android.';
      this.videoUrl = 'assets/videos/android-steps.mp4';  // Adjust the path to your Android video
    } else if (this.isIphone) {
      this.message = 'Add this app to your Home screen for a better experience on iPhone.';
      this.videoUrl = 'assets/videos/iphone-steps.mp4';  // Adjust the path to your iPhone video
    }
  }

  // Close the popup when the user clicks on the close button
  closePopup() {
    this.showPopup = false;
  }

  // Trigger to open the popup again
  openPopup() {
    this.showPopup = true;
  }
}
