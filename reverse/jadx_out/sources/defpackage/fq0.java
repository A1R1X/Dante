package defpackage;

import android.content.res.Resources;
import java.util.Objects;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class fq0 {
    public final Resources a;
    public final Resources.Theme b;

    public fq0(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fq0.class == obj.getClass()) {
            fq0 fq0Var = (fq0) obj;
            if (this.a.equals(fq0Var.a) && Objects.equals(this.b, fq0Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
