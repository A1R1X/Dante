package defpackage;

import android.R;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class a4 extends mx0 implements gz {
    public final /* synthetic */ ImageView h;
    public final /* synthetic */ e7 i;
    public final /* synthetic */ Drawable j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(ImageView imageView, e7 e7Var, Drawable drawable, ok okVar) {
        super(2, okVar);
        this.h = imageView;
        this.i = e7Var;
        this.j = drawable;
    }

    @Override // defpackage.gz
    public final Object g(Object obj, Object obj2) {
        a4 a4Var = (a4) k((ok) obj2, (jl) obj);
        r21 r21Var = r21.a;
        a4Var.m(r21Var);
        return r21Var;
    }

    @Override // defpackage.pk
    public final ok k(ok okVar, Object obj) {
        return new a4(this.h, this.i, this.j, okVar);
    }

    @Override // defpackage.pk
    public final Object m(Object obj) {
        z11.R(obj);
        ImageView imageView = this.h;
        Object tag = imageView.getTag();
        e7 e7Var = this.i;
        if (a40.a(tag, e7Var.a)) {
            Drawable drawable = this.j;
            e7Var.c = drawable;
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
            } else {
                imageView.setImageResource(R.drawable.sym_def_app_icon);
            }
        }
        return r21.a;
    }
}
