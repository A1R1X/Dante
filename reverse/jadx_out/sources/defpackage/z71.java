package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class z71 {
    public final boolean a;
    public final int b;
    public final String c;
    public final int d;
    public final int e;
    public final long f;

    public z71(boolean z, int i, String str, int i2, int i3, long j) {
        this.a = z;
        this.b = i;
        this.c = str;
        this.d = i2;
        this.e = i3;
        this.f = j;
    }

    public static z71 a(z71 z71Var, boolean z, String str, int i, int i2, long j, int i3) {
        if ((i3 & 1) != 0) {
            z = z71Var.a;
        }
        boolean z2 = z;
        int i4 = z71Var.b;
        if ((i3 & 4) != 0) {
            str = z71Var.c;
        }
        String str2 = str;
        if ((i3 & 8) != 0) {
            i = z71Var.d;
        }
        int i5 = i;
        if ((i3 & 16) != 0) {
            i2 = z71Var.e;
        }
        int i6 = i2;
        if ((i3 & 32) != 0) {
            j = z71Var.f;
        }
        z71Var.getClass();
        str2.getClass();
        return new z71(z2, i4, str2, i5, i6, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z71)) {
            return false;
        }
        z71 z71Var = (z71) obj;
        return this.a == z71Var.a && this.b == z71Var.b && this.c.equals(z71Var.c) && this.d == z71Var.d && this.e == z71Var.e && this.f == z71Var.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + c40.e(this.e, c40.e(this.d, c40.g(c40.e(this.b, Boolean.hashCode(this.a) * 31, 31), 31, this.c), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WarpDiscoverySnapshot(running=");
        sb.append(this.a);
        sb.append(", foundCount=");
        sb.append(this.b);
        sb.append(", message=");
        sb.append(this.c);
        sb.append(", ordinal=");
        sb.append(this.d);
        sb.append(", total=");
        sb.append(this.e);
        sb.append(", observedAt=");
        return gg0.h(sb, this.f, ')');
    }
}
