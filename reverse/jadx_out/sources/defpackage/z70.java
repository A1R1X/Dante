package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class z70 extends z30 {
    public final long l;

    public z70(long j) {
        this.l = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z70) && this.l == ((z70) obj).l;
    }

    public final int hashCode() {
        return Long.hashCode(this.l);
    }

    public final String toString() {
        return gg0.h(new StringBuilder("Settling(waitedMs="), this.l, ')');
    }
}
