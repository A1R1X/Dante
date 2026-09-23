package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class rq0 implements Serializable {
    public final Throwable d;

    public rq0(Throwable th) {
        th.getClass();
        this.d = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rq0) {
            return a40.a(this.d, ((rq0) obj).d);
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.d + ')';
    }
}
