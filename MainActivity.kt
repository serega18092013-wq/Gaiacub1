package ru.gaiacube.maintenance
import android.app.Activity
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebChromeClient
import android.webkit.WebViewClient
class MainActivity: Activity() {
 override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState)
  val w=WebView(this); w.settings.javaScriptEnabled=true; w.settings.domStorageEnabled=true
  w.webViewClient=WebViewClient(); w.webChromeClient=WebChromeClient()
  w.loadUrl("file:///android_asset/index.html"); setContentView(w)
 }
 override fun onBackPressed(){ super.onBackPressed() }
}