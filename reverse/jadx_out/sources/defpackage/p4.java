package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.TextView;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class p4 {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public /* synthetic */ p4(TextView textView) {
        this.a = null;
        this.b = null;
        this.c = false;
        this.d = false;
        this.f = textView;
    }

    public void a() {
        CompoundButton compoundButton = (CompoundButton) this.f;
        Drawable drawableA = oh.a(compoundButton);
        if (drawableA != null) {
            if (this.c || this.d) {
                Drawable drawableMutate = drawableA.mutate();
                if (this.c) {
                    sr.h(drawableMutate, (ColorStateList) this.a);
                }
                if (this.d) {
                    sr.i(drawableMutate, (PorterDuff.Mode) this.b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    public void b() {
        o4 o4Var = (o4) this.f;
        Drawable checkMarkDrawable = o4Var.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.c || this.d) {
                Drawable drawableMutate = checkMarkDrawable.mutate();
                if (this.c) {
                    sr.h(drawableMutate, (ColorStateList) this.a);
                }
                if (this.d) {
                    sr.i(drawableMutate, (PorterDuff.Mode) this.b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(o4Var.getDrawableState());
                }
                o4Var.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    public Bundle c(String str) {
        if (!this.d) {
            s7.q("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
            return null;
        }
        Bundle bundle = (Bundle) this.a;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        Bundle bundle3 = (Bundle) this.a;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = (Bundle) this.a;
        if (bundle4 != null && !bundle4.isEmpty()) {
            return bundle2;
        }
        this.a = null;
        return bundle2;
    }

    public void d(AttributeSet attributeSet, int i) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = (CompoundButton) this.f;
        Context context = compoundButton.getContext();
        int[] iArr = ln0.m;
        ga1 ga1VarV = ga1.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) ga1VarV.b;
        w41.k(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) ga1VarV.b, i);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(wa.i(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(wa.i(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                nh.c(compoundButton, ga1VarV.n(2));
            }
            if (typedArray.hasValue(3)) {
                nh.d(compoundButton, yr.c(typedArray.getInt(3, -1), null));
            }
            ga1VarV.z();
        } catch (Throwable th) {
            ga1VarV.z();
            throw th;
        }
    }

    public void e(String str, sr0 sr0Var) {
        Object obj;
        mr0 mr0Var = (mr0) this.f;
        jr0 jr0VarA = mr0Var.a(str);
        if (jr0VarA != null) {
            obj = jr0VarA.e;
        } else {
            jr0 jr0Var = new jr0(str, sr0Var);
            mr0Var.g++;
            jr0 jr0Var2 = mr0Var.e;
            if (jr0Var2 == null) {
                mr0Var.d = jr0Var;
                mr0Var.e = jr0Var;
            } else {
                jr0Var2.f = jr0Var;
                jr0Var.g = jr0Var2;
                mr0Var.e = jr0Var;
            }
            obj = null;
        }
        if (((sr0) obj) == null) {
            return;
        }
        s7.h("SavedStateProvider with the given key is already registered");
    }

    public p4() {
        this.f = new mr0();
        this.e = true;
    }
}
