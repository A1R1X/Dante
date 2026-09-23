package defpackage;

import java.net.Proxy;
import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class te0 implements Cloneable {
    public static final List F = j31.k(xl0.h, xl0.f);
    public static final List G = j31.k(hi.e, hi.f);
    public final int A;
    public final int B;
    public final int C;
    public final long D;
    public final mf0 E;
    public final vx0 d;
    public final g81 e;
    public final List f;
    public final List g;
    public final xy0 h;
    public final boolean i;
    public final vs j;
    public final boolean k;
    public final boolean l;
    public final vs m;
    public final hq n;
    public final Proxy o;
    public final ProxySelector p;
    public final w8 q;
    public final SocketFactory r;
    public final SSLSocketFactory s;
    public final X509TrustManager t;
    public final List u;
    public final List v;
    public final HostnameVerifier w;
    public final yc x;
    public final z11 y;
    public final int z;

    public te0(se0 se0Var) throws NoSuchAlgorithmException, KeyStoreException {
        ProxySelector proxySelector;
        this.d = se0Var.a;
        this.e = se0Var.b;
        this.f = j31.w(se0Var.c);
        this.g = j31.w(se0Var.d);
        this.h = se0Var.e;
        this.i = se0Var.f;
        this.j = se0Var.g;
        this.k = se0Var.h;
        this.l = se0Var.i;
        this.m = se0Var.j;
        this.n = se0Var.k;
        Proxy proxy = se0Var.l;
        this.o = proxy;
        if (proxy != null) {
            proxySelector = pe0.a;
        } else {
            proxySelector = se0Var.m;
            proxySelector = proxySelector == null ? ProxySelector.getDefault() : proxySelector;
            if (proxySelector == null) {
                proxySelector = pe0.a;
            }
        }
        this.p = proxySelector;
        this.q = se0Var.n;
        this.r = se0Var.o;
        List list = se0Var.r;
        this.u = list;
        this.v = se0Var.s;
        this.w = se0Var.t;
        this.z = se0Var.w;
        this.A = se0Var.x;
        this.B = se0Var.y;
        this.C = se0Var.z;
        this.D = se0Var.A;
        mf0 mf0Var = se0Var.B;
        this.E = mf0Var == null ? new mf0(4) : mf0Var;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((hi) it.next()).a) {
                    SSLSocketFactory sSLSocketFactory = se0Var.p;
                    if (sSLSocketFactory != null) {
                        this.s = sSLSocketFactory;
                        z11 z11Var = se0Var.v;
                        z11Var.getClass();
                        this.y = z11Var;
                        X509TrustManager x509TrustManager = se0Var.q;
                        x509TrustManager.getClass();
                        this.t = x509TrustManager;
                        yc ycVar = se0Var.u;
                        ycVar.getClass();
                        this.x = a40.a(ycVar.b, z11Var) ? ycVar : new yc(ycVar.a, z11Var);
                    } else {
                        ch0 ch0Var = ch0.a;
                        X509TrustManager x509TrustManagerM = ch0.a.m();
                        this.t = x509TrustManagerM;
                        this.s = ch0.a.l(x509TrustManagerM);
                        z11 z11VarB = ch0.a.b(x509TrustManagerM);
                        this.y = z11VarB;
                        yc ycVar2 = se0Var.u;
                        ycVar2.getClass();
                        this.x = a40.a(ycVar2.b, z11VarB) ? ycVar2 : new yc(ycVar2.a, z11VarB);
                    }
                }
            }
            this.s = null;
            this.y = null;
            this.t = null;
            this.x = yc.c;
        } else {
            this.s = null;
            this.y = null;
            this.t = null;
            this.x = yc.c;
        }
        X509TrustManager x509TrustManager2 = this.t;
        z11 z11Var2 = this.y;
        SSLSocketFactory sSLSocketFactory2 = this.s;
        List list2 = this.g;
        List list3 = this.f;
        list3.getClass();
        if (list3.contains(null)) {
            s7.w(list3, "Null interceptor: ");
            throw null;
        }
        list2.getClass();
        if (list2.contains(null)) {
            s7.w(list2, "Null network interceptor: ");
            throw null;
        }
        List list4 = this.u;
        if (list4 == null || !list4.isEmpty()) {
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                if (((hi) it2.next()).a) {
                    if (sSLSocketFactory2 == null) {
                        s7.q("sslSocketFactory == null");
                        throw null;
                    }
                    if (z11Var2 == null) {
                        s7.q("certificateChainCleaner == null");
                        throw null;
                    }
                    if (x509TrustManager2 != null) {
                        return;
                    }
                    s7.q("x509TrustManager == null");
                    throw null;
                }
            }
        }
        if (sSLSocketFactory2 != null) {
            s7.q("Check failed.");
            throw null;
        }
        if (z11Var2 != null) {
            s7.q("Check failed.");
            throw null;
        }
        if (x509TrustManager2 != null) {
            s7.q("Check failed.");
            throw null;
        }
        if (a40.a(this.x, yc.c)) {
            return;
        }
        s7.q("Check failed.");
        throw null;
    }

    public final se0 a() {
        se0 se0Var = new se0();
        se0Var.a = this.d;
        se0Var.b = this.e;
        og.i0(this.f, se0Var.c);
        og.i0(this.g, se0Var.d);
        se0Var.e = this.h;
        se0Var.f = this.i;
        se0Var.g = this.j;
        se0Var.h = this.k;
        se0Var.i = this.l;
        se0Var.j = this.m;
        se0Var.k = this.n;
        se0Var.l = this.o;
        se0Var.m = this.p;
        se0Var.n = this.q;
        se0Var.o = this.r;
        se0Var.p = this.s;
        se0Var.q = this.t;
        se0Var.r = this.u;
        se0Var.s = this.v;
        se0Var.t = this.w;
        se0Var.u = this.x;
        se0Var.v = this.y;
        se0Var.w = this.z;
        se0Var.x = this.A;
        se0Var.y = this.B;
        se0Var.z = this.C;
        se0Var.A = this.D;
        se0Var.B = this.E;
        return se0Var;
    }

    public final Object clone() {
        return super.clone();
    }
}
