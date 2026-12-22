
package com.ravi.browser;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.widget.*;
import android.webkit.*;

public class MainActivity extends Activity {
    WebView navegador;
    EditText endereco;

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);

        LinearLayout tela = new LinearLayout(this);
        tela.setOrientation(1);
        tela.setBackgroundColor(Color.rgb(18,22,38));

        LinearLayout barra = new LinearLayout(this);
        barra.setPadding(8,8,8,8);

        Button voltar = new Button(this);
        voltar.setText("‹");
        barra.addView(voltar);

        endereco = new EditText(this);
        endereco.setSingleLine(true);
        endereco.setHint("Pesquisar ou digitar endereço");
        endereco.setTextColor(Color.WHITE);
        endereco.setHintTextColor(Color.LTGRAY);
        endereco.setBackgroundColor(Color.rgb(45,52,75));
        endereco.setImeOptions(EditorInfo.IME_ACTION_GO);
        barra.addView(endereco,new LinearLayout.LayoutParams(0,55,1));

        Button pesquisar = new Button(this);
        pesquisar.setText("IR");
        barra.addView(pesquisar);

        tela.addView(barra);

        navegador = new WebView(this);
        navegador.setWebViewClient(new WebViewClient());
        navegador.setWebChromeClient(new WebChromeClient());

        WebSettings config = navegador.getSettings();
        config.setJavaScriptEnabled(true);
        config.setDomStorageEnabled(true);

        tela.addView(navegador,new LinearLayout.LayoutParams(-1,0,1));

        setContentView(tela);

        pesquisar.setOnClickListener(v -> abrir());
        endereco.setOnEditorActionListener((v,a,e) -> {
            if(a == EditorInfo.IME_ACTION_GO) {
                abrir();
                return true;
            }
            return false;
        });

        voltar.setOnClickListener(v -> {
            if(navegador.canGoBack()) navegador.goBack();
        });

        navegador.loadUrl("https://www.google.com");
    }

    void abrir() {
        String texto = endereco.getText().toString().trim();

        if(texto.contains(".") && !texto.contains(" ")) {
            if(!texto.startsWith("http")) texto = "https://" + texto;
        } else {
            texto = "https://www.google.com/search?q=" + texto;
        }

        navegador.loadUrl(texto);
    }

    @Override
    public void onBackPressed() {
        if(navegador.canGoBack()) navegador.goBack();
        else super.onBackPressed();
    }
}
