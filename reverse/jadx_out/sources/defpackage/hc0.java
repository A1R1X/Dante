package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class hc0 extends es {
    public final int p;
    public final int q;
    public wb0 r;
    public xb0 s;

    public hc0(Context context, boolean z) {
        super(context, z);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.p = 21;
            this.q = 22;
        } else {
            this.p = 22;
            this.q = 21;
        }
    }

    @Override // defpackage.es, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        qb0 qb0Var;
        int headersCount;
        int iPointToPosition;
        int i;
        if (this.r != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                qb0Var = (qb0) headerViewListAdapter.getWrappedAdapter();
            } else {
                qb0Var = (qb0) adapter;
                headersCount = 0;
            }
            xb0 xb0VarB = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i = iPointToPosition - headersCount) < 0 || i >= qb0Var.getCount()) ? null : qb0Var.getItem(i);
            xb0 xb0Var = this.s;
            if (xb0Var != xb0VarB) {
                tb0 tb0Var = qb0Var.a;
                if (xb0Var != null) {
                    this.r.f(tb0Var, xb0Var);
                }
                this.s = xb0VarB;
                if (xb0VarB != null) {
                    this.r.j(tb0Var, xb0VarB);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i == this.p) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i != this.q) {
            return super.onKeyDown(i, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (qb0) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (qb0) adapter).a.c(false);
        return true;
    }

    public void setHoverListener(wb0 wb0Var) {
        this.r = wb0Var;
    }

    @Override // defpackage.es, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
