package defpackage;

import android.net.Network;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ik0 {
    public final boolean a;
    public final Network b;
    public final Network c;
    public final String d;

    public ik0(boolean z, Network network, Network network2, String str) {
        this.a = z;
        this.b = network;
        this.c = network2;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ik0)) {
            return false;
        }
        ik0 ik0Var = (ik0) obj;
        return this.a == ik0Var.a && a40.a(this.b, ik0Var.b) && a40.a(this.c, ik0Var.c) && this.d.equals(ik0Var.d);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        Network network = this.b;
        int iHashCode2 = (iHashCode + (network == null ? 0 : network.hashCode())) * 31;
        Network network2 = this.c;
        return this.d.hashCode() + ((iHashCode2 + (network2 != null ? network2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VpnHealthSnapshot(isHealthy=");
        sb.append(this.a);
        sb.append(", currentVpn=");
        sb.append(this.b);
        sb.append(", selectedUnderlying=");
        sb.append(this.c);
        sb.append(", reason=");
        return c40.l(sb, this.d, ')');
    }
}
