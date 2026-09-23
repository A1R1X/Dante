package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import com.kiberportal.lite.SettingsActivity;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class kv extends so0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kv(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.so0
    public void a(RecyclerView recyclerView, int i) {
        switch (this.a) {
            case 1:
                SettingsActivity settingsActivity = (SettingsActivity) this.b;
                if (i != 0) {
                    int i2 = SettingsActivity.N0;
                    settingsActivity.N(true);
                    break;
                } else {
                    int i3 = SettingsActivity.N0;
                    settingsActivity.N(false);
                    break;
                }
        }
    }

    @Override // defpackage.so0
    public void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                mv mvVar = (mv) this.b;
                int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
                int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
                int i3 = mvVar.a;
                int iComputeVerticalScrollRange = mvVar.s.computeVerticalScrollRange();
                int i4 = mvVar.r;
                mvVar.t = iComputeVerticalScrollRange - i4 > 0 && i4 >= i3;
                int iComputeHorizontalScrollRange = mvVar.s.computeHorizontalScrollRange();
                int i5 = mvVar.q;
                boolean z = iComputeHorizontalScrollRange - i5 > 0 && i5 >= i3;
                mvVar.u = z;
                boolean z2 = mvVar.t;
                if (!z2 && !z) {
                    if (mvVar.v != 0) {
                        mvVar.j(0);
                        break;
                    }
                } else {
                    if (z2) {
                        float f = i4;
                        mvVar.l = (int) ((((f / 2.0f) + iComputeVerticalScrollOffset) * f) / iComputeVerticalScrollRange);
                        mvVar.k = Math.min(i4, (i4 * i4) / iComputeVerticalScrollRange);
                    }
                    if (mvVar.u) {
                        float f2 = iComputeHorizontalScrollOffset;
                        float f3 = i5;
                        mvVar.o = (int) ((((f3 / 2.0f) + f2) * f3) / iComputeHorizontalScrollRange);
                        mvVar.n = Math.min(i5, (i5 * i5) / iComputeHorizontalScrollRange);
                    }
                    int i6 = mvVar.v;
                    if (i6 == 0 || i6 == 1) {
                        mvVar.j(1);
                        break;
                    }
                }
                break;
        }
    }
}
