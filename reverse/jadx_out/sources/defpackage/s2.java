package defpackage;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class s2 {
    public final hq a;
    public final SocketFactory b;
    public final SSLSocketFactory c;
    public final HostnameVerifier d;
    public final yc e;
    public final w8 f;
    public final Proxy g;
    public final ProxySelector h;
    public final d20 i;
    public final List j;
    public final List k;

    public s2(String str, int i, hq hqVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, yc ycVar, w8 w8Var, Proxy proxy, List list, List list2, ProxySelector proxySelector) {
        str.getClass();
        hqVar.getClass();
        socketFactory.getClass();
        w8Var.getClass();
        list.getClass();
        list2.getClass();
        proxySelector.getClass();
        this.a = hqVar;
        this.b = socketFactory;
        this.c = sSLSocketFactory;
        this.d = hostnameVerifier;
        this.e = ycVar;
        this.f = w8Var;
        this.g = proxy;
        this.h = proxySelector;
        c20 c20Var = new c20();
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            c20Var.a = "http";
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                s7.h("unexpected scheme: ".concat(str2));
                throw null;
            }
            c20Var.a = "https";
        }
        String strI = a40.I(gq.q(0, 0, 7, str));
        if (strI == null) {
            s7.h("unexpected host: ".concat(str));
            throw null;
        }
        c20Var.d = strI;
        if (1 > i || i >= 65536) {
            s7.c(c40.k("unexpected port: ", i));
            throw null;
        }
        c20Var.e = i;
        this.i = c20Var.a();
        this.j = j31.w(list);
        this.k = j31.w(list2);
    }

    public final boolean a(s2 s2Var) {
        s2Var.getClass();
        return a40.a(this.a, s2Var.a) && a40.a(this.f, s2Var.f) && a40.a(this.j, s2Var.j) && a40.a(this.k, s2Var.k) && a40.a(this.h, s2Var.h) && a40.a(this.g, s2Var.g) && a40.a(this.c, s2Var.c) && a40.a(this.d, s2Var.d) && a40.a(this.e, s2Var.e) && this.i.e == s2Var.i.e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s2)) {
            return false;
        }
        s2 s2Var = (s2) obj;
        return a40.a(this.i, s2Var.i) && a(s2Var);
    }

    public final int hashCode() {
        return Objects.hashCode(this.e) + ((Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((Objects.hashCode(this.g) + ((this.h.hashCode() + c40.i(this.k, c40.i(this.j, (this.f.hashCode() + ((this.a.hashCode() + c40.g(527, 31, this.i.h)) * 31)) * 31, 31), 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Address{");
        d20 d20Var = this.i;
        sb.append(d20Var.d);
        sb.append(':');
        sb.append(d20Var.e);
        sb.append(", ");
        Proxy proxy = this.g;
        if (proxy != null) {
            str = "proxy=" + proxy;
        } else {
            str = "proxySelector=" + this.h;
        }
        return c40.l(sb, str, '}');
    }
}
