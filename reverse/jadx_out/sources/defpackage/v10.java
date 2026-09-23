package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class v10 implements Closeable {
    public static final Logger g;
    public final pb d;
    public final u10 e;
    public final y00 f;

    static {
        Logger logger = Logger.getLogger(i10.class.getName());
        logger.getClass();
        g = logger;
    }

    public v10(un0 un0Var) {
        un0Var.getClass();
        this.d = un0Var;
        u10 u10Var = new u10(un0Var);
        this.e = u10Var;
        this.f = new y00(u10Var);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.d.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:151:0x022e, code lost:
    
        defpackage.s7.x(defpackage.c40.k("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: ", r13));
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0237, code lost:
    
        return r17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean e(boolean r23, defpackage.n10 r24) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 884
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v10.e(boolean, n10):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0109, code lost:
    
        if (r7 == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x010b, code lost:
    
        r9.i(defpackage.j31.b, true);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(defpackage.n10 r18, int r19, int r20, int r21) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v10.h(n10, int, int, int):void");
    }

    public final List j(int i, int i2, int i3, int i4) throws IOException {
        u10 u10Var = this.e;
        u10Var.h = i;
        u10Var.e = i;
        u10Var.i = i2;
        u10Var.f = i3;
        u10Var.g = i4;
        y00 y00Var = this.f;
        un0 un0Var = y00Var.c;
        ArrayList arrayList = y00Var.b;
        while (!un0Var.e()) {
            byte b = un0Var.readByte();
            byte[] bArr = j31.a;
            int i5 = b & 255;
            if (i5 == 128) {
                s7.x("index == 0");
                return null;
            }
            if ((b & 128) == 128) {
                int iE = y00Var.e(i5, 127);
                int i6 = iE - 1;
                if (i6 >= 0) {
                    r00[] r00VarArr = a10.a;
                    if (i6 <= r00VarArr.length - 1) {
                        arrayList.add(r00VarArr[i6]);
                    }
                }
                int length = y00Var.e + 1 + (i6 - a10.a.length);
                if (length >= 0) {
                    r00[] r00VarArr2 = y00Var.d;
                    if (length < r00VarArr2.length) {
                        r00 r00Var = r00VarArr2[length];
                        r00Var.getClass();
                        arrayList.add(r00Var);
                    }
                }
                s7.x(c40.k("Header index too large ", iE));
                return null;
            }
            if (i5 == 64) {
                r00[] r00VarArr3 = a10.a;
                rb rbVarD = y00Var.d();
                a10.a(rbVarD);
                y00Var.c(new r00(rbVarD, y00Var.d()));
            } else if ((b & 64) == 64) {
                y00Var.c(new r00(y00Var.b(y00Var.e(i5, 63) - 1), y00Var.d()));
            } else if ((b & 32) == 32) {
                int iE2 = y00Var.e(i5, 31);
                y00Var.a = iE2;
                if (iE2 < 0 || iE2 > 4096) {
                    s7.r("Invalid dynamic table size update ", y00Var.a);
                    return null;
                }
                int i7 = y00Var.g;
                if (iE2 < i7) {
                    if (iE2 == 0) {
                        r00[] r00VarArr4 = y00Var.d;
                        o8.Q(r00VarArr4, null, 0, r00VarArr4.length);
                        y00Var.e = y00Var.d.length - 1;
                        y00Var.f = 0;
                        y00Var.g = 0;
                    } else {
                        y00Var.a(i7 - iE2);
                    }
                }
            } else if (i5 == 16 || i5 == 0) {
                r00[] r00VarArr5 = a10.a;
                rb rbVarD2 = y00Var.d();
                a10.a(rbVarD2);
                arrayList.add(new r00(rbVarD2, y00Var.d()));
            } else {
                arrayList.add(new r00(y00Var.b(y00Var.e(i5, 15) - 1), y00Var.d()));
            }
        }
        List listM0 = ig.M0(arrayList);
        arrayList.clear();
        return listM0;
    }

    public final void l(n10 n10Var, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 == 0) {
            s7.x("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
            return;
        }
        boolean z = false;
        int i5 = 1;
        boolean z2 = (i2 & 1) != 0;
        if ((i2 & 8) != 0) {
            byte b = this.d.readByte();
            byte[] bArr = j31.a;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        if ((i2 & 32) != 0) {
            pb pbVar = this.d;
            pbVar.readInt();
            pbVar.readByte();
            byte[] bArr2 = j31.a;
            i -= 5;
        }
        List listJ = j(nf0.v(i, i2, i4), i4, i2, i3);
        s10 s10Var = n10Var.e;
        if (i3 != 0 && (i3 & 1) == 0) {
            z = true;
        }
        if (z) {
            s10Var.l.c(new p10(s10Var.f + '[' + i3 + "] onHeaders", s10Var, i3, listJ, z2), 0L);
            return;
        }
        synchronized (s10Var) {
            z10 z10VarH = s10Var.h(i3);
            if (z10VarH != null) {
                z10VarH.i(j31.u(listJ), z2);
                return;
            }
            if (s10Var.i) {
                return;
            }
            if (i3 <= s10Var.g) {
                return;
            }
            if (i3 % 2 == s10Var.h % 2) {
                return;
            }
            z10 z10Var = new z10(i3, s10Var, false, z2, j31.u(listJ));
            s10Var.g = i3;
            s10Var.e.put(Integer.valueOf(i3), z10Var);
            s10Var.j.e().c(new l10(s10Var.f + '[' + i3 + "] onStream", s10Var, z10Var, i5), 0L);
        }
    }

    public final void p(n10 n10Var, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 == 0) {
            s7.x("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
            return;
        }
        if ((i2 & 8) != 0) {
            byte b = this.d.readByte();
            byte[] bArr = j31.a;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        int i5 = this.d.readInt() & Integer.MAX_VALUE;
        List listJ = j(nf0.v(i - 4, i2, i4), i4, i2, i3);
        s10 s10Var = n10Var.e;
        synchronized (s10Var) {
            if (s10Var.B.contains(Integer.valueOf(i5))) {
                s10Var.A(i5, 2);
                return;
            }
            s10Var.B.add(Integer.valueOf(i5));
            s10Var.l.c(new p10(s10Var.f + '[' + i5 + "] onRequest", s10Var, i5, listJ), 0L);
        }
    }
}
