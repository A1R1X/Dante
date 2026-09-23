package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ug extends mx0 implements gz {
    public int h;
    public final /* synthetic */ yv[] i;
    public final /* synthetic */ int j;
    public final /* synthetic */ AtomicInteger k;
    public final /* synthetic */ lb l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ug(yv[] yvVarArr, int i, AtomicInteger atomicInteger, lb lbVar, ok okVar) {
        super(2, okVar);
        this.i = yvVarArr;
        this.j = i;
        this.k = atomicInteger;
        this.l = lbVar;
    }

    @Override // defpackage.gz
    public final Object g(Object obj, Object obj2) {
        return ((ug) k((ok) obj2, (jl) obj)).m(r21.a);
    }

    @Override // defpackage.pk
    public final ok k(ok okVar, Object obj) {
        return new ug(this.i, this.j, this.k, this.l, okVar);
    }

    @Override // defpackage.pk
    public final Object m(Object obj) {
        int i = this.h;
        AtomicInteger atomicInteger = this.k;
        lb lbVar = this.l;
        try {
            if (i == 0) {
                z11.R(obj);
                yv[] yvVarArr = this.i;
                int i2 = this.j;
                yv yvVar = yvVarArr[i2];
                tg tgVar = new tg(lbVar, i2);
                this.h = 1;
                Object objA = yvVar.a(tgVar, this);
                kl klVar = kl.d;
                if (objA == klVar) {
                    return klVar;
                }
            } else {
                if (i != 1) {
                    s7.q("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z11.R(obj);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                lbVar.h(null);
            }
            return r21.a;
        } finally {
            if (atomicInteger.decrementAndGet() == 0) {
                lbVar.h(null);
            }
        }
    }
}
