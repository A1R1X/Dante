package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class m11 implements Serializable {
    public final Object d;
    public final Object e;
    public final Object f;

    public m11(Object obj, Object obj2, Object obj3) {
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m11)) {
            return false;
        }
        m11 m11Var = (m11) obj;
        return this.d.equals(m11Var.d) && this.e.equals(m11Var.e) && a40.a(this.f, m11Var.f);
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + (this.d.hashCode() * 31)) * 31;
        Object obj = this.f;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "(" + this.d + ", " + this.e + ", " + this.f + ')';
    }
}
