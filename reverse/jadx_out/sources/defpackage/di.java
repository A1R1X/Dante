package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class di {
    public final ArrayList a;
    public final String b;
    public final String c;

    public di(ArrayList arrayList, String str, String str2) {
        this.a = arrayList;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof di)) {
            return false;
        }
        di diVar = (di) obj;
        return this.a.equals(diVar.a) && a40.a(this.b, diVar.b) && this.c.equals(diVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Availability(enabled=");
        sb.append(this.a);
        sb.append(", rewriteStoredTo=");
        sb.append(this.b);
        sb.append(", lockReason=");
        return c40.l(sb, this.c, ')');
    }
}
