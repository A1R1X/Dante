package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class k30 implements nv0 {
    public final un0 d;
    public final Inflater e;
    public int f;
    public boolean g;

    public k30(un0 un0Var, Inflater inflater) {
        this.d = un0Var;
        this.e = inflater;
    }

    @Override // defpackage.nv0
    public final qz0 a() {
        return this.d.d.a();
    }

    @Override // defpackage.nv0
    public final long b(long j, hb hbVar) throws DataFormatException, IOException {
        long j2;
        Inflater inflater = this.e;
        hbVar.getClass();
        while (!this.g) {
            try {
                as0 as0VarB = hbVar.B(1);
                int iMin = (int) Math.min(8192L, 8192 - as0VarB.c);
                boolean zNeedsInput = inflater.needsInput();
                un0 un0Var = this.d;
                if (zNeedsInput && !un0Var.e()) {
                    as0 as0Var = un0Var.e.d;
                    as0Var.getClass();
                    int i = as0Var.c;
                    int i2 = as0Var.b;
                    int i3 = i - i2;
                    this.f = i3;
                    inflater.setInput(as0Var.a, i2, i3);
                }
                int iInflate = inflater.inflate(as0VarB.a, as0VarB.c, iMin);
                int i4 = this.f;
                if (i4 != 0) {
                    int remaining = i4 - inflater.getRemaining();
                    this.f -= remaining;
                    un0Var.skip(remaining);
                }
                if (iInflate > 0) {
                    as0VarB.c += iInflate;
                    j2 = iInflate;
                    hbVar.e += j2;
                } else {
                    if (as0VarB.b == as0VarB.c) {
                        hbVar.d = as0VarB.a();
                        cs0.a(as0VarB);
                    }
                    j2 = 0;
                }
                if (j2 > 0) {
                    return j2;
                }
                if (inflater.finished() || inflater.needsDictionary()) {
                    return -1L;
                }
                if (un0Var.e()) {
                    throw new EOFException("source exhausted prematurely");
                }
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        }
        s7.q("closed");
        return 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.g) {
            return;
        }
        this.e.end();
        this.g = true;
        this.d.close();
    }
}
