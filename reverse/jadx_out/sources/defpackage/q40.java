package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class q40 extends yb1 {
    public static final /* synthetic */ int z = 0;

    @Override // defpackage.yb1
    /* renamed from: A */
    public final vb1 j() {
        vb1 vb1VarB = B();
        if (vb1VarB == null) {
            return null;
        }
        p40 p40Var = new p40(vb1VarB);
        p40Var.d = -1;
        p40Var.e = -1L;
        p40Var.f = 0;
        p40Var.j = new zz();
        p40Var.k = -1L;
        p40Var.l = -1L;
        p40Var.n = -1L;
        p40Var.j(vb1VarB.getName());
        byte[] extra = vb1VarB.getExtra();
        if (extra != null) {
            p40Var.h(ev.b(extra, ub1.e));
        } else {
            p40Var.g();
        }
        p40Var.setMethod(vb1VarB.d);
        p40Var.e = vb1VarB.e;
        p40Var.h(vb1VarB.a());
        p40Var.f = vb1VarB.f;
        zz zzVar = vb1VarB.j;
        p40Var.j = zzVar != null ? (zz) zzVar.clone() : null;
        return p40Var;
    }

    @Override // defpackage.yb1, defpackage.z7
    public final x7 j() {
        vb1 vb1VarB = B();
        if (vb1VarB == null) {
            return null;
        }
        p40 p40Var = new p40(vb1VarB);
        p40Var.d = -1;
        p40Var.e = -1L;
        p40Var.f = 0;
        p40Var.j = new zz();
        p40Var.k = -1L;
        p40Var.l = -1L;
        p40Var.n = -1L;
        p40Var.j(vb1VarB.getName());
        byte[] extra = vb1VarB.getExtra();
        if (extra != null) {
            p40Var.h(ev.b(extra, ub1.e));
        } else {
            p40Var.g();
        }
        p40Var.setMethod(vb1VarB.d);
        p40Var.e = vb1VarB.e;
        p40Var.h(vb1VarB.a());
        p40Var.f = vb1VarB.f;
        zz zzVar = vb1VarB.j;
        p40Var.j = zzVar != null ? (zz) zzVar.clone() : null;
        return p40Var;
    }
}
