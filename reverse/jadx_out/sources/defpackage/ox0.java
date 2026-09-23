package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ox0 implements s50, Serializable {
    public ry d;
    public volatile Object e = vs.o;
    public final Object f = this;

    public ox0(ry ryVar) {
        this.d = ryVar;
    }

    @Override // defpackage.s50
    public final Object getValue() {
        Object objB;
        Object obj = this.e;
        vs vsVar = vs.o;
        if (obj != vsVar) {
            return obj;
        }
        synchronized (this.f) {
            objB = this.e;
            if (objB == vsVar) {
                ry ryVar = this.d;
                ryVar.getClass();
                objB = ryVar.b();
                this.e = objB;
                this.d = null;
            }
        }
        return objB;
    }

    public final String toString() {
        return this.e != vs.o ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
