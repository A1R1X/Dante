package defpackage;

import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.datepicker.c;
import java.util.Calendar;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ya0 implements View.OnClickListener {
    public final /* synthetic */ int d;
    public final Object e;
    public final /* synthetic */ Object f;

    public ya0(h01 h01Var) {
        this.d = 2;
        this.f = h01Var;
        Context context = h01Var.a.getContext();
        CharSequence charSequence = h01Var.h;
        r1 r1Var = new r1();
        r1Var.e = 4096;
        r1Var.g = 4096;
        r1Var.l = null;
        r1Var.m = null;
        r1Var.n = false;
        r1Var.o = false;
        r1Var.p = 16;
        r1Var.i = context;
        r1Var.a = charSequence;
        this.e = r1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.d;
        Object obj = this.e;
        Object obj2 = this.f;
        switch (i) {
            case 0:
                db0 db0Var = (db0) obj2;
                int iO0 = ((LinearLayoutManager) db0Var.d0.getLayoutManager()).O0() - 1;
                if (iO0 >= 0) {
                    Calendar calendarA = h31.a(((c) obj).c.d.d);
                    calendarA.add(2, iO0);
                    db0Var.F(new vc0(calendarA));
                    break;
                }
                break;
            case 1:
                db0 db0Var2 = (db0) obj2;
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) db0Var2.d0.getLayoutManager();
                View viewQ0 = linearLayoutManager.Q0(0, linearLayoutManager.v(), false);
                int iL = (viewQ0 == null ? -1 : oo0.L(viewQ0)) + 1;
                if (iL < db0Var2.d0.getAdapter().a()) {
                    Calendar calendarA2 = h31.a(((c) obj).c.d.d);
                    calendarA2.add(2, iL);
                    db0Var2.F(new vc0(calendarA2));
                    break;
                }
                break;
            default:
                h01 h01Var = (h01) obj2;
                Window.Callback callback = h01Var.k;
                if (callback != null && h01Var.l) {
                    callback.onMenuItemSelected(0, (r1) obj);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ya0(db0 db0Var, c cVar, int i) {
        this.d = i;
        this.f = db0Var;
        this.e = cVar;
    }
}
