package defpackage;

import java.util.RandomAccess;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ig0 extends u implements RandomAccess {
    public final rb[] d;
    public final int[] e;

    public ig0(rb[] rbVarArr, int[] iArr) {
        this.d = rbVarArr;
        this.e = iArr;
    }

    @Override // defpackage.u
    public final int a() {
        return this.d.length;
    }

    @Override // defpackage.u, java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof rb) {
            return super.contains((rb) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.d[i];
    }

    @Override // defpackage.u, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof rb) {
            return super.indexOf((rb) obj);
        }
        return -1;
    }

    @Override // defpackage.u, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof rb) {
            return super.lastIndexOf((rb) obj);
        }
        return -1;
    }
}
