package defpackage;

import java.util.Random;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class y extends on0 {
    @Override // defpackage.on0
    public final int a(int i) {
        return (g().nextInt() >>> (32 - i)) & ((-i) >> 31);
    }

    @Override // defpackage.on0
    public final float b() {
        return g().nextFloat();
    }

    @Override // defpackage.on0
    public final int c() {
        return g().nextInt();
    }

    @Override // defpackage.on0
    public final long e() {
        return g().nextLong();
    }

    public abstract Random g();

    public final int h(int i) {
        return g().nextInt(i);
    }
}
