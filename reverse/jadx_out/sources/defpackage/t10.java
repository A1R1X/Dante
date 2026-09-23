package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class t10 implements ru {
    public static final List g = j31.k("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    public static final List h = j31.k("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    public final zn0 a;
    public final bo0 b;
    public final s10 c;
    public volatile z10 d;
    public final xl0 e;
    public volatile boolean f;

    public t10(te0 te0Var, zn0 zn0Var, bo0 bo0Var, s10 s10Var) {
        te0Var.getClass();
        s10Var.getClass();
        this.a = zn0Var;
        this.b = bo0Var;
        this.c = s10Var;
        List list = te0Var.v;
        xl0 xl0Var = xl0.i;
        this.e = list.contains(xl0Var) ? xl0Var : xl0.h;
    }

    @Override // defpackage.ru
    public final void a(l5 l5Var) throws IOException {
        int i;
        z10 z10Var;
        boolean z;
        if (this.d != null) {
            return;
        }
        boolean z2 = ((r5) l5Var.e) != null;
        t00 t00Var = (t00) l5Var.d;
        ArrayList arrayList = new ArrayList(t00Var.size() + 4);
        arrayList.add(new r00(r00.f, (String) l5Var.c));
        rb rbVar = r00.g;
        d20 d20Var = (d20) l5Var.b;
        d20Var.getClass();
        String strB = d20Var.b();
        String strD = d20Var.d();
        if (strD != null) {
            strB = strB + '?' + strD;
        }
        arrayList.add(new r00(rbVar, strB));
        String strA = t00Var.a("Host");
        if (strA != null) {
            arrayList.add(new r00(r00.i, strA));
        }
        arrayList.add(new r00(r00.h, d20Var.a));
        int size = t00Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            String strB2 = t00Var.b(i2);
            Locale locale = Locale.US;
            String strJ = gg0.j(locale, strB2, locale);
            if (!g.contains(strJ) || (strJ.equals("te") && a40.a(t00Var.d(i2), "trailers"))) {
                arrayList.add(new r00(strJ, t00Var.d(i2)));
            }
        }
        s10 s10Var = this.c;
        s10Var.getClass();
        boolean z3 = !z2;
        synchronized (s10Var.z) {
            synchronized (s10Var) {
                try {
                    if (s10Var.h > 1073741823) {
                        s10Var.l(8);
                    }
                    if (s10Var.i) {
                        throw new fi();
                    }
                    i = s10Var.h;
                    s10Var.h = i + 2;
                    z10Var = new z10(i, s10Var, z3, false, null);
                    z = !z2 || s10Var.w >= s10Var.x || z10Var.e >= z10Var.f;
                    if (z10Var.h()) {
                        s10Var.e.put(Integer.valueOf(i), z10Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            s10Var.z.p(z3, i, arrayList);
        }
        if (z) {
            s10Var.z.flush();
        }
        this.d = z10Var;
        boolean z4 = this.f;
        z10 z10Var2 = this.d;
        if (z4) {
            z10Var2.getClass();
            z10Var2.e(9);
            s7.x("Canceled");
        } else {
            z10Var2.getClass();
            z10Var2.k.g(this.b.g);
            z10 z10Var3 = this.d;
            z10Var3.getClass();
            z10Var3.l.g(this.b.h);
        }
    }

    @Override // defpackage.ru
    public final nv0 b(lq0 lq0Var) {
        z10 z10Var = this.d;
        z10Var.getClass();
        return z10Var.i;
    }

    @Override // defpackage.ru
    public final void c() {
        z10 z10Var = this.d;
        z10Var.getClass();
        z10Var.f().close();
    }

    @Override // defpackage.ru
    public final void cancel() {
        this.f = true;
        z10 z10Var = this.d;
        if (z10Var != null) {
            z10Var.e(9);
        }
    }

    @Override // defpackage.ru
    public final void d() {
        this.c.flush();
    }

    @Override // defpackage.ru
    public final long e(lq0 lq0Var) {
        if (b20.a(lq0Var)) {
            return j31.j(lq0Var);
        }
        return 0L;
    }

    @Override // defpackage.ru
    public final cv0 f(l5 l5Var, long j) {
        z10 z10Var = this.d;
        z10Var.getClass();
        return z10Var.f();
    }

    @Override // defpackage.ru
    public final kq0 g(boolean z) throws NumberFormatException, IOException {
        t00 t00Var;
        z10 z10Var = this.d;
        if (z10Var == null) {
            s7.x("stream wasn't created");
            return null;
        }
        synchronized (z10Var) {
            z10Var.k.h();
            while (z10Var.g.isEmpty() && z10Var.m == 0) {
                try {
                    try {
                        z10Var.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    z10Var.k.k();
                    throw th;
                }
            }
            z10Var.k.k();
            if (z10Var.g.isEmpty()) {
                IOException iOException = z10Var.n;
                if (iOException != null) {
                    throw iOException;
                }
                int i = z10Var.m;
                if (i != 0) {
                    throw new lw0(i);
                }
                throw null;
            }
            Object objRemoveFirst = z10Var.g.removeFirst();
            objRemoveFirst.getClass();
            t00Var = (t00) objRemoveFirst;
        }
        xl0 xl0Var = this.e;
        xl0Var.getClass();
        ArrayList arrayList = new ArrayList(20);
        int size = t00Var.size();
        r5 r5VarH = null;
        for (int i2 = 0; i2 < size; i2++) {
            String strB = t00Var.b(i2);
            String strD = t00Var.d(i2);
            if (a40.a(strB, ":status")) {
                r5VarH = sn0.H("HTTP/1.1 " + strD);
            } else if (!h.contains(strB)) {
                strB.getClass();
                strD.getClass();
                arrayList.add(strB);
                arrayList.add(pw0.L0(strD).toString());
            }
        }
        if (r5VarH == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        kq0 kq0Var = new kq0();
        kq0Var.b = xl0Var;
        kq0Var.c = r5VarH.b;
        kq0Var.d = (String) r5VarH.d;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        s00 s00Var = new s00();
        og.j0(s00Var.a, strArr);
        kq0Var.f = s00Var;
        if (z && kq0Var.c == 100) {
            return null;
        }
        return kq0Var;
    }

    @Override // defpackage.ru
    public final zn0 h() {
        return this.a;
    }
}
