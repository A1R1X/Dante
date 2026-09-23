package defpackage;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class zb0 extends FrameLayout implements gg {
    public final CollapsibleActionView d;

    /* JADX WARN: Multi-variable type inference failed */
    public zb0(View view) {
        super(view.getContext());
        this.d = (CollapsibleActionView) view;
        addView(view);
    }
}
