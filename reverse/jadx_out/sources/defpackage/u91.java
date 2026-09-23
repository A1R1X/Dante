package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class u91 extends mx0 implements hz {
    public int h;
    public /* synthetic */ aw i;
    public /* synthetic */ Object[] j;

    @Override // defpackage.hz
    public final Object a(Object obj, Object obj2, Serializable serializable) {
        u91 u91Var = new u91(3, (ok) serializable);
        u91Var.i = (aw) obj;
        u91Var.j = (Object[]) obj2;
        return u91Var.m(r21.a);
    }

    @Override // defpackage.pk
    public final Object m(Object obj) {
        ak akVar;
        int i = this.h;
        ak akVar2 = null;
        if (i == 0) {
            z11.R(obj);
            aw awVar = this.i;
            ak[] akVarArr = (ak[]) this.j;
            int length = akVarArr.length;
            int i2 = 0;
            while (true) {
                akVar = yj.a;
                if (i2 >= length) {
                    break;
                }
                ak akVar3 = akVarArr[i2];
                if (!a40.a(akVar3, akVar)) {
                    akVar2 = akVar3;
                    break;
                }
                i2++;
            }
            if (akVar2 != null) {
                akVar = akVar2;
            }
            this.h = 1;
            Object objI = awVar.i(akVar, this);
            kl klVar = kl.d;
            if (objI == klVar) {
                return klVar;
            }
        } else {
            if (i != 1) {
                s7.q("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z11.R(obj);
        }
        return r21.a;
    }
}
