package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class qb0 extends BaseAdapter {
    public final tb0 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public qb0(tb0 tb0Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = tb0Var;
        this.f = i;
        a();
    }

    public final void a() {
        tb0 tb0Var = this.a;
        xb0 xb0Var = tb0Var.v;
        if (xb0Var != null) {
            tb0Var.i();
            ArrayList arrayList = tb0Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((xb0) arrayList.get(i)) == xb0Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final xb0 getItem(int i) {
        ArrayList arrayListL;
        boolean z = this.d;
        tb0 tb0Var = this.a;
        if (z) {
            tb0Var.i();
            arrayListL = tb0Var.j;
        } else {
            arrayListL = tb0Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (xb0) arrayListL.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListL;
        boolean z = this.d;
        tb0 tb0Var = this.a;
        if (z) {
            tb0Var.i();
            arrayListL = tb0Var.j;
        } else {
            arrayListL = tb0Var.l();
        }
        return this.b < 0 ? arrayListL.size() : arrayListL.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.e.inflate(this.f, viewGroup, false);
        }
        int i2 = getItem(i).b;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).b : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.a.m() && i2 != i4) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        lc0 lc0Var = (lc0) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        lc0Var.c(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
