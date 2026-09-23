package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class zn0 extends k10 {
    public final xq0 b;
    public Socket c;
    public Socket d;
    public p00 e;
    public xl0 f;
    public s10 g;
    public un0 h;
    public tn0 i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public int o;
    public final ArrayList p;
    public long q;

    public zn0(ao0 ao0Var, xq0 xq0Var) {
        ao0Var.getClass();
        xq0Var.getClass();
        this.b = xq0Var;
        this.o = 1;
        this.p = new ArrayList();
        this.q = Long.MAX_VALUE;
    }

    public static void d(te0 te0Var, xq0 xq0Var, IOException iOException) {
        te0Var.getClass();
        xq0Var.getClass();
        iOException.getClass();
        if (xq0Var.b.type() != Proxy.Type.DIRECT) {
            s2 s2Var = xq0Var.a;
            s2Var.h.connectFailed(s2Var.i.f(), xq0Var.b.address(), iOException);
        }
        mf0 mf0Var = te0Var.E;
        synchronized (mf0Var) {
            ((LinkedHashSet) mf0Var.d).add(xq0Var);
        }
    }

    @Override // defpackage.k10
    public final synchronized void a(s10 s10Var, rs0 rs0Var) {
        rs0Var.getClass();
        this.o = (rs0Var.a & 16) != 0 ? rs0Var.b[4] : Integer.MAX_VALUE;
    }

    @Override // defpackage.k10
    public final void b(z10 z10Var) {
        z10Var.c(8, null);
    }

    public final void c(int i, int i2, int i3, boolean z, xn0 xn0Var) throws Throwable {
        xq0 xq0Var;
        if (this.f != null) {
            s7.q("already connected");
            return;
        }
        List list = this.b.a.k;
        ii iiVar = new ii(list);
        s2 s2Var = this.b.a;
        if (s2Var.c == null) {
            if (!list.contains(hi.f)) {
                throw new yq0(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.b.a.i.d;
            ch0 ch0Var = ch0.a;
            if (!ch0.a.h(str)) {
                throw new yq0(new UnknownServiceException(gg0.s("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (s2Var.j.contains(xl0.i)) {
            throw new yq0(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        yq0 yq0Var = null;
        do {
            try {
                xq0 xq0Var2 = this.b;
                if (xq0Var2.a.c != null && xq0Var2.b.type() == Proxy.Type.HTTP) {
                    f(i, i2, i3, xn0Var);
                    if (this.c == null) {
                    }
                    xq0Var = this.b;
                    if (xq0Var.a.c == null && xq0Var.b.type() == Proxy.Type.HTTP && this.c == null) {
                        throw new yq0(new ProtocolException("Too many tunnel connections attempted: 21"));
                    }
                    this.q = System.nanoTime();
                    return;
                }
                e(i, i2, xn0Var);
                g(iiVar, xn0Var);
                this.b.c.getClass();
                xq0Var = this.b;
                if (xq0Var.a.c == null) {
                }
                this.q = System.nanoTime();
                return;
            } catch (IOException e) {
                Socket socket = this.d;
                if (socket != null) {
                    j31.e(socket);
                }
                Socket socket2 = this.c;
                if (socket2 != null) {
                    j31.e(socket2);
                }
                this.d = null;
                this.c = null;
                this.h = null;
                this.i = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.o = 1;
                this.b.c.getClass();
                if (yq0Var == null) {
                    yq0Var = new yq0(e);
                } else {
                    wa.b(yq0Var.d, e);
                    yq0Var.e = e;
                }
                if (!z) {
                    throw yq0Var;
                }
                iiVar.d = true;
                if (!iiVar.c) {
                    throw yq0Var;
                }
                if (e instanceof ProtocolException) {
                    throw yq0Var;
                }
                if (e instanceof InterruptedIOException) {
                    throw yq0Var;
                }
                if ((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) {
                    throw yq0Var;
                }
                if (e instanceof SSLPeerUnverifiedException) {
                    throw yq0Var;
                }
            }
        } while (e instanceof SSLException);
        throw yq0Var;
    }

    public final void e(int i, int i2, xn0 xn0Var) throws IOException {
        Socket socketCreateSocket;
        xq0 xq0Var = this.b;
        Proxy proxy = xq0Var.b;
        s2 s2Var = xq0Var.a;
        Proxy.Type type = proxy.type();
        int i3 = type == null ? -1 : yn0.a[type.ordinal()];
        int i4 = 1;
        if (i3 == 1 || i3 == 2) {
            socketCreateSocket = s2Var.b.createSocket();
            socketCreateSocket.getClass();
        } else {
            socketCreateSocket = new Socket(proxy);
        }
        this.c = socketCreateSocket;
        this.b.c.getClass();
        socketCreateSocket.setSoTimeout(i2);
        try {
            ch0 ch0Var = ch0.a;
            ch0.a.e(socketCreateSocket, this.b.c, i);
            try {
                Logger logger = ue0.a;
                kv0 kv0Var = new kv0(socketCreateSocket);
                InputStream inputStream = socketCreateSocket.getInputStream();
                inputStream.getClass();
                this.h = new un0(new t8(kv0Var, 0, new t8(inputStream, i4, kv0Var)));
                kv0 kv0Var2 = new kv0(socketCreateSocket);
                OutputStream outputStream = socketCreateSocket.getOutputStream();
                outputStream.getClass();
                this.i = new tn0(new s8(kv0Var2, new s8(outputStream, kv0Var2)));
            } catch (NullPointerException e) {
                if (a40.a(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.b.c);
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public final void f(int i, int i2, int i3, xn0 xn0Var) throws IOException {
        d20 d20Var;
        xq0 xq0Var;
        yh yhVar = new yh(4);
        xq0 xq0Var2 = this.b;
        d20 d20Var2 = xq0Var2.a.i;
        d20Var2.getClass();
        yhVar.b = d20Var2;
        te0 te0Var = null;
        yhVar.e("CONNECT", null);
        s2 s2Var = xq0Var2.a;
        boolean z = true;
        yhVar.d("Host", j31.v(s2Var.i, true));
        yhVar.d("Proxy-Connection", "Keep-Alive");
        yhVar.d("User-Agent", "okhttp/4.12.0");
        l5 l5VarB = yhVar.b();
        ArrayList arrayList = new ArrayList(20);
        nq0 nq0Var = j31.c;
        z30.i("Proxy-Authenticate");
        z30.k("OkHttp-Preemptive", "Proxy-Authenticate");
        int i4 = 0;
        while (i4 < arrayList.size()) {
            if ("Proxy-Authenticate".equalsIgnoreCase((String) arrayList.get(i4))) {
                arrayList.remove(i4);
                arrayList.remove(i4);
                i4 -= 2;
            }
            i4 += 2;
        }
        arrayList.add("Proxy-Authenticate");
        arrayList.add(pw0.L0("OkHttp-Preemptive").toString());
        l5 l5VarD = s2Var.f.d(xq0Var2, new lq0(l5VarB, xl0.f, "Preemptive Authenticate", 407, null, new t00((String[]) arrayList.toArray(new String[0])), nq0Var, null, null, null, -1L, -1L, null));
        if (l5VarD != null) {
            l5VarB = l5VarD;
        }
        d20 d20Var3 = (d20) l5VarB.b;
        int i5 = 0;
        while (i5 < 21) {
            e(i, i2, xn0Var);
            String str = "CONNECT " + j31.v(d20Var3, z) + " HTTP/1.1";
            while (true) {
                un0 un0Var = this.h;
                un0Var.getClass();
                tn0 tn0Var = this.i;
                tn0Var.getClass();
                h10 h10Var = new h10(te0Var, this, un0Var, tn0Var);
                d20Var = d20Var3;
                un0Var.d.a().g(i2);
                xq0Var = xq0Var2;
                tn0Var.d.a().g(i3);
                h10Var.j((t00) l5VarB.d, str);
                h10Var.c();
                kq0 kq0VarG = h10Var.g(false);
                kq0VarG.getClass();
                kq0VarG.a = l5VarB;
                lq0 lq0VarA = kq0VarG.a();
                int i6 = lq0VarA.g;
                long j = j31.j(lq0VarA);
                if (j != -1) {
                    e10 e10VarI = h10Var.i(j);
                    j31.t(e10VarI, Integer.MAX_VALUE);
                    e10VarI.close();
                }
                if (i6 != 200) {
                    if (i6 != 407) {
                        s7.x(c40.k("Unexpected response code for CONNECT: ", i6));
                        return;
                    }
                    l5 l5VarD2 = s2Var.f.d(xq0Var, lq0VarA);
                    if (l5VarD2 == null) {
                        s7.x("Failed to authenticate with proxy");
                        return;
                    }
                    l5VarB = l5VarD2;
                    if ("close".equalsIgnoreCase(lq0.e(lq0VarA, "Connection"))) {
                        break;
                    }
                    xq0Var2 = xq0Var;
                    d20Var3 = d20Var;
                    te0Var = null;
                } else {
                    if (!un0Var.e.h() || !tn0Var.e.h()) {
                        s7.x("TLS tunnel buffered too many bytes!");
                        return;
                    }
                    l5VarB = null;
                }
            }
            if (l5VarB == null) {
                return;
            }
            Socket socket = this.c;
            if (socket != null) {
                j31.e(socket);
            }
            this.c = null;
            this.i = null;
            this.h = null;
            xq0Var.c.getClass();
            i5++;
            te0Var = null;
            xq0Var2 = xq0Var;
            d20Var3 = d20Var;
            z = true;
        }
    }

    public final void g(ii iiVar, xn0 xn0Var) throws Throwable {
        xl0 xl0VarL = xl0.f;
        s2 s2Var = this.b.a;
        SSLSocketFactory sSLSocketFactory = s2Var.c;
        if (sSLSocketFactory == null) {
            List list = s2Var.j;
            xl0 xl0Var = xl0.i;
            boolean zContains = list.contains(xl0Var);
            Socket socket = this.c;
            if (!zContains) {
                this.d = socket;
                this.f = xl0VarL;
                return;
            } else {
                this.d = socket;
                this.f = xl0Var;
                l();
                return;
            }
        }
        SSLSocket sSLSocket = null;
        String strF = null;
        try {
            sSLSocketFactory.getClass();
            Socket socket2 = this.c;
            d20 d20Var = s2Var.i;
            int i = 1;
            Socket socketCreateSocket = sSLSocketFactory.createSocket(socket2, d20Var.d, d20Var.e, true);
            socketCreateSocket.getClass();
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                hi hiVarA = iiVar.a(sSLSocket2);
                if (hiVarA.b) {
                    ch0 ch0Var = ch0.a;
                    ch0.a.d(sSLSocket2, s2Var.i.d, s2Var.j);
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                session.getClass();
                p00 p00VarQ = ym.q(session);
                HostnameVerifier hostnameVerifier = s2Var.d;
                hostnameVerifier.getClass();
                boolean zVerify = hostnameVerifier.verify(s2Var.i.d, session);
                int i2 = 0;
                if (!zVerify) {
                    List listA = p00VarQ.a();
                    if (listA.isEmpty()) {
                        throw new SSLPeerUnverifiedException("Hostname " + s2Var.i.d + " not verified (no certificates)");
                    }
                    Object obj = listA.get(0);
                    obj.getClass();
                    X509Certificate x509Certificate = (X509Certificate) obj;
                    StringBuilder sb = new StringBuilder("\n              |Hostname ");
                    sb.append(s2Var.i.d);
                    sb.append(" not verified:\n              |    certificate: ");
                    yc ycVar = yc.c;
                    sb.append(jc1.X(x509Certificate));
                    sb.append("\n              |    DN: ");
                    sb.append(x509Certificate.getSubjectDN().getName());
                    sb.append("\n              |    subjectAltNames: ");
                    sb.append(ig.C0(re0.a(x509Certificate, 7), re0.a(x509Certificate, 2)));
                    sb.append("\n              ");
                    throw new SSLPeerUnverifiedException(qw0.Y(sb.toString()));
                }
                yc ycVar2 = s2Var.e;
                ycVar2.getClass();
                this.e = new p00(p00VarQ.a, p00VarQ.b, p00VarQ.c, new i30(ycVar2, p00VarQ, s2Var, i));
                s2Var.i.d.getClass();
                Iterator it = ycVar2.a.iterator();
                if (it.hasNext()) {
                    gg0.n(it.next());
                    throw null;
                }
                if (hiVarA.b) {
                    ch0 ch0Var2 = ch0.a;
                    strF = ch0.a.f(sSLSocket2);
                }
                this.d = sSLSocket2;
                Logger logger = ue0.a;
                kv0 kv0Var = new kv0(sSLSocket2);
                InputStream inputStream = sSLSocket2.getInputStream();
                inputStream.getClass();
                this.h = new un0(new t8(kv0Var, i2, new t8(inputStream, i, kv0Var)));
                kv0 kv0Var2 = new kv0(sSLSocket2);
                OutputStream outputStream = sSLSocket2.getOutputStream();
                outputStream.getClass();
                this.i = new tn0(new s8(kv0Var2, new s8(outputStream, kv0Var2)));
                if (strF != null) {
                    xl0VarL = sn0.l(strF);
                }
                this.f = xl0VarL;
                ch0 ch0Var3 = ch0.a;
                ch0.a.a(sSLSocket2);
                if (this.f == xl0.h) {
                    l();
                }
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    ch0 ch0Var4 = ch0.a;
                    ch0.a.a(sSLSocket);
                }
                if (sSLSocket != null) {
                    j31.e(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h(defpackage.s2 r9, java.util.List r10) {
        /*
            r8 = this;
            d20 r0 = r9.i
            byte[] r1 = defpackage.j31.a
            java.util.ArrayList r1 = r8.p
            int r1 = r1.size()
            int r2 = r8.o
            r3 = 0
            if (r1 >= r2) goto Ld6
            boolean r1 = r8.j
            if (r1 == 0) goto L15
            goto Ld6
        L15:
            xq0 r1 = r8.b
            s2 r2 = r1.a
            s2 r4 = r1.a
            boolean r2 = r2.a(r9)
            if (r2 != 0) goto L23
            goto Ld6
        L23:
            java.lang.String r2 = r0.d
            java.lang.String r5 = r0.d
            d20 r6 = r4.i
            java.lang.String r6 = r6.d
            boolean r2 = defpackage.a40.a(r2, r6)
            if (r2 == 0) goto L33
            goto Lcb
        L33:
            s10 r2 = r8.g
            if (r2 != 0) goto L39
            goto Ld6
        L39:
            if (r10 == 0) goto Ld6
            boolean r2 = r10.isEmpty()
            if (r2 == 0) goto L43
            goto Ld6
        L43:
            java.util.Iterator r10 = r10.iterator()
        L47:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto Ld6
            java.lang.Object r2 = r10.next()
            xq0 r2 = (defpackage.xq0) r2
            java.net.Proxy r6 = r2.b
            java.net.Proxy$Type r6 = r6.type()
            java.net.Proxy$Type r7 = java.net.Proxy.Type.DIRECT
            if (r6 != r7) goto L47
            java.net.Proxy r6 = r1.b
            java.net.Proxy$Type r6 = r6.type()
            if (r6 != r7) goto L47
            java.net.InetSocketAddress r6 = r1.c
            java.net.InetSocketAddress r2 = r2.c
            boolean r2 = defpackage.a40.a(r6, r2)
            if (r2 == 0) goto L47
            javax.net.ssl.HostnameVerifier r10 = r9.d
            re0 r1 = defpackage.re0.a
            if (r10 == r1) goto L76
            goto Ld6
        L76:
            byte[] r10 = defpackage.j31.a
            d20 r10 = r4.i
            int r0 = r0.e
            int r1 = r10.e
            if (r0 == r1) goto L81
            goto Ld6
        L81:
            java.lang.String r10 = r10.d
            boolean r10 = defpackage.a40.a(r5, r10)
            if (r10 == 0) goto L8a
            goto Lab
        L8a:
            boolean r10 = r8.k
            if (r10 != 0) goto Ld6
            p00 r10 = r8.e
            if (r10 == 0) goto Ld6
            java.util.List r10 = r10.a()
            boolean r0 = r10.isEmpty()
            if (r0 != 0) goto Ld6
            java.lang.Object r10 = r10.get(r3)
            r10.getClass()
            java.security.cert.X509Certificate r10 = (java.security.cert.X509Certificate) r10
            boolean r10 = defpackage.re0.c(r5, r10)
            if (r10 == 0) goto Ld6
        Lab:
            yc r9 = r9.e     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ld6
            r9.getClass()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ld6
            p00 r8 = r8.e     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ld6
            r8.getClass()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ld6
            java.util.List r8 = r8.a()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ld6
            r5.getClass()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ld6
            r8.getClass()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ld6
            java.util.Set r8 = r9.a     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ld6
            java.util.Iterator r8 = r8.iterator()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ld6
            boolean r9 = r8.hasNext()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ld6
            if (r9 != 0) goto Lcd
        Lcb:
            r8 = 1
            return r8
        Lcd:
            java.lang.Object r8 = r8.next()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ld6
            defpackage.gg0.n(r8)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ld6
            r8 = 0
            throw r8     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Ld6
        Ld6:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zn0.h(s2, java.util.List):boolean");
    }

    public final boolean i(boolean z) throws SocketException {
        long j;
        byte[] bArr = j31.a;
        long jNanoTime = System.nanoTime();
        Socket socket = this.c;
        socket.getClass();
        Socket socket2 = this.d;
        socket2.getClass();
        this.h.getClass();
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        s10 s10Var = this.g;
        if (s10Var != null) {
            synchronized (s10Var) {
                if (s10Var.i) {
                    return false;
                }
                if (s10Var.q < s10Var.p) {
                    if (jNanoTime >= s10Var.r) {
                        return false;
                    }
                }
                return true;
            }
        }
        synchronized (this) {
            j = jNanoTime - this.q;
        }
        if (j < 10000000000L || !z) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                return !r4.e();
            } finally {
                socket2.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final ru j(te0 te0Var, bo0 bo0Var) throws SocketException {
        te0Var.getClass();
        int i = bo0Var.g;
        Socket socket = this.d;
        socket.getClass();
        un0 un0Var = this.h;
        un0Var.getClass();
        tn0 tn0Var = this.i;
        tn0Var.getClass();
        s10 s10Var = this.g;
        if (s10Var != null) {
            return new t10(te0Var, this, bo0Var, s10Var);
        }
        socket.setSoTimeout(i);
        un0Var.d.a().g(i);
        tn0Var.d.a().g(bo0Var.h);
        return new h10(te0Var, this, un0Var, tn0Var);
    }

    public final synchronized void k() {
        this.j = true;
    }

    public final void l() throws SocketException {
        Socket socket = this.d;
        socket.getClass();
        un0 un0Var = this.h;
        un0Var.getClass();
        tn0 tn0Var = this.i;
        tn0Var.getClass();
        socket.setSoTimeout(0);
        qy0 qy0Var = qy0.h;
        l5 l5Var = new l5(qy0Var);
        String str = this.b.a.i.d;
        str.getClass();
        l5Var.c = socket;
        l5Var.d = j31.g + ' ' + str;
        l5Var.e = un0Var;
        l5Var.f = tn0Var;
        l5Var.g = this;
        s10 s10Var = new s10(l5Var);
        this.g = s10Var;
        rs0 rs0Var = s10.C;
        this.o = (rs0Var.a & 16) != 0 ? rs0Var.b[4] : Integer.MAX_VALUE;
        a20 a20Var = s10Var.z;
        synchronized (a20Var) {
            try {
                if (a20Var.g) {
                    throw new IOException("closed");
                }
                Logger logger = a20.i;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(j31.h(">> CONNECTION " + i10.a.c(), new Object[0]));
                }
                a20Var.d.v(i10.a);
                a20Var.d.flush();
            } finally {
            }
        }
        a20 a20Var2 = s10Var.z;
        rs0 rs0Var2 = s10Var.s;
        synchronized (a20Var2) {
            try {
                rs0Var2.getClass();
                if (a20Var2.g) {
                    throw new IOException("closed");
                }
                a20Var2.j(0, Integer.bitCount(rs0Var2.a) * 6, 4, 0);
                int i = 0;
                while (i < 10) {
                    boolean z = true;
                    if (((1 << i) & rs0Var2.a) == 0) {
                        z = false;
                    }
                    if (z) {
                        a20Var2.d.writeShort(i != 4 ? i != 7 ? i : 4 : 3);
                        a20Var2.d.writeInt(rs0Var2.b[i]);
                    }
                    i++;
                }
                a20Var2.d.flush();
            } finally {
            }
        }
        if (s10Var.s.a() != 65535) {
            s10Var.z.B(0, r9 - 65535);
        }
        qy0Var.e().c(new q10(s10Var.f, s10Var.A, 2), 0L);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        xq0 xq0Var = this.b;
        sb.append(xq0Var.a.i.d);
        sb.append(':');
        sb.append(xq0Var.a.i.e);
        sb.append(", proxy=");
        sb.append(xq0Var.b);
        sb.append(" hostAddress=");
        sb.append(xq0Var.c);
        sb.append(" cipherSuite=");
        p00 p00Var = this.e;
        sb.append(p00Var != null ? p00Var.b : "none");
        sb.append(" protocol=");
        sb.append(this.f);
        sb.append('}');
        return sb.toString();
    }
}
