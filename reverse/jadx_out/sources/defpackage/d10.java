package defpackage;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class d10 extends b10 {
    public final d20 g;
    public long h;
    public boolean i;
    public final /* synthetic */ h10 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d10(h10 h10Var, d20 d20Var) {
        super(h10Var);
        d20Var.getClass();
        this.j = h10Var;
        this.g = d20Var;
        this.h = -1L;
        this.i = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0074, code lost:
    
        if (r9.i == false) goto L25;
     */
    @Override // defpackage.b10, defpackage.nv0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long b(long r10, defpackage.hb r12) throws java.io.IOException {
        /*
            r9 = this;
            h10 r10 = r9.j
            pb r11 = r10.c
            r12.getClass()
            boolean r0 = r9.e
            r1 = 0
            if (r0 != 0) goto Lc4
            boolean r0 = r9.i
            r3 = -1
            if (r0 != 0) goto L14
            goto L76
        L14:
            long r5 = r9.h
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 == 0) goto L1e
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 != 0) goto L77
        L1e:
            java.lang.String r0 = "expected chunk size and optional extensions but was \""
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 == 0) goto L27
            r11.g()
        L27:
            long r5 = r11.w()     // Catch: java.lang.NumberFormatException -> Lb9
            r9.h = r5     // Catch: java.lang.NumberFormatException -> Lb9
            java.lang.String r11 = r11.g()     // Catch: java.lang.NumberFormatException -> Lb9
            java.lang.CharSequence r11 = defpackage.pw0.L0(r11)     // Catch: java.lang.NumberFormatException -> Lb9
            java.lang.String r11 = r11.toString()     // Catch: java.lang.NumberFormatException -> Lb9
            long r5 = r9.h     // Catch: java.lang.NumberFormatException -> Lb9
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 < 0) goto L9d
            int r5 = r11.length()     // Catch: java.lang.NumberFormatException -> Lb9
            r6 = 0
            if (r5 <= 0) goto L4e
            java.lang.String r5 = ";"
            boolean r5 = defpackage.xw0.j0(r11, r5, r6)     // Catch: java.lang.NumberFormatException -> Lb9
            if (r5 == 0) goto L9d
        L4e:
            long r7 = r9.h
            int r11 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r11 != 0) goto L72
            r9.i = r6
            zd r11 = r10.f
            t00 r11 = r11.f()
            r10.g = r11
            te0 r11 = r10.a
            r11.getClass()
            vs r11 = r11.m
            t00 r0 = r10.g
            r0.getClass()
            d20 r1 = r9.g
            defpackage.b20.b(r11, r1, r0)
            r9.e()
        L72:
            boolean r11 = r9.i
            if (r11 != 0) goto L77
        L76:
            return r3
        L77:
            long r0 = r9.h
            r5 = 8192(0x2000, double:4.0474E-320)
            long r0 = java.lang.Math.min(r5, r0)
            long r11 = super.b(r0, r12)
            int r0 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r0 == 0) goto L8d
            long r0 = r9.h
            long r0 = r0 - r11
            r9.h = r0
            return r11
        L8d:
            zn0 r10 = r10.b
            r10.k()
            java.net.ProtocolException r10 = new java.net.ProtocolException
            java.lang.String r11 = "unexpected end of stream"
            r10.<init>(r11)
            r9.e()
            throw r10
        L9d:
            java.net.ProtocolException r10 = new java.net.ProtocolException     // Catch: java.lang.NumberFormatException -> Lb9
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> Lb9
            r12.<init>(r0)     // Catch: java.lang.NumberFormatException -> Lb9
            long r0 = r9.h     // Catch: java.lang.NumberFormatException -> Lb9
            r12.append(r0)     // Catch: java.lang.NumberFormatException -> Lb9
            r12.append(r11)     // Catch: java.lang.NumberFormatException -> Lb9
            r9 = 34
            r12.append(r9)     // Catch: java.lang.NumberFormatException -> Lb9
            java.lang.String r9 = r12.toString()     // Catch: java.lang.NumberFormatException -> Lb9
            r10.<init>(r9)     // Catch: java.lang.NumberFormatException -> Lb9
            throw r10     // Catch: java.lang.NumberFormatException -> Lb9
        Lb9:
            r9 = move-exception
            java.net.ProtocolException r10 = new java.net.ProtocolException
            java.lang.String r9 = r9.getMessage()
            r10.<init>(r9)
            throw r10
        Lc4:
            java.lang.String r9 = "closed"
            defpackage.s7.q(r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d10.b(long, hb):long");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zT;
        if (this.e) {
            return;
        }
        if (this.i) {
            byte[] bArr = j31.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                zT = j31.t(this, 100);
            } catch (IOException unused) {
                zT = false;
            }
            if (!zT) {
                this.j.b.k();
                e();
            }
        }
        this.e = true;
    }
}
