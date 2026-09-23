package com.kiberportal.lite;

import android.os.Build;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;
import defpackage.a40;
import defpackage.bx0;
import defpackage.c;
import defpackage.cw0;
import defpackage.f4;
import defpackage.j4;
import defpackage.mk;
import defpackage.nf0;
import defpackage.ok;
import defpackage.pn;
import defpackage.tf;
import defpackage.xp;
import defpackage.y90;
import defpackage.z80;
import go.kiberportal.gojni.R;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class LogsActivity extends j4 {
    public static final /* synthetic */ int N = 0;
    public tf B;
    public Switch C;
    public RadioGroup D;
    public TextView E;
    public TextView F;
    public TextView G;
    public TextView H;
    public TextView I;
    public final mk J;
    public cw0 K;
    public boolean L;
    public String M;

    public LogsActivity() {
        bx0 bx0Var = new bx0();
        pn pnVar = xp.a;
        this.J = c.c(nf0.C(bx0Var, y90.a));
        this.M = "";
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(1, 0, 0);
        } else {
            overridePendingTransition(0, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0183  */
    @Override // defpackage.j4, androidx.activity.a, defpackage.lh, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r13) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.LogsActivity.onCreate(android.os.Bundle):void");
    }

    @Override // defpackage.j4, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        cw0 cw0Var = this.K;
        if (cw0Var != null) {
            cw0Var.i(null);
        }
        c.m(this.J);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String s() throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kiberportal.lite.LogsActivity.s():java.lang.String");
    }

    public final void t() {
        RadioGroup radioGroup = this.D;
        if (radioGroup == null) {
            a40.H("rgLevel");
            throw null;
        }
        int checkedRadioButtonId = radioGroup.getCheckedRadioButtonId();
        String str = checkedRadioButtonId == R.id.rb_logs_debug ? "debug" : checkedRadioButtonId == R.id.rb_logs_info ? "info" : checkedRadioButtonId == R.id.rb_logs_warn ? "warn" : "error";
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        Switch r3 = this.C;
        if (r3 == null) {
            a40.H("swEnabled");
            throw null;
        }
        boolean zIsChecked = r3.isChecked();
        String strP2 = tf.P2(str);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enabled", zIsChecked);
        jSONObject.put("level", strP2);
        String string = jSONObject.toString();
        string.getClass();
        tfVar.b.edit().putString("diagnostic_log_settings_json", string).commit();
        z80 z80Var = z80.a;
        z80.e();
        v();
    }

    public final void u() {
        cw0 cw0Var = this.K;
        ok okVar = null;
        if (cw0Var != null) {
            cw0Var.i(null);
        }
        TextView textView = this.F;
        if (textView == null) {
            a40.H("tvPreview");
            throw null;
        }
        textView.setText("Готовим предпросмотр...");
        this.K = c.C(this.J, null, 0, new f4(this, okVar, 3), 3);
    }

    public final void v() {
        TextView textView = this.E;
        if (textView == null) {
            a40.H("tvSummary");
            throw null;
        }
        StringBuilder sb = new StringBuilder("Состояние: ");
        tf tfVar = this.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        sb.append(tfVar.i0());
        sb.append("\nЛичные данные в отчёте скрываются автоматически");
        textView.setText(sb.toString());
    }
}
