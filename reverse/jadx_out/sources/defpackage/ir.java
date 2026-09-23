package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.kiberportal.lite.DnsSettingsActivity;
import go.kiberportal.gojni.R;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ir implements j1 {
    public static final k40 f = new k40(0);
    public static final k40 g = new k40(1);
    public int d;
    public final Object e;

    public ir(int i) {
        if (i < 1 || i > 256) {
            s7.h(c40.k("Invalid distance: ", i));
            throw null;
        }
        this.d = i;
        this.e = new byte[i];
    }

    public static int c(int i, int i2) {
        int i3;
        int i4 = i & 3158064;
        if (i4 == 0) {
            return i;
        }
        int i5 = i & (~i4);
        if (i2 == 0) {
            i3 = i4 >> 2;
        } else {
            int i6 = i4 >> 1;
            i5 |= (-3158065) & i6;
            i3 = (i6 & 3158064) >> 2;
        }
        return i5 | i3;
    }

    public static int d(int i, int i2) {
        int i3;
        int i4 = i & 789516;
        if (i4 == 0) {
            return i;
        }
        int i5 = i & (~i4);
        if (i2 == 0) {
            i3 = i4 << 2;
        } else {
            int i6 = i4 << 1;
            i5 |= (-789517) & i6;
            i3 = (i6 & 789516) << 2;
        }
        return i5 | i3;
    }

    public static void h(RecyclerView recyclerView, ep0 ep0Var, float f2, float f3, boolean z) {
        View view = ep0Var.a;
        if (z && view.getTag(R.id.item_touch_helper_previous_elevation) == null) {
            WeakHashMap weakHashMap = w41.a;
            Float fValueOf = Float.valueOf(l41.i(view));
            int childCount = recyclerView.getChildCount();
            float f4 = 0.0f;
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                if (childAt != view) {
                    WeakHashMap weakHashMap2 = w41.a;
                    float fI = l41.i(childAt);
                    if (fI > f4) {
                        f4 = fI;
                    }
                }
            }
            l41.s(view, f4 + 1.0f);
            view.setTag(R.id.item_touch_helper_previous_elevation, fValueOf);
        }
        view.setTranslationX(f2);
        view.setTranslationY(f3);
    }

    @Override // defpackage.j1
    public boolean a(View view) {
        ((BottomSheetBehavior) this.e).B(this.d);
        return true;
    }

    public void b(RecyclerView recyclerView, ep0 ep0Var) {
        DnsSettingsActivity dnsSettingsActivity = (DnsSettingsActivity) this.e;
        recyclerView.getClass();
        ep0Var.getClass();
        View view = ep0Var.a;
        Object tag = view.getTag(R.id.item_touch_helper_previous_elevation);
        if (tag instanceof Float) {
            float fFloatValue = ((Float) tag).floatValue();
            WeakHashMap weakHashMap = w41.a;
            l41.s(view, fFloatValue);
        }
        view.setTag(R.id.item_touch_helper_previous_elevation, null);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        view.setAlpha(1.0f);
        RecyclerView recyclerView2 = dnsSettingsActivity.D;
        if (recyclerView2 == null) {
            a40.H("rvDnsRules");
            throw null;
        }
        ViewParent parent = recyclerView2.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        dnsSettingsActivity.w("порядок изменён");
    }

    public a3 e() {
        w2 w2Var = (w2) this.e;
        a3 a3Var = new a3(w2Var.a, this.d);
        View view = w2Var.e;
        z2 z2Var = a3Var.i;
        if (view != null) {
            z2Var.w = view;
        } else {
            CharSequence charSequence = w2Var.d;
            if (charSequence != null) {
                z2Var.d = charSequence;
                TextView textView = z2Var.u;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = w2Var.c;
            if (drawable != null) {
                z2Var.s = drawable;
                ImageView imageView = z2Var.t;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    z2Var.t.setImageDrawable(drawable);
                }
            }
        }
        String str = w2Var.f;
        if (str != null) {
            z2Var.e = str;
            TextView textView2 = z2Var.v;
            if (textView2 != null) {
                textView2.setText(str);
            }
        }
        String str2 = w2Var.g;
        if (str2 != null) {
            z2Var.c(-1, str2, w2Var.h);
        }
        String str3 = w2Var.i;
        if (str3 != null) {
            z2Var.c(-2, str3, null);
        }
        String str4 = w2Var.j;
        if (str4 != null) {
            z2Var.c(-3, str4, w2Var.k);
        }
        if (w2Var.n != null || w2Var.o != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) w2Var.b.inflate(z2Var.A, (ViewGroup) null);
            int i = w2Var.r ? z2Var.B : z2Var.C;
            ListAdapter y2Var = w2Var.o;
            if (y2Var == null) {
                y2Var = new y2(w2Var.a, i, android.R.id.text1, w2Var.n);
            }
            z2Var.x = y2Var;
            z2Var.y = w2Var.s;
            if (w2Var.p != null) {
                alertController$RecycleListView.setOnItemClickListener(new v2(w2Var, z2Var));
            }
            if (w2Var.r) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            z2Var.f = alertController$RecycleListView;
        }
        View view2 = w2Var.q;
        if (view2 != null) {
            z2Var.g = view2;
            z2Var.h = false;
        }
        a3Var.setCancelable(w2Var.l);
        if (w2Var.l) {
            a3Var.setCanceledOnTouchOutside(true);
        }
        a3Var.setOnCancelListener(null);
        a3Var.setOnDismissListener(null);
        ub0 ub0Var = w2Var.m;
        if (ub0Var != null) {
            a3Var.setOnKeyListener(ub0Var);
        }
        return a3Var;
    }

    public boolean f() {
        return this.d < ((ArrayList) this.e).size();
    }

    public int g(RecyclerView recyclerView, int i, int i2, long j) {
        if (this.d == -1) {
            this.d = recyclerView.getResources().getDimensionPixelSize(R.dimen.item_touch_helper_max_drag_scroll_per_frame);
        }
        int interpolation = (int) (f.getInterpolation(j <= 2000 ? j / 2000.0f : 1.0f) * ((int) (g.getInterpolation(Math.min(1.0f, (Math.abs(i2) * 1.0f) / i)) * ((int) Math.signum(i2)) * this.d)));
        return interpolation == 0 ? i2 > 0 ? 1 : -1 : interpolation;
    }

    public void i(String str, DialogInterface.OnClickListener onClickListener) {
        w2 w2Var = (w2) this.e;
        w2Var.g = str;
        w2Var.h = onClickListener;
    }

    public void j() {
        e().show();
    }

    public ir(ArrayList arrayList) {
        this.e = arrayList;
    }

    public ir(Context context) {
        int iH = a3.h(context, 0);
        this.e = new w2(new ContextThemeWrapper(context, a3.h(context, iH)));
        this.d = iH;
    }

    public ir(int i, xw[] xwVarArr) {
        this.d = i;
        this.e = xwVarArr;
    }

    public ir(DnsSettingsActivity dnsSettingsActivity) {
        this.e = dnsSettingsActivity;
        this.d = -1;
    }

    public ir(BottomSheetBehavior bottomSheetBehavior, int i) {
        this.e = bottomSheetBehavior;
        this.d = i;
    }
}
