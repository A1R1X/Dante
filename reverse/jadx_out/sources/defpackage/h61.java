package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class h61 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final boolean g;
    public final Map h;

    public h61(int i, int i2, int i3, int i4, int i5, int i6, boolean z, Map map) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = z;
        this.h = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h61)) {
            return false;
        }
        h61 h61Var = (h61) obj;
        return this.a == h61Var.a && this.b == h61Var.b && this.c == h61Var.c && this.d == h61Var.d && this.e == h61Var.e && this.f == h61Var.f && this.g == h61Var.g && this.h.equals(h61Var.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + c40.h(c40.e(this.f, c40.e(this.e, c40.e(this.d, c40.e(this.c, c40.e(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31, this.g);
    }

    public final String toString() {
        return "ImportStats(linesSeen=" + this.a + ", parsed=" + this.b + ", invalid=" + this.c + ", duplicates=" + this.d + ", kept=" + this.e + ", skippedOverLimit=" + this.f + ", stoppedEarly=" + this.g + ", skippedByProtocol=" + this.h + ')';
    }
}
