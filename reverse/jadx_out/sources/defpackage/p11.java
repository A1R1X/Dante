package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class p11 {
    public final float a;
    public final float b;
    public final float c;

    public p11(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p11)) {
            return false;
        }
        p11 p11Var = (p11) obj;
        return Float.compare(this.a, p11Var.a) == 0 && Float.compare(this.b, p11Var.b) == 0 && Float.compare(this.c, p11Var.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + ((Float.hashCode(this.b) + (Float.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "Star(x=" + this.a + ", y=" + this.b + ", radius=" + this.c + ')';
    }
}
