package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import go.kiberportal.gojni.R;
import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class x60 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ y60 b;

    public x60(y60 y60Var) {
        this.b = y60Var;
        a();
    }

    public final void a() {
        tb0 tb0Var = this.b.f;
        xb0 xb0Var = tb0Var.v;
        if (xb0Var != null) {
            tb0Var.i();
            ArrayList arrayList = tb0Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((xb0) arrayList.get(i)) == xb0Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final xb0 getItem(int i) {
        y60 y60Var = this.b;
        tb0 tb0Var = y60Var.f;
        tb0Var.i();
        ArrayList arrayList = tb0Var.j;
        y60Var.getClass();
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (xb0) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        y60 y60Var = this.b;
        tb0 tb0Var = y60Var.f;
        tb0Var.i();
        int size = tb0Var.j.size();
        y60Var.getClass();
        return this.a < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.b.e.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((lc0) view).c(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
