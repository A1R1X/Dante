package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class bb1 extends mx0 implements gz {
    public final /* synthetic */ int h;
    public int i;
    public final /* synthetic */ eb1 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bb1(eb1 eb1Var, ok okVar, int i) {
        super(2, okVar);
        this.h = i;
        this.j = eb1Var;
    }

    @Override // defpackage.gz
    public final Object g(Object obj, Object obj2) {
        int i = this.h;
        r21 r21Var = r21.a;
        jl jlVar = (jl) obj;
        ok okVar = (ok) obj2;
        switch (i) {
        }
        return ((bb1) k(okVar, jlVar)).m(r21Var);
    }

    @Override // defpackage.pk
    public final ok k(ok okVar, Object obj) {
        int i = this.h;
        eb1 eb1Var = this.j;
        switch (i) {
            case 0:
                return new bb1(eb1Var, okVar, 0);
            default:
                return new bb1(eb1Var, okVar, 1);
        }
    }

    @Override // defpackage.pk
    public final Object m(Object obj) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Object xa1Var;
        int i = this.h;
        kl klVar = kl.d;
        eb1 eb1Var = this.j;
        ok okVar = null;
        switch (i) {
            case 0:
                int i2 = this.i;
                if (i2 == 0) {
                    z11.R(obj);
                    this.i = 1;
                    Object objA = eb1.a(eb1Var, this);
                    return objA == klVar ? klVar : objA;
                }
                if (i2 == 1) {
                    z11.R(obj);
                    return obj;
                }
                s7.q("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                int i3 = this.i;
                try {
                    if (i3 == 0) {
                        z11.R(obj);
                        x40 x40Var = eb1Var.m;
                        bb1 bb1Var = new bb1(eb1Var, okVar, 0);
                        this.i = 1;
                        obj = c.U(x40Var, bb1Var, this);
                        if (obj == klVar) {
                            return klVar;
                        }
                    } else {
                        if (i3 != 1) {
                            s7.q("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z11.R(obj);
                    }
                    xa1Var = (ab1) obj;
                } catch (ua1 e) {
                    xa1Var = new za1(e.d);
                } catch (CancellationException unused) {
                    xa1Var = new xa1();
                } catch (Throwable th) {
                    sb.g().f(fb1.a, "Unexpected error in WorkerWrapper", th);
                    xa1Var = new xa1();
                }
                Object objN = eb1Var.h.n(new o01(xa1Var, 2, eb1Var));
                objN.getClass();
                return objN;
        }
    }
}
