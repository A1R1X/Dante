package defpackage;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class c40 {
    public static final void a(View view, int i) {
        int iU = gg0.u(i);
        if (iU == 0) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                if (wx.F(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                }
                viewGroup.removeView(view);
                return;
            }
            return;
        }
        if (iU == 1) {
            if (wx.F(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
            }
            view.setVisibility(0);
            return;
        }
        if (iU == 2) {
            if (wx.F(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
            }
            view.setVisibility(8);
            return;
        }
        if (iU != 3) {
            return;
        }
        if (wx.F(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
        }
        view.setVisibility(4);
    }

    public static int b(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == 4) {
            return 4;
        }
        if (i == 8) {
            return 3;
        }
        s7.h(k("Unknown visibility ", i));
        return 0;
    }

    public static int c(View view) {
        if (view.getAlpha() == 0.0f && view.getVisibility() == 0) {
            return 4;
        }
        return b(view.getVisibility());
    }

    public static final boolean d(int i) {
        return i == 3 || i == 4 || i == 6;
    }

    public static int e(int i, int i2, int i3) {
        return (Integer.hashCode(i) + i2) * i3;
    }

    public static int f(int i, int i2, long j) {
        return (Long.hashCode(j) + i) * i2;
    }

    public static int g(int i, int i2, String str) {
        return (str.hashCode() + i) * i2;
    }

    public static int h(int i, int i2, boolean z) {
        return (Boolean.hashCode(z) + i) * i2;
    }

    public static int i(List list, int i, int i2) {
        return (list.hashCode() + i) * i2;
    }

    public static String j(int i, int i2, String str, String str2) {
        return str + i + str2 + i2;
    }

    public static String k(String str, int i) {
        return str + i;
    }

    public static String l(StringBuilder sb, String str, char c) {
        sb.append(str);
        sb.append(c);
        return sb.toString();
    }

    public static String m(StringBuilder sb, boolean z, char c) {
        sb.append(z);
        sb.append(c);
        return sb.toString();
    }

    public static String n(Locale locale, String str, Locale locale2) {
        locale.getClass();
        String upperCase = str.toUpperCase(locale2);
        upperCase.getClass();
        return upperCase;
    }

    public static StringBuilder o(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        return sb;
    }

    public static void p(String str, Locale locale, StringBuilder sb, char c) {
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        sb.append(lowerCase);
        sb.append(c);
    }

    public static void q(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        z80.c(sb.toString());
    }

    public static /* synthetic */ void r(AtomicReference atomicReference, String str) {
        while (!atomicReference.compareAndSet(null, str) && atomicReference.get() == null) {
        }
    }

    public static boolean s(qj0 qj0Var, String str) {
        return xw0.d0(pw0.L0(qj0Var.a).toString(), str);
    }

    public static /* synthetic */ String t(int i) {
        switch (i) {
            case 1:
                return "NOT_REQUIRED";
            case 2:
                return "CONNECTED";
            case 3:
                return "UNMETERED";
            case 4:
                return "NOT_ROAMING";
            case 5:
                return "METERED";
            case 6:
                return "TEMPORARILY_UNMETERED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String u(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "null" : "REMOVING" : "ADDING" : "NONE";
    }

    public static /* synthetic */ String v(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "INVISIBLE" : "GONE" : "VISIBLE" : "REMOVED";
    }

    public static /* synthetic */ String w(int i) {
        switch (i) {
            case 1:
                return "ENQUEUED";
            case 2:
                return "RUNNING";
            case 3:
                return "SUCCEEDED";
            case 4:
                return "FAILED";
            case 5:
                return "BLOCKED";
            case 6:
                return "CANCELLED";
            default:
                return "null";
        }
    }
}
