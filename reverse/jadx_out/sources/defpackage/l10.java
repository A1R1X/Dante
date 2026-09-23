package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class l10 extends my0 {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l10(String str, Object obj, Object obj2, int i) {
        super(true, str);
        this.e = i;
        this.f = obj;
        this.g = obj2;
    }

    @Override // defpackage.my0
    public final long a() {
        long jA;
        z10[] z10VarArr;
        switch (this.e) {
            case 0:
                s10 s10Var = (s10) this.f;
                s10Var.d.a(s10Var, (rs0) ((c31) this.g).e);
                return -1L;
            case 1:
                try {
                    ((s10) this.f).d.b((z10) this.g);
                } catch (IOException e) {
                    ch0 ch0Var = ch0.a;
                    ch0 ch0Var2 = ch0.a;
                    String str = "Http2Connection.Listener failure for " + ((s10) this.f).f;
                    ch0Var2.getClass();
                    ch0.i(str, 4, e);
                    try {
                        ((z10) this.g).c(2, e);
                    } catch (IOException unused) {
                    }
                }
                return -1L;
            default:
                n10 n10Var = (n10) this.f;
                rs0 rs0Var = (rs0) this.g;
                int i = 0;
                c31 c31Var = new c31(false);
                s10 s10Var2 = n10Var.e;
                synchronized (s10Var2.z) {
                    synchronized (s10Var2) {
                        try {
                            rs0 rs0Var2 = s10Var2.t;
                            rs0 rs0Var3 = new rs0();
                            rs0Var2.getClass();
                            for (int i2 = 0; i2 < 10; i2++) {
                                if (((1 << i2) & rs0Var2.a) != 0) {
                                    rs0Var3.b(i2, rs0Var2.b[i2]);
                                }
                            }
                            for (int i3 = 0; i3 < 10; i3++) {
                                if (((1 << i3) & rs0Var.a) != 0) {
                                    rs0Var3.b(i3, rs0Var.b[i3]);
                                }
                            }
                            c31Var.e = rs0Var3;
                            jA = rs0Var3.a() - rs0Var2.a();
                            z10VarArr = (jA == 0 || s10Var2.e.isEmpty()) ? null : (z10[]) s10Var2.e.values().toArray(new z10[0]);
                            rs0 rs0Var4 = (rs0) c31Var.e;
                            rs0Var4.getClass();
                            s10Var2.t = rs0Var4;
                            s10Var2.m.c(new l10(s10Var2.f + " onSettings", s10Var2, c31Var, i), 0L);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    try {
                        s10Var2.z.e((rs0) c31Var.e);
                    } catch (IOException e2) {
                        s10Var2.e(2, 2, e2);
                    }
                }
                if (z10VarArr != null) {
                    int length = z10VarArr.length;
                    while (i < length) {
                        z10 z10Var = z10VarArr[i];
                        synchronized (z10Var) {
                            z10Var.f += jA;
                            if (jA > 0) {
                                z10Var.notifyAll();
                            }
                        }
                        i++;
                    }
                }
                return -1L;
        }
    }
}
