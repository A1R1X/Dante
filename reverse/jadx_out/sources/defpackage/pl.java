package defpackage;

import androidx.work.impl.WorkDatabase_Impl;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class pl extends mx0 implements gz {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ WorkDatabase_Impl j;
    public final /* synthetic */ aw k;
    public final /* synthetic */ String[] l;
    public final /* synthetic */ ma1 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pl(WorkDatabase_Impl workDatabase_Impl, aw awVar, String[] strArr, ma1 ma1Var, ok okVar) {
        super(2, okVar);
        this.j = workDatabase_Impl;
        this.k = awVar;
        this.l = strArr;
        this.m = ma1Var;
    }

    @Override // defpackage.gz
    public final Object g(Object obj, Object obj2) {
        return ((pl) k((ok) obj2, (jl) obj)).m(r21.a);
    }

    @Override // defpackage.pk
    public final ok k(ok okVar, Object obj) {
        pl plVar = new pl(this.j, this.k, this.l, this.m, okVar);
        plVar.i = obj;
        return plVar;
    }

    @Override // defpackage.pk
    public final Object m(Object obj) {
        int i = this.h;
        r21 r21Var = r21.a;
        if (i != 0) {
            if (i == 1) {
                z11.R(obj);
                return r21Var;
            }
            s7.q("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z11.R(obj);
        jl jlVar = (jl) this.i;
        lb lbVarA = ym.a(-1, 0, 6);
        fa1 fa1Var = new fa1(this.l, lbVarA);
        lbVarA.g(r21Var);
        if (jlVar.b().l(v01.d) != null) {
            s7.m();
            return null;
        }
        WorkDatabase_Impl workDatabase_Impl = this.j;
        Map map = workDatabase_Impl.j;
        Object objP = map.get("QueryDispatcher");
        if (objP == null) {
            Executor executor = workDatabase_Impl.b;
            if (executor == null) {
                a40.H("internalQueryExecutor");
                throw null;
            }
            objP = ym.p(executor);
            map.put("QueryDispatcher", objP);
        }
        lb lbVarA2 = ym.a(0, 0, 7);
        c.C(jlVar, (fl) objP, 0, new lj(workDatabase_Impl, fa1Var, lbVarA, this.m, lbVarA2, null), 2);
        this.h = 1;
        Object objK = nf0.k(this.k, lbVarA2, true, this);
        kl klVar = kl.d;
        if (objK != klVar) {
            objK = r21Var;
        }
        return objK == klVar ? klVar : r21Var;
    }
}
