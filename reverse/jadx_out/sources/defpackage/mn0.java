package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import go.kiberportal.gojni.R;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class mn0 extends ConstraintLayout {
    public final e2 t;
    public int u;
    public final mb0 v;

    public mn0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        mb0 mb0Var = new mb0();
        this.v = mb0Var;
        op0 op0Var = new op0(0.5f);
        gu0 gu0VarE = mb0Var.d.a.e();
        gu0VarE.e = op0Var;
        gu0VarE.f = op0Var;
        gu0VarE.g = op0Var;
        gu0VarE.h = op0Var;
        mb0Var.setShapeAppearanceModel(gu0VarE.a());
        this.v.j(ColorStateList.valueOf(-1));
        mb0 mb0Var2 = this.v;
        WeakHashMap weakHashMap = w41.a;
        setBackground(mb0Var2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, kn0.t, R.attr.materialClockStyle, 0);
        this.u = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.t = new e2(13, this);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap weakHashMap = w41.a;
            view.setId(View.generateViewId());
        }
        Handler handler = getHandler();
        if (handler != null) {
            e2 e2Var = this.t;
            handler.removeCallbacks(e2Var);
            handler.post(e2Var);
        }
    }

    public abstract void m();

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        m();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            e2 e2Var = this.t;
            handler.removeCallbacks(e2Var);
            handler.post(e2Var);
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i) {
        this.v.j(ColorStateList.valueOf(i));
    }
}
