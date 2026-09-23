package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class a6 extends cx {
    public final /* synthetic */ h6 m;
    public final /* synthetic */ k6 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(k6 k6Var, k6 k6Var2, h6 h6Var) {
        super(k6Var2);
        this.n = k6Var;
        this.m = h6Var;
    }

    @Override // defpackage.cx
    public final wu0 b() {
        return this.m;
    }

    @Override // defpackage.cx
    public final boolean c() {
        k6 k6Var = this.n;
        if (k6Var.getInternalPopup().b()) {
            return true;
        }
        k6Var.i.n(k6Var.getTextDirection(), k6Var.getTextAlignment());
        return true;
    }
}
