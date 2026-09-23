package defpackage;

import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class im0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final double g;
    public final long h;
    public final List i;

    public im0(String str, String str2, String str3, String str4, String str5, int i, double d, long j, List list) {
        str.getClass();
        str2.getClass();
        str5.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = i;
        this.g = d;
        this.h = j;
        this.i = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof im0)) {
            return false;
        }
        im0 im0Var = (im0) obj;
        return a40.a(this.a, im0Var.a) && a40.a(this.b, im0Var.b) && this.c.equals(im0Var.c) && this.d.equals(im0Var.d) && a40.a(this.e, im0Var.e) && this.f == im0Var.f && Double.compare(this.g, im0Var.g) == 0 && this.h == im0Var.h && this.i.equals(im0Var.i);
    }

    public final int hashCode() {
        return this.i.hashCode() + c40.f((Double.hashCode(this.g) + c40.e(this.f, c40.g(c40.g(c40.g(c40.g(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31)) * 31, 31, this.h);
    }

    public final String toString() {
        return "ProtonDeviceProfile(model=" + this.a + ", androidVersion=" + this.b + ", language=" + this.c + ", regionCode=" + this.d + ", timezone=" + this.e + ", timezoneOffset=" + this.f + ", storageBytes=" + this.g + ", deviceNameHash=" + this.h + ", keyboards=" + this.i + ')';
    }
}
