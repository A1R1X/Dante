package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class dy0 implements Comparable {
    public final int d;
    public final int e;
    public final String f;
    public final String g;

    public dy0(int i, int i2, String str, String str2) {
        this.d = i;
        this.e = i2;
        this.f = str;
        this.g = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        dy0 dy0Var = (dy0) obj;
        dy0Var.getClass();
        int i = this.d - dy0Var.d;
        return i == 0 ? this.e - dy0Var.e : i;
    }
}
