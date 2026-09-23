package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class k91 extends j91 {
    public k91(q91 q91Var, WindowInsets windowInsets) {
        super(q91Var, windowInsets);
    }

    @Override // defpackage.n91
    public q91 a() {
        return q91.g(null, this.c.consumeDisplayCutout());
    }

    @Override // defpackage.n91
    public zp e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new zp(displayCutout);
    }

    @Override // defpackage.i91, defpackage.n91
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k91)) {
            return false;
        }
        k91 k91Var = (k91) obj;
        return Objects.equals(this.c, k91Var.c) && Objects.equals(this.g, k91Var.g);
    }

    @Override // defpackage.n91
    public int hashCode() {
        return this.c.hashCode();
    }
}
