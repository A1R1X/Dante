package defpackage;

import android.view.WindowInsets;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class l91 extends k91 {
    public t30 n;
    public t30 o;
    public t30 p;

    public l91(q91 q91Var, WindowInsets windowInsets) {
        super(q91Var, windowInsets);
        this.n = null;
        this.o = null;
        this.p = null;
    }

    @Override // defpackage.n91
    public t30 g() {
        if (this.o == null) {
            this.o = t30.c(this.c.getMandatorySystemGestureInsets());
        }
        return this.o;
    }

    @Override // defpackage.n91
    public t30 i() {
        if (this.n == null) {
            this.n = t30.c(this.c.getSystemGestureInsets());
        }
        return this.n;
    }

    @Override // defpackage.n91
    public t30 k() {
        if (this.p == null) {
            this.p = t30.c(this.c.getTappableElementInsets());
        }
        return this.p;
    }

    @Override // defpackage.i91, defpackage.n91
    public q91 l(int i, int i2, int i3, int i4) {
        return q91.g(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // defpackage.j91, defpackage.n91
    public void q(t30 t30Var) {
    }
}
