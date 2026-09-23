package defpackage;

import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class cy0 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final List e;

    public cy0(String str, String str2, String str3, List list, List list2) {
        list.getClass();
        list2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cy0)) {
            return false;
        }
        cy0 cy0Var = (cy0) obj;
        if (this.a.equals(cy0Var.a) && this.b.equals(cy0Var.b) && this.c.equals(cy0Var.c) && a40.a(this.d, cy0Var.d)) {
            return a40.a(this.e, cy0Var.e);
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + c40.i(this.d, c40.g(c40.g(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31);
    }

    public final String toString() {
        return "ForeignKey{referenceTable='" + this.a + "', onDelete='" + this.b + " +', onUpdate='" + this.c + "', columnNames=" + this.d + ", referenceColumnNames=" + this.e + '}';
    }
}
