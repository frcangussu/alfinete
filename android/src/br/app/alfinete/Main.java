package br.app.alfinete;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.*;
import android.graphics.Color;
public class Main extends Activity {
  WebView w; ValueCallback<Uri[]> cb; GeolocationPermissions.Callback gcb; String gorig;
  @Override protected void onCreate(Bundle b){
    super.onCreate(b);
    getWindow().setStatusBarColor(Color.parseColor("#4E6650"));
    w=new WebView(this);
    WebSettings s=w.getSettings();
    s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setAllowFileAccess(true); s.setGeolocationEnabled(true);
    w.setWebViewClient(new WebViewClient(){
      @Override public boolean shouldOverrideUrlLoading(WebView v,String u){
        if(u.startsWith("file:")) return false;
        try{startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse(u)));}catch(Exception e){}
        return true;
      }
    });
    w.setWebChromeClient(new WebChromeClient(){
      @Override public boolean onShowFileChooser(WebView v,ValueCallback<Uri[]> c,FileChooserParams p){
        if(cb!=null) cb.onReceiveValue(null);
        cb=c;
        try{startActivityForResult(p.createIntent(),7);}catch(Exception e){cb=null;return false;}
        return true;
      }
      @Override public void onGeolocationPermissionsShowPrompt(String o,GeolocationPermissions.Callback c){
        if(checkSelfPermission(android.Manifest.permission.ACCESS_FINE_LOCATION)==android.content.pm.PackageManager.PERMISSION_GRANTED){c.invoke(o,true,false);return;}
        gorig=o; gcb=c;
        requestPermissions(new String[]{android.Manifest.permission.ACCESS_FINE_LOCATION,android.Manifest.permission.ACCESS_COARSE_LOCATION},8);
      }
    });
    setContentView(w);
    if(b!=null) w.restoreState(b); else w.loadUrl("file:///android_asset/index.html");
  }
  @Override protected void onActivityResult(int r,int code,Intent d){
    if(r==7&&cb!=null){cb.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(code,d));cb=null;}
  }
  @Override public void onRequestPermissionsResult(int r,String[] p,int[] g){
    if(r==8&&gcb!=null){boolean ok=false;for(int x:g)if(x==android.content.pm.PackageManager.PERMISSION_GRANTED)ok=true;gcb.invoke(gorig,ok,false);gcb=null;}
  }
  @Override protected void onSaveInstanceState(Bundle o){super.onSaveInstanceState(o);w.saveState(o);}
  @Override public void onBackPressed(){
    w.evaluateJavascript("window.alfBack?String(alfBack()):'false'",new ValueCallback<String>(){
      public void onReceiveValue(String v){ if(v==null||!v.contains("true")) Main.super.onBackPressed(); }
    });
  }
}
