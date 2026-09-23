package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class s61 extends c {
    public final int u;

    public s61(int i) {
        this.u = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s61) && this.u == ((s61) obj).u;
    }

    public final int hashCode() {
        return Integer.hashCode(this.u);
    }

    public final String toString() {
        return gg0.f(new StringBuilder("Unchanged(total="), this.u, ')');
    }
}
