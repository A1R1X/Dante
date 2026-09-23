package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class tj extends sj {
    public int A0;
    public bd[] B0;
    public bd[] C0;
    public int D0;
    public boolean E0;
    public boolean F0;
    public WeakReference G0;
    public WeakReference H0;
    public WeakReference I0;
    public WeakReference J0;
    public final HashSet K0;
    public final ba L0;
    public ArrayList q0 = new ArrayList();
    public final pa1 r0 = new pa1(this);
    public final no s0;
    public int t0;
    public vi u0;
    public boolean v0;
    public final r60 w0;
    public int x0;
    public int y0;
    public int z0;

    public tj() {
        no noVar = new no();
        noVar.b = true;
        noVar.c = true;
        noVar.e = new ArrayList();
        new ArrayList();
        noVar.f = null;
        noVar.g = new ba();
        noVar.h = new ArrayList();
        noVar.a = this;
        noVar.d = this;
        this.s0 = noVar;
        this.u0 = null;
        this.v0 = false;
        this.w0 = new r60();
        this.z0 = 0;
        this.A0 = 0;
        this.B0 = new bd[4];
        this.C0 = new bd[4];
        this.D0 = 257;
        this.E0 = false;
        this.F0 = false;
        this.G0 = null;
        this.H0 = null;
        this.I0 = null;
        this.J0 = null;
        this.K0 = new HashSet();
        this.L0 = new ba();
    }

    public static void V(sj sjVar, vi viVar, ba baVar) {
        int i;
        int i2;
        if (viVar == null) {
            return;
        }
        int i3 = sjVar.g0;
        int[] iArr = sjVar.t;
        if (i3 == 8 || (sjVar instanceof h00) || (sjVar instanceof m9)) {
            baVar.e = 0;
            baVar.f = 0;
            return;
        }
        int[] iArr2 = sjVar.p0;
        baVar.a = iArr2[0];
        baVar.b = iArr2[1];
        baVar.c = sjVar.q();
        baVar.d = sjVar.k();
        baVar.i = false;
        baVar.j = 0;
        boolean z = baVar.a == 3;
        boolean z2 = baVar.b == 3;
        boolean z3 = z && sjVar.W > 0.0f;
        boolean z4 = z2 && sjVar.W > 0.0f;
        if (z && sjVar.t(0) && sjVar.r == 0 && !z3) {
            baVar.a = 2;
            if (z2 && sjVar.s == 0) {
                baVar.a = 1;
            }
            z = false;
        }
        if (z2 && sjVar.t(1) && sjVar.s == 0 && !z4) {
            baVar.b = 2;
            if (z && sjVar.r == 0) {
                baVar.b = 1;
            }
            z2 = false;
        }
        if (sjVar.A()) {
            baVar.a = 1;
            z = false;
        }
        if (sjVar.B()) {
            baVar.b = 1;
            z2 = false;
        }
        if (z3) {
            if (iArr[0] == 4) {
                baVar.a = 1;
            } else if (!z2) {
                if (baVar.b == 1) {
                    i2 = baVar.d;
                } else {
                    baVar.a = 2;
                    viVar.b(sjVar, baVar);
                    i2 = baVar.f;
                }
                baVar.a = 1;
                baVar.c = (int) (sjVar.W * i2);
            }
        }
        if (z4) {
            if (iArr[1] == 4) {
                baVar.b = 1;
            } else if (!z) {
                if (baVar.a == 1) {
                    i = baVar.c;
                } else {
                    baVar.b = 2;
                    viVar.b(sjVar, baVar);
                    i = baVar.e;
                }
                baVar.b = 1;
                int i4 = sjVar.X;
                float f = sjVar.W;
                if (i4 == -1) {
                    baVar.d = (int) (i / f);
                } else {
                    baVar.d = (int) (f * i);
                }
            }
        }
        viVar.b(sjVar, baVar);
        sjVar.O(baVar.e);
        sjVar.L(baVar.f);
        sjVar.E = baVar.h;
        sjVar.I(baVar.g);
        baVar.j = 0;
    }

    @Override // defpackage.sj
    public final void C() {
        this.w0.t();
        this.x0 = 0;
        this.y0 = 0;
        this.q0.clear();
        super.C();
    }

    @Override // defpackage.sj
    public final void F(ga1 ga1Var) {
        super.F(ga1Var);
        int size = this.q0.size();
        for (int i = 0; i < size; i++) {
            ((sj) this.q0.get(i)).F(ga1Var);
        }
    }

    @Override // defpackage.sj
    public final void P(boolean z, boolean z2) {
        super.P(z, z2);
        int size = this.q0.size();
        for (int i = 0; i < size; i++) {
            ((sj) this.q0.get(i)).P(z, z2);
        }
    }

    public final void R(sj sjVar, int i) {
        if (i == 0) {
            int i2 = this.z0 + 1;
            bd[] bdVarArr = this.C0;
            if (i2 >= bdVarArr.length) {
                this.C0 = (bd[]) Arrays.copyOf(bdVarArr, bdVarArr.length * 2);
            }
            bd[] bdVarArr2 = this.C0;
            int i3 = this.z0;
            bdVarArr2[i3] = new bd(sjVar, 0, this.v0);
            this.z0 = i3 + 1;
            return;
        }
        if (i == 1) {
            int i4 = this.A0 + 1;
            bd[] bdVarArr3 = this.B0;
            if (i4 >= bdVarArr3.length) {
                this.B0 = (bd[]) Arrays.copyOf(bdVarArr3, bdVarArr3.length * 2);
            }
            bd[] bdVarArr4 = this.B0;
            int i5 = this.A0;
            bdVarArr4[i5] = new bd(sjVar, 1, this.v0);
            this.A0 = i5 + 1;
        }
    }

    public final void S(r60 r60Var) {
        tj tjVar;
        r60 r60Var2;
        boolean zW = W(64);
        b(r60Var, zW);
        int size = this.q0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            sj sjVar = (sj) this.q0.get(i);
            boolean[] zArr = sjVar.S;
            zArr[0] = false;
            zArr[1] = false;
            if (sjVar instanceof m9) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                sj sjVar2 = (sj) this.q0.get(i2);
                if (sjVar2 instanceof m9) {
                    m9 m9Var = (m9) sjVar2;
                    for (int i3 = 0; i3 < m9Var.r0; i3++) {
                        sj sjVar3 = m9Var.q0[i3];
                        if (m9Var.t0 || sjVar3.c()) {
                            int i4 = m9Var.s0;
                            if (i4 == 0 || i4 == 1) {
                                sjVar3.S[0] = true;
                            } else if (i4 == 2 || i4 == 3) {
                                sjVar3.S[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.K0;
        hashSet.clear();
        for (int i5 = 0; i5 < size; i5++) {
            sj sjVar4 = (sj) this.q0.get(i5);
            sjVar4.getClass();
            boolean z2 = sjVar4 instanceof zv;
            if (z2 || (sjVar4 instanceof h00)) {
                if (z2) {
                    hashSet.add(sjVar4);
                } else {
                    sjVar4.b(r60Var, zW);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                zv zvVar = (zv) ((sj) it.next());
                for (int i6 = 0; i6 < zvVar.r0; i6++) {
                    if (hashSet.contains(zvVar.q0[i6])) {
                        zvVar.b(r60Var, zW);
                        hashSet.remove(zvVar);
                        break;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((sj) it2.next()).b(r60Var, zW);
                }
                hashSet.clear();
            }
        }
        if (r60.q) {
            HashSet hashSet2 = new HashSet();
            for (int i7 = 0; i7 < size; i7++) {
                sj sjVar5 = (sj) this.q0.get(i7);
                sjVar5.getClass();
                if (!(sjVar5 instanceof zv) && !(sjVar5 instanceof h00)) {
                    hashSet2.add(sjVar5);
                }
            }
            tjVar = this;
            r60Var2 = r60Var;
            tjVar.a(this, r60Var2, hashSet2, this.p0[0] == 2 ? 0 : 1, false);
            Iterator it3 = hashSet2.iterator();
            while (it3.hasNext()) {
                sj sjVar6 = (sj) it3.next();
                z11.e(tjVar, r60Var2, sjVar6);
                sjVar6.b(r60Var2, zW);
            }
        } else {
            tjVar = this;
            r60Var2 = r60Var;
            for (int i8 = 0; i8 < size; i8++) {
                sj sjVar7 = (sj) tjVar.q0.get(i8);
                if (sjVar7 instanceof tj) {
                    int[] iArr = sjVar7.p0;
                    int i9 = iArr[0];
                    int i10 = iArr[1];
                    if (i9 == 2) {
                        sjVar7.M(1);
                    }
                    if (i10 == 2) {
                        sjVar7.N(1);
                    }
                    sjVar7.b(r60Var2, zW);
                    if (i9 == 2) {
                        sjVar7.M(i9);
                    }
                    if (i10 == 2) {
                        sjVar7.N(i10);
                    }
                } else {
                    z11.e(tjVar, r60Var2, sjVar7);
                    if (!(sjVar7 instanceof zv) && !(sjVar7 instanceof h00)) {
                        sjVar7.b(r60Var2, zW);
                    }
                }
            }
        }
        if (tjVar.z0 > 0) {
            c.i(tjVar, r60Var2, null, 0);
        }
        if (tjVar.A0 > 0) {
            c.i(tjVar, r60Var2, null, 1);
        }
    }

    public final boolean T(int i, boolean z) {
        boolean z2;
        no noVar = this.s0;
        ArrayList arrayList = noVar.e;
        tj tjVar = noVar.a;
        boolean z3 = false;
        int iJ = tjVar.j(0);
        int iJ2 = tjVar.j(1);
        int iR = tjVar.r();
        int iS = tjVar.s();
        if (z && (iJ == 2 || iJ2 == 2)) {
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                Object obj = arrayList.get(i2);
                i2++;
                o81 o81Var = (o81) obj;
                if (o81Var.f == i && !o81Var.k()) {
                    z = false;
                    break;
                }
            }
            if (i == 0) {
                if (z && iJ == 2) {
                    tjVar.M(1);
                    tjVar.O(noVar.d(tjVar, 0));
                    tjVar.d.e.d(tjVar.q());
                }
            } else if (z && iJ2 == 2) {
                tjVar.N(1);
                tjVar.L(noVar.d(tjVar, 1));
                tjVar.e.e.d(tjVar.k());
            }
        }
        int[] iArr = tjVar.p0;
        if (i == 0) {
            int i3 = iArr[0];
            if (i3 == 1 || i3 == 4) {
                int iQ = tjVar.q() + iR;
                tjVar.d.i.d(iQ);
                tjVar.d.e.d(iQ - iR);
                z2 = true;
            }
            z2 = false;
        } else {
            int i4 = iArr[1];
            if (i4 == 1 || i4 == 4) {
                int iK = tjVar.k() + iS;
                tjVar.e.i.d(iK);
                tjVar.e.e.d(iK - iS);
                z2 = true;
            }
            z2 = false;
        }
        noVar.g();
        int size2 = arrayList.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList.get(i5);
            i5++;
            o81 o81Var2 = (o81) obj2;
            if (o81Var2.f == i && (o81Var2.b != tjVar || o81Var2.g)) {
                o81Var2.e();
            }
        }
        int size3 = arrayList.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size3) {
                z3 = true;
                break;
            }
            Object obj3 = arrayList.get(i6);
            i6++;
            o81 o81Var3 = (o81) obj3;
            if (o81Var3.f == i && (z2 || o81Var3.b != tjVar)) {
                if (!o81Var3.h.j || !o81Var3.i.j || (!(o81Var3 instanceof cd) && !o81Var3.e.j)) {
                    break;
                }
            }
        }
        tjVar.M(iJ);
        tjVar.N(iJ2);
        return z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:339:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x060a  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0677 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:384:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0685  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x068c  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0696  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0716  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x07c3  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0800  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x081a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:487:0x0827 A[LOOP:14: B:486:0x0825->B:487:0x0827, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:499:0x088e  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x089a  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x08ad  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x08b5  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x08b9  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x08ed  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x08f1  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x0902  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x08f2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012c  */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U() {
        /*
            Method dump skipped, instructions count: 2320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tj.U():void");
    }

    public final boolean W(int i) {
        return (this.D0 & i) == i;
    }

    @Override // defpackage.sj
    public final void n(StringBuilder sb) {
        sb.append(this.j + ":{\n");
        StringBuilder sb2 = new StringBuilder("  actualWidth:");
        sb2.append(this.U);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("  actualHeight:" + this.V);
        sb.append("\n");
        ArrayList arrayList = this.q0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((sj) obj).n(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }
}
