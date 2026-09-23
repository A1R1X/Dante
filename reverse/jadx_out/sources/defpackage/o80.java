package defpackage;

import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class o80 {
    public final boolean a;
    public final boolean b;
    public final String c;
    public final String d;
    public final int e;
    public final long f;
    public final List g;

    public o80(boolean z, boolean z2, String str, String str2, int i, long j, List list) {
        str.getClass();
        list.getClass();
        this.a = z;
        this.b = z2;
        this.c = str;
        this.d = str2;
        this.e = i;
        this.f = j;
        this.g = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o80)) {
            return false;
        }
        o80 o80Var = (o80) obj;
        return this.a == o80Var.a && this.b == o80Var.b && a40.a(this.c, o80Var.c) && this.d.equals(o80Var.d) && this.e == o80Var.e && this.f == o80Var.f && a40.a(this.g, o80Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + c40.f(c40.e(this.e, c40.g(c40.g(c40.h(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31), 31, this.f);
    }

    public final String toString() {
        return "LocalProxyStatusSnapshot(enabled=" + this.a + ", running=" + this.b + ", backend=" + this.c + ", host=" + this.d + ", port=" + this.e + ", observedAt=" + this.f + ", endpoints=" + this.g + ')';
    }
}
