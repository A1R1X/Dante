package defpackage;

import android.net.Uri;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class uj {
    public final Uri a;
    public final boolean b;

    public uj(Uri uri, boolean z) {
        this.a = uri;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!uj.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        uj ujVar = (uj) obj;
        return this.a.equals(ujVar.a) && this.b == ujVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }
}
