package com.google.android.material.datepicker;

import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import defpackage.ep0;
import defpackage.g81;
import defpackage.go0;
import defpackage.h31;
import defpackage.jb0;
import defpackage.po0;
import defpackage.s7;
import defpackage.vc0;
import defpackage.wb;
import defpackage.wc0;
import go.kiberportal.gojni.R;
import java.util.Calendar;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class c extends go0 {
    public final wb c;
    public final g81 d;
    public final int e;

    public c(ContextThemeWrapper contextThemeWrapper, wb wbVar, g81 g81Var) {
        vc0 vc0Var = wbVar.d;
        vc0 vc0Var2 = wbVar.e;
        vc0 vc0Var3 = wbVar.g;
        if (vc0Var.d.compareTo(vc0Var3.d) > 0) {
            s7.h("firstPage cannot be after currentPage");
            throw null;
        }
        if (vc0Var3.d.compareTo(vc0Var2.d) > 0) {
            s7.h("currentPage cannot be after lastPage");
            throw null;
        }
        this.e = (contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * wc0.d) + (jb0.I(contextThemeWrapper, android.R.attr.windowFullscreen) ? contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) : 0);
        this.c = wbVar;
        this.d = g81Var;
        if (this.a.a()) {
            s7.q("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            throw null;
        }
        this.b = true;
    }

    @Override // defpackage.go0
    public final int a() {
        return this.c.j;
    }

    @Override // defpackage.go0
    public final long b(int i) {
        Calendar calendarA = h31.a(this.c.d.d);
        calendarA.add(2, i);
        calendarA.set(5, 1);
        Calendar calendarA2 = h31.a(calendarA);
        calendarA2.get(2);
        calendarA2.get(1);
        calendarA2.getMaximum(7);
        calendarA2.getActualMaximum(5);
        calendarA2.getTimeInMillis();
        return calendarA2.getTimeInMillis();
    }

    @Override // defpackage.go0
    public final void c(ep0 ep0Var, int i) {
        b bVar = (b) ep0Var;
        wb wbVar = this.c;
        Calendar calendarA = h31.a(wbVar.d.d);
        calendarA.add(2, i);
        vc0 vc0Var = new vc0(calendarA);
        bVar.t.setText(vc0Var.c());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.u.findViewById(R.id.month_grid);
        if (materialCalendarGridView.a() == null || !vc0Var.equals(materialCalendarGridView.a().a)) {
            new wc0(vc0Var, wbVar);
            throw null;
        }
        materialCalendarGridView.invalidate();
        materialCalendarGridView.a().getClass();
        throw null;
    }

    @Override // defpackage.go0
    public final ep0 d(ViewGroup viewGroup) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!jb0.I(viewGroup.getContext(), android.R.attr.windowFullscreen)) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new po0(-1, this.e));
        return new b(linearLayout, true);
    }
}
