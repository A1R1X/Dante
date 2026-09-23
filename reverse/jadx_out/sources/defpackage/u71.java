package defpackage;

import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class u71 {
    public final int a;
    public final int b;
    public final int c;
    public final String d;
    public final List e;

    public /* synthetic */ u71(int i, int i2, String str) {
        this(i, 0, 0, (i2 & 8) != 0 ? null : str, au.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u71)) {
            return false;
        }
        u71 u71Var = (u71) obj;
        return this.a == u71Var.a && this.b == u71Var.b && this.c == u71Var.c && a40.a(this.d, u71Var.d) && a40.a(this.e, u71Var.e);
    }

    public final int hashCode() {
        int iE = c40.e(this.c, c40.e(this.b, Integer.hashCode(this.a) * 31, 31), 31);
        String str = this.d;
        return this.e.hashCode() + ((iE + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "ImportResult(imported=" + this.a + ", importedAwg=" + this.b + ", importedVless=" + this.c + ", warning=" + this.d + ", newIds=" + this.e + ')';
    }

    public u71(int i, int i2, int i3, String str, List list) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
        this.e = list;
    }
}
