package defpackage;

import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class pq {
    public final String a;
    public final oq b;
    public final String c;
    public final List d;
    public final boolean e;

    public pq(String str, oq oqVar, String str2, List list, boolean z) {
        list.getClass();
        this.a = str;
        this.b = oqVar;
        this.c = str2;
        this.d = list;
        this.e = z;
    }

    public static pq a(pq pqVar, oq oqVar, String str, List list, boolean z, int i) {
        oq oqVar2 = oqVar;
        String str2 = pqVar.a;
        if ((i & 2) != 0) {
            oqVar2 = pqVar.b;
        }
        if ((i & 4) != 0) {
            str = pqVar.c;
        }
        if ((i & 8) != 0) {
            list = pqVar.d;
        }
        if ((i & 16) != 0) {
            z = pqVar.e;
        }
        boolean z2 = z;
        pqVar.getClass();
        str2.getClass();
        oqVar2.getClass();
        str.getClass();
        list.getClass();
        List list2 = list;
        return new pq(str2, oqVar2, str, list2, z2);
    }

    public final boolean b() {
        oq oqVar = oq.d;
        oq oqVar2 = this.b;
        return (oqVar2 == oqVar || oqVar2 == oq.h) ? false : true;
    }

    public final String c(nq nqVar, String str) {
        nqVar.getClass();
        str.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        for (String str2 : this.d) {
            sb.append('|');
            sb.append(str2);
        }
        if (nqVar == nq.g && !b()) {
            nqVar = nq.e;
        }
        int iOrdinal = nqVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                sb.append("|via=tunnel");
            } else {
                if (iOrdinal != 2) {
                    s7.s();
                    return null;
                }
                sb.append("|via=auto");
            }
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pq)) {
            return false;
        }
        pq pqVar = (pq) obj;
        return a40.a(this.a, pqVar.a) && this.b == pqVar.b && a40.a(this.c, pqVar.c) && a40.a(this.d, pqVar.d) && this.e == pqVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + c40.i(this.d, c40.g((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DnsRule(id=");
        sb.append(this.a);
        sb.append(", kind=");
        sb.append(this.b);
        sb.append(", value=");
        sb.append(this.c);
        sb.append(", bootstrap=");
        sb.append(this.d);
        sb.append(", enabled=");
        return c40.m(sb, this.e, ')');
    }

    public /* synthetic */ pq(String str, oq oqVar, String str2, List list, int i) {
        this(str, oqVar, str2, (i & 8) != 0 ? au.d : list, true);
    }
}
