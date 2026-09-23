package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class r7 implements x7 {
    public final String d;
    public final long e;

    public r7(long j, String str) {
        this.d = str;
        if (j >= 0) {
            this.e = j;
        } else {
            s7.h("length must not be negative");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r7.class != obj.getClass()) {
            return false;
        }
        return this.d.equals(((r7) obj).d);
    }

    @Override // defpackage.x7
    public final String getName() {
        return this.d;
    }

    public final int hashCode() {
        return Objects.hash(this.d);
    }

    @Override // defpackage.x7
    public final boolean isDirectory() {
        return false;
    }
}
