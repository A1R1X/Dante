package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class p50 implements oz, Serializable {
    public final int d;

    public p50(int i) {
        this.d = i;
    }

    @Override // defpackage.oz
    public final int d() {
        return this.d;
    }

    public final String toString() {
        jp0.a.getClass();
        String string = getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }
}
