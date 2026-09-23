package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class i00 extends o81 {
    @Override // defpackage.ko
    public final void a(ko koVar) {
        oo ooVar = this.h;
        if (ooVar.c && !ooVar.j) {
            ooVar.d((int) ((((oo) ooVar.l.get(0)).g * ((h00) this.b).q0) + 0.5f));
        }
    }

    @Override // defpackage.o81
    public final void d() {
        sj sjVar = this.b;
        h00 h00Var = (h00) sjVar;
        int i = h00Var.r0;
        int i2 = h00Var.s0;
        int i3 = h00Var.u0;
        oo ooVar = this.h;
        if (i3 == 1) {
            if (i != -1) {
                ooVar.l.add(sjVar.T.d.h);
                this.b.T.d.h.k.add(ooVar);
                ooVar.f = i;
            } else if (i2 != -1) {
                ooVar.l.add(sjVar.T.d.i);
                this.b.T.d.i.k.add(ooVar);
                ooVar.f = -i2;
            } else {
                ooVar.b = true;
                ooVar.l.add(sjVar.T.d.i);
                this.b.T.d.i.k.add(ooVar);
            }
            m(this.b.d.h);
            m(this.b.d.i);
            return;
        }
        if (i != -1) {
            ooVar.l.add(sjVar.T.e.h);
            this.b.T.e.h.k.add(ooVar);
            ooVar.f = i;
        } else if (i2 != -1) {
            ooVar.l.add(sjVar.T.e.i);
            this.b.T.e.i.k.add(ooVar);
            ooVar.f = -i2;
        } else {
            ooVar.b = true;
            ooVar.l.add(sjVar.T.e.i);
            this.b.T.e.i.k.add(ooVar);
        }
        m(this.b.e.h);
        m(this.b.e.i);
    }

    @Override // defpackage.o81
    public final void e() {
        sj sjVar = this.b;
        int i = ((h00) sjVar).u0;
        oo ooVar = this.h;
        if (i == 1) {
            sjVar.Y = ooVar.g;
        } else {
            sjVar.Z = ooVar.g;
        }
    }

    @Override // defpackage.o81
    public final void f() {
        this.h.c();
    }

    @Override // defpackage.o81
    public final boolean k() {
        return false;
    }

    public final void m(oo ooVar) {
        oo ooVar2 = this.h;
        ooVar2.k.add(ooVar);
        ooVar.l.add(ooVar2);
    }
}
