package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class hd extends a11 {
    public static final String[] D = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final dd E = new dd(PointF.class, "topLeft", 0);
    public static final dd F = new dd(PointF.class, "bottomRight", 1);
    public static final dd G = new dd(PointF.class, "bottomRight", 2);
    public static final dd H = new dd(PointF.class, "topLeft", 3);
    public static final dd I = new dd(PointF.class, "position", 4);

    public static void I(i11 i11Var) {
        View view = i11Var.b;
        HashMap map = i11Var.a;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", view.getParent());
    }

    @Override // defpackage.a11
    public final void d(i11 i11Var) {
        I(i11Var);
    }

    @Override // defpackage.a11
    public final void g(i11 i11Var) {
        I(i11Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.a11
    public final Animator k(ViewGroup viewGroup, i11 i11Var, i11 i11Var2) {
        int i;
        hd hdVar;
        ObjectAnimator objectAnimatorA;
        if (i11Var == null) {
            return null;
        }
        HashMap map = i11Var.a;
        if (i11Var2 == null) {
            return null;
        }
        HashMap map2 = i11Var2.a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = i11Var2.b;
        Rect rect = (Rect) map.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
        int i2 = rect.left;
        int i3 = rect2.left;
        int i4 = rect.top;
        int i5 = rect2.top;
        int i6 = rect.right;
        int i7 = rect2.right;
        int i8 = rect.bottom;
        int i9 = rect2.bottom;
        int i10 = i6 - i2;
        int i11 = i8 - i4;
        int i12 = i7 - i3;
        int i13 = i9 - i5;
        Rect rect3 = (Rect) map.get("android:changeBounds:clip");
        Rect rect4 = (Rect) map2.get("android:changeBounds:clip");
        if ((i10 == 0 || i11 == 0) && (i12 == 0 || i13 == 0)) {
            i = 0;
        } else {
            i = (i2 == i3 && i4 == i5) ? 0 : 1;
            if (i6 != i7 || i8 != i9) {
                i++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i++;
        }
        int i14 = i;
        if (i14 <= 0) {
            return null;
        }
        s51.a(view, i2, i4, i6, i8);
        if (i14 != 2) {
            hdVar = this;
            if (i2 == i3 && i4 == i5) {
                hdVar.y.getClass();
                objectAnimatorA = qe0.a(view, G, gq.j(i6, i8, i7, i9));
            } else {
                hdVar.y.getClass();
                objectAnimatorA = qe0.a(view, H, gq.j(i2, i4, i3, i5));
            }
        } else if (i10 == i12 && i11 == i13) {
            hdVar = this;
            hdVar.y.getClass();
            objectAnimatorA = qe0.a(view, I, gq.j(i2, i4, i3, i5));
        } else {
            hdVar = this;
            gd gdVar = new gd(view);
            hdVar.y.getClass();
            ObjectAnimator objectAnimatorA2 = qe0.a(gdVar, E, gq.j(i2, i4, i3, i5));
            hdVar.y.getClass();
            ObjectAnimator objectAnimatorA3 = qe0.a(gdVar, F, gq.j(i6, i8, i7, i9));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorA2, objectAnimatorA3);
            animatorSet.addListener(new ed(gdVar));
            objectAnimatorA = animatorSet;
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            a40.G(viewGroup4, true);
            hdVar.o().a(new fd(viewGroup4));
        }
        return objectAnimatorA;
    }

    @Override // defpackage.a11
    public final String[] q() {
        return D;
    }
}
