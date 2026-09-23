package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class q91 {
    public static final q91 b;
    public final n91 a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            b = m91.q;
        } else {
            b = n91.b;
        }
    }

    public q91(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.a = new m91(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new l91(this, windowInsets);
        } else if (i >= 28) {
            this.a = new k91(this, windowInsets);
        } else {
            this.a = new j91(this, windowInsets);
        }
    }

    public static t30 e(t30 t30Var, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, t30Var.a - i);
        int iMax2 = Math.max(0, t30Var.b - i2);
        int iMax3 = Math.max(0, t30Var.c - i3);
        int iMax4 = Math.max(0, t30Var.d - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? t30Var : t30.b(iMax, iMax2, iMax3, iMax4);
    }

    public static q91 g(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        q91 q91Var = new q91(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = w41.a;
            q91 q91VarA = m41.a(view);
            n91 n91Var = q91Var.a;
            n91Var.p(q91VarA);
            n91Var.d(view.getRootView());
        }
        return q91Var;
    }

    public final int a() {
        return this.a.j().d;
    }

    public final int b() {
        return this.a.j().a;
    }

    public final int c() {
        return this.a.j().c;
    }

    public final int d() {
        return this.a.j().b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q91) {
            return Objects.equals(this.a, ((q91) obj).a);
        }
        return false;
    }

    public final WindowInsets f() {
        n91 n91Var = this.a;
        if (n91Var instanceof i91) {
            return ((i91) n91Var).c;
        }
        return null;
    }

    public final int hashCode() {
        n91 n91Var = this.a;
        if (n91Var == null) {
            return 0;
        }
        return n91Var.hashCode();
    }

    public q91() {
        this.a = new n91(this);
    }
}
