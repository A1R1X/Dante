package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class e30 implements Iterable, f50 {
    public final /* synthetic */ int d;
    public final Object e;

    public /* synthetic */ e30(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case 0:
                return new fs(((Iterable) ((pg) obj).e).iterator());
            default:
                return new go((ho) obj);
        }
    }
}
