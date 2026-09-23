package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class z21 implements s50, Serializable {
    public ry d;
    public Object e;

    @Override // defpackage.s50
    public final Object getValue() {
        if (this.e == vs.o) {
            ry ryVar = this.d;
            ryVar.getClass();
            this.e = ryVar.b();
            this.d = null;
        }
        return this.e;
    }

    public final String toString() {
        return this.e != vs.o ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
