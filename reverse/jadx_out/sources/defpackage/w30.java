package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class w30 extends u30 {
    public static final w30 g = new w30(1, 0, 1);

    public final boolean a(int i) {
        return this.d <= i && i <= this.e;
    }

    @Override // defpackage.u30
    public final boolean equals(Object obj) {
        if (!(obj instanceof w30)) {
            return false;
        }
        if (isEmpty() && ((w30) obj).isEmpty()) {
            return true;
        }
        w30 w30Var = (w30) obj;
        return this.d == w30Var.d && this.e == w30Var.e;
    }

    @Override // defpackage.u30
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.d * 31) + this.e;
    }

    @Override // defpackage.u30
    public final boolean isEmpty() {
        return this.d > this.e;
    }

    @Override // defpackage.u30
    public final String toString() {
        return this.d + ".." + this.e;
    }
}
