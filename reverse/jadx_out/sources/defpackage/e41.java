package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class e41 extends o81 {
    public oo k;
    public v9 l;

    @Override // defpackage.ko
    public final void a(ko koVar) {
        float f;
        float f2;
        float f3;
        int i;
        if (gg0.u(this.j) == 3) {
            sj sjVar = this.b;
            l(sjVar.J, sjVar.L, 1);
            return;
        }
        ip ipVar = this.e;
        if (ipVar.c && !ipVar.j && this.d == 3) {
            sj sjVar2 = this.b;
            int i2 = sjVar2.s;
            if (i2 == 2) {
                sj sjVar3 = sjVar2.T;
                if (sjVar3 != null) {
                    if (sjVar3.e.e.j) {
                        ipVar.d((int) ((r5.g * sjVar2.z) + 0.5f));
                    }
                }
            } else if (i2 == 3) {
                ip ipVar2 = sjVar2.d.e;
                if (ipVar2.j) {
                    int i3 = sjVar2.X;
                    if (i3 == -1) {
                        f = ipVar2.g;
                        f2 = sjVar2.W;
                    } else if (i3 == 0) {
                        f3 = ipVar2.g * sjVar2.W;
                        i = (int) (f3 + 0.5f);
                        ipVar.d(i);
                    } else if (i3 != 1) {
                        i = 0;
                        ipVar.d(i);
                    } else {
                        f = ipVar2.g;
                        f2 = sjVar2.W;
                    }
                    f3 = f / f2;
                    i = (int) (f3 + 0.5f);
                    ipVar.d(i);
                }
            }
        }
        oo ooVar = this.h;
        boolean z = ooVar.c;
        ArrayList arrayList = ooVar.l;
        if (z) {
            oo ooVar2 = this.i;
            boolean z2 = ooVar2.c;
            ArrayList arrayList2 = ooVar2.l;
            if (z2) {
                if (ooVar.j && ooVar2.j && ipVar.j) {
                    return;
                }
                if (!ipVar.j && this.d == 3) {
                    sj sjVar4 = this.b;
                    if (sjVar4.r == 0 && !sjVar4.y()) {
                        oo ooVar3 = (oo) arrayList.get(0);
                        oo ooVar4 = (oo) arrayList2.get(0);
                        int i4 = ooVar3.g + ooVar.f;
                        int i5 = ooVar4.g + ooVar2.f;
                        ooVar.d(i4);
                        ooVar2.d(i5);
                        ipVar.d(i5 - i4);
                        return;
                    }
                }
                if (!ipVar.j && this.d == 3 && this.a == 1 && arrayList.size() > 0 && arrayList2.size() > 0) {
                    oo ooVar5 = (oo) arrayList.get(0);
                    int i6 = (((oo) arrayList2.get(0)).g + ooVar2.f) - (ooVar5.g + ooVar.f);
                    int i7 = ipVar.m;
                    if (i6 < i7) {
                        ipVar.d(i6);
                    } else {
                        ipVar.d(i7);
                    }
                }
                if (ipVar.j && arrayList.size() > 0 && arrayList2.size() > 0) {
                    oo ooVar6 = (oo) arrayList.get(0);
                    oo ooVar7 = (oo) arrayList2.get(0);
                    int i8 = ooVar6.g;
                    int i9 = ooVar.f + i8;
                    int i10 = ooVar7.g;
                    int i11 = ooVar2.f + i10;
                    float f4 = this.b.e0;
                    if (ooVar6 == ooVar7) {
                        f4 = 0.5f;
                    } else {
                        i8 = i9;
                        i10 = i11;
                    }
                    ooVar.d((int) ((((i10 - i8) - ipVar.g) * f4) + i8 + 0.5f));
                    ooVar2.d(ooVar.g + ipVar.g);
                }
            }
        }
    }

    @Override // defpackage.o81
    public final void d() {
        sj sjVar;
        sj sjVar2;
        sj sjVar3;
        sj sjVar4;
        oo ooVar = this.k;
        sj sjVar5 = this.b;
        boolean z = sjVar5.a;
        ip ipVar = this.e;
        if (z) {
            ipVar.d(sjVar5.k());
        }
        boolean z2 = ipVar.j;
        ArrayList arrayList = ipVar.k;
        ArrayList arrayList2 = ipVar.l;
        oo ooVar2 = this.i;
        oo ooVar3 = this.h;
        if (!z2) {
            sj sjVar6 = this.b;
            this.d = sjVar6.p0[1];
            if (sjVar6.E) {
                this.l = new v9(this);
            }
            int i = this.d;
            if (i != 3) {
                if (i == 4 && (sjVar4 = this.b.T) != null && sjVar4.p0[1] == 1) {
                    int iK = (sjVar4.k() - this.b.J.e()) - this.b.L.e();
                    o81.b(ooVar3, sjVar4.e.h, this.b.J.e());
                    o81.b(ooVar2, sjVar4.e.i, -this.b.L.e());
                    ipVar.d(iK);
                    return;
                }
                if (i == 1) {
                    ipVar.d(this.b.k());
                }
            }
        } else if (this.d == 4 && (sjVar2 = (sjVar = this.b).T) != null && sjVar2.p0[1] == 1) {
            o81.b(ooVar3, sjVar2.e.h, sjVar.J.e());
            o81.b(ooVar2, sjVar2.e.i, -this.b.L.e());
            return;
        }
        boolean z3 = ipVar.j;
        if (z3) {
            sj sjVar7 = this.b;
            if (sjVar7.a) {
                pi[] piVarArr = sjVar7.Q;
                pi piVar = piVarArr[2];
                pi piVar2 = piVar.f;
                if (piVar2 != null && piVarArr[3].f != null) {
                    boolean zY = sjVar7.y();
                    sj sjVar8 = this.b;
                    if (zY) {
                        ooVar3.f = sjVar8.Q[2].e();
                        ooVar2.f = -this.b.Q[3].e();
                    } else {
                        oo ooVarH = o81.h(sjVar8.Q[2]);
                        if (ooVarH != null) {
                            o81.b(ooVar3, ooVarH, this.b.Q[2].e());
                        }
                        oo ooVarH2 = o81.h(this.b.Q[3]);
                        if (ooVarH2 != null) {
                            o81.b(ooVar2, ooVarH2, -this.b.Q[3].e());
                        }
                        ooVar3.b = true;
                        ooVar2.b = true;
                    }
                    sj sjVar9 = this.b;
                    if (sjVar9.E) {
                        o81.b(ooVar, ooVar3, sjVar9.a0);
                        return;
                    }
                    return;
                }
                if (piVar2 != null) {
                    oo ooVarH3 = o81.h(piVar);
                    if (ooVarH3 != null) {
                        o81.b(ooVar3, ooVarH3, this.b.Q[2].e());
                        o81.b(ooVar2, ooVar3, ipVar.g);
                        sj sjVar10 = this.b;
                        if (sjVar10.E) {
                            o81.b(ooVar, ooVar3, sjVar10.a0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                pi piVar3 = piVarArr[3];
                if (piVar3.f != null) {
                    oo ooVarH4 = o81.h(piVar3);
                    if (ooVarH4 != null) {
                        o81.b(ooVar2, ooVarH4, -this.b.Q[3].e());
                        o81.b(ooVar3, ooVar2, -ipVar.g);
                    }
                    sj sjVar11 = this.b;
                    if (sjVar11.E) {
                        o81.b(ooVar, ooVar3, sjVar11.a0);
                        return;
                    }
                    return;
                }
                pi piVar4 = piVarArr[4];
                if (piVar4.f != null) {
                    oo ooVarH5 = o81.h(piVar4);
                    if (ooVarH5 != null) {
                        o81.b(ooVar, ooVarH5, 0);
                        o81.b(ooVar3, ooVar, -this.b.a0);
                        o81.b(ooVar2, ooVar3, ipVar.g);
                        return;
                    }
                    return;
                }
                if ((sjVar7 instanceof v00) || sjVar7.T == null || sjVar7.i(7).f != null) {
                    return;
                }
                sj sjVar12 = this.b;
                o81.b(ooVar3, sjVar12.T.e.h, sjVar12.s());
                o81.b(ooVar2, ooVar3, ipVar.g);
                sj sjVar13 = this.b;
                if (sjVar13.E) {
                    o81.b(ooVar, ooVar3, sjVar13.a0);
                    return;
                }
                return;
            }
        }
        if (z3 || this.d != 3) {
            ipVar.b(this);
        } else {
            sj sjVar14 = this.b;
            int i2 = sjVar14.s;
            if (i2 == 2) {
                sj sjVar15 = sjVar14.T;
                if (sjVar15 != null) {
                    ip ipVar2 = sjVar15.e.e;
                    arrayList2.add(ipVar2);
                    ipVar2.k.add(ipVar);
                    ipVar.b = true;
                    arrayList.add(ooVar3);
                    arrayList.add(ooVar2);
                }
            } else if (i2 == 3 && !sjVar14.y()) {
                sj sjVar16 = this.b;
                if (sjVar16.r != 3) {
                    ip ipVar3 = sjVar16.d.e;
                    arrayList2.add(ipVar3);
                    ipVar3.k.add(ipVar);
                    ipVar.b = true;
                    arrayList.add(ooVar3);
                    arrayList.add(ooVar2);
                }
            }
        }
        sj sjVar17 = this.b;
        pi[] piVarArr2 = sjVar17.Q;
        pi piVar5 = piVarArr2[2];
        pi piVar6 = piVar5.f;
        if (piVar6 != null && piVarArr2[3].f != null) {
            boolean zY2 = sjVar17.y();
            sj sjVar18 = this.b;
            if (zY2) {
                ooVar3.f = sjVar18.Q[2].e();
                ooVar2.f = -this.b.Q[3].e();
            } else {
                oo ooVarH6 = o81.h(sjVar18.Q[2]);
                oo ooVarH7 = o81.h(this.b.Q[3]);
                if (ooVarH6 != null) {
                    ooVarH6.b(this);
                }
                if (ooVarH7 != null) {
                    ooVarH7.b(this);
                }
                this.j = 4;
            }
            if (this.b.E) {
                c(ooVar, ooVar3, 1, this.l);
            }
        } else if (piVar6 != null) {
            oo ooVarH8 = o81.h(piVar5);
            if (ooVarH8 != null) {
                o81.b(ooVar3, ooVarH8, this.b.Q[2].e());
                c(ooVar2, ooVar3, 1, ipVar);
                if (this.b.E) {
                    c(ooVar, ooVar3, 1, this.l);
                }
                if (this.d == 3) {
                    sj sjVar19 = this.b;
                    if (sjVar19.W > 0.0f) {
                        x00 x00Var = sjVar19.d;
                        if (x00Var.d == 3) {
                            x00Var.e.k.add(ipVar);
                            arrayList2.add(this.b.d.e);
                            ipVar.a = this;
                        }
                    }
                }
            }
        } else {
            pi piVar7 = piVarArr2[3];
            if (piVar7.f != null) {
                oo ooVarH9 = o81.h(piVar7);
                if (ooVarH9 != null) {
                    o81.b(ooVar2, ooVarH9, -this.b.Q[3].e());
                    c(ooVar3, ooVar2, -1, ipVar);
                    if (this.b.E) {
                        c(ooVar, ooVar3, 1, this.l);
                    }
                }
            } else {
                pi piVar8 = piVarArr2[4];
                if (piVar8.f != null) {
                    oo ooVarH10 = o81.h(piVar8);
                    if (ooVarH10 != null) {
                        o81.b(ooVar, ooVarH10, 0);
                        c(ooVar3, ooVar, -1, this.l);
                        c(ooVar2, ooVar3, 1, ipVar);
                    }
                } else if (!(sjVar17 instanceof v00) && (sjVar3 = sjVar17.T) != null) {
                    o81.b(ooVar3, sjVar3.e.h, sjVar17.s());
                    c(ooVar2, ooVar3, 1, ipVar);
                    if (this.b.E) {
                        c(ooVar, ooVar3, 1, this.l);
                    }
                    if (this.d == 3) {
                        sj sjVar20 = this.b;
                        if (sjVar20.W > 0.0f) {
                            x00 x00Var2 = sjVar20.d;
                            if (x00Var2.d == 3) {
                                x00Var2.e.k.add(ipVar);
                                arrayList2.add(this.b.d.e);
                                ipVar.a = this;
                            }
                        }
                    }
                }
            }
        }
        if (arrayList2.size() == 0) {
            ipVar.c = true;
        }
    }

    @Override // defpackage.o81
    public final void e() {
        oo ooVar = this.h;
        if (ooVar.j) {
            this.b.Z = ooVar.g;
        }
    }

    @Override // defpackage.o81
    public final void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.k.c();
        this.e.c();
        this.g = false;
    }

    @Override // defpackage.o81
    public final boolean k() {
        return this.d != 3 || this.b.s == 0;
    }

    public final void m() {
        this.g = false;
        oo ooVar = this.h;
        ooVar.c();
        ooVar.j = false;
        oo ooVar2 = this.i;
        ooVar2.c();
        ooVar2.j = false;
        oo ooVar3 = this.k;
        ooVar3.c();
        ooVar3.j = false;
        this.e.j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.b.h0;
    }
}
