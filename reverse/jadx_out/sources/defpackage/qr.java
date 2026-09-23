package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class qr {
    public final int a;
    public final long b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final String j;
    public final long k;
    public final int l;

    public qr(int i, long j, int i2, int i3, long j2, long j3, boolean z, boolean z2, boolean z3, String str, long j4, int i4) {
        this.a = i;
        this.b = j;
        this.c = i2;
        this.d = i3;
        this.e = j2;
        this.f = j3;
        this.g = z;
        this.h = z2;
        this.i = z3;
        this.j = str;
        this.k = j4;
        this.l = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qr)) {
            return false;
        }
        qr qrVar = (qr) obj;
        return this.a == qrVar.a && this.b == qrVar.b && this.c == qrVar.c && this.d == qrVar.d && this.e == qrVar.e && this.f == qrVar.f && this.g == qrVar.g && this.h == qrVar.h && this.i == qrVar.i && this.j.equals(qrVar.j) && this.k == qrVar.k && this.l == qrVar.l;
    }

    public final int hashCode() {
        return Integer.hashCode(this.l) + c40.f(c40.g(c40.h(c40.h(c40.h(c40.f(c40.f(c40.e(this.d, c40.e(this.c, c40.f(Integer.hashCode(this.a) * 31, 31, this.b), 31), 31), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DomainBypassCoreStats(learned=");
        sb.append(this.a);
        sb.append(", relayed=");
        sb.append(this.b);
        sb.append(", installed=");
        sb.append(this.c);
        sb.append(", listeners=");
        sb.append(this.d);
        sb.append(", dropped=");
        sb.append(this.e);
        sb.append(", quicSkipped=");
        sb.append(this.f);
        sb.append(", enabled=");
        sb.append(this.g);
        sb.append(", transportSupported=");
        sb.append(this.h);
        sb.append(", dnsInterceptEnabled=");
        sb.append(this.i);
        sb.append(", backend=");
        sb.append(this.j);
        sb.append(", updatedAt=");
        sb.append(this.k);
        sb.append(", relayState=");
        return gg0.f(sb, this.l, ')');
    }
}
