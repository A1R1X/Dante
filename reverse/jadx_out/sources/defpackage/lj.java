package defpackage;

import androidx.work.impl.WorkDatabase_Impl;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class lj extends mx0 implements gz {
    public final /* synthetic */ int h = 1;
    public int i;
    public Object j;
    public Object k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj(WorkDatabase_Impl workDatabase_Impl, fa1 fa1Var, lb lbVar, ma1 ma1Var, lb lbVar2, ok okVar) {
        super(2, okVar);
        this.k = workDatabase_Impl;
        this.l = fa1Var;
        this.m = lbVar;
        this.n = ma1Var;
        this.o = lbVar2;
    }

    @Override // defpackage.gz
    public final Object g(Object obj, Object obj2) {
        int i = this.h;
        r21 r21Var = r21.a;
        jl jlVar = (jl) obj;
        ok okVar = (ok) obj2;
        switch (i) {
        }
        return ((lj) k(okVar, jlVar)).m(r21Var);
    }

    @Override // defpackage.pk
    public final ok k(ok okVar, Object obj) {
        int i = this.h;
        Object obj2 = this.o;
        Object obj3 = this.n;
        Object obj4 = this.m;
        switch (i) {
            case 0:
                lj ljVar = new lj((r70) obj4, (s00) obj3, (la1) obj2, okVar);
                ljVar.l = obj;
                return ljVar;
            default:
                return new lj((WorkDatabase_Impl) this.k, (fa1) this.l, (lb) obj4, (ma1) obj3, (lb) obj2, okVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0157 A[Catch: all -> 0x0029, TRY_LEAVE, TryCatch #4 {all -> 0x0029, blocks: (B:9:0x0023, B:63:0x0144, B:66:0x014f, B:68:0x0157, B:15:0x0037, B:62:0x013b), top: B:119:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0172  */
    /* JADX WARN: Type inference failed for: r6v0, types: [d50, java.lang.Object, kl] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x016e -> B:63:0x0144). Please report as a decompilation issue!!! */
    @Override // defpackage.pk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lj.m(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj(r70 r70Var, s00 s00Var, la1 la1Var, ok okVar) {
        super(2, okVar);
        this.m = r70Var;
        this.n = s00Var;
        this.o = la1Var;
    }
}
