package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class r6 {
    public final TextView a;
    public gi b;
    public gi c;
    public gi d;
    public gi e;
    public gi f;
    public gi g;
    public gi h;
    public final a7 i;
    public int j = 0;
    public int k = -1;
    public Typeface l;
    public boolean m;

    public r6(TextView textView) {
        this.a = textView;
        this.i = new a7(textView);
    }

    public static gi c(Context context, m5 m5Var, int i) {
        ColorStateList colorStateListF;
        synchronized (m5Var) {
            colorStateListF = m5Var.a.f(context, i);
        }
        if (colorStateListF == null) {
            return null;
        }
        gi giVar = new gi();
        giVar.b = true;
        giVar.c = colorStateListF;
        return giVar;
    }

    public static void h(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 || inputConnection == null) {
            return;
        }
        CharSequence text = textView.getText();
        if (i >= 30) {
            xs.a(editorInfo, text);
            return;
        }
        text.getClass();
        if (i >= 30) {
            xs.a(editorInfo, text);
            return;
        }
        int i2 = editorInfo.initialSelStart;
        int i3 = editorInfo.initialSelEnd;
        int i4 = i2 > i3 ? i3 : i2;
        if (i2 <= i3) {
            i2 = i3;
        }
        int length = text.length();
        if (i4 < 0 || i2 > length) {
            sn0.T(editorInfo, null, 0, 0);
            return;
        }
        int i5 = editorInfo.inputType & 4095;
        if (i5 == 129 || i5 == 225 || i5 == 18) {
            sn0.T(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            sn0.T(editorInfo, text, i4, i2);
            return;
        }
        int i6 = i2 - i4;
        int i7 = i6 > 1024 ? 0 : i6;
        int i8 = 2048 - i7;
        int iMin = Math.min(text.length() - i2, i8 - Math.min(i4, (int) (i8 * 0.8d)));
        int iMin2 = Math.min(i4, i8 - iMin);
        int i9 = i4 - iMin2;
        if (Character.isLowSurrogate(text.charAt(i9))) {
            i9++;
            iMin2--;
        }
        if (Character.isHighSurrogate(text.charAt((i2 + iMin) - 1))) {
            iMin--;
        }
        int i10 = iMin2 + i7;
        sn0.T(editorInfo, i7 != i6 ? TextUtils.concat(text.subSequence(i9, i9 + iMin2), text.subSequence(i2, iMin + i2)) : text.subSequence(i9, i10 + iMin + i9), iMin2, i10);
    }

    public final void a(Drawable drawable, gi giVar) {
        if (drawable == null || giVar == null) {
            return;
        }
        m5.e(drawable, giVar, this.a.getDrawableState());
    }

    public final void b() {
        gi giVar = this.b;
        TextView textView = this.a;
        if (giVar != null || this.c != null || this.d != null || this.e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.b);
            a(compoundDrawables[1], this.c);
            a(compoundDrawables[2], this.d);
            a(compoundDrawables[3], this.e);
        }
        if (this.f == null && this.g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f);
        a(compoundDrawablesRelative[2], this.g);
    }

    public final ColorStateList d() {
        gi giVar = this.h;
        if (giVar != null) {
            return (ColorStateList) giVar.c;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        gi giVar = this.h;
        if (giVar != null) {
            return (PorterDuff.Mode) giVar.d;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:231:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:246:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(android.util.AttributeSet r24, int r25) {
        /*
            Method dump skipped, instructions count: 980
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r6.f(android.util.AttributeSet, int):void");
    }

    public final void g(Context context, int i) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, ln0.w);
        ga1 ga1Var = new ga1(context, typedArrayObtainStyledAttributes);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        TextView textView = this.a;
        if (zHasValue) {
            textView.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(14, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(0) && typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        n(context, ga1Var);
        if (Build.VERSION.SDK_INT >= 26 && typedArrayObtainStyledAttributes.hasValue(13) && (string = typedArrayObtainStyledAttributes.getString(13)) != null) {
            p6.d(textView, string);
        }
        ga1Var.z();
        Typeface typeface = this.l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.j);
        }
    }

    public final void i(int i, int i2, int i3, int i4) {
        a7 a7Var = this.i;
        if (a7Var.j()) {
            DisplayMetrics displayMetrics = a7Var.j.getResources().getDisplayMetrics();
            a7Var.k(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (a7Var.h()) {
                a7Var.a();
            }
        }
    }

    public final void j(int[] iArr, int i) {
        a7 a7Var = this.i;
        if (a7Var.j()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = a7Var.j.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArrCopyOf[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                a7Var.f = a7.b(iArrCopyOf);
                if (!a7Var.i()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                a7Var.g = false;
            }
            if (a7Var.h()) {
                a7Var.a();
            }
        }
    }

    public final void k(int i) {
        a7 a7Var = this.i;
        if (a7Var.j()) {
            if (i == 0) {
                a7Var.a = 0;
                a7Var.d = -1.0f;
                a7Var.e = -1.0f;
                a7Var.c = -1.0f;
                a7Var.f = new int[0];
                a7Var.b = false;
                return;
            }
            if (i != 1) {
                s7.h(c40.k("Unknown auto-size text type: ", i));
                return;
            }
            DisplayMetrics displayMetrics = a7Var.j.getResources().getDisplayMetrics();
            a7Var.k(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (a7Var.h()) {
                a7Var.a();
            }
        }
    }

    public final void l(ColorStateList colorStateList) {
        if (this.h == null) {
            this.h = new gi();
        }
        gi giVar = this.h;
        giVar.c = colorStateList;
        giVar.b = colorStateList != null;
        this.b = giVar;
        this.c = giVar;
        this.d = giVar;
        this.e = giVar;
        this.f = giVar;
        this.g = giVar;
    }

    public final void m(PorterDuff.Mode mode) {
        if (this.h == null) {
            this.h = new gi();
        }
        gi giVar = this.h;
        giVar.d = mode;
        giVar.a = mode != null;
        this.b = giVar;
        this.c = giVar;
        this.d = giVar;
        this.e = giVar;
        this.f = giVar;
        this.g = giVar;
    }

    public final void n(Context context, ga1 ga1Var) {
        String string;
        int i = this.j;
        TypedArray typedArray = (TypedArray) ga1Var.b;
        this.j = typedArray.getInt(2, i);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            int i3 = typedArray.getInt(11, -1);
            this.k = i3;
            if (i3 != -1) {
                this.j &= 2;
            }
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.m = false;
                int i4 = typedArray.getInt(1, 1);
                if (i4 == 1) {
                    this.l = Typeface.SANS_SERIF;
                    return;
                } else if (i4 == 2) {
                    this.l = Typeface.SERIF;
                    return;
                } else {
                    if (i4 != 3) {
                        return;
                    }
                    this.l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.l = null;
        int i5 = typedArray.hasValue(12) ? 12 : 10;
        int i6 = this.k;
        int i7 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceQ = ga1Var.q(i5, this.j, new m6(this, i6, i7, new WeakReference(this.a)));
                if (typefaceQ != null) {
                    if (i2 < 28 || this.k == -1) {
                        this.l = typefaceQ;
                    } else {
                        this.l = q6.a(Typeface.create(typefaceQ, 0), this.k, (this.j & 2) != 0);
                    }
                }
                this.m = this.l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.l != null || (string = typedArray.getString(i5)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.k == -1) {
            this.l = Typeface.create(string, this.j);
        } else {
            this.l = q6.a(Typeface.create(string, 0), this.k, (this.j & 2) != 0);
        }
    }
}
