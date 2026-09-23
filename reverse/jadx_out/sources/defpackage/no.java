package defpackage;

import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class no {
    public tj a;
    public boolean b;
    public boolean c;
    public tj d;
    public ArrayList e;
    public vi f;
    public ba g;
    public ArrayList h;

    public final void a(oo ooVar, int i, ArrayList arrayList, ar0 ar0Var) {
        o81 o81Var = ooVar.d;
        ar0 ar0Var2 = o81Var.c;
        oo ooVar2 = o81Var.i;
        oo ooVar3 = o81Var.h;
        if (ar0Var2 == null) {
            tj tjVar = this.a;
            if (o81Var == tjVar.d || o81Var == tjVar.e) {
                return;
            }
            if (ar0Var == null) {
                ar0Var = new ar0();
                ar0Var.a = null;
                ar0Var.b = new ArrayList();
                ar0Var.a = o81Var;
                arrayList.add(ar0Var);
            }
            o81Var.c = ar0Var;
            ar0Var.b.add(o81Var);
            ArrayList arrayList2 = ooVar3.k;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                ko koVar = (ko) obj;
                if (koVar instanceof oo) {
                    a((oo) koVar, i, arrayList, ar0Var);
                }
            }
            ArrayList arrayList3 = ooVar2.k;
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                ko koVar2 = (ko) obj2;
                if (koVar2 instanceof oo) {
                    a((oo) koVar2, i, arrayList, ar0Var);
                }
            }
            if (i == 1 && (o81Var instanceof e41)) {
                ArrayList arrayList4 = ((e41) o81Var).k.k;
                int size3 = arrayList4.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = arrayList4.get(i5);
                    i5++;
                    ko koVar3 = (ko) obj3;
                    if (koVar3 instanceof oo) {
                        a((oo) koVar3, i, arrayList, ar0Var);
                    }
                }
            }
            ArrayList arrayList5 = ooVar3.l;
            int size4 = arrayList5.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList5.get(i6);
                i6++;
                a((oo) obj4, i, arrayList, ar0Var);
            }
            ArrayList arrayList6 = ooVar2.l;
            int size5 = arrayList6.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList6.get(i7);
                i7++;
                a((oo) obj5, i, arrayList, ar0Var);
            }
            if (i == 1 && (o81Var instanceof e41)) {
                ArrayList arrayList7 = ((e41) o81Var).k.l;
                int size6 = arrayList7.size();
                while (i2 < size6) {
                    Object obj6 = arrayList7.get(i2);
                    i2++;
                    a((oo) obj6, i, arrayList, ar0Var);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x00c9, code lost:
    
        if (r6 == 2) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(defpackage.tj r25) {
        /*
            Method dump skipped, instructions count: 860
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.no.b(tj):void");
    }

    public final void c() {
        tj tjVar = this.a;
        ArrayList arrayList = this.h;
        ArrayList arrayList2 = this.e;
        arrayList2.clear();
        tj tjVar2 = this.d;
        tjVar2.d.f();
        tjVar2.e.f();
        arrayList2.add(tjVar2.d);
        arrayList2.add(tjVar2.e);
        ArrayList arrayList3 = tjVar2.q0;
        int size = arrayList3.size();
        HashSet hashSet = null;
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            sj sjVar = (sj) obj;
            if (sjVar instanceof h00) {
                i00 i00Var = new i00(sjVar);
                sjVar.d.f();
                sjVar.e.f();
                i00Var.f = ((h00) sjVar).u0;
                arrayList2.add(i00Var);
            } else {
                if (sjVar.x()) {
                    if (sjVar.b == null) {
                        sjVar.b = new cd(sjVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(sjVar.b);
                } else {
                    arrayList2.add(sjVar.d);
                }
                if (sjVar.y()) {
                    if (sjVar.c == null) {
                        sjVar.c = new cd(sjVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(sjVar.c);
                } else {
                    arrayList2.add(sjVar.e);
                }
                if (sjVar instanceof v00) {
                    arrayList2.add(new u00(sjVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList2.addAll(hashSet);
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            ((o81) obj2).f();
        }
        int size3 = arrayList2.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            o81 o81Var = (o81) obj3;
            if (o81Var.b != tjVar2) {
                o81Var.d();
            }
        }
        arrayList.clear();
        e(tjVar.d, 0, arrayList);
        e(tjVar.e, 1, arrayList);
        this.b = false;
    }

    public final int d(tj tjVar, int i) {
        ArrayList arrayList;
        int i2;
        long jMax;
        float f;
        tj tjVar2 = tjVar;
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        long j = 0;
        int i3 = 0;
        long jMax2 = 0;
        while (i3 < size) {
            o81 o81Var = ((ar0) arrayList2.get(i3)).a;
            if (!(o81Var instanceof cd) ? !(i != 0 ? (o81Var instanceof e41) : (o81Var instanceof x00)) : ((cd) o81Var).f != i) {
                oo ooVar = (i == 0 ? tjVar2.d : tjVar2.e).h;
                oo ooVar2 = (i == 0 ? tjVar2.d : tjVar2.e).i;
                oo ooVar3 = o81Var.h;
                oo ooVar4 = o81Var.i;
                boolean zContains = ooVar3.l.contains(ooVar);
                boolean zContains2 = ooVar4.l.contains(ooVar2);
                long j2 = o81Var.j();
                if (zContains && zContains2) {
                    long jB = ar0.b(ooVar3, j);
                    arrayList = arrayList2;
                    long jA = ar0.a(ooVar4, j);
                    long j3 = jB - j2;
                    int i4 = ooVar4.f;
                    i2 = i3;
                    if (j3 >= (-i4)) {
                        j3 += i4;
                    }
                    long j4 = ooVar3.f;
                    long j5 = ((-jA) - j2) - j4;
                    if (j5 >= j4) {
                        j5 -= j4;
                    }
                    sj sjVar = o81Var.b;
                    if (i == 0) {
                        f = sjVar.d0;
                    } else if (i == 1) {
                        f = sjVar.e0;
                    } else {
                        sjVar.getClass();
                        f = -1.0f;
                    }
                    float f2 = f > 0.0f ? (long) ((j3 / (1.0f - f)) + (j5 / f)) : 0L;
                    jMax = (ooVar3.f + ((((long) ((f2 * f) + 0.5f)) + j2) + ((long) (((1.0f - f) * f2) + 0.5f)))) - ooVar4.f;
                } else {
                    arrayList = arrayList2;
                    i2 = i3;
                    jMax = zContains ? Math.max(ar0.b(ooVar3, ooVar3.f), ooVar3.f + j2) : zContains2 ? Math.max(-ar0.a(ooVar4, ooVar4.f), (-ooVar4.f) + j2) : (o81Var.j() + ooVar3.f) - ooVar4.f;
                }
            } else {
                arrayList = arrayList2;
                jMax = j;
                i2 = i3;
            }
            jMax2 = Math.max(jMax2, jMax);
            i3 = i2 + 1;
            arrayList2 = arrayList;
            tjVar2 = tjVar;
            j = 0;
        }
        return (int) jMax2;
    }

    public final void e(o81 o81Var, int i, ArrayList arrayList) {
        oo ooVar = o81Var.h;
        oo ooVar2 = o81Var.i;
        ArrayList arrayList2 = ooVar.k;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            ko koVar = (ko) obj;
            if (koVar instanceof oo) {
                a((oo) koVar, i, arrayList, null);
            } else if (koVar instanceof o81) {
                a(((o81) koVar).h, i, arrayList, null);
            }
        }
        ArrayList arrayList3 = ooVar2.k;
        int size2 = arrayList3.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList3.get(i4);
            i4++;
            ko koVar2 = (ko) obj2;
            if (koVar2 instanceof oo) {
                a((oo) koVar2, i, arrayList, null);
            } else if (koVar2 instanceof o81) {
                a(((o81) koVar2).i, i, arrayList, null);
            }
        }
        if (i == 1) {
            ArrayList arrayList4 = ((e41) o81Var).k.k;
            int size3 = arrayList4.size();
            while (i2 < size3) {
                Object obj3 = arrayList4.get(i2);
                i2++;
                ko koVar3 = (ko) obj3;
                if (koVar3 instanceof oo) {
                    a((oo) koVar3, i, arrayList, null);
                }
            }
        }
    }

    public final void f(int i, int i2, int i3, int i4, sj sjVar) {
        ba baVar = this.g;
        baVar.a = i;
        baVar.b = i3;
        baVar.c = i2;
        baVar.d = i4;
        this.f.b(sjVar, baVar);
        sjVar.O(baVar.e);
        sjVar.L(baVar.f);
        sjVar.E = baVar.h;
        sjVar.I(baVar.g);
    }

    public final void g() {
        v9 v9Var;
        no noVar = this;
        ArrayList arrayList = noVar.a.q0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            sj sjVar = (sj) arrayList.get(i);
            if (!sjVar.a) {
                int[] iArr = sjVar.p0;
                int i3 = iArr[0];
                int i4 = iArr[1];
                int i5 = sjVar.r;
                int i6 = sjVar.s;
                boolean z = i3 == 2 || (i3 == 3 && i5 == 1);
                boolean z2 = i4 == 2 || (i4 == 3 && i6 == 1);
                ip ipVar = sjVar.d.e;
                boolean z3 = ipVar.j;
                ip ipVar2 = sjVar.e.e;
                boolean z4 = ipVar2.j;
                boolean z5 = z;
                if (z3 && z4) {
                    noVar.f(1, ipVar.g, 1, ipVar2.g, sjVar);
                    sjVar.a = true;
                } else if (z3 && z2) {
                    f(1, ipVar.g, 2, ipVar2.g, sjVar);
                    e41 e41Var = sjVar.e;
                    if (i4 == 3) {
                        e41Var.e.m = sjVar.k();
                    } else {
                        e41Var.e.d(sjVar.k());
                        sjVar.a = true;
                    }
                } else if (z4 && z5) {
                    f(2, ipVar.g, 1, ipVar2.g, sjVar);
                    x00 x00Var = sjVar.d;
                    if (i3 == 3) {
                        x00Var.e.m = sjVar.q();
                    } else {
                        x00Var.e.d(sjVar.q());
                        sjVar.a = true;
                    }
                }
                if (sjVar.a && (v9Var = sjVar.e.l) != null) {
                    v9Var.d(sjVar.a0);
                }
                noVar = this;
            }
            i = i2;
        }
    }
}
