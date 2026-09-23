package defpackage;

import androidx.work.CoroutineWorker;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class nl extends mx0 implements gz {
    public final /* synthetic */ int h;
    public int i;
    public final /* synthetic */ CoroutineWorker j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nl(CoroutineWorker coroutineWorker, ok okVar, int i) {
        super(2, okVar);
        this.h = i;
        this.j = coroutineWorker;
    }

    @Override // defpackage.gz
    public final Object g(Object obj, Object obj2) {
        int i = this.h;
        r21 r21Var = r21.a;
        jl jlVar = (jl) obj;
        ok okVar = (ok) obj2;
        switch (i) {
            case 0:
                ((nl) k(okVar, jlVar)).m(r21Var);
                return r21Var;
            default:
                return ((nl) k(okVar, jlVar)).m(r21Var);
        }
    }

    @Override // defpackage.pk
    public final ok k(ok okVar, Object obj) {
        int i = this.h;
        CoroutineWorker coroutineWorker = this.j;
        switch (i) {
            case 0:
                return new nl(coroutineWorker, okVar, 0);
            default:
                return new nl(coroutineWorker, okVar, 1);
        }
    }

    @Override // defpackage.pk
    public final Object m(Object obj) {
        switch (this.h) {
            case 0:
                int i = this.i;
                if (i == 0) {
                    z11.R(obj);
                    this.i = 1;
                    s7.q("Not implemented");
                } else {
                    if (i == 1) {
                        z11.R(obj);
                        return obj;
                    }
                    s7.q("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
            default:
                int i2 = this.i;
                if (i2 != 0) {
                    if (i2 == 1) {
                        z11.R(obj);
                        return obj;
                    }
                    s7.q("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z11.R(obj);
                this.i = 1;
                Object objC = this.j.c(this);
                kl klVar = kl.d;
                return objC == klVar ? klVar : objC;
        }
    }
}
