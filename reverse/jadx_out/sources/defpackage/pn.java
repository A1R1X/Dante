package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class pn extends uu {
    public static final pn g;
    public il f;

    static {
        int i = ry0.c;
        int i2 = ry0.d;
        long j = ry0.e;
        String str = ry0.a;
        pn pnVar = new pn();
        pnVar.f = new il(i, i2, j, str);
        g = pnVar;
    }

    @Override // defpackage.fl
    public final void A(bl blVar, Runnable runnable) {
        il.j(this.f, runnable, 2);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // defpackage.fl
    public final String toString() {
        return "Dispatchers.Default";
    }

    @Override // defpackage.fl
    public final void z(bl blVar, Runnable runnable) {
        il.j(this.f, runnable, 6);
    }
}
