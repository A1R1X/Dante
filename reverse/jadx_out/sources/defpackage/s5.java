package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class s5 extends ImageView {
    public final r2 d;
    public final r5 e;
    public boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        rz0.a(context);
        this.f = false;
        jz0.a(this, getContext());
        r2 r2Var = new r2(this);
        this.d = r2Var;
        r2Var.l(attributeSet, i);
        r5 r5Var = new r5(this);
        this.e = r5Var;
        r5Var.e(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        r2 r2Var = this.d;
        if (r2Var != null) {
            r2Var.a();
        }
        r5 r5Var = this.e;
        if (r5Var != null) {
            r5Var.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        r2 r2Var = this.d;
        if (r2Var != null) {
            return r2Var.h();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        r2 r2Var = this.d;
        if (r2Var != null) {
            return r2Var.i();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        gi giVar;
        r5 r5Var = this.e;
        if (r5Var == null || (giVar = (gi) r5Var.d) == null) {
            return null;
        }
        return (ColorStateList) giVar.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        gi giVar;
        r5 r5Var = this.e;
        if (r5Var == null || (giVar = (gi) r5Var.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) giVar.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.e.c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        r2 r2Var = this.d;
        if (r2Var != null) {
            r2Var.n();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        r2 r2Var = this.d;
        if (r2Var != null) {
            r2Var.o(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        r5 r5Var = this.e;
        if (r5Var != null) {
            r5Var.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        r5 r5Var = this.e;
        if (r5Var != null && drawable != null && !this.f) {
            r5Var.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (r5Var != null) {
            r5Var.a();
            if (this.f) {
                return;
            }
            ImageView imageView = (ImageView) r5Var.c;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(r5Var.b);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.f = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        r5 r5Var = this.e;
        if (r5Var != null) {
            ImageView imageView = (ImageView) r5Var.c;
            if (i != 0) {
                Drawable drawableI = wa.i(imageView.getContext(), i);
                if (drawableI != null) {
                    yr.a(drawableI);
                }
                imageView.setImageDrawable(drawableI);
            } else {
                imageView.setImageDrawable(null);
            }
            r5Var.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        r5 r5Var = this.e;
        if (r5Var != null) {
            r5Var.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        r2 r2Var = this.d;
        if (r2Var != null) {
            r2Var.t(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        r2 r2Var = this.d;
        if (r2Var != null) {
            r2Var.u(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        r5 r5Var = this.e;
        if (r5Var != null) {
            if (((gi) r5Var.d) == null) {
                r5Var.d = new gi();
            }
            gi giVar = (gi) r5Var.d;
            giVar.c = colorStateList;
            giVar.b = true;
            r5Var.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        r5 r5Var = this.e;
        if (r5Var != null) {
            if (((gi) r5Var.d) == null) {
                r5Var.d = new gi();
            }
            gi giVar = (gi) r5Var.d;
            giVar.d = mode;
            giVar.a = true;
            r5Var.a();
        }
    }
}
