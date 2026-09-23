package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class l61 extends jc1 {
    public final int g;
    public final String h;

    public l61(String str, int i) {
        this.g = i;
        this.h = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l61)) {
            return false;
        }
        l61 l61Var = (l61) obj;
        return this.g == l61Var.g && this.h.equals(l61Var.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + (Integer.hashCode(this.g) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Failed(httpCode=");
        sb.append(this.g);
        sb.append(", message=");
        return c40.l(sb, this.h, ')');
    }
}
