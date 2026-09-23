package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.chip.Chip;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ce extends ViewOutlineProvider {
    public final /* synthetic */ Chip a;

    public ce(Chip chip) {
        this.a = chip;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        ee eeVar = this.a.h;
        if (eeVar != null) {
            eeVar.getOutline(outline);
        } else {
            outline.setAlpha(0.0f);
        }
    }
}
