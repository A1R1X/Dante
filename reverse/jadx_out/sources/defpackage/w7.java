package defpackage;

import java.util.BitSet;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class w7 {
    public long a;
    public BitSet c;
    public long[] d;
    public pa1 f;
    public vx0 h;
    public long[] b = new long[0];
    public lw[] e = lw.j;
    public vt0[] g = vt0.t;

    public final String toString() {
        StringBuilder sb = new StringBuilder("Archive with packed streams starting at offset ");
        sb.append(this.a);
        sb.append(", ");
        sb.append(Integer.toString(this.b.length));
        sb.append(" pack sizes, ");
        long[] jArr = this.d;
        sb.append(jArr == null ? "(null)" : Integer.toString(jArr.length));
        sb.append(" CRCs, ");
        sb.append(Integer.toString(this.e.length));
        sb.append(" folders, ");
        vt0[] vt0VarArr = this.g;
        sb.append(vt0VarArr != null ? Integer.toString(vt0VarArr.length) : "(null)");
        sb.append(" files and ");
        sb.append(this.h);
        return sb.toString();
    }
}
