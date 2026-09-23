package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class qu {
    public final xn0 a;
    public final su b;
    public final ru c;
    public boolean d;
    public final zn0 e;

    public qu(xn0 xn0Var, su suVar, ru ruVar) {
        suVar.getClass();
        this.a = xn0Var;
        this.b = suVar;
        this.c = ruVar;
        this.e = ruVar.h();
    }

    public final IOException a(boolean z, boolean z2, IOException iOException) {
        if (iOException != null) {
            c(iOException);
        }
        return this.a.g(this, z2, z, iOException);
    }

    public final kq0 b(boolean z) throws IOException {
        try {
            kq0 kq0VarG = this.c.g(z);
            if (kq0VarG == null) {
                return kq0VarG;
            }
            kq0VarG.m = this;
            return kq0VarG;
        } catch (IOException e) {
            c(e);
            throw e;
        }
    }

    public final void c(IOException iOException) {
        this.d = true;
        this.b.b(iOException);
        zn0 zn0VarH = this.c.h();
        xn0 xn0Var = this.a;
        synchronized (zn0VarH) {
            try {
                if (!(iOException instanceof lw0)) {
                    if (!(zn0VarH.g != null) || (iOException instanceof fi)) {
                        zn0VarH.j = true;
                        if (zn0VarH.m == 0) {
                            zn0.d(xn0Var.d, zn0VarH.b, iOException);
                            zn0VarH.l++;
                        }
                    }
                } else if (((lw0) iOException).d == 8) {
                    int i = zn0VarH.n + 1;
                    zn0VarH.n = i;
                    if (i > 1) {
                        zn0VarH.j = true;
                        zn0VarH.l++;
                    }
                } else if (((lw0) iOException).d != 9 || !xn0Var.p) {
                    zn0VarH.j = true;
                    zn0VarH.l++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
