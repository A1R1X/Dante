package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ny implements jx0 {
    public final Context d;
    public final String e;
    public final r5 f;
    public final boolean g;
    public final boolean h;
    public final ox0 i;
    public boolean j;

    public ny(Context context, String str, r5 r5Var, boolean z, boolean z2) {
        r5Var.getClass();
        this.d = context;
        this.e = str;
        this.f = r5Var;
        this.g = z;
        this.h = z2;
        this.i = new ox0(new jc(1, this));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.i.e != vs.o) {
            ((my) this.i.getValue()).close();
        }
    }

    @Override // defpackage.jx0
    public final void setWriteAheadLoggingEnabled(boolean z) {
        if (this.i.e != vs.o) {
            my myVar = (my) this.i.getValue();
            myVar.getClass();
            myVar.setWriteAheadLoggingEnabled(z);
        }
        this.j = z;
    }

    @Override // defpackage.jx0
    public final jy u() {
        return ((my) this.i.getValue()).e(true);
    }
}
