package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ky0 {
    public final long a;
    public final long b;

    public ky0(long j, long j2) {
        if (j < 0) {
            s7.h("offset must not be negative");
            throw null;
        }
        if (j2 < 0) {
            s7.h("numbytes must not be negative");
            throw null;
        }
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ky0.class == obj.getClass()) {
            ky0 ky0Var = (ky0) obj;
            if (this.a == ky0Var.a && this.b == ky0Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TarArchiveStructSparse{offset=");
        sb.append(this.a);
        sb.append(", numbytes=");
        return gg0.h(sb, this.b, '}');
    }
}
