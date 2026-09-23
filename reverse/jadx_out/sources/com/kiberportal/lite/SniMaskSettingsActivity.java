package com.kiberportal.lite;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import defpackage.a40;
import defpackage.fv0;
import defpackage.gg0;
import defpackage.gr;
import defpackage.gv0;
import defpackage.hv0;
import defpackage.ig;
import defpackage.iv0;
import defpackage.j4;
import defpackage.nf0;
import defpackage.op;
import defpackage.s7;
import defpackage.tf;
import defpackage.z80;
import go.kiberportal.gojni.R;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class SniMaskSettingsActivity extends j4 {
    public static final /* synthetic */ int I = 0;
    public tf B;
    public RadioGroup C;
    public RadioButton D;
    public RadioButton E;
    public EditText F;
    public TextView G;
    public TextView H;

    @Override // defpackage.j4, androidx.activity.a, defpackage.lh, android.app.Activity
    public final void onCreate(Bundle bundle) {
        RadioButton radioButton;
        super.onCreate(bundle);
        setContentView(R.layout.activity_sni_mask_settings);
        z80 z80Var = z80.a;
        z80.g(this);
        this.B = new tf(this);
        View viewFindViewById = findViewById(R.id.rg_sni_mode);
        viewFindViewById.getClass();
        this.C = (RadioGroup) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.rb_sni_auto);
        viewFindViewById2.getClass();
        this.D = (RadioButton) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.rb_sni_custom);
        viewFindViewById3.getClass();
        this.E = (RadioButton) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.et_sni_custom_list);
        viewFindViewById4.getClass();
        this.F = (EditText) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.tv_sni_custom_status);
        viewFindViewById5.getClass();
        this.G = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.tv_sni_state);
        viewFindViewById6.getClass();
        this.H = (TextView) viewFindViewById6;
        EditText editText = this.F;
        if (editText == null) {
            a40.H("etCustomList");
            throw null;
        }
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        editText.setText(tfVar.h1());
        tf tfVar2 = this.B;
        if (tfVar2 == null) {
            a40.H("clientData");
            throw null;
        }
        String strI1 = tfVar2.i1();
        if (strI1.equals("custom")) {
            radioButton = this.E;
            if (radioButton == null) {
                a40.H("rbCustom");
                throw null;
            }
        } else {
            radioButton = this.D;
            if (radioButton == null) {
                a40.H("rbAuto");
                throw null;
            }
        }
        radioButton.setChecked(true);
        s(strI1);
        t();
        RadioGroup radioGroup = this.C;
        if (radioGroup == null) {
            a40.H("rgMode");
            throw null;
        }
        radioGroup.setOnCheckedChangeListener(new gr(this, 3));
        EditText editText2 = this.F;
        if (editText2 != null) {
            editText2.addTextChangedListener(new op(this, 2));
        } else {
            a40.H("etCustomList");
            throw null;
        }
    }

    public final void s(String str) {
        boolean zEquals = str.equals("custom");
        EditText editText = this.F;
        if (editText == null) {
            a40.H("etCustomList");
            throw null;
        }
        editText.setVisibility(zEquals ? 0 : 8);
        TextView textView = this.G;
        if (textView != null) {
            textView.setVisibility(zEquals ? 0 : 8);
        } else {
            a40.H("tvCustomStatus");
            throw null;
        }
    }

    public final void t() {
        String str;
        String string;
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        String strI1 = tfVar.i1();
        tf tfVar2 = this.B;
        if (tfVar2 == null) {
            a40.H("clientData");
            throw null;
        }
        List listG1 = tfVar2.g1();
        if (strI1.equals("custom")) {
            TextView textView = this.G;
            if (textView == null) {
                a40.H("tvCustomStatus");
                throw null;
            }
            if (listG1.isEmpty()) {
                string = "Ни одного имени разобрать не удалось — до подключения будет использован встроенный набор.";
            } else {
                StringBuilder sb = new StringBuilder("Разобрано имён: ");
                sb.append(listG1.size());
                sb.append(" — ");
                sb.append(ig.x0(ig.H0(listG1, 4), ", ", null, 62));
                sb.append(listG1.size() > 4 ? ", …" : "");
                string = sb.toString();
            }
            textView.setText(string);
        }
        tf tfVar3 = this.B;
        if (tfVar3 == null) {
            a40.H("clientData");
            throw null;
        }
        hv0 hv0VarJ1 = tfVar3.j1();
        tf tfVar4 = this.B;
        if (tfVar4 == null) {
            a40.H("clientData");
            throw null;
        }
        Boolean boolB0 = tfVar4.B0(300000L);
        if (a40.a(boolB0, Boolean.TRUE)) {
            str = "белый список — только российские имена";
        } else if (a40.a(boolB0, Boolean.FALSE)) {
            str = "чёрный список — российские и зарубежные по очереди";
        } else {
            if (boolB0 != null) {
                s7.s();
                return;
            }
            str = "не определён — российские идут первыми";
        }
        fv0 fv0VarB = nf0.B(new gv0(strI1, iv0.f, listG1, hv0VarJ1, 0, 0, null, 192));
        TextView textView2 = this.H;
        if (textView2 == null) {
            a40.H("tvState");
            throw null;
        }
        StringBuilder sbK = gg0.k("Режим сети: ", str, ".\nВстроенные наборы: ");
        sbK.append(hv0VarJ1.a.size() + " проверенных, " + hv0VarJ1.b.size() + " российских, " + hv0VarJ1.c.size() + " зарубежных.");
        if (fv0VarB != null) {
            sbK.append("\nСледующее имя: " + fv0VarB.a + " (набор " + fv0VarB.b + ").");
        }
        sbK.append("\nНастройка применится к следующему подключению.");
        textView2.setText(sbK.toString());
    }
}
