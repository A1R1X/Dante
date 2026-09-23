package defpackage;

import android.graphics.Insets;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class t30 {
    public static final t30 e = new t30(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public t30(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static t30 a(t30 t30Var, t30 t30Var2) {
        return b(Math.max(t30Var.a, t30Var2.a), Math.max(t30Var.b, t30Var2.b), Math.max(t30Var.c, t30Var2.c), Math.max(t30Var.d, t30Var2.d));
    }

    public static t30 b(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new t30(i, i2, i3, i4);
    }

    public static t30 c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return s30.a(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t30.class != obj.getClass()) {
            return false;
        }
        t30 t30Var = (t30) obj;
        return this.d == t30Var.d && this.a == t30Var.a && this.c == t30Var.c && this.b == t30Var.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.a);
        sb.append(", top=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.c);
        sb.append(", bottom=");
        return gg0.f(sb, this.d, '}');
    }
}
