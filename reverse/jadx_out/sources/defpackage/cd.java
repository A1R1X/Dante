package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class cd extends o81 {
    public final ArrayList k;
    public int l;

    public cd(sj sjVar, int i) {
        sj sjVar2;
        super(sjVar);
        ArrayList arrayList = new ArrayList();
        this.k = arrayList;
        this.f = i;
        sj sjVar3 = this.b;
        sj sjVarM = sjVar3.m(i);
        while (true) {
            sjVar2 = sjVar3;
            sjVar3 = sjVarM;
            if (sjVar3 == null) {
                break;
            } else {
                sjVarM = sjVar3.m(this.f);
            }
        }
        this.b = sjVar2;
        int i2 = this.f;
        arrayList.add(i2 == 0 ? sjVar2.d : i2 == 1 ? sjVar2.e : null);
        sj sjVarL = sjVar2.l(this.f);
        while (sjVarL != null) {
            int i3 = this.f;
            arrayList.add(i3 == 0 ? sjVarL.d : i3 == 1 ? sjVarL.e : null);
            sjVarL = sjVarL.l(this.f);
        }
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            o81 o81Var = (o81) obj;
            int i5 = this.f;
            if (i5 == 0) {
                o81Var.b.b = this;
            } else if (i5 == 1) {
                o81Var.b.c = this;
            }
        }
        if (this.f == 0 && ((tj) this.b.T).v0 && arrayList.size() > 1) {
            this.b = ((o81) arrayList.get(arrayList.size() - 1)).b;
        }
        int i6 = this.f;
        sj sjVar4 = this.b;
        this.l = i6 == 0 ? sjVar4.i0 : sjVar4.j0;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00dd  */
    @Override // defpackage.ko
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(defpackage.ko r28) {
        /*
            Method dump skipped, instructions count: 943
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd.a(ko):void");
    }

    @Override // defpackage.o81
    public final void d() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((o81) obj).d();
        }
        int size2 = arrayList.size();
        if (size2 < 1) {
            return;
        }
        sj sjVar = ((o81) arrayList.get(0)).b;
        sj sjVar2 = ((o81) arrayList.get(size2 - 1)).b;
        int i2 = this.f;
        oo ooVar = this.i;
        oo ooVar2 = this.h;
        if (i2 == 0) {
            pi piVar = sjVar.I;
            pi piVar2 = sjVar2.K;
            oo ooVarI = o81.i(piVar, 0);
            int iE = piVar.e();
            sj sjVarM = m();
            if (sjVarM != null) {
                iE = sjVarM.I.e();
            }
            if (ooVarI != null) {
                o81.b(ooVar2, ooVarI, iE);
            }
            oo ooVarI2 = o81.i(piVar2, 0);
            int iE2 = piVar2.e();
            sj sjVarN = n();
            if (sjVarN != null) {
                iE2 = sjVarN.K.e();
            }
            if (ooVarI2 != null) {
                o81.b(ooVar, ooVarI2, -iE2);
            }
        } else {
            pi piVar3 = sjVar.J;
            pi piVar4 = sjVar2.L;
            oo ooVarI3 = o81.i(piVar3, 1);
            int iE3 = piVar3.e();
            sj sjVarM2 = m();
            if (sjVarM2 != null) {
                iE3 = sjVarM2.J.e();
            }
            if (ooVarI3 != null) {
                o81.b(ooVar2, ooVarI3, iE3);
            }
            oo ooVarI4 = o81.i(piVar4, 1);
            int iE4 = piVar4.e();
            sj sjVarN2 = n();
            if (sjVarN2 != null) {
                iE4 = sjVarN2.L.e();
            }
            if (ooVarI4 != null) {
                o81.b(ooVar, ooVarI4, -iE4);
            }
        }
        ooVar2.a = this;
        ooVar.a = this;
    }

    @Override // defpackage.o81
    public final void e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i >= arrayList.size()) {
                return;
            }
            ((o81) arrayList.get(i)).e();
            i++;
        }
    }

    @Override // defpackage.o81
    public final void f() {
        this.c = null;
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((o81) obj).f();
        }
    }

    @Override // defpackage.o81
    public final long j() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            j = r4.i.f + ((o81) arrayList.get(i)).j() + j + r4.h.f;
        }
        return j;
    }

    @Override // defpackage.o81
    public final boolean k() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!((o81) arrayList.get(i)).k()) {
                return false;
            }
        }
        return true;
    }

    public final sj m() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i >= arrayList.size()) {
                return null;
            }
            sj sjVar = ((o81) arrayList.get(i)).b;
            if (sjVar.g0 != 8) {
                return sjVar;
            }
            i++;
        }
    }

    public final sj n() {
        ArrayList arrayList = this.k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            sj sjVar = ((o81) arrayList.get(size)).b;
            if (sjVar.g0 != 8) {
                return sjVar;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f == 0 ? "horizontal : " : "vertical : ");
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sb.append("<");
            sb.append((o81) obj);
            sb.append("> ");
        }
        return sb.toString();
    }
}
