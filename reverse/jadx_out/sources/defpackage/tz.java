package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class tz {
    public final String a;
    public final String b;
    public final vz c;

    public tz(String str, String str2, vz vzVar) {
        str.getClass();
        str2.getClass();
        vzVar.getClass();
        this.a = str;
        this.b = str2;
        this.c = vzVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tz)) {
            return false;
        }
        tz tzVar = (tz) obj;
        return a40.a(this.a, tzVar.a) && a40.a(this.b, tzVar.b) && this.c == tzVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + c40.g(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "GatewayEndpoint(host=" + this.a + ", interfaceName=" + this.b + ", kind=" + this.c + ')';
    }
}
