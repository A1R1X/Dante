package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class n21 extends mx0 implements iz {
    public int h;
    public /* synthetic */ Throwable i;
    public /* synthetic */ long j;

    @Override // defpackage.iz
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        long jLongValue = ((Number) obj3).longValue();
        n21 n21Var = new n21(4, (ok) obj4);
        n21Var.i = (Throwable) obj2;
        n21Var.j = jLongValue;
        return n21Var.m(r21.a);
    }

    @Override // defpackage.pk
    public final Object m(Object obj) {
        int i = this.h;
        if (i == 0) {
            z11.R(obj);
            Throwable th = this.i;
            long j = this.j;
            sb.g().f(o21.a, "Cannot check for unfinished work", th);
            long jMin = Math.min(j * 30000, o21.b);
            this.h = 1;
            Object objJ = nf0.j(jMin, this);
            kl klVar = kl.d;
            if (objJ == klVar) {
                return klVar;
            }
        } else {
            if (i != 1) {
                s7.q("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z11.R(obj);
        }
        return Boolean.TRUE;
    }
}
