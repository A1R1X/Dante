package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class h10 implements ru {
    public final te0 a;
    public final zn0 b;
    public final pb c;
    public final ob d;
    public int e;
    public final zd f;
    public t00 g;

    public h10(te0 te0Var, zn0 zn0Var, un0 un0Var, tn0 tn0Var) {
        un0Var.getClass();
        tn0Var.getClass();
        this.a = te0Var;
        this.b = zn0Var;
        this.c = un0Var;
        this.d = tn0Var;
        this.f = new zd(un0Var);
    }

    @Override // defpackage.ru
    public final void a(l5 l5Var) {
        Proxy.Type type = this.b.b.b.type();
        type.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((String) l5Var.c);
        sb.append(' ');
        d20 d20Var = (d20) l5Var.b;
        if (d20Var.i || type != Proxy.Type.HTTP) {
            String strB = d20Var.b();
            String strD = d20Var.d();
            if (strD != null) {
                strB = strB + '?' + strD;
            }
            sb.append(strB);
        } else {
            sb.append(d20Var);
        }
        sb.append(" HTTP/1.1");
        j((t00) l5Var.d, sb.toString());
    }

    @Override // defpackage.ru
    public final nv0 b(lq0 lq0Var) {
        if (!b20.a(lq0Var)) {
            return i(0L);
        }
        if ("chunked".equalsIgnoreCase(lq0.e(lq0Var, "Transfer-Encoding"))) {
            d20 d20Var = (d20) lq0Var.d.b;
            if (this.e == 4) {
                this.e = 5;
                return new d10(this, d20Var);
            }
            s7.v("state: ", this.e);
            return null;
        }
        long j = j31.j(lq0Var);
        if (j != -1) {
            return i(j);
        }
        if (this.e != 4) {
            s7.v("state: ", this.e);
            return null;
        }
        this.e = 5;
        this.b.k();
        return new g10(this);
    }

    @Override // defpackage.ru
    public final void c() {
        this.d.flush();
    }

    @Override // defpackage.ru
    public final void cancel() throws IOException {
        Socket socket = this.b.c;
        if (socket != null) {
            j31.e(socket);
        }
    }

    @Override // defpackage.ru
    public final void d() {
        this.d.flush();
    }

    @Override // defpackage.ru
    public final long e(lq0 lq0Var) {
        if (!b20.a(lq0Var)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(lq0.e(lq0Var, "Transfer-Encoding"))) {
            return -1L;
        }
        return j31.j(lq0Var);
    }

    @Override // defpackage.ru
    public final cv0 f(l5 l5Var, long j) {
        if ("chunked".equalsIgnoreCase(((t00) l5Var.d).a("Transfer-Encoding"))) {
            if (this.e == 1) {
                this.e = 2;
                return new c10(this);
            }
            s7.v("state: ", this.e);
            return null;
        }
        if (j == -1) {
            s7.q("Cannot stream a request body without chunked encoding or a known content length!");
            return null;
        }
        if (this.e == 1) {
            this.e = 2;
            return new f10(this);
        }
        s7.v("state: ", this.e);
        return null;
    }

    @Override // defpackage.ru
    public final kq0 g(boolean z) {
        zd zdVar = this.f;
        int i = this.e;
        c20 c20Var = null;
        if (i != 1 && i != 2 && i != 3) {
            s7.v("state: ", this.e);
            return null;
        }
        try {
            String strM = ((pb) zdVar.c).m(zdVar.b);
            zdVar.b -= strM.length();
            r5 r5VarH = sn0.H(strM);
            int i2 = r5VarH.b;
            kq0 kq0Var = new kq0();
            kq0Var.b = (xl0) r5VarH.c;
            kq0Var.c = i2;
            kq0Var.d = (String) r5VarH.d;
            kq0Var.f = zdVar.f().c();
            if (z && i2 == 100) {
                return null;
            }
            if (i2 == 100) {
                this.e = 3;
                return kq0Var;
            }
            if (102 > i2 || i2 >= 200) {
                this.e = 4;
                return kq0Var;
            }
            this.e = 3;
            return kq0Var;
        } catch (EOFException e) {
            d20 d20Var = this.b.b.a.i;
            d20Var.getClass();
            try {
                c20 c20Var2 = new c20();
                c20Var2.c(d20Var, "/...");
                c20Var = c20Var2;
            } catch (IllegalArgumentException unused) {
            }
            c20Var.getClass();
            c20Var.b = gq.h("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 251);
            c20Var.c = gq.h("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 251);
            throw new IOException("unexpected end of stream on ".concat(c20Var.a().h), e);
        }
    }

    @Override // defpackage.ru
    public final zn0 h() {
        return this.b;
    }

    public final e10 i(long j) {
        if (this.e == 4) {
            this.e = 5;
            return new e10(this, j);
        }
        s7.v("state: ", this.e);
        return null;
    }

    public final void j(t00 t00Var, String str) {
        if (this.e != 0) {
            s7.v("state: ", this.e);
            return;
        }
        ob obVar = this.d;
        obVar.t(str).t("\r\n");
        int size = t00Var.size();
        for (int i = 0; i < size; i++) {
            obVar.t(t00Var.b(i)).t(": ").t(t00Var.d(i)).t("\r\n");
        }
        obVar.t("\r\n");
        this.e = 1;
    }
}
