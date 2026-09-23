package defpackage;

import android.window.BackEvent;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class g9 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public g9(BackEvent backEvent) {
        t3 t3Var = t3.a;
        float fD = t3Var.d(backEvent);
        float fE = t3Var.e(backEvent);
        float fB = t3Var.b(backEvent);
        int iC = t3Var.c(backEvent);
        this.a = fD;
        this.b = fE;
        this.c = fB;
        this.d = iC;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackEventCompat{touchX=");
        sb.append(this.a);
        sb.append(", touchY=");
        sb.append(this.b);
        sb.append(", progress=");
        sb.append(this.c);
        sb.append(", swipeEdge=");
        return gg0.f(sb, this.d, '}');
    }
}
