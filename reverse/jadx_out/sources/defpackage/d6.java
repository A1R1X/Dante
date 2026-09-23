package defpackage;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class d6 implements j6, DialogInterface.OnClickListener {
    public a3 d;
    public e6 e;
    public CharSequence f;
    public final /* synthetic */ k6 g;

    public d6(k6 k6Var) {
        this.g = k6Var;
    }

    @Override // defpackage.j6
    public final boolean b() {
        a3 a3Var = this.d;
        if (a3Var != null) {
            return a3Var.isShowing();
        }
        return false;
    }

    @Override // defpackage.j6
    public final int c() {
        return 0;
    }

    @Override // defpackage.j6
    public final void dismiss() {
        a3 a3Var = this.d;
        if (a3Var != null) {
            a3Var.dismiss();
            this.d = null;
        }
    }

    @Override // defpackage.j6
    public final Drawable e() {
        return null;
    }

    @Override // defpackage.j6
    public final void g(CharSequence charSequence) {
        this.f = charSequence;
    }

    @Override // defpackage.j6
    public final void i(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.j6
    public final void k(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.j6
    public final void l(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.j6
    public final void m(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.j6
    public final void n(int i, int i2) {
        if (this.e == null) {
            return;
        }
        k6 k6Var = this.g;
        ir irVar = new ir(k6Var.getPopupContext());
        w2 w2Var = (w2) irVar.e;
        CharSequence charSequence = this.f;
        if (charSequence != null) {
            w2Var.d = charSequence;
        }
        e6 e6Var = this.e;
        int selectedItemPosition = k6Var.getSelectedItemPosition();
        w2Var.o = e6Var;
        w2Var.p = this;
        w2Var.s = selectedItemPosition;
        w2Var.r = true;
        a3 a3VarE = irVar.e();
        this.d = a3VarE;
        AlertController$RecycleListView alertController$RecycleListView = a3VarE.i.f;
        alertController$RecycleListView.setTextDirection(i);
        alertController$RecycleListView.setTextAlignment(i2);
        this.d.show();
    }

    @Override // defpackage.j6
    public final int o() {
        return 0;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        k6 k6Var = this.g;
        k6Var.setSelection(i);
        if (k6Var.getOnItemClickListener() != null) {
            k6Var.performItemClick(null, i, this.e.getItemId(i));
        }
        dismiss();
    }

    @Override // defpackage.j6
    public final CharSequence p() {
        return this.f;
    }

    @Override // defpackage.j6
    public final void q(ListAdapter listAdapter) {
        this.e = (e6) listAdapter;
    }
}
