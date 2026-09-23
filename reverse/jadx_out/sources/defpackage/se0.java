package defpackage;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class se0 {
    public long A;
    public mf0 B;
    public vx0 a = new vx0(3);
    public g81 b = new g81(10, (byte) 0);
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public xy0 e = new xy0(8);
    public boolean f = true;
    public vs g;
    public boolean h;
    public boolean i;
    public vs j;
    public hq k;
    public Proxy l;
    public ProxySelector m;
    public w8 n;
    public SocketFactory o;
    public SSLSocketFactory p;
    public X509TrustManager q;
    public List r;
    public List s;
    public HostnameVerifier t;
    public yc u;
    public z11 v;
    public int w;
    public int x;
    public int y;
    public int z;

    public se0() {
        vs vsVar = w8.a;
        this.g = vsVar;
        this.h = true;
        this.i = true;
        this.j = vs.e;
        this.k = hq.c;
        this.n = vsVar;
        SocketFactory socketFactory = SocketFactory.getDefault();
        socketFactory.getClass();
        this.o = socketFactory;
        this.r = te0.G;
        this.s = te0.F;
        this.t = re0.a;
        this.u = yc.c;
        this.x = 10000;
        this.y = 10000;
        this.z = 10000;
        this.A = 1024L;
    }

    public final void a(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        this.x = j31.b(j, timeUnit);
    }

    public final void b(Proxy proxy) {
        if (!a40.a(proxy, this.l)) {
            this.B = null;
        }
        this.l = proxy;
    }

    public final void c(w8 w8Var) {
        if (!w8Var.equals(this.n)) {
            this.B = null;
        }
        this.n = w8Var;
    }
}
