package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class sj {
    public int A;
    public float B;
    public final int[] C;
    public float D;
    public boolean E;
    public boolean F;
    public int G;
    public int H;
    public final pi I;
    public final pi J;
    public final pi K;
    public final pi L;
    public final pi M;
    public final pi N;
    public final pi O;
    public final pi P;
    public final pi[] Q;
    public final ArrayList R;
    public final boolean[] S;
    public sj T;
    public int U;
    public int V;
    public float W;
    public int X;
    public int Y;
    public int Z;
    public int a0;
    public cd b;
    public int b0;
    public cd c;
    public int c0;
    public float d0;
    public float e0;
    public View f0;
    public int g0;
    public String h0;
    public int i0;
    public String j;
    public int j0;
    public boolean k;
    public final float[] k0;
    public boolean l;
    public final sj[] l0;
    public boolean m;
    public final sj[] m0;
    public boolean n;
    public int n0;
    public int o;
    public int o0;
    public int p;
    public final int[] p0;
    public int q;
    public int r;
    public int s;
    public final int[] t;
    public int u;
    public int v;
    public float w;
    public int x;
    public int y;
    public float z;
    public boolean a = false;
    public x00 d = null;
    public e41 e = null;
    public final boolean[] f = {true, true};
    public boolean g = true;
    public int h = -1;
    public int i = -1;

    public sj() {
        new HashMap();
        this.k = false;
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = -1;
        this.p = -1;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = new int[2];
        this.u = 0;
        this.v = 0;
        this.w = 1.0f;
        this.x = 0;
        this.y = 0;
        this.z = 1.0f;
        this.A = -1;
        this.B = 1.0f;
        this.C = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.D = Float.NaN;
        this.E = false;
        this.F = false;
        this.G = 0;
        this.H = 0;
        pi piVar = new pi(this, 2);
        this.I = piVar;
        pi piVar2 = new pi(this, 3);
        this.J = piVar2;
        pi piVar3 = new pi(this, 4);
        this.K = piVar3;
        pi piVar4 = new pi(this, 5);
        this.L = piVar4;
        pi piVar5 = new pi(this, 6);
        this.M = piVar5;
        pi piVar6 = new pi(this, 8);
        this.N = piVar6;
        pi piVar7 = new pi(this, 9);
        this.O = piVar7;
        pi piVar8 = new pi(this, 7);
        this.P = piVar8;
        this.Q = new pi[]{piVar, piVar3, piVar2, piVar4, piVar5, piVar8};
        ArrayList arrayList = new ArrayList();
        this.R = arrayList;
        this.S = new boolean[2];
        this.p0 = new int[]{1, 1};
        this.T = null;
        this.U = 0;
        this.V = 0;
        this.W = 0.0f;
        this.X = -1;
        this.Y = 0;
        this.Z = 0;
        this.a0 = 0;
        this.d0 = 0.5f;
        this.e0 = 0.5f;
        this.g0 = 0;
        this.h0 = null;
        this.i0 = 0;
        this.j0 = 0;
        this.k0 = new float[]{-1.0f, -1.0f};
        this.l0 = new sj[]{null, null};
        this.m0 = new sj[]{null, null};
        this.n0 = -1;
        this.o0 = -1;
        arrayList.add(piVar);
        arrayList.add(piVar2);
        arrayList.add(piVar3);
        arrayList.add(piVar4);
        arrayList.add(piVar6);
        arrayList.add(piVar7);
        arrayList.add(piVar8);
        arrayList.add(piVar5);
    }

    public static void G(int i, int i2, String str, StringBuilder sb) {
        if (i == i2) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(i);
        sb.append(",\n");
    }

    public static void H(StringBuilder sb, String str, float f, float f2) {
        if (f == f2) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(f);
        sb.append(",\n");
    }

    public static void o(StringBuilder sb, String str, int i, int i2, int i3, int i4, int i5, float f, int i6) {
        String str2;
        sb.append(str);
        sb.append(" :  {\n");
        if (i6 == 1) {
            str2 = "FIXED";
        } else if (i6 == 2) {
            str2 = "WRAP_CONTENT";
        } else if (i6 == 3) {
            str2 = "MATCH_CONSTRAINT";
        } else {
            if (i6 != 4) {
                throw null;
            }
            str2 = "MATCH_PARENT";
        }
        if (!"FIXED".equals(str2)) {
            sb.append("      behavior");
            sb.append(" :   ");
            sb.append(str2);
            sb.append(",\n");
        }
        G(i, 0, "      size", sb);
        G(i2, 0, "      min", sb);
        G(i3, Integer.MAX_VALUE, "      max", sb);
        G(i4, 0, "      matchMin", sb);
        G(i5, 0, "      matchDef", sb);
        H(sb, "      matchPercent", f, 1.0f);
        sb.append("    },\n");
    }

    public static void p(StringBuilder sb, String str, pi piVar) {
        if (piVar.f == null) {
            return;
        }
        sb.append("    ");
        sb.append(str);
        sb.append(" : [ '");
        sb.append(piVar.f);
        sb.append("'");
        if (piVar.h != Integer.MIN_VALUE || piVar.g != 0) {
            sb.append(",");
            sb.append(piVar.g);
            if (piVar.h != Integer.MIN_VALUE) {
                sb.append(",");
                sb.append(piVar.h);
                sb.append(",");
            }
        }
        sb.append(" ] ,\n");
    }

    public boolean A() {
        if (this.k) {
            return true;
        }
        return this.I.c && this.K.c;
    }

    public boolean B() {
        if (this.l) {
            return true;
        }
        return this.J.c && this.L.c;
    }

    public void C() {
        this.I.j();
        this.J.j();
        this.K.j();
        this.L.j();
        this.M.j();
        this.N.j();
        this.O.j();
        this.P.j();
        this.T = null;
        this.D = Float.NaN;
        this.U = 0;
        this.V = 0;
        this.W = 0.0f;
        this.X = -1;
        this.Y = 0;
        this.Z = 0;
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.d0 = 0.5f;
        this.e0 = 0.5f;
        int[] iArr = this.p0;
        iArr[0] = 1;
        iArr[1] = 1;
        this.f0 = null;
        this.g0 = 0;
        this.i0 = 0;
        this.j0 = 0;
        float[] fArr = this.k0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.o = -1;
        this.p = -1;
        int[] iArr2 = this.C;
        iArr2[0] = Integer.MAX_VALUE;
        iArr2[1] = Integer.MAX_VALUE;
        this.r = 0;
        this.s = 0;
        this.w = 1.0f;
        this.z = 1.0f;
        this.v = Integer.MAX_VALUE;
        this.y = Integer.MAX_VALUE;
        this.u = 0;
        this.x = 0;
        this.A = -1;
        this.B = 1.0f;
        boolean[] zArr = this.f;
        zArr[0] = true;
        zArr[1] = true;
        this.F = false;
        boolean[] zArr2 = this.S;
        zArr2[0] = false;
        zArr2[1] = false;
        this.g = true;
        int[] iArr3 = this.t;
        iArr3[0] = 0;
        iArr3[1] = 0;
        this.h = -1;
        this.i = -1;
    }

    public final void D() {
        sj sjVar = this.T;
        if (sjVar != null && (sjVar instanceof tj)) {
            ((tj) sjVar).getClass();
        }
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((pi) arrayList.get(i)).j();
        }
    }

    public final void E() {
        this.k = false;
        this.l = false;
        this.m = false;
        this.n = false;
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            pi piVar = (pi) arrayList.get(i);
            piVar.c = false;
            piVar.b = 0;
        }
    }

    public void F(ga1 ga1Var) {
        this.I.k();
        this.J.k();
        this.K.k();
        this.L.k();
        this.M.k();
        this.P.k();
        this.N.k();
        this.O.k();
    }

    public final void I(int i) {
        this.a0 = i;
        this.E = i > 0;
    }

    public final void J(int i, int i2) {
        if (this.k) {
            return;
        }
        this.I.l(i);
        this.K.l(i2);
        this.Y = i;
        this.U = i2 - i;
        this.k = true;
    }

    public final void K(int i, int i2) {
        if (this.l) {
            return;
        }
        this.J.l(i);
        this.L.l(i2);
        this.Z = i;
        this.V = i2 - i;
        if (this.E) {
            this.M.l(i + this.a0);
        }
        this.l = true;
    }

    public final void L(int i) {
        this.V = i;
        int i2 = this.c0;
        if (i < i2) {
            this.V = i2;
        }
    }

    public final void M(int i) {
        this.p0[0] = i;
    }

    public final void N(int i) {
        this.p0[1] = i;
    }

    public final void O(int i) {
        this.U = i;
        int i2 = this.b0;
        if (i < i2) {
            this.U = i2;
        }
    }

    public void P(boolean z, boolean z2) {
        int i;
        int i2;
        x00 x00Var = this.d;
        boolean z3 = z & x00Var.g;
        e41 e41Var = this.e;
        boolean z4 = z2 & e41Var.g;
        int i3 = x00Var.h.g;
        int i4 = e41Var.h.g;
        int i5 = x00Var.i.g;
        int i6 = e41Var.i.g;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i5 = 0;
            i6 = 0;
            i3 = 0;
            i4 = 0;
        }
        int i8 = i5 - i3;
        int i9 = i6 - i4;
        if (z3) {
            this.Y = i3;
        }
        if (z4) {
            this.Z = i4;
        }
        if (this.g0 == 8) {
            this.U = 0;
            this.V = 0;
            return;
        }
        int[] iArr = this.p0;
        if (z3) {
            if (iArr[0] == 1 && i8 < (i2 = this.U)) {
                i8 = i2;
            }
            this.U = i8;
            int i10 = this.b0;
            if (i8 < i10) {
                this.U = i10;
            }
        }
        if (z4) {
            if (iArr[1] == 1 && i9 < (i = this.V)) {
                i9 = i;
            }
            this.V = i9;
            int i11 = this.c0;
            if (i9 < i11) {
                this.V = i11;
            }
        }
    }

    public void Q(r60 r60Var, boolean z) {
        int i;
        int i2;
        e41 e41Var;
        x00 x00Var;
        r60Var.getClass();
        int iN = r60.n(this.I);
        int iN2 = r60.n(this.J);
        int iN3 = r60.n(this.K);
        int iN4 = r60.n(this.L);
        if (z && (x00Var = this.d) != null) {
            oo ooVar = x00Var.h;
            if (ooVar.j) {
                oo ooVar2 = x00Var.i;
                if (ooVar2.j) {
                    iN = ooVar.g;
                    iN3 = ooVar2.g;
                }
            }
        }
        if (z && (e41Var = this.e) != null) {
            oo ooVar3 = e41Var.h;
            if (ooVar3.j) {
                oo ooVar4 = e41Var.i;
                if (ooVar4.j) {
                    iN2 = ooVar3.g;
                    iN4 = ooVar4.g;
                }
            }
        }
        int i3 = iN4 - iN2;
        if (iN3 - iN < 0 || i3 < 0 || iN == Integer.MIN_VALUE || iN == Integer.MAX_VALUE || iN2 == Integer.MIN_VALUE || iN2 == Integer.MAX_VALUE || iN3 == Integer.MIN_VALUE || iN3 == Integer.MAX_VALUE || iN4 == Integer.MIN_VALUE || iN4 == Integer.MAX_VALUE) {
            iN = 0;
            iN2 = 0;
            iN3 = 0;
            iN4 = 0;
        }
        int i4 = iN3 - iN;
        int i5 = iN4 - iN2;
        this.Y = iN;
        this.Z = iN2;
        if (this.g0 == 8) {
            this.U = 0;
            this.V = 0;
            return;
        }
        int[] iArr = this.p0;
        int i6 = iArr[0];
        if (i6 == 1 && i4 < (i2 = this.U)) {
            i4 = i2;
        }
        if (iArr[1] == 1 && i5 < (i = this.V)) {
            i5 = i;
        }
        this.U = i4;
        this.V = i5;
        int i7 = this.c0;
        if (i5 < i7) {
            this.V = i7;
        }
        int i8 = this.b0;
        if (i4 < i8) {
            this.U = i8;
        }
        int i9 = this.v;
        if (i9 > 0 && i6 == 3) {
            this.U = Math.min(this.U, i9);
        }
        int i10 = this.y;
        if (i10 > 0 && iArr[1] == 3) {
            this.V = Math.min(this.V, i10);
        }
        int i11 = this.U;
        if (i4 != i11) {
            this.h = i11;
        }
        int i12 = this.V;
        if (i5 != i12) {
            this.i = i12;
        }
    }

    public final void a(tj tjVar, r60 r60Var, HashSet hashSet, int i, boolean z) {
        if (z) {
            if (!hashSet.contains(this)) {
                return;
            }
            z11.e(tjVar, r60Var, this);
            hashSet.remove(this);
            b(r60Var, tjVar.W(64));
        }
        if (i == 0) {
            HashSet hashSet2 = this.I.a;
            if (hashSet2 != null) {
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    ((pi) it.next()).d.a(tjVar, r60Var, hashSet, i, true);
                }
            }
            HashSet hashSet3 = this.K.a;
            if (hashSet3 != null) {
                Iterator it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    ((pi) it2.next()).d.a(tjVar, r60Var, hashSet, i, true);
                }
                return;
            }
            return;
        }
        HashSet hashSet4 = this.J.a;
        if (hashSet4 != null) {
            Iterator it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                ((pi) it3.next()).d.a(tjVar, r60Var, hashSet, i, true);
            }
        }
        HashSet hashSet5 = this.L.a;
        if (hashSet5 != null) {
            Iterator it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                ((pi) it4.next()).d.a(tjVar, r60Var, hashSet, i, true);
            }
        }
        HashSet hashSet6 = this.M.a;
        if (hashSet6 != null) {
            Iterator it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                ((pi) it5.next()).d.a(tjVar, r60Var, hashSet, i, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fd  */
    /* JADX WARN: Type inference failed for: r17v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v16 */
    /* JADX WARN: Type inference failed for: r17v17 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v20 */
    /* JADX WARN: Type inference failed for: r18v25 */
    /* JADX WARN: Type inference failed for: r18v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r27v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v6 */
    /* JADX WARN: Type inference failed for: r27v7 */
    /* JADX WARN: Type inference failed for: r27v8 */
    /* JADX WARN: Type inference failed for: r58v0, types: [sj] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(defpackage.r60 r59, boolean r60) {
        /*
            Method dump skipped, instructions count: 1910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sj.b(r60, boolean):void");
    }

    public boolean c() {
        return this.g0 != 8;
    }

    /* JADX WARN: Removed duplicated region for block: B:217:0x03bc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0493 A[PHI: r0
      0x0493: PHI (r0v15 int) = (r0v14 int), (r0v19 int), (r0v19 int), (r0v19 int) binds: [B:280:0x0483, B:282:0x0489, B:283:0x048b, B:285:0x048f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:290:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x04d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:345:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(defpackage.r60 r30, boolean r31, boolean r32, boolean r33, boolean r34, defpackage.mv0 r35, defpackage.mv0 r36, int r37, boolean r38, defpackage.pi r39, defpackage.pi r40, int r41, int r42, int r43, int r44, float r45, boolean r46, boolean r47, boolean r48, boolean r49, boolean r50, int r51, int r52, int r53, int r54, float r55, boolean r56) {
        /*
            Method dump skipped, instructions count: 1323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sj.d(r60, boolean, boolean, boolean, boolean, mv0, mv0, int, boolean, pi, pi, int, int, int, int, float, boolean, boolean, boolean, boolean, boolean, int, int, int, int, float, boolean):void");
    }

    public final void e(int i, sj sjVar, int i2, int i3) {
        boolean z;
        if (i == 7) {
            if (i2 != 7) {
                if (i2 == 2 || i2 == 4) {
                    e(2, sjVar, i2, 0);
                    e(4, sjVar, i2, 0);
                    i(7).a(sjVar.i(i2), 0);
                    return;
                } else {
                    if (i2 == 3 || i2 == 5) {
                        e(3, sjVar, i2, 0);
                        e(5, sjVar, i2, 0);
                        i(7).a(sjVar.i(i2), 0);
                        return;
                    }
                    return;
                }
            }
            pi piVarI = i(2);
            pi piVarI2 = i(4);
            pi piVarI3 = i(3);
            pi piVarI4 = i(5);
            boolean z2 = true;
            if ((piVarI == null || !piVarI.h()) && (piVarI2 == null || !piVarI2.h())) {
                e(2, sjVar, 2, 0);
                e(4, sjVar, 4, 0);
                z = true;
            } else {
                z = false;
            }
            if ((piVarI3 == null || !piVarI3.h()) && (piVarI4 == null || !piVarI4.h())) {
                e(3, sjVar, 3, 0);
                e(5, sjVar, 5, 0);
            } else {
                z2 = false;
            }
            if (z && z2) {
                i(7).a(sjVar.i(7), 0);
                return;
            } else if (z) {
                i(8).a(sjVar.i(8), 0);
                return;
            } else {
                if (z2) {
                    i(9).a(sjVar.i(9), 0);
                    return;
                }
                return;
            }
        }
        if (i == 8 && (i2 == 2 || i2 == 4)) {
            pi piVarI5 = i(2);
            pi piVarI6 = sjVar.i(i2);
            pi piVarI7 = i(4);
            piVarI5.a(piVarI6, 0);
            piVarI7.a(piVarI6, 0);
            i(8).a(piVarI6, 0);
            return;
        }
        if (i == 9 && (i2 == 3 || i2 == 5)) {
            pi piVarI8 = sjVar.i(i2);
            i(3).a(piVarI8, 0);
            i(5).a(piVarI8, 0);
            i(9).a(piVarI8, 0);
            return;
        }
        if (i == 8 && i2 == 8) {
            i(2).a(sjVar.i(2), 0);
            i(4).a(sjVar.i(4), 0);
            i(8).a(sjVar.i(i2), 0);
            return;
        }
        if (i == 9 && i2 == 9) {
            i(3).a(sjVar.i(3), 0);
            i(5).a(sjVar.i(5), 0);
            i(9).a(sjVar.i(i2), 0);
            return;
        }
        pi piVarI9 = i(i);
        pi piVarI10 = sjVar.i(i2);
        if (piVarI9.i(piVarI10)) {
            if (i == 6) {
                pi piVarI11 = i(3);
                pi piVarI12 = i(5);
                if (piVarI11 != null) {
                    piVarI11.j();
                }
                if (piVarI12 != null) {
                    piVarI12.j();
                }
            } else if (i == 3 || i == 5) {
                pi piVarI13 = i(6);
                if (piVarI13 != null) {
                    piVarI13.j();
                }
                pi piVarI14 = i(7);
                if (piVarI14.f != piVarI10) {
                    piVarI14.j();
                }
                pi piVarF = i(i).f();
                pi piVarI15 = i(9);
                if (piVarI15.h()) {
                    piVarF.j();
                    piVarI15.j();
                }
            } else if (i == 2 || i == 4) {
                pi piVarI16 = i(7);
                if (piVarI16.f != piVarI10) {
                    piVarI16.j();
                }
                pi piVarF2 = i(i).f();
                pi piVarI17 = i(8);
                if (piVarI17.h()) {
                    piVarF2.j();
                    piVarI17.j();
                }
            }
            piVarI9.a(piVarI10, i3);
        }
    }

    public final void f(pi piVar, pi piVar2, int i) {
        if (piVar.d == this) {
            e(piVar.e, piVar2.d, piVar2.e, i);
        }
    }

    public final void g(r60 r60Var) {
        r60Var.k(this.I);
        r60Var.k(this.J);
        r60Var.k(this.K);
        r60Var.k(this.L);
        if (this.a0 > 0) {
            r60Var.k(this.M);
        }
    }

    public final void h() {
        if (this.d == null) {
            x00 x00Var = new x00(this);
            x00Var.h.e = 4;
            x00Var.i.e = 5;
            x00Var.f = 0;
            this.d = x00Var;
        }
        if (this.e == null) {
            e41 e41Var = new e41(this);
            oo ooVar = new oo(e41Var);
            e41Var.k = ooVar;
            e41Var.l = null;
            e41Var.h.e = 6;
            e41Var.i.e = 7;
            ooVar.e = 8;
            e41Var.f = 1;
            this.e = e41Var;
        }
    }

    public pi i(int i) {
        switch (gg0.u(i)) {
            case 0:
                return null;
            case 1:
                return this.I;
            case 2:
                return this.J;
            case 3:
                return this.K;
            case 4:
                return this.L;
            case 5:
                return this.M;
            case 6:
                return this.P;
            case 7:
                return this.N;
            case 8:
                return this.O;
            default:
                throw new AssertionError(gg0.t(i));
        }
    }

    public final int j(int i) {
        int[] iArr = this.p0;
        if (i == 0) {
            return iArr[0];
        }
        if (i == 1) {
            return iArr[1];
        }
        return 0;
    }

    public final int k() {
        if (this.g0 == 8) {
            return 0;
        }
        return this.V;
    }

    public final sj l(int i) {
        pi piVar;
        pi piVar2;
        if (i != 0) {
            if (i == 1 && (piVar2 = (piVar = this.L).f) != null && piVar2.f == piVar) {
                return piVar2.d;
            }
            return null;
        }
        pi piVar3 = this.K;
        pi piVar4 = piVar3.f;
        if (piVar4 == null || piVar4.f != piVar3) {
            return null;
        }
        return piVar4.d;
    }

    public final sj m(int i) {
        pi piVar;
        pi piVar2;
        if (i != 0) {
            if (i == 1 && (piVar2 = (piVar = this.J).f) != null && piVar2.f == piVar) {
                return piVar2.d;
            }
            return null;
        }
        pi piVar3 = this.I;
        pi piVar4 = piVar3.f;
        if (piVar4 == null || piVar4.f != piVar3) {
            return null;
        }
        return piVar4.d;
    }

    public void n(StringBuilder sb) {
        sb.append("  " + this.j + ":{\n");
        StringBuilder sb2 = new StringBuilder("    actualWidth:");
        sb2.append(this.U);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("    actualHeight:" + this.V);
        sb.append("\n");
        sb.append("    actualLeft:" + this.Y);
        sb.append("\n");
        sb.append("    actualTop:" + this.Z);
        sb.append("\n");
        p(sb, "left", this.I);
        p(sb, "top", this.J);
        p(sb, "right", this.K);
        p(sb, "bottom", this.L);
        p(sb, "baseline", this.M);
        p(sb, "centerX", this.N);
        p(sb, "centerY", this.O);
        int i = this.U;
        int i2 = this.b0;
        int[] iArr = this.C;
        int i3 = iArr[0];
        int i4 = this.u;
        int i5 = this.r;
        float f = this.w;
        int[] iArr2 = this.p0;
        int i6 = iArr2[0];
        float[] fArr = this.k0;
        float f2 = fArr[0];
        o(sb, "    width", i, i2, i3, i4, i5, f, i6);
        int i7 = this.V;
        int i8 = this.c0;
        int i9 = iArr[1];
        int i10 = this.x;
        int i11 = this.s;
        float f3 = this.z;
        int i12 = iArr2[1];
        float f4 = fArr[1];
        o(sb, "    height", i7, i8, i9, i10, i11, f3, i12);
        float f5 = this.W;
        int i13 = this.X;
        if (f5 != 0.0f) {
            sb.append("    dimensionRatio");
            sb.append(" :  [");
            sb.append(f5);
            sb.append(",");
            sb.append(i13);
            sb.append("");
            sb.append("],\n");
        }
        H(sb, "    horizontalBias", this.d0, 0.5f);
        H(sb, "    verticalBias", this.e0, 0.5f);
        G(this.i0, 0, "    horizontalChainStyle", sb);
        G(this.j0, 0, "    verticalChainStyle", sb);
        sb.append("  }");
    }

    public final int q() {
        if (this.g0 == 8) {
            return 0;
        }
        return this.U;
    }

    public final int r() {
        sj sjVar = this.T;
        return (sjVar == null || !(sjVar instanceof tj)) ? this.Y : ((tj) sjVar).x0 + this.Y;
    }

    public final int s() {
        sj sjVar = this.T;
        return (sjVar == null || !(sjVar instanceof tj)) ? this.Z : ((tj) sjVar).y0 + this.Z;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x003a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean t(int r5) {
        /*
            r4 = this;
            r0 = 2
            r1 = 0
            r2 = 1
            if (r5 != 0) goto L1b
            pi r5 = r4.I
            pi r5 = r5.f
            if (r5 == 0) goto Ld
            r5 = r2
            goto Le
        Ld:
            r5 = r1
        Le:
            pi r4 = r4.K
            pi r4 = r4.f
            if (r4 == 0) goto L16
            r4 = r2
            goto L17
        L16:
            r4 = r1
        L17:
            int r5 = r5 + r4
            if (r5 >= r0) goto L3b
            goto L3a
        L1b:
            pi r5 = r4.J
            pi r5 = r5.f
            if (r5 == 0) goto L23
            r5 = r2
            goto L24
        L23:
            r5 = r1
        L24:
            pi r3 = r4.L
            pi r3 = r3.f
            if (r3 == 0) goto L2c
            r3 = r2
            goto L2d
        L2c:
            r3 = r1
        L2d:
            int r5 = r5 + r3
            pi r4 = r4.M
            pi r4 = r4.f
            if (r4 == 0) goto L36
            r4 = r2
            goto L37
        L36:
            r4 = r1
        L37:
            int r5 = r5 + r4
            if (r5 >= r0) goto L3b
        L3a:
            return r2
        L3b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sj.t(int):boolean");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append(this.h0 != null ? gg0.i(new StringBuilder("id: "), this.h0, " ") : "");
        sb.append("(");
        sb.append(this.Y);
        sb.append(", ");
        sb.append(this.Z);
        sb.append(") - (");
        sb.append(this.U);
        sb.append(" x ");
        return gg0.g(sb, this.V, ")");
    }

    public final boolean u(int i, int i2) {
        pi piVar;
        pi piVar2;
        pi piVar3;
        pi piVar4;
        if (i == 0) {
            pi piVar5 = this.I;
            pi piVar6 = piVar5.f;
            if (piVar6 == null || !piVar6.c || (piVar4 = (piVar3 = this.K).f) == null || !piVar4.c) {
                return false;
            }
            return (piVar4.d() - piVar3.e()) - (piVar5.e() + piVar5.f.d()) >= i2;
        }
        pi piVar7 = this.J;
        pi piVar8 = piVar7.f;
        if (piVar8 == null || !piVar8.c || (piVar2 = (piVar = this.L).f) == null || !piVar2.c) {
            return false;
        }
        return (piVar2.d() - piVar.e()) - (piVar7.e() + piVar7.f.d()) >= i2;
    }

    public final void v(int i, int i2, int i3, int i4, sj sjVar) {
        i(i).b(sjVar.i(i2), i3, i4, true);
    }

    public final boolean w(int i) {
        pi piVar;
        pi piVar2;
        int i2 = i * 2;
        pi[] piVarArr = this.Q;
        pi piVar3 = piVarArr[i2];
        pi piVar4 = piVar3.f;
        return (piVar4 == null || piVar4.f == piVar3 || (piVar2 = (piVar = piVarArr[i2 + 1]).f) == null || piVar2.f != piVar) ? false : true;
    }

    public final boolean x() {
        pi piVar = this.I;
        pi piVar2 = piVar.f;
        if (piVar2 != null && piVar2.f == piVar) {
            return true;
        }
        pi piVar3 = this.K;
        pi piVar4 = piVar3.f;
        return piVar4 != null && piVar4.f == piVar3;
    }

    public final boolean y() {
        pi piVar = this.J;
        pi piVar2 = piVar.f;
        if (piVar2 != null && piVar2.f == piVar) {
            return true;
        }
        pi piVar3 = this.L;
        pi piVar4 = piVar3.f;
        return piVar4 != null && piVar4.f == piVar3;
    }

    public final boolean z() {
        return this.g && this.g0 != 8;
    }
}
