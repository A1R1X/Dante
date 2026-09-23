package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class n01 implements w8 {
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;

    public /* synthetic */ n01(String str, int i) {
        this.d = i;
        this.e = str;
    }

    @Override // defpackage.w8
    public final l5 d(xq0 xq0Var, lq0 lq0Var) {
        int i = this.d;
        String str = this.e;
        switch (i) {
            case 0:
                lq0Var.getClass();
                l5 l5Var = lq0Var.d;
                if (mh0.f(lq0Var, "Moat")) {
                    return null;
                }
                l5Var.getClass();
                if (((t00) l5Var.d).a("Proxy-Authorization") != null) {
                    return null;
                }
                yh yhVarE = l5Var.e();
                yhVarE.d("Proxy-Authorization", str);
                return yhVarE.b();
            default:
                lq0Var.getClass();
                l5 l5Var2 = lq0Var.d;
                if (mh0.f(lq0Var, "Cloudflare")) {
                    return null;
                }
                l5Var2.getClass();
                if (((t00) l5Var2.d).a("Proxy-Authorization") != null) {
                    return null;
                }
                yh yhVarE2 = l5Var2.e();
                yhVarE2.d("Proxy-Authorization", str);
                return yhVarE2.b();
        }
    }
}
