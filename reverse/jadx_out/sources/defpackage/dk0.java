package defpackage;

import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class dk0 {
    public final List a;
    public final String b;

    public dk0(String str, List list) {
        list.getClass();
        this.a = list;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dk0)) {
            return false;
        }
        dk0 dk0Var = (dk0) obj;
        return a40.a(this.a, dk0Var.a) && this.b.equals(dk0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TunnelInterfaceIdentity(addresses=");
        sb.append(this.a);
        sb.append(", source=");
        return c40.l(sb, this.b, ')');
    }
}
