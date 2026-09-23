package defpackage;

import android.os.Handler;
import android.widget.TextView;
import com.kiberportal.lite.SettingsActivity;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class pt0 extends mx0 implements gz {
    public final /* synthetic */ SettingsActivity h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ k81 j;
    public final /* synthetic */ TextView k;
    public final /* synthetic */ TextView l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pt0(SettingsActivity settingsActivity, boolean z, k81 k81Var, TextView textView, TextView textView2, ok okVar) {
        super(2, okVar);
        this.h = settingsActivity;
        this.i = z;
        this.j = k81Var;
        this.k = textView;
        this.l = textView2;
    }

    @Override // defpackage.gz
    public final Object g(Object obj, Object obj2) {
        pt0 pt0Var = (pt0) k((ok) obj2, (jl) obj);
        r21 r21Var = r21.a;
        pt0Var.m(r21Var);
        return r21Var;
    }

    @Override // defpackage.pk
    public final ok k(ok okVar, Object obj) {
        return new pt0(this.h, this.i, this.j, this.k, this.l, okVar);
    }

    @Override // defpackage.pk
    public final Object m(Object obj) {
        String str;
        z11.R(obj);
        SettingsActivity settingsActivity = this.h;
        ws0 ws0Var = settingsActivity.n0;
        Handler handler = settingsActivity.j0;
        boolean zIsFinishing = settingsActivity.isFinishing();
        r21 r21Var = r21.a;
        if (zIsFinishing || settingsActivity.isDestroyed()) {
            return r21Var;
        }
        boolean z = this.i;
        settingsActivity.J0 = z;
        k81 k81Var = this.j;
        boolean zA = a40.a(k81Var.a, "running");
        if (zA) {
            settingsActivity.l0 = 0L;
        }
        boolean z2 = (zA || settingsActivity.l0 == 0 || System.currentTimeMillis() - settingsActivity.l0 >= 20000) ? false : true;
        if (!zA && !z2) {
            settingsActivity.l0 = 0L;
        }
        boolean z3 = zA || z2;
        settingsActivity.M0 = z3;
        tf tfVar = settingsActivity.B;
        if (tfVar == null) {
            a40.H("clientData");
            throw null;
        }
        ql0 ql0VarU = a40.u(rm0.g.get(), tfVar.s0());
        if (ql0VarU == ql0.d) {
            TextView textView = this.k;
            textView.setEnabled(!z3);
            textView.setAlpha(z3 ? 0.5f : 1.0f);
            int iOrdinal = ql0VarU.ordinal();
            if (iOrdinal == 0) {
                str = z3 ? "Профили Cloudflare выпускаются…" : z ? "Обновить свои профили Cloudflare" : "Сгенерировать свои профили Cloudflare";
            } else if (iOrdinal == 1) {
                str = z3 ? "Профили GATE выпускаются…" : z ? "Обновить профили GATE" : "Выпустить профили GATE";
            } else {
                if (iOrdinal != 2) {
                    s7.s();
                    return null;
                }
                str = "";
            }
            textView.setText(str);
        }
        String str2 = z2 ? "WARP: запускаю выпуск" : k81Var.b;
        boolean zS0 = pw0.s0(str2);
        TextView textView2 = this.l;
        if (zS0) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setText(str2);
        }
        if (z3 && settingsActivity.k0) {
            handler.removeCallbacks(ws0Var);
            handler.postDelayed(ws0Var, 1500L);
            return r21Var;
        }
        settingsActivity.k0 = false;
        handler.removeCallbacks(ws0Var);
        return r21Var;
    }
}
