package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class kd implements yv {
    public final bl a;
    public final int b;
    public final int c;

    public kd(bl blVar, int i, int i2) {
        this.a = blVar;
        this.b = i;
        this.c = i2;
    }

    @Override // defpackage.yv
    public Object a(aw awVar, pk pkVar) throws Throwable {
        b4 b4Var = new b4(awVar, this, null, 1);
        xr0 xr0Var = new xr0(pkVar, pkVar.e());
        Object objL = ym.L(xr0Var, xr0Var, b4Var);
        return objL == kl.d ? objL : r21.a;
    }

    public abstract Object b(ml0 ml0Var, ok okVar);

    public abstract kd c(bl blVar, int i, int i2);

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        yt ytVar = yt.d;
        bl blVar = this.a;
        if (blVar != ytVar) {
            arrayList.add("context=" + blVar);
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        int i2 = this.c;
        if (i2 != 1) {
            arrayList.add("onBufferOverflow=".concat(i2 != 1 ? i2 != 2 ? i2 != 3 ? "null" : "DROP_LATEST" : "DROP_OLDEST" : "SUSPEND"));
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        return c40.l(sb, ig.x0(arrayList, ", ", null, 62), ']');
    }
}
