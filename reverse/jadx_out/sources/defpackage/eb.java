package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class eb implements y30 {
    public final /* synthetic */ int a = 1;
    public final Object b;

    public eb(vs vsVar) {
        vsVar.getClass();
        this.b = vsVar;
    }

    public static int d(lq0 lq0Var, int i) throws NumberFormatException {
        String strE = lq0.e(lq0Var, "Retry-After");
        if (strE == null) {
            return i;
        }
        Pattern patternCompile = Pattern.compile("\\d+");
        patternCompile.getClass();
        if (!patternCompile.matcher(strE).matches()) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strE);
        numValueOf.getClass();
        return numValueOf.intValue();
    }

    @Override // defpackage.y30
    public final lq0 a(bo0 bo0Var) {
        oq0 oq0Var;
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        yc ycVar;
        switch (this.a) {
            case 0:
                vs vsVar = (vs) this.b;
                l5 l5Var = bo0Var.e;
                yh yhVarE = l5Var.e();
                d20 d20Var = (d20) l5Var.b;
                t00 t00Var = (t00) l5Var.d;
                r5 r5Var = (r5) l5Var.e;
                if (r5Var != null) {
                    pb0 pb0Var = (pb0) r5Var.c;
                    if (pb0Var != null) {
                        yhVarE.d("Content-Type", pb0Var.a);
                    }
                    long j = r5Var.b;
                    if (j != -1) {
                        yhVarE.d("Content-Length", String.valueOf(j));
                        ((s00) yhVarE.d).c("Transfer-Encoding");
                    } else {
                        yhVarE.d("Transfer-Encoding", "chunked");
                        ((s00) yhVarE.d).c("Content-Length");
                    }
                }
                boolean z = false;
                if (t00Var.a("Host") == null) {
                    yhVarE.d("Host", j31.v(d20Var, false));
                }
                if (t00Var.a("Connection") == null) {
                    yhVarE.d("Connection", "Keep-Alive");
                }
                if (t00Var.a("Accept-Encoding") == null && t00Var.a("Range") == null) {
                    yhVarE.d("Accept-Encoding", "gzip");
                    z = true;
                }
                vsVar.getClass();
                d20Var.getClass();
                if (t00Var.a("User-Agent") == null) {
                    yhVarE.d("User-Agent", "okhttp/4.12.0");
                }
                lq0 lq0VarB = bo0Var.b(yhVarE.b());
                t00 t00Var2 = lq0VarB.i;
                b20.b(vsVar, d20Var, t00Var2);
                kq0 kq0VarJ = lq0VarB.j();
                kq0VarJ.a = l5Var;
                if (z && "gzip".equalsIgnoreCase(lq0.e(lq0VarB, "Content-Encoding")) && b20.a(lq0VarB) && (oq0Var = lq0VarB.j) != null) {
                    j00 j00Var = new j00(oq0Var.j());
                    s00 s00VarC = t00Var2.c();
                    s00VarC.c("Content-Encoding");
                    s00VarC.c("Content-Length");
                    kq0VarJ.f = s00VarC.b().c();
                    kq0VarJ.g = new co0(lq0.e(lq0VarB, "Content-Type"), -1L, new un0(j00Var));
                }
                return kq0VarJ.a();
            default:
                l5 l5Var2 = bo0Var.e;
                xn0 xn0Var = bo0Var.a;
                List listD0 = au.d;
                lq0 lq0Var = null;
                int i = 0;
                l5 l5VarB = l5Var2;
                while (true) {
                    boolean z2 = true;
                    while (xn0Var.l == null) {
                        synchronized (xn0Var) {
                            try {
                                if (xn0Var.n) {
                                    throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                                }
                                if (xn0Var.m) {
                                    throw new IllegalStateException("Check failed.");
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (z2) {
                            ao0 ao0Var = xn0Var.f;
                            d20 d20Var2 = (d20) l5VarB.b;
                            te0 te0Var = xn0Var.d;
                            if (d20Var2.i) {
                                SSLSocketFactory sSLSocketFactory2 = te0Var.s;
                                if (sSLSocketFactory2 == null) {
                                    s7.q("CLEARTEXT-only client");
                                    return null;
                                }
                                HostnameVerifier hostnameVerifier2 = te0Var.w;
                                ycVar = te0Var.x;
                                sSLSocketFactory = sSLSocketFactory2;
                                hostnameVerifier = hostnameVerifier2;
                            } else {
                                sSLSocketFactory = null;
                                hostnameVerifier = null;
                                ycVar = null;
                            }
                            xn0Var.j = new su(ao0Var, new s2(d20Var2.d, d20Var2.e, te0Var.n, te0Var.r, sSLSocketFactory, hostnameVerifier, ycVar, te0Var.q, te0Var.o, te0Var.v, te0Var.u, te0Var.p), xn0Var);
                        }
                        try {
                            if (xn0Var.p) {
                                throw new IOException("Canceled");
                            }
                            try {
                                try {
                                    lq0 lq0VarB2 = bo0Var.b(l5VarB);
                                    if (lq0Var != null) {
                                        kq0 kq0VarJ2 = lq0VarB2.j();
                                        kq0 kq0VarJ3 = lq0Var.j();
                                        kq0VarJ3.g = null;
                                        lq0 lq0VarA = kq0VarJ3.a();
                                        if (lq0VarA.j != null) {
                                            throw new IllegalArgumentException("priorResponse.body != null");
                                        }
                                        kq0VarJ2.j = lq0VarA;
                                        lq0VarB2 = kq0VarJ2.a();
                                    }
                                    lq0Var = lq0VarB2;
                                    l5VarB = b(lq0Var, xn0Var.l);
                                    if (l5VarB == null) {
                                        xn0Var.e(false);
                                        return lq0Var;
                                    }
                                    oq0 oq0Var2 = lq0Var.j;
                                    if (oq0Var2 != null) {
                                        j31.d(oq0Var2);
                                    }
                                    i++;
                                    if (i > 20) {
                                        throw new ProtocolException("Too many follow-up requests: " + i);
                                    }
                                    xn0Var.e(true);
                                } catch (yq0 e) {
                                    boolean zC = c(e.e, xn0Var, l5VarB, false);
                                    IOException iOException = e.d;
                                    if (!zC) {
                                        iOException.getClass();
                                        Iterator it = listD0.iterator();
                                        while (it.hasNext()) {
                                            wa.b(iOException, (Exception) it.next());
                                        }
                                        throw iOException;
                                    }
                                    listD0 = ig.D0(listD0, iOException);
                                    xn0Var.e(true);
                                    z2 = false;
                                }
                            } catch (IOException e2) {
                                if (!c(e2, xn0Var, l5VarB, !(e2 instanceof fi))) {
                                    Iterator it2 = listD0.iterator();
                                    while (it2.hasNext()) {
                                        wa.b(e2, (Exception) it2.next());
                                    }
                                    throw e2;
                                }
                                listD0 = ig.D0(listD0, e2);
                                xn0Var.e(true);
                                z2 = false;
                            }
                        } catch (Throwable th2) {
                            xn0Var.e(true);
                            throw th2;
                        }
                    }
                    s7.q("Check failed.");
                    return null;
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.l5 b(defpackage.lq0 r11, defpackage.qu r12) throws java.net.ProtocolException {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb.b(lq0, qu):l5");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean c(java.io.IOException r3, defpackage.xn0 r4, defpackage.l5 r5, boolean r6) {
        /*
            r2 = this;
            java.lang.Object r2 = r2.b
            te0 r2 = (defpackage.te0) r2
            boolean r2 = r2.i
            r5 = 0
            if (r2 != 0) goto Lb
            goto L9d
        Lb:
            if (r6 == 0) goto L12
            boolean r2 = r3 instanceof java.io.FileNotFoundException
            if (r2 == 0) goto L12
            return r5
        L12:
            boolean r2 = r3 instanceof java.net.ProtocolException
            if (r2 == 0) goto L17
            return r5
        L17:
            boolean r2 = r3 instanceof java.io.InterruptedIOException
            if (r2 == 0) goto L22
            boolean r2 = r3 instanceof java.net.SocketTimeoutException
            if (r2 == 0) goto L9d
            if (r6 != 0) goto L9d
            goto L35
        L22:
            boolean r2 = r3 instanceof javax.net.ssl.SSLHandshakeException
            if (r2 == 0) goto L30
            java.lang.Throwable r2 = r3.getCause()
            boolean r2 = r2 instanceof java.security.cert.CertificateException
            if (r2 == 0) goto L30
            goto L9d
        L30:
            boolean r2 = r3 instanceof javax.net.ssl.SSLPeerUnverifiedException
            if (r2 == 0) goto L35
            return r5
        L35:
            su r2 = r4.j
            r2.getClass()
            int r3 = r2.f
            r4 = 1
            if (r3 != 0) goto L49
            int r6 = r2.g
            if (r6 != 0) goto L49
            int r6 = r2.h
            if (r6 != 0) goto L49
            r2 = r5
            goto L9b
        L49:
            xq0 r6 = r2.i
            if (r6 == 0) goto L4e
            goto L96
        L4e:
            r6 = 0
            if (r3 > r4) goto L81
            int r3 = r2.g
            if (r3 > r4) goto L81
            int r3 = r2.h
            if (r3 <= 0) goto L5a
            goto L81
        L5a:
            xn0 r3 = r2.c
            zn0 r3 = r3.k
            if (r3 != 0) goto L61
            goto L81
        L61:
            monitor-enter(r3)
            int r0 = r3.l     // Catch: java.lang.Throwable -> L7e
            if (r0 == 0) goto L68
            monitor-exit(r3)
            goto L81
        L68:
            xq0 r0 = r3.b     // Catch: java.lang.Throwable -> L7e
            s2 r0 = r0.a     // Catch: java.lang.Throwable -> L7e
            d20 r0 = r0.i     // Catch: java.lang.Throwable -> L7e
            s2 r1 = r2.b     // Catch: java.lang.Throwable -> L7e
            d20 r1 = r1.i     // Catch: java.lang.Throwable -> L7e
            boolean r0 = defpackage.j31.a(r0, r1)     // Catch: java.lang.Throwable -> L7e
            if (r0 != 0) goto L7a
            monitor-exit(r3)
            goto L81
        L7a:
            xq0 r6 = r3.b     // Catch: java.lang.Throwable -> L7e
            monitor-exit(r3)
            goto L81
        L7e:
            r2 = move-exception
            monitor-exit(r3)
            throw r2
        L81:
            if (r6 == 0) goto L87
            r2.i = r6
        L85:
            r2 = r4
            goto L9b
        L87:
            ir r3 = r2.d
            if (r3 == 0) goto L92
            boolean r3 = r3.f()
            if (r3 != r4) goto L92
            goto L96
        L92:
            r2 r2 = r2.e
            if (r2 != 0) goto L97
        L96:
            goto L85
        L97:
            boolean r2 = r2.j()
        L9b:
            if (r2 != 0) goto L9e
        L9d:
            return r5
        L9e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb.c(java.io.IOException, xn0, l5, boolean):boolean");
    }

    public eb(te0 te0Var) {
        te0Var.getClass();
        this.b = te0Var;
    }
}
