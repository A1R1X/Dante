package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class o81 implements ko {
    public int a;
    public sj b;
    public ar0 c;
    public int d;
    public final ip e = new ip(this);
    public int f = 0;
    public boolean g = false;
    public final oo h = new oo(this);
    public final oo i = new oo(this);
    public int j = 1;

    public o81(sj sjVar) {
        this.b = sjVar;
    }

    public static void b(oo ooVar, oo ooVar2, int i) {
        ooVar.l.add(ooVar2);
        ooVar.f = i;
        ooVar2.k.add(ooVar);
    }

    public static oo h(pi piVar) {
        pi piVar2 = piVar.f;
        if (piVar2 == null) {
            return null;
        }
        sj sjVar = piVar2.d;
        int iU = gg0.u(piVar2.e);
        if (iU == 1) {
            return sjVar.d.h;
        }
        if (iU == 2) {
            return sjVar.e.h;
        }
        if (iU == 3) {
            return sjVar.d.i;
        }
        if (iU == 4) {
            return sjVar.e.i;
        }
        if (iU != 5) {
            return null;
        }
        return sjVar.e.k;
    }

    public static oo i(pi piVar, int i) {
        pi piVar2 = piVar.f;
        if (piVar2 == null) {
            return null;
        }
        sj sjVar = piVar2.d;
        o81 o81Var = i == 0 ? sjVar.d : sjVar.e;
        int iU = gg0.u(piVar2.e);
        if (iU == 1 || iU == 2) {
            return o81Var.h;
        }
        if (iU == 3 || iU == 4) {
            return o81Var.i;
        }
        return null;
    }

    public final void c(oo ooVar, oo ooVar2, int i, ip ipVar) {
        ooVar.l.add(ooVar2);
        ooVar.l.add(this.e);
        ooVar.h = i;
        ooVar.i = ipVar;
        ooVar2.k.add(ooVar);
        ipVar.k.add(ooVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i, int i2) {
        sj sjVar = this.b;
        if (i2 == 0) {
            int i3 = sjVar.v;
            int iMax = Math.max(sjVar.u, i);
            if (i3 > 0) {
                iMax = Math.min(i3, i);
            }
            if (iMax != i) {
                return iMax;
            }
        } else {
            int i4 = sjVar.y;
            int iMax2 = Math.max(sjVar.x, i);
            if (i4 > 0) {
                iMax2 = Math.min(i4, i);
            }
            if (iMax2 != i) {
                return iMax2;
            }
        }
        return i;
    }

    public long j() {
        if (this.e.j) {
            return r2.g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l(defpackage.pi r12, defpackage.pi r13, int r14) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o81.l(pi, pi, int):void");
    }
}
