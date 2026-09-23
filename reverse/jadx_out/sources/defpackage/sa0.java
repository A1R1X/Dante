package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class sa0 extends ArrayAdapter {
    public ColorStateList a;
    public ColorStateList b;
    public final /* synthetic */ ta0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa0(ta0 ta0Var, Context context, int i, String[] strArr) {
        super(context, i, strArr);
        this.c = ta0Var;
        a();
    }

    public final void a() {
        ColorStateList colorStateList;
        ta0 ta0Var = this.c;
        ColorStateList colorStateList2 = ta0Var.o;
        ColorStateList colorStateList3 = null;
        if (colorStateList2 != null) {
            int[] iArr = {R.attr.state_pressed};
            colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
        } else {
            colorStateList = null;
        }
        this.b = colorStateList;
        if (ta0Var.n != 0 && ta0Var.o != null) {
            int[] iArr2 = {R.attr.state_hovered, -16842919};
            int[] iArr3 = {R.attr.state_selected, -16842919};
            colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{rg.b(ta0Var.o.getColorForState(iArr3, 0), ta0Var.n), rg.b(ta0Var.o.getColorForState(iArr2, 0), ta0Var.n), ta0Var.n});
        }
        this.a = colorStateList3;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            ta0 ta0Var = this.c;
            Drawable rippleDrawable = null;
            if (ta0Var.getText().toString().contentEquals(textView.getText()) && ta0Var.n != 0) {
                ColorDrawable colorDrawable = new ColorDrawable(ta0Var.n);
                if (this.b != null) {
                    sr.h(colorDrawable, this.a);
                    rippleDrawable = new RippleDrawable(this.b, colorDrawable, null);
                } else {
                    rippleDrawable = colorDrawable;
                }
            }
            WeakHashMap weakHashMap = w41.a;
            textView.setBackground(rippleDrawable);
        }
        return view2;
    }
}
