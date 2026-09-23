package defpackage;

import android.graphics.Typeface;
import com.google.android.material.chip.Chip;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class be extends a40 {
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;

    public /* synthetic */ be(int i, Object obj) {
        this.g = i;
        this.h = obj;
    }

    @Override // defpackage.a40
    public final void y(int i) {
        switch (this.g) {
            case 0:
                break;
            default:
                wy0 wy0Var = (wy0) this.h;
                wy0Var.d = true;
                ee eeVar = (ee) wy0Var.e.get();
                if (eeVar != null) {
                    eeVar.u();
                    eeVar.invalidateSelf();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.a40
    public final void z(Typeface typeface, boolean z) {
        int i = this.g;
        Object obj = this.h;
        switch (i) {
            case 0:
                Chip chip = (Chip) obj;
                ee eeVar = chip.h;
                chip.setText(eeVar.F0 ? eeVar.H : chip.getText());
                chip.requestLayout();
                chip.invalidate();
                break;
            default:
                if (!z) {
                    wy0 wy0Var = (wy0) obj;
                    wy0Var.d = true;
                    ee eeVar2 = (ee) wy0Var.e.get();
                    if (eeVar2 != null) {
                        eeVar2.u();
                        eeVar2.invalidateSelf();
                        break;
                    }
                }
                break;
        }
    }

    private final void K(int i) {
    }
}
