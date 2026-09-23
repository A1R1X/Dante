package defpackage;

import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class u61 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final long f;
    public final long g;
    public final String h;
    public final List i;

    public u61(String str, String str2, String str3, String str4, int i, long j, long j2, String str5, List list) {
        str.getClass();
        str3.getClass();
        str4.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = j;
        this.g = j2;
        this.h = str5;
        this.i = list;
    }

    public static u61 a(u61 u61Var, int i, long j, String str, int i2) {
        String str2 = u61Var.a;
        String str3 = u61Var.b;
        String str4 = u61Var.c;
        String str5 = u61Var.d;
        if ((i2 & 16) != 0) {
            i = u61Var.e;
        }
        int i3 = i;
        long j2 = (i2 & 32) != 0 ? u61Var.f : j;
        long j3 = u61Var.g;
        String str6 = (i2 & 128) != 0 ? u61Var.h : str;
        List list = u61Var.i;
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        list.getClass();
        return new u61(str2, str3, str4, str5, i3, j2, j3, str6, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u61)) {
            return false;
        }
        u61 u61Var = (u61) obj;
        return a40.a(this.a, u61Var.a) && a40.a(this.b, u61Var.b) && a40.a(this.c, u61Var.c) && a40.a(this.d, u61Var.d) && this.e == u61Var.e && this.f == u61Var.f && this.g == u61Var.g && a40.a(this.h, u61Var.h) && a40.a(this.i, u61Var.i);
    }

    public final int hashCode() {
        return this.i.hashCode() + c40.g(c40.f(c40.f(c40.e(this.e, c40.g(c40.g(c40.g(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31), 31, this.f), 31, this.g), 31, this.h);
    }

    public final String toString() {
        return "VlessSubscriptionState(url=" + this.a + ", title=" + this.b + ", etag=" + this.c + ", lastModified=" + this.d + ", updateIntervalHours=" + this.e + ", lastCheckedAt=" + this.f + ", lastChangedAt=" + this.g + ", lastStatus=" + this.h + ", knownIdentities=" + this.i + ')';
    }

    public /* synthetic */ u61(String str) {
        this(str, "", "", "", 0, 0L, 0L, "", au.d);
    }
}
