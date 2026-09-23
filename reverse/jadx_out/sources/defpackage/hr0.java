package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class hr0 extends p50 implements gz {
    public final /* synthetic */ er0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr0(er0 er0Var) {
        super(2);
        this.e = er0Var;
    }

    @Override // defpackage.gz
    public final Object g(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        zk zkVar = (zk) obj2;
        al key = zkVar.getKey();
        zk zkVarL = this.e.h.l(key);
        if (key != vs.h) {
            return Integer.valueOf(zkVar != zkVarL ? Integer.MIN_VALUE : iIntValue + 1);
        }
        d50 d50Var = (d50) zkVarL;
        d50 parent = (d50) zkVar;
        while (true) {
            if (parent != null) {
                if (parent == d50Var || !(parent instanceof xr0)) {
                    break;
                }
                xd xdVar = (xd) d50.e.get(parent);
                parent = xdVar != null ? xdVar.getParent() : null;
            } else {
                parent = null;
                break;
            }
        }
        if (parent == d50Var) {
            if (d50Var != null) {
                iIntValue++;
            }
            return Integer.valueOf(iIntValue);
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + parent + ", expected child of " + d50Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }
}
