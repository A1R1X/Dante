package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import defpackage.ga1;
import defpackage.mc0;
import defpackage.sb0;
import defpackage.tb0;
import defpackage.xb0;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements sb0, mc0, AdapterView.OnItemClickListener {
    public static final int[] e = {R.attr.background, R.attr.divider};
    public tb0 d;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        ga1 ga1VarV = ga1.v(context, attributeSet, e, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) ga1VarV.b;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(ga1VarV.o(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(ga1VarV.o(1));
        }
        ga1VarV.z();
    }

    @Override // defpackage.sb0
    public final boolean a(xb0 xb0Var) {
        return this.d.q(xb0Var, null, 0);
    }

    @Override // defpackage.mc0
    public final void b(tb0 tb0Var) {
        this.d = tb0Var;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        a((xb0) getAdapter().getItem(i));
    }
}
