package br.com.aether.rpg;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebSettings;
import android.webkit.WebChromeClient;
import android.view.WindowManager;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().setFlags(1024,1024);
 WebView w=new WebView(this); WebSettings s=w.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);
 w.setWebChromeClient(new WebChromeClient());w.loadUrl("file:///android_asset/index.html");setContentView(w);}
 @Override public void onBackPressed(){super.onBackPressed();}
}