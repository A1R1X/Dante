package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class qz {
    public int a;
    public int b;
    public int[] c;
    public int d;

    public final void a(int i, int i2) {
        if (i < 0) {
            s7.h("Layout positions must be non-negative");
            return;
        }
        if (i2 < 0) {
            s7.h("Pixel distance must be non-negative");
            return;
        }
        int i3 = this.d;
        int i4 = i3 * 2;
        int[] iArr = this.c;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.c = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i4 >= iArr.length) {
            int[] iArr3 = new int[i3 * 4];
            this.c = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = this.c;
        iArr4[i4] = i;
        iArr4[i4 + 1] = i2;
        this.d++;
    }

    public final void b(RecyclerView recyclerView, boolean z) {
        this.d = 0;
        int[] iArr = this.c;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        oo0 oo0Var = recyclerView.p;
        if (recyclerView.o == null || oo0Var == null || !oo0Var.i) {
            return;
        }
        if (z) {
            if (!recyclerView.g.k()) {
                oo0Var.i(recyclerView.o.a(), this);
            }
        } else if (!recyclerView.L()) {
            oo0Var.h(this.a, this.b, recyclerView.i0, this);
        }
        int i = this.d;
        if (i > oo0Var.j) {
            oo0Var.j = i;
            oo0Var.k = z;
            recyclerView.e.k();
        }
    }
}
