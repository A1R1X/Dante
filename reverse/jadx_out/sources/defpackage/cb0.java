package defpackage;

import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.datepicker.c;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class cb0 extends so0 {
    public final /* synthetic */ c a;
    public final /* synthetic */ MaterialButton b;
    public final /* synthetic */ db0 c;

    public cb0(db0 db0Var, c cVar, MaterialButton materialButton) {
        this.c = db0Var;
        this.a = cVar;
        this.b = materialButton;
    }

    @Override // defpackage.so0
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            recyclerView.announceForAccessibility(this.b.getText());
        }
    }

    @Override // defpackage.so0
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int iO0;
        wb wbVar = this.a.c;
        db0 db0Var = this.c;
        RecyclerView recyclerView2 = db0Var.d0;
        if (i < 0) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView2.getLayoutManager();
            View viewQ0 = linearLayoutManager.Q0(0, linearLayoutManager.v(), false);
            iO0 = viewQ0 == null ? -1 : oo0.L(viewQ0);
        } else {
            iO0 = ((LinearLayoutManager) recyclerView2.getLayoutManager()).O0();
        }
        Calendar calendarA = h31.a(wbVar.d.d);
        calendarA.add(2, iO0);
        db0Var.Z = new vc0(calendarA);
        Calendar calendarA2 = h31.a(wbVar.d.d);
        calendarA2.add(2, iO0);
        calendarA2.set(5, 1);
        Calendar calendarA3 = h31.a(calendarA2);
        calendarA3.get(2);
        calendarA3.get(1);
        calendarA3.getMaximum(7);
        calendarA3.getActualMaximum(5);
        calendarA3.getTimeInMillis();
        long timeInMillis = calendarA3.getTimeInMillis();
        Locale locale = Locale.getDefault();
        AtomicReference atomicReference = h31.a;
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("yMMMM", locale);
        instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
        instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        this.b.setText(instanceForSkeleton.format(new Date(timeInMillis)));
    }
}
