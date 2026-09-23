package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class vv implements gs0 {
    public final gs0 a;
    public final boolean b;
    public final cz c;

    public vv(gs0 gs0Var, boolean z, cz czVar) {
        this.a = gs0Var;
        this.b = z;
        this.c = czVar;
    }

    @Override // defpackage.gs0
    public final Iterator iterator() {
        return new uv(this);
    }
}
