package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class u00 extends o81 {
    @Override // defpackage.ko
    public final void a(ko koVar) {
        m9 m9Var = (m9) this.b;
        int i = m9Var.s0;
        oo ooVar = this.h;
        ArrayList arrayList = ooVar.l;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = -1;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            int i5 = ((oo) obj).g;
            if (i3 == -1 || i5 < i3) {
                i3 = i5;
            }
            if (i2 < i5) {
                i2 = i5;
            }
        }
        if (i == 0 || i == 2) {
            ooVar.d(i3 + m9Var.u0);
        } else {
            ooVar.d(i2 + m9Var.u0);
        }
    }

    @Override // defpackage.o81
    public final void d() {
        sj sjVar = this.b;
        if (sjVar instanceof m9) {
            oo ooVar = this.h;
            ooVar.b = true;
            ArrayList arrayList = ooVar.l;
            m9 m9Var = (m9) sjVar;
            int i = m9Var.s0;
            boolean z = m9Var.t0;
            int i2 = 0;
            if (i == 0) {
                ooVar.e = 4;
                while (i2 < m9Var.r0) {
                    sj sjVar2 = m9Var.q0[i2];
                    if (z || sjVar2.g0 != 8) {
                        oo ooVar2 = sjVar2.d.h;
                        ooVar2.k.add(ooVar);
                        arrayList.add(ooVar2);
                    }
                    i2++;
                }
                m(this.b.d.h);
                m(this.b.d.i);
                return;
            }
            if (i == 1) {
                ooVar.e = 5;
                while (i2 < m9Var.r0) {
                    sj sjVar3 = m9Var.q0[i2];
                    if (z || sjVar3.g0 != 8) {
                        oo ooVar3 = sjVar3.d.i;
                        ooVar3.k.add(ooVar);
                        arrayList.add(ooVar3);
                    }
                    i2++;
                }
                m(this.b.d.h);
                m(this.b.d.i);
                return;
            }
            if (i == 2) {
                ooVar.e = 6;
                while (i2 < m9Var.r0) {
                    sj sjVar4 = m9Var.q0[i2];
                    if (z || sjVar4.g0 != 8) {
                        oo ooVar4 = sjVar4.e.h;
                        ooVar4.k.add(ooVar);
                        arrayList.add(ooVar4);
                    }
                    i2++;
                }
                m(this.b.e.h);
                m(this.b.e.i);
                return;
            }
            if (i != 3) {
                return;
            }
            ooVar.e = 7;
            while (i2 < m9Var.r0) {
                sj sjVar5 = m9Var.q0[i2];
                if (z || sjVar5.g0 != 8) {
                    oo ooVar5 = sjVar5.e.i;
                    ooVar5.k.add(ooVar);
                    arrayList.add(ooVar5);
                }
                i2++;
            }
            m(this.b.e.h);
            m(this.b.e.i);
        }
    }

    @Override // defpackage.o81
    public final void e() {
        sj sjVar = this.b;
        if (sjVar instanceof m9) {
            int i = ((m9) sjVar).s0;
            oo ooVar = this.h;
            if (i == 0 || i == 1) {
                sjVar.Y = ooVar.g;
            } else {
                sjVar.Z = ooVar.g;
            }
        }
    }

    @Override // defpackage.o81
    public final void f() {
        this.c = null;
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
