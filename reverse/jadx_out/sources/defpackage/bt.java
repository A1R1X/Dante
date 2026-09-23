package defpackage;

import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class bt {
    public int a;
    public final Object b;
    public final Object c;

    public bt(oo0 oo0Var) {
        this.a = Integer.MIN_VALUE;
        this.c = new Rect();
        this.b = oo0Var;
    }

    public static bt a(oo0 oo0Var, int i) {
        if (i == 0) {
            return new jg0(oo0Var, 0);
        }
        int i2 = 1;
        if (i == 1) {
            return new jg0(oo0Var, i2);
        }
        s7.h("invalid orientation");
        return null;
    }

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m(View view);

    public abstract int n(View view);

    public abstract void o(int i);

    public bt(dt dtVar) {
        this.a = 0;
        this.c = new en();
        this.b = dtVar;
    }
}
