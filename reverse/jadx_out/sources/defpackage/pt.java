package defpackage;

import android.text.TextUtils;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class pt implements ot, w8, lx0 {
    public final /* synthetic */ int d;
    public final String e;

    public /* synthetic */ pt(String str, int i) {
        this.d = i;
        this.e = str;
    }

    @Override // defpackage.ot
    public boolean b(CharSequence charSequence, int i, int i2, g21 g21Var) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), this.e)) {
            return true;
        }
        g21Var.c = (g21Var.c & 3) | 4;
        return false;
    }

    @Override // defpackage.w8
    public l5 d(xq0 xq0Var, lq0 lq0Var) {
        lq0Var.getClass();
        l5 l5Var = lq0Var.d;
        if (mh0.f(lq0Var, "Proton")) {
            return null;
        }
        l5Var.getClass();
        if (((t00) l5Var.d).a("Proxy-Authorization") != null) {
            z80 z80Var = z80.a;
            z80.c("Proton relay: релей не принял ключ (407 повторно) — идём другим путём.");
            return null;
        }
        yh yhVarE = l5Var.e();
        yhVarE.d("Proxy-Authorization", this.e);
        return yhVarE.b();
    }

    @Override // defpackage.lx0
    public String e() {
        return this.e;
    }

    public String toString() {
        switch (this.d) {
            case 3:
                return c40.l(new StringBuilder("<"), this.e, '>');
            default:
                return super.toString();
        }
    }

    @Override // defpackage.ot
    public Object a() {
        return this;
    }

    @Override // defpackage.lx0
    public void h(kx0 kx0Var) {
    }
}
