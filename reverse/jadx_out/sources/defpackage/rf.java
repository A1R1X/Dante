package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class rf {
    public final String a;
    public final int b;
    public final long c;

    public rf(int i, long j, String str) {
        this.a = str;
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rf)) {
            return false;
        }
        rf rfVar = (rf) obj;
        return this.a.equals(rfVar.a) && this.b == rfVar.b && this.c == rfVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + c40.e(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Row(host=");
        sb.append(this.a);
        sb.append(", score=");
        sb.append(this.b);
        sb.append(", lastOkAt=");
        return gg0.h(sb, this.c, ')');
    }
}
