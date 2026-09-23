package defpackage;

import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class t extends u implements RandomAccess {
    public final u d;
    public final int e;
    public final int f;

    public t(u uVar, int i, int i2) {
        this.d = uVar;
        this.e = i;
        ym.h(i, i2, uVar.a());
        this.f = i2 - i;
    }

    @Override // defpackage.u
    public final int a() {
        return this.f;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.f;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(c40.j(i, i2, "index: ", ", size: "));
        }
        return this.d.get(this.e + i);
    }

    @Override // defpackage.u, java.util.List
    public final List subList(int i, int i2) {
        ym.h(i, i2, this.f);
        int i3 = this.e;
        return new t(this.d, i + i3, i3 + i2);
    }
}
