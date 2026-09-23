package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class yb implements e50, Serializable {
    public transient e50 d;
    public final Object e;
    public final Class f;
    public final String g;
    public final String h;
    public final boolean i;

    public yb(Object obj, Class cls, String str, String str2, boolean z) {
        this.e = obj;
        this.f = cls;
        this.g = str;
        this.h = str2;
        this.i = z;
    }

    public final he c() {
        boolean z = this.i;
        Class cls = this.f;
        if (!z) {
            return jp0.a(cls);
        }
        jp0.a.getClass();
        return new pg0(cls);
    }
}
