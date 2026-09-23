package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class kx extends AnimationSet implements Runnable {
    public final ViewGroup d;
    public final View e;
    public boolean f;
    public boolean g;
    public boolean h;

    public kx(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.h = true;
        this.d = viewGroup;
        this.e = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation) {
        this.h = true;
        if (this.f) {
            return !this.g;
        }
        if (!super.getTransformation(j, transformation)) {
            this.f = true;
            jf0.a(this.d, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.f;
        ViewGroup viewGroup = this.d;
        if (z || !this.h) {
            viewGroup.endViewTransition(this.e);
            this.g = true;
        } else {
            this.h = false;
            viewGroup.post(this);
        }
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation, float f) {
        this.h = true;
        if (this.f) {
            return !this.g;
        }
        if (!super.getTransformation(j, transformation, f)) {
            this.f = true;
            jf0.a(this.d, this);
        }
        return true;
    }
}
