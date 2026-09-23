package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class m61 extends jc1 {
    public final o61 g;

    public m61(o61 o61Var) {
        this.g = o61Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m61) && this.g.equals(((m61) obj).g);
    }

    public final int hashCode() {
        return this.g.hashCode();
    }

    public final String toString() {
        return "NotModified(validators=" + this.g + ')';
    }
}
