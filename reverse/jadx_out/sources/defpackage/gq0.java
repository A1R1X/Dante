package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.kiberportal.lite.WarpConfigsActivity;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class gq0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ gq0(int i, int i2, Object obj) {
        this.d = i2;
        this.f = obj;
        this.e = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.d) {
            case 0:
                ((nf0) this.f).z(this.e);
                return;
            case 1:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f;
                int i = this.e;
                View view = (View) sideSheetBehavior.p.get();
                if (view != null) {
                    sideSheetBehavior.t(view, i, false);
                    return;
                }
                return;
            default:
                WarpConfigsActivity warpConfigsActivity = (WarpConfigsActivity) this.f;
                int i2 = this.e;
                List list = WarpConfigsActivity.c0;
                try {
                    RecyclerView recyclerView = warpConfigsActivity.J;
                    if (recyclerView != null) {
                        recyclerView.c0(i2);
                        return;
                    } else {
                        a40.H("rvConfigs");
                        throw null;
                    }
                } catch (Throwable unused) {
                    return;
                }
        }
    }
}
