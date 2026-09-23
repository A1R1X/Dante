package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class p8 implements gs0 {
    public final /* synthetic */ int a;
    public final Object b;

    public p8(wz wzVar) {
        this.a = 2;
        lp0 lp0Var = lp0.l;
        this.b = wzVar;
    }

    @Override // defpackage.gs0
    public final Iterator iterator() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return new r((Object[]) obj);
            case 1:
                return ((Iterable) obj).iterator();
            case 2:
                return new b00(this);
            case 3:
                return new t60(this);
            case 4:
                return (Iterator) obj;
            default:
                return new s60((CharSequence) obj);
        }
    }

    public /* synthetic */ p8(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
