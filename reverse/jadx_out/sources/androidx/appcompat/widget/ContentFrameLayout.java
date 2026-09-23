package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import defpackage.dk;
import defpackage.h01;
import defpackage.j5;
import defpackage.l51;
import defpackage.tb0;
import defpackage.u1;
import defpackage.x4;
import defpackage.y1;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {
    public TypedValue d;
    public TypedValue e;
    public TypedValue f;
    public TypedValue g;
    public TypedValue h;
    public TypedValue i;
    public final Rect j;
    public dk k;

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.j = new Rect();
    }

    public TypedValue getFixedHeightMajor() {
        if (this.h == null) {
            this.h = new TypedValue();
        }
        return this.h;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.i == null) {
            this.i = new TypedValue();
        }
        return this.i;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f == null) {
            this.f = new TypedValue();
        }
        return this.f;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.g == null) {
            this.g = new TypedValue();
        }
        return this.g;
    }

    public TypedValue getMinWidthMajor() {
        if (this.d == null) {
            this.d = new TypedValue();
        }
        return this.d;
    }

    public TypedValue getMinWidthMinor() {
        if (this.e == null) {
            this.e = new TypedValue();
        }
        return this.e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dk dkVar = this.k;
        if (dkVar != null) {
            dkVar.getClass();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        y1 y1Var;
        super.onDetachedFromWindow();
        dk dkVar = this.k;
        if (dkVar != null) {
            j5 j5Var = ((x4) dkVar).e;
            ActionBarOverlayLayout actionBarOverlayLayout = j5Var.t;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.k();
                ActionMenuView actionMenuView = ((h01) actionBarOverlayLayout.h).a.d;
                if (actionMenuView != null && (y1Var = actionMenuView.w) != null) {
                    y1Var.d();
                    u1 u1Var = y1Var.w;
                    if (u1Var != null && u1Var.b()) {
                        u1Var.i.dismiss();
                    }
                }
            }
            if (j5Var.y != null) {
                j5Var.o.getDecorView().removeCallbacks(j5Var.z);
                if (j5Var.y.isShowing()) {
                    try {
                        j5Var.y.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                j5Var.y = null;
            }
            l51 l51Var = j5Var.A;
            if (l51Var != null) {
                l51Var.b();
            }
            tb0 tb0Var = j5Var.y(0).h;
            if (tb0Var != null) {
                tb0Var.c(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00de  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r17, int r18) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(dk dkVar) {
        this.k = dkVar;
    }
}
