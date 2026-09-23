package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ss {
    public final long a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;

    public ss(byte[] bArr, td0 td0Var) {
        this.a = ((int) a40.r(bArr, 4, 4)) * 1000;
        a40.r(bArr, 8, 4);
        a40.r(bArr, 12, 4);
        ym.o(td0Var, bArr, 676, 16).getClass();
        a40.r(bArr, 692, 4);
        ym.o(td0Var, bArr, 696, 64).getClass();
        this.b = ym.o(td0Var, bArr, 760, 64).trim();
        this.c = ym.o(td0Var, bArr, 824, 64).trim();
        this.d = (int) a40.r(bArr, 888, 4);
        a40.r(bArr, 892, 4);
        this.e = (int) a40.r(bArr, 896, 4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ss.class != obj.getClass()) {
            return false;
        }
        ss ssVar = (ss) obj;
        return Objects.equals(this.b, ssVar.b) && this.a == ssVar.a && Objects.equals(this.c, ssVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.b, Long.valueOf(this.a), this.c);
    }
}
