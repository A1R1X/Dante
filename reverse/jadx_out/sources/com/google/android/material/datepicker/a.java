package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;
import defpackage.db0;
import defpackage.wc0;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class a implements AdapterView.OnItemClickListener {
    public final /* synthetic */ MaterialCalendarGridView d;
    public final /* synthetic */ c e;

    public a(c cVar, MaterialCalendarGridView materialCalendarGridView) {
        this.e = cVar;
        this.d = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        MaterialCalendarGridView materialCalendarGridView = this.d;
        wc0 wc0VarA = materialCalendarGridView.a();
        if (i < wc0VarA.a() || i > wc0VarA.c()) {
            return;
        }
        if (materialCalendarGridView.a().getItem(i).longValue() >= ((db0) this.e.d.e).Y.f.d) {
            throw null;
        }
    }
}
