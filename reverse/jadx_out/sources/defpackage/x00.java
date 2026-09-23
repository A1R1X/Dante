package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class x00 extends o81 {
    public static final int[] k = new int[2];

    public static void m(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    @Override // defpackage.ko
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(defpackage.ko r24) {
        /*
            Method dump skipped, instructions count: 901
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x00.a(ko):void");
    }

    @Override // defpackage.o81
    public final void d() {
        sj sjVar;
        sj sjVar2;
        int i;
        sj sjVar3;
        sj sjVar4;
        int i2;
        sj sjVar5 = this.b;
        boolean z = sjVar5.a;
        ip ipVar = this.e;
        if (z) {
            ipVar.d(sjVar5.q());
        }
        boolean z2 = ipVar.j;
        ArrayList arrayList = ipVar.k;
        ArrayList arrayList2 = ipVar.l;
        oo ooVar = this.i;
        oo ooVar2 = this.h;
        if (!z2) {
            sj sjVar6 = this.b;
            int i3 = sjVar6.p0[0];
            this.d = i3;
            if (i3 != 3) {
                if (i3 == 4 && (sjVar4 = sjVar6.T) != null && ((i2 = sjVar4.p0[0]) == 1 || i2 == 4)) {
                    int iQ = (sjVar4.q() - this.b.I.e()) - this.b.K.e();
                    o81.b(ooVar2, sjVar4.d.h, this.b.I.e());
                    o81.b(ooVar, sjVar4.d.i, -this.b.K.e());
                    ipVar.d(iQ);
                    return;
                }
                if (i3 == 1) {
                    ipVar.d(sjVar6.q());
                }
            }
        } else if (this.d == 4 && (sjVar2 = (sjVar = this.b).T) != null && ((i = sjVar2.p0[0]) == 1 || i == 4)) {
            o81.b(ooVar2, sjVar2.d.h, sjVar.I.e());
            o81.b(ooVar, sjVar2.d.i, -this.b.K.e());
            return;
        }
        if (ipVar.j) {
            sj sjVar7 = this.b;
            if (sjVar7.a) {
                pi[] piVarArr = sjVar7.Q;
                pi piVar = piVarArr[0];
                pi piVar2 = piVar.f;
                if (piVar2 != null && piVarArr[1].f != null) {
                    boolean zX = sjVar7.x();
                    sj sjVar8 = this.b;
                    if (zX) {
                        ooVar2.f = sjVar8.Q[0].e();
                        ooVar.f = -this.b.Q[1].e();
                        return;
                    }
                    oo ooVarH = o81.h(sjVar8.Q[0]);
                    if (ooVarH != null) {
                        o81.b(ooVar2, ooVarH, this.b.Q[0].e());
                    }
                    oo ooVarH2 = o81.h(this.b.Q[1]);
                    if (ooVarH2 != null) {
                        o81.b(ooVar, ooVarH2, -this.b.Q[1].e());
                    }
                    ooVar2.b = true;
                    ooVar.b = true;
                    return;
                }
                if (piVar2 != null) {
                    oo ooVarH3 = o81.h(piVar);
                    if (ooVarH3 != null) {
                        o81.b(ooVar2, ooVarH3, this.b.Q[0].e());
                        o81.b(ooVar, ooVar2, ipVar.g);
                        return;
                    }
                    return;
                }
                pi piVar3 = piVarArr[1];
                if (piVar3.f != null) {
                    oo ooVarH4 = o81.h(piVar3);
                    if (ooVarH4 != null) {
                        o81.b(ooVar, ooVarH4, -this.b.Q[1].e());
                        o81.b(ooVar2, ooVar, -ipVar.g);
                        return;
                    }
                    return;
                }
                if ((sjVar7 instanceof v00) || sjVar7.T == null || sjVar7.i(7).f != null) {
                    return;
                }
                sj sjVar9 = this.b;
                o81.b(ooVar2, sjVar9.T.d.h, sjVar9.r());
                o81.b(ooVar, ooVar2, ipVar.g);
                return;
            }
        }
        if (this.d == 3) {
            sj sjVar10 = this.b;
            int i4 = sjVar10.r;
            if (i4 == 2) {
                sj sjVar11 = sjVar10.T;
                if (sjVar11 != null) {
                    ip ipVar2 = sjVar11.e.e;
                    arrayList2.add(ipVar2);
                    ipVar2.k.add(ipVar);
                    ipVar.b = true;
                    arrayList.add(ooVar2);
                    arrayList.add(ooVar);
                }
            } else if (i4 == 3) {
                if (sjVar10.s == 3) {
                    ooVar2.a = this;
                    ooVar.a = this;
                    e41 e41Var = sjVar10.e;
                    e41Var.h.a = this;
                    e41Var.i.a = this;
                    ipVar.a = this;
                    if (sjVar10.y()) {
                        arrayList2.add(this.b.e.e);
                        this.b.e.e.k.add(ipVar);
                        e41 e41Var2 = this.b.e;
                        e41Var2.e.a = this;
                        arrayList2.add(e41Var2.h);
                        arrayList2.add(this.b.e.i);
                        this.b.e.h.k.add(ipVar);
                        this.b.e.i.k.add(ipVar);
                    } else {
                        boolean zX2 = this.b.x();
                        sj sjVar12 = this.b;
                        if (zX2) {
                            sjVar12.e.e.l.add(ipVar);
                            arrayList.add(this.b.e.e);
                        } else {
                            sjVar12.e.e.l.add(ipVar);
                        }
                    }
                } else {
                    ip ipVar3 = sjVar10.e.e;
                    arrayList2.add(ipVar3);
                    ipVar3.k.add(ipVar);
                    this.b.e.h.k.add(ipVar);
                    this.b.e.i.k.add(ipVar);
                    ipVar.b = true;
                    arrayList.add(ooVar2);
                    arrayList.add(ooVar);
                    ooVar2.l.add(ipVar);
                    ooVar.l.add(ipVar);
                }
            }
        }
        sj sjVar13 = this.b;
        pi[] piVarArr2 = sjVar13.Q;
        pi piVar4 = piVarArr2[0];
        pi piVar5 = piVar4.f;
        if (piVar5 != null && piVarArr2[1].f != null) {
            boolean zX3 = sjVar13.x();
            sj sjVar14 = this.b;
            if (zX3) {
                ooVar2.f = sjVar14.Q[0].e();
                ooVar.f = -this.b.Q[1].e();
                return;
            }
            oo ooVarH5 = o81.h(sjVar14.Q[0]);
            oo ooVarH6 = o81.h(this.b.Q[1]);
            if (ooVarH5 != null) {
                ooVarH5.b(this);
            }
            if (ooVarH6 != null) {
                ooVarH6.b(this);
            }
            this.j = 4;
            return;
        }
        if (piVar5 != null) {
            oo ooVarH7 = o81.h(piVar4);
            if (ooVarH7 != null) {
                o81.b(ooVar2, ooVarH7, this.b.Q[0].e());
                c(ooVar, ooVar2, 1, ipVar);
                return;
            }
            return;
        }
        pi piVar6 = piVarArr2[1];
        if (piVar6.f != null) {
            oo ooVarH8 = o81.h(piVar6);
            if (ooVarH8 != null) {
                o81.b(ooVar, ooVarH8, -this.b.Q[1].e());
                c(ooVar2, ooVar, -1, ipVar);
                return;
            }
            return;
        }
        if ((sjVar13 instanceof v00) || (sjVar3 = sjVar13.T) == null) {
            return;
        }
        o81.b(ooVar2, sjVar3.d.h, sjVar13.r());
        c(ooVar, ooVar2, 1, ipVar);
    }

    @Override // defpackage.o81
    public final void e() {
        oo ooVar = this.h;
        if (ooVar.j) {
            this.b.Y = ooVar.g;
        }
    }

    @Override // defpackage.o81
    public final void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.e.c();
        this.g = false;
    }

    @Override // defpackage.o81
    public final boolean k() {
        return this.d != 3 || this.b.r == 0;
    }

    public final void n() {
        this.g = false;
        oo ooVar = this.h;
        ooVar.c();
        ooVar.j = false;
        oo ooVar2 = this.i;
        ooVar2.c();
        ooVar2.j = false;
        this.e.j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.b.h0;
    }
}
