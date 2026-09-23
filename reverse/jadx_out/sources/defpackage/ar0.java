package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ar0 {
    public o81 a;
    public ArrayList b;

    public static long a(oo ooVar, long j) {
        o81 o81Var = ooVar.d;
        ArrayList arrayList = ooVar.k;
        if (o81Var instanceof u00) {
            return j;
        }
        int size = arrayList.size();
        long jMin = j;
        for (int i = 0; i < size; i++) {
            ko koVar = (ko) arrayList.get(i);
            if (koVar instanceof oo) {
                oo ooVar2 = (oo) koVar;
                if (ooVar2.d != o81Var) {
                    jMin = Math.min(jMin, a(ooVar2, ooVar2.f + j));
                }
            }
        }
        oo ooVar3 = o81Var.i;
        oo ooVar4 = o81Var.h;
        if (ooVar != ooVar3) {
            return jMin;
        }
        long j2 = j - o81Var.j();
        return Math.min(Math.min(jMin, a(ooVar4, j2)), j2 - ooVar4.f);
    }

    public static long b(oo ooVar, long j) {
        o81 o81Var = ooVar.d;
        ArrayList arrayList = ooVar.k;
        if (o81Var instanceof u00) {
            return j;
        }
        int size = arrayList.size();
        long jMax = j;
        for (int i = 0; i < size; i++) {
            ko koVar = (ko) arrayList.get(i);
            if (koVar instanceof oo) {
                oo ooVar2 = (oo) koVar;
                if (ooVar2.d != o81Var) {
                    jMax = Math.max(jMax, b(ooVar2, ooVar2.f + j));
                }
            }
        }
        oo ooVar3 = o81Var.h;
        oo ooVar4 = o81Var.i;
        if (ooVar != ooVar3) {
            return jMax;
        }
        long j2 = o81Var.j() + j;
        return Math.max(Math.max(jMax, b(ooVar4, j2)), j2 - ooVar4.f);
    }
}
