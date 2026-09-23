package defpackage;

import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class a01 implements b2, rb0 {
    public final /* synthetic */ Toolbar d;

    public /* synthetic */ a01(Toolbar toolbar) {
        this.d = toolbar;
    }

    @Override // defpackage.rb0
    public boolean e(tb0 tb0Var, MenuItem menuItem) {
        return false;
    }

    @Override // defpackage.rb0
    public void k(tb0 tb0Var) {
        Toolbar toolbar = this.d;
        y1 y1Var = toolbar.d.w;
        if (y1Var == null || !y1Var.h()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.J.b).iterator();
            while (it.hasNext()) {
                ((qx) it.next()).a.s();
            }
        }
    }
}
