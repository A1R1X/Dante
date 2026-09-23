package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.UiModeManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.net.VpnService;
import android.os.Build;
import android.os.Handler;
import android.os.Trace;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;
import androidx.lifecycle.a;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;
import com.kiberportal.lite.DiagnosticsActivity;
import com.kiberportal.lite.DirectFlowActivity;
import com.kiberportal.lite.DnsSettingsActivity;
import com.kiberportal.lite.SettingsActivity;
import go.kiberportal.gojni.R;
import java.io.File;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class e2 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ e2(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r6v0, types: [int] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Object rq0Var;
        int i = this.d;
        final int i2 = 2;
        int i3 = 0;
        ?? r5 = 1;
        r5 = 1;
        Object obj2 = this.e;
        switch (i) {
            case 0:
                Activity activity = (Activity) obj2;
                if (activity.isFinishing()) {
                    return;
                }
                Handler handler = h2.g;
                Method method = h2.f;
                ?? r6 = Build.VERSION.SDK_INT;
                if (r6 >= 28) {
                    activity.recreate();
                    return;
                }
                if (((r6 != 26 && r6 != 27) || method != null) && (h2.e != null || h2.d != null)) {
                    try {
                        Object obj3 = h2.c.get(activity);
                        if (obj3 != null && (obj = h2.b.get(activity)) != null) {
                            Application application = activity.getApplication();
                            g2 g2Var = new g2(activity);
                            application.registerActivityLifecycleCallbacks(g2Var);
                            handler.post(new w1(g2Var, obj3, 1 == true ? 1 : 0, false ? 1 : 0));
                            if (r6 != 26 && r6 != 27) {
                                r5 = 0;
                            }
                            try {
                                if (r5 != 0) {
                                    try {
                                        Boolean bool = Boolean.FALSE;
                                        r5 = application;
                                        r6 = g2Var;
                                        method.invoke(obj, obj3, null, null, 0, bool, null, null, bool, bool);
                                    } catch (Throwable th) {
                                        th = th;
                                        Application application2 = application;
                                        g2 g2Var2 = g2Var;
                                        handler.post(new w1(application2, g2Var2, i2, false ? 1 : 0));
                                        throw th;
                                    }
                                } else {
                                    r5 = application;
                                    r6 = g2Var;
                                    activity.recreate();
                                }
                                handler.post(new w1(r5, r6, i2, false ? 1 : 0));
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                activity.recreate();
                return;
            case 1:
                ((CarouselLayoutManager) obj2).p0();
                return;
            case 2:
                ((re) obj2).s(true);
                return;
            case 3:
                ((j4) obj2).invalidateOptionsMenu();
                return;
            case 4:
                kh khVar = (kh) obj2;
                Runnable runnable = khVar.e;
                if (runnable != null) {
                    runnable.run();
                    khVar.e = null;
                    return;
                }
                return;
            case 5:
                mh.b((mh) obj2);
                return;
            case 6:
                final DiagnosticsActivity diagnosticsActivity = (DiagnosticsActivity) obj2;
                int i4 = DiagnosticsActivity.k;
                diagnosticsActivity.c(2000L, new yo(i3), "версия");
                final int i5 = 4;
                diagnosticsActivity.c(2000L, new yo(i5), "устройство");
                final int i6 = 5;
                diagnosticsActivity.c(2000L, new yo(i6), "Android");
                final int i7 = 6;
                diagnosticsActivity.c(2000L, new yo(i7), "ABI");
                final boolean z = false ? 1 : 0;
                diagnosticsActivity.c(2000L, new ry() { // from class: xo
                    @Override // defpackage.ry
                    public final Object b() {
                        ActivityInfo activityInfo;
                        int i8 = z;
                        str = null;
                        String str = null;
                        DiagnosticsActivity diagnosticsActivity2 = diagnosticsActivity;
                        switch (i8) {
                            case 0:
                                int i9 = DiagnosticsActivity.k;
                                Object systemService = diagnosticsActivity2.getSystemService("uimode");
                                UiModeManager uiModeManager = systemService instanceof UiModeManager ? (UiModeManager) systemService : null;
                                return String.valueOf(uiModeManager != null && uiModeManager.getCurrentModeType() == 4);
                            case 1:
                                int i10 = DiagnosticsActivity.k;
                                DisplayMetrics displayMetrics = diagnosticsActivity2.getResources().getDisplayMetrics();
                                StringBuilder sb = new StringBuilder();
                                sb.append(displayMetrics.widthPixels);
                                sb.append('x');
                                sb.append(displayMetrics.heightPixels);
                                sb.append('@');
                                return gg0.g(sb, displayMetrics.densityDpi, "dpi");
                            case 2:
                                int i11 = DiagnosticsActivity.k;
                                File file = new File(diagnosticsActivity2.getFilesDir(), "nova_last_crash.txt");
                                if (!file.isFile()) {
                                    return "нет";
                                }
                                String strReplace = rv.i0(file, rd.a).replace('\n', ' ');
                                strReplace.getClass();
                                return pw0.J0(strReplace, 400);
                            case 3:
                                int i12 = DiagnosticsActivity.k;
                                File file2 = new File(diagnosticsActivity2.getFilesDir(), "nova_diagnostic_log.txt");
                                if (!file2.isFile()) {
                                    return "нет";
                                }
                                String strReplace2 = pw0.K0(rv.i0(file2, rd.a), 240).replace('\n', ' ');
                                strReplace2.getClass();
                                return strReplace2;
                            case 4:
                                int i13 = DiagnosticsActivity.k;
                                Intent intentPrepare = VpnService.prepare(diagnosticsActivity2);
                                if (intentPrepare == null) {
                                    return "уже выдано";
                                }
                                if (diagnosticsActivity2.getPackageManager().resolveActivity(intentPrepare, 0) == null) {
                                    return "НЕТ ОКНА СОГЛАСИЯ в прошивке";
                                }
                                StringBuilder sb2 = new StringBuilder("окно есть: ");
                                ResolveInfo resolveInfoResolveActivity = diagnosticsActivity2.getPackageManager().resolveActivity(intentPrepare, 0);
                                if (resolveInfoResolveActivity != null && (activityInfo = resolveInfoResolveActivity.activityInfo) != null) {
                                    str = activityInfo.packageName;
                                }
                                sb2.append(str);
                                return sb2.toString();
                            case 5:
                                int i14 = DiagnosticsActivity.k;
                                File[] fileArrListFiles = new File(diagnosticsActivity2.getApplicationInfo().nativeLibraryDir).listFiles();
                                return fileArrListFiles != null ? o8.V(fileArrListFiles, new j7(19), 30) : "каталог не читается";
                            case 6:
                                int i15 = DiagnosticsActivity.k;
                                return new ContextThemeWrapper(diagnosticsActivity2, R.style.Theme_Portal).getTheme().resolveAttribute(android.R.attr.colorBackground, new TypedValue(), true) ? "ok" : "атрибут не разрешился";
                            default:
                                int i16 = DiagnosticsActivity.k;
                                return "ok, корень=".concat(LayoutInflater.from(new ContextThemeWrapper(diagnosticsActivity2, R.style.Theme_Portal)).inflate(R.layout.activity_main, (ViewGroup) null, false).getClass().getSimpleName());
                        }
                    }
                }, "режим ТВ");
                final int i8 = 1 == true ? 1 : 0;
                diagnosticsActivity.c(2000L, new ry() { // from class: xo
                    @Override // defpackage.ry
                    public final Object b() {
                        ActivityInfo activityInfo;
                        int i82 = i8;
                        str = null;
                        String str = null;
                        DiagnosticsActivity diagnosticsActivity2 = diagnosticsActivity;
                        switch (i82) {
                            case 0:
                                int i9 = DiagnosticsActivity.k;
                                Object systemService = diagnosticsActivity2.getSystemService("uimode");
                                UiModeManager uiModeManager = systemService instanceof UiModeManager ? (UiModeManager) systemService : null;
                                return String.valueOf(uiModeManager != null && uiModeManager.getCurrentModeType() == 4);
                            case 1:
                                int i10 = DiagnosticsActivity.k;
                                DisplayMetrics displayMetrics = diagnosticsActivity2.getResources().getDisplayMetrics();
                                StringBuilder sb = new StringBuilder();
                                sb.append(displayMetrics.widthPixels);
                                sb.append('x');
                                sb.append(displayMetrics.heightPixels);
                                sb.append('@');
                                return gg0.g(sb, displayMetrics.densityDpi, "dpi");
                            case 2:
                                int i11 = DiagnosticsActivity.k;
                                File file = new File(diagnosticsActivity2.getFilesDir(), "nova_last_crash.txt");
                                if (!file.isFile()) {
                                    return "нет";
                                }
                                String strReplace = rv.i0(file, rd.a).replace('\n', ' ');
                                strReplace.getClass();
                                return pw0.J0(strReplace, 400);
                            case 3:
                                int i12 = DiagnosticsActivity.k;
                                File file2 = new File(diagnosticsActivity2.getFilesDir(), "nova_diagnostic_log.txt");
                                if (!file2.isFile()) {
                                    return "нет";
                                }
                                String strReplace2 = pw0.K0(rv.i0(file2, rd.a), 240).replace('\n', ' ');
                                strReplace2.getClass();
                                return strReplace2;
                            case 4:
                                int i13 = DiagnosticsActivity.k;
                                Intent intentPrepare = VpnService.prepare(diagnosticsActivity2);
                                if (intentPrepare == null) {
                                    return "уже выдано";
                                }
                                if (diagnosticsActivity2.getPackageManager().resolveActivity(intentPrepare, 0) == null) {
                                    return "НЕТ ОКНА СОГЛАСИЯ в прошивке";
                                }
                                StringBuilder sb2 = new StringBuilder("окно есть: ");
                                ResolveInfo resolveInfoResolveActivity = diagnosticsActivity2.getPackageManager().resolveActivity(intentPrepare, 0);
                                if (resolveInfoResolveActivity != null && (activityInfo = resolveInfoResolveActivity.activityInfo) != null) {
                                    str = activityInfo.packageName;
                                }
                                sb2.append(str);
                                return sb2.toString();
                            case 5:
                                int i14 = DiagnosticsActivity.k;
                                File[] fileArrListFiles = new File(diagnosticsActivity2.getApplicationInfo().nativeLibraryDir).listFiles();
                                return fileArrListFiles != null ? o8.V(fileArrListFiles, new j7(19), 30) : "каталог не читается";
                            case 6:
                                int i15 = DiagnosticsActivity.k;
                                return new ContextThemeWrapper(diagnosticsActivity2, R.style.Theme_Portal).getTheme().resolveAttribute(android.R.attr.colorBackground, new TypedValue(), true) ? "ok" : "атрибут не разрешился";
                            default:
                                int i16 = DiagnosticsActivity.k;
                                return "ok, корень=".concat(LayoutInflater.from(new ContextThemeWrapper(diagnosticsActivity2, R.style.Theme_Portal)).inflate(R.layout.activity_main, (ViewGroup) null, false).getClass().getSimpleName());
                        }
                    }
                }, "экран");
                diagnosticsActivity.c(3000L, new ry() { // from class: xo
                    @Override // defpackage.ry
                    public final Object b() {
                        ActivityInfo activityInfo;
                        int i82 = i2;
                        str = null;
                        String str = null;
                        DiagnosticsActivity diagnosticsActivity2 = diagnosticsActivity;
                        switch (i82) {
                            case 0:
                                int i9 = DiagnosticsActivity.k;
                                Object systemService = diagnosticsActivity2.getSystemService("uimode");
                                UiModeManager uiModeManager = systemService instanceof UiModeManager ? (UiModeManager) systemService : null;
                                return String.valueOf(uiModeManager != null && uiModeManager.getCurrentModeType() == 4);
                            case 1:
                                int i10 = DiagnosticsActivity.k;
                                DisplayMetrics displayMetrics = diagnosticsActivity2.getResources().getDisplayMetrics();
                                StringBuilder sb = new StringBuilder();
                                sb.append(displayMetrics.widthPixels);
                                sb.append('x');
                                sb.append(displayMetrics.heightPixels);
                                sb.append('@');
                                return gg0.g(sb, displayMetrics.densityDpi, "dpi");
                            case 2:
                                int i11 = DiagnosticsActivity.k;
                                File file = new File(diagnosticsActivity2.getFilesDir(), "nova_last_crash.txt");
                                if (!file.isFile()) {
                                    return "нет";
                                }
                                String strReplace = rv.i0(file, rd.a).replace('\n', ' ');
                                strReplace.getClass();
                                return pw0.J0(strReplace, 400);
                            case 3:
                                int i12 = DiagnosticsActivity.k;
                                File file2 = new File(diagnosticsActivity2.getFilesDir(), "nova_diagnostic_log.txt");
                                if (!file2.isFile()) {
                                    return "нет";
                                }
                                String strReplace2 = pw0.K0(rv.i0(file2, rd.a), 240).replace('\n', ' ');
                                strReplace2.getClass();
                                return strReplace2;
                            case 4:
                                int i13 = DiagnosticsActivity.k;
                                Intent intentPrepare = VpnService.prepare(diagnosticsActivity2);
                                if (intentPrepare == null) {
                                    return "уже выдано";
                                }
                                if (diagnosticsActivity2.getPackageManager().resolveActivity(intentPrepare, 0) == null) {
                                    return "НЕТ ОКНА СОГЛАСИЯ в прошивке";
                                }
                                StringBuilder sb2 = new StringBuilder("окно есть: ");
                                ResolveInfo resolveInfoResolveActivity = diagnosticsActivity2.getPackageManager().resolveActivity(intentPrepare, 0);
                                if (resolveInfoResolveActivity != null && (activityInfo = resolveInfoResolveActivity.activityInfo) != null) {
                                    str = activityInfo.packageName;
                                }
                                sb2.append(str);
                                return sb2.toString();
                            case 5:
                                int i14 = DiagnosticsActivity.k;
                                File[] fileArrListFiles = new File(diagnosticsActivity2.getApplicationInfo().nativeLibraryDir).listFiles();
                                return fileArrListFiles != null ? o8.V(fileArrListFiles, new j7(19), 30) : "каталог не читается";
                            case 6:
                                int i15 = DiagnosticsActivity.k;
                                return new ContextThemeWrapper(diagnosticsActivity2, R.style.Theme_Portal).getTheme().resolveAttribute(android.R.attr.colorBackground, new TypedValue(), true) ? "ok" : "атрибут не разрешился";
                            default:
                                int i16 = DiagnosticsActivity.k;
                                return "ok, корень=".concat(LayoutInflater.from(new ContextThemeWrapper(diagnosticsActivity2, R.style.Theme_Portal)).inflate(R.layout.activity_main, (ViewGroup) null, false).getClass().getSimpleName());
                        }
                    }
                }, "прошлое падение");
                final int i9 = 3;
                diagnosticsActivity.c(3000L, new ry() { // from class: xo
                    @Override // defpackage.ry
                    public final Object b() {
                        ActivityInfo activityInfo;
                        int i82 = i9;
                        str = null;
                        String str = null;
                        DiagnosticsActivity diagnosticsActivity2 = diagnosticsActivity;
                        switch (i82) {
                            case 0:
                                int i92 = DiagnosticsActivity.k;
                                Object systemService = diagnosticsActivity2.getSystemService("uimode");
                                UiModeManager uiModeManager = systemService instanceof UiModeManager ? (UiModeManager) systemService : null;
                                return String.valueOf(uiModeManager != null && uiModeManager.getCurrentModeType() == 4);
                            case 1:
                                int i10 = DiagnosticsActivity.k;
                                DisplayMetrics displayMetrics = diagnosticsActivity2.getResources().getDisplayMetrics();
                                StringBuilder sb = new StringBuilder();
                                sb.append(displayMetrics.widthPixels);
                                sb.append('x');
                                sb.append(displayMetrics.heightPixels);
                                sb.append('@');
                                return gg0.g(sb, displayMetrics.densityDpi, "dpi");
                            case 2:
                                int i11 = DiagnosticsActivity.k;
                                File file = new File(diagnosticsActivity2.getFilesDir(), "nova_last_crash.txt");
                                if (!file.isFile()) {
                                    return "нет";
                                }
                                String strReplace = rv.i0(file, rd.a).replace('\n', ' ');
                                strReplace.getClass();
                                return pw0.J0(strReplace, 400);
                            case 3:
                                int i12 = DiagnosticsActivity.k;
                                File file2 = new File(diagnosticsActivity2.getFilesDir(), "nova_diagnostic_log.txt");
                                if (!file2.isFile()) {
                                    return "нет";
                                }
                                String strReplace2 = pw0.K0(rv.i0(file2, rd.a), 240).replace('\n', ' ');
                                strReplace2.getClass();
                                return strReplace2;
                            case 4:
                                int i13 = DiagnosticsActivity.k;
                                Intent intentPrepare = VpnService.prepare(diagnosticsActivity2);
                                if (intentPrepare == null) {
                                    return "уже выдано";
                                }
                                if (diagnosticsActivity2.getPackageManager().resolveActivity(intentPrepare, 0) == null) {
                                    return "НЕТ ОКНА СОГЛАСИЯ в прошивке";
                                }
                                StringBuilder sb2 = new StringBuilder("окно есть: ");
                                ResolveInfo resolveInfoResolveActivity = diagnosticsActivity2.getPackageManager().resolveActivity(intentPrepare, 0);
                                if (resolveInfoResolveActivity != null && (activityInfo = resolveInfoResolveActivity.activityInfo) != null) {
                                    str = activityInfo.packageName;
                                }
                                sb2.append(str);
                                return sb2.toString();
                            case 5:
                                int i14 = DiagnosticsActivity.k;
                                File[] fileArrListFiles = new File(diagnosticsActivity2.getApplicationInfo().nativeLibraryDir).listFiles();
                                return fileArrListFiles != null ? o8.V(fileArrListFiles, new j7(19), 30) : "каталог не читается";
                            case 6:
                                int i15 = DiagnosticsActivity.k;
                                return new ContextThemeWrapper(diagnosticsActivity2, R.style.Theme_Portal).getTheme().resolveAttribute(android.R.attr.colorBackground, new TypedValue(), true) ? "ok" : "атрибут не разрешился";
                            default:
                                int i16 = DiagnosticsActivity.k;
                                return "ok, корень=".concat(LayoutInflater.from(new ContextThemeWrapper(diagnosticsActivity2, R.style.Theme_Portal)).inflate(R.layout.activity_main, (ViewGroup) null, false).getClass().getSimpleName());
                        }
                    }
                }, "лог приложения");
                diagnosticsActivity.c(5000L, new ry() { // from class: xo
                    @Override // defpackage.ry
                    public final Object b() {
                        ActivityInfo activityInfo;
                        int i82 = i5;
                        str = null;
                        String str = null;
                        DiagnosticsActivity diagnosticsActivity2 = diagnosticsActivity;
                        switch (i82) {
                            case 0:
                                int i92 = DiagnosticsActivity.k;
                                Object systemService = diagnosticsActivity2.getSystemService("uimode");
                                UiModeManager uiModeManager = systemService instanceof UiModeManager ? (UiModeManager) systemService : null;
                                return String.valueOf(uiModeManager != null && uiModeManager.getCurrentModeType() == 4);
                            case 1:
                                int i10 = DiagnosticsActivity.k;
                                DisplayMetrics displayMetrics = diagnosticsActivity2.getResources().getDisplayMetrics();
                                StringBuilder sb = new StringBuilder();
                                sb.append(displayMetrics.widthPixels);
                                sb.append('x');
                                sb.append(displayMetrics.heightPixels);
                                sb.append('@');
                                return gg0.g(sb, displayMetrics.densityDpi, "dpi");
                            case 2:
                                int i11 = DiagnosticsActivity.k;
                                File file = new File(diagnosticsActivity2.getFilesDir(), "nova_last_crash.txt");
                                if (!file.isFile()) {
                                    return "нет";
                                }
                                String strReplace = rv.i0(file, rd.a).replace('\n', ' ');
                                strReplace.getClass();
                                return pw0.J0(strReplace, 400);
                            case 3:
                                int i12 = DiagnosticsActivity.k;
                                File file2 = new File(diagnosticsActivity2.getFilesDir(), "nova_diagnostic_log.txt");
                                if (!file2.isFile()) {
                                    return "нет";
                                }
                                String strReplace2 = pw0.K0(rv.i0(file2, rd.a), 240).replace('\n', ' ');
                                strReplace2.getClass();
                                return strReplace2;
                            case 4:
                                int i13 = DiagnosticsActivity.k;
                                Intent intentPrepare = VpnService.prepare(diagnosticsActivity2);
                                if (intentPrepare == null) {
                                    return "уже выдано";
                                }
                                if (diagnosticsActivity2.getPackageManager().resolveActivity(intentPrepare, 0) == null) {
                                    return "НЕТ ОКНА СОГЛАСИЯ в прошивке";
                                }
                                StringBuilder sb2 = new StringBuilder("окно есть: ");
                                ResolveInfo resolveInfoResolveActivity = diagnosticsActivity2.getPackageManager().resolveActivity(intentPrepare, 0);
                                if (resolveInfoResolveActivity != null && (activityInfo = resolveInfoResolveActivity.activityInfo) != null) {
                                    str = activityInfo.packageName;
                                }
                                sb2.append(str);
                                return sb2.toString();
                            case 5:
                                int i14 = DiagnosticsActivity.k;
                                File[] fileArrListFiles = new File(diagnosticsActivity2.getApplicationInfo().nativeLibraryDir).listFiles();
                                return fileArrListFiles != null ? o8.V(fileArrListFiles, new j7(19), 30) : "каталог не читается";
                            case 6:
                                int i15 = DiagnosticsActivity.k;
                                return new ContextThemeWrapper(diagnosticsActivity2, R.style.Theme_Portal).getTheme().resolveAttribute(android.R.attr.colorBackground, new TypedValue(), true) ? "ok" : "атрибут не разрешился";
                            default:
                                int i16 = DiagnosticsActivity.k;
                                return "ok, корень=".concat(LayoutInflater.from(new ContextThemeWrapper(diagnosticsActivity2, R.style.Theme_Portal)).inflate(R.layout.activity_main, (ViewGroup) null, false).getClass().getSimpleName());
                        }
                    }
                }, "согласие VPN");
                diagnosticsActivity.c(4000L, new ry() { // from class: xo
                    @Override // defpackage.ry
                    public final Object b() {
                        ActivityInfo activityInfo;
                        int i82 = i6;
                        str = null;
                        String str = null;
                        DiagnosticsActivity diagnosticsActivity2 = diagnosticsActivity;
                        switch (i82) {
                            case 0:
                                int i92 = DiagnosticsActivity.k;
                                Object systemService = diagnosticsActivity2.getSystemService("uimode");
                                UiModeManager uiModeManager = systemService instanceof UiModeManager ? (UiModeManager) systemService : null;
                                return String.valueOf(uiModeManager != null && uiModeManager.getCurrentModeType() == 4);
                            case 1:
                                int i10 = DiagnosticsActivity.k;
                                DisplayMetrics displayMetrics = diagnosticsActivity2.getResources().getDisplayMetrics();
                                StringBuilder sb = new StringBuilder();
                                sb.append(displayMetrics.widthPixels);
                                sb.append('x');
                                sb.append(displayMetrics.heightPixels);
                                sb.append('@');
                                return gg0.g(sb, displayMetrics.densityDpi, "dpi");
                            case 2:
                                int i11 = DiagnosticsActivity.k;
                                File file = new File(diagnosticsActivity2.getFilesDir(), "nova_last_crash.txt");
                                if (!file.isFile()) {
                                    return "нет";
                                }
                                String strReplace = rv.i0(file, rd.a).replace('\n', ' ');
                                strReplace.getClass();
                                return pw0.J0(strReplace, 400);
                            case 3:
                                int i12 = DiagnosticsActivity.k;
                                File file2 = new File(diagnosticsActivity2.getFilesDir(), "nova_diagnostic_log.txt");
                                if (!file2.isFile()) {
                                    return "нет";
                                }
                                String strReplace2 = pw0.K0(rv.i0(file2, rd.a), 240).replace('\n', ' ');
                                strReplace2.getClass();
                                return strReplace2;
                            case 4:
                                int i13 = DiagnosticsActivity.k;
                                Intent intentPrepare = VpnService.prepare(diagnosticsActivity2);
                                if (intentPrepare == null) {
                                    return "уже выдано";
                                }
                                if (diagnosticsActivity2.getPackageManager().resolveActivity(intentPrepare, 0) == null) {
                                    return "НЕТ ОКНА СОГЛАСИЯ в прошивке";
                                }
                                StringBuilder sb2 = new StringBuilder("окно есть: ");
                                ResolveInfo resolveInfoResolveActivity = diagnosticsActivity2.getPackageManager().resolveActivity(intentPrepare, 0);
                                if (resolveInfoResolveActivity != null && (activityInfo = resolveInfoResolveActivity.activityInfo) != null) {
                                    str = activityInfo.packageName;
                                }
                                sb2.append(str);
                                return sb2.toString();
                            case 5:
                                int i14 = DiagnosticsActivity.k;
                                File[] fileArrListFiles = new File(diagnosticsActivity2.getApplicationInfo().nativeLibraryDir).listFiles();
                                return fileArrListFiles != null ? o8.V(fileArrListFiles, new j7(19), 30) : "каталог не читается";
                            case 6:
                                int i15 = DiagnosticsActivity.k;
                                return new ContextThemeWrapper(diagnosticsActivity2, R.style.Theme_Portal).getTheme().resolveAttribute(android.R.attr.colorBackground, new TypedValue(), true) ? "ok" : "атрибут не разрешился";
                            default:
                                int i16 = DiagnosticsActivity.k;
                                return "ok, корень=".concat(LayoutInflater.from(new ContextThemeWrapper(diagnosticsActivity2, R.style.Theme_Portal)).inflate(R.layout.activity_main, (ViewGroup) null, false).getClass().getSimpleName());
                        }
                    }
                }, "файлы библиотек");
                diagnosticsActivity.c(20000L, new yo(1 == true ? 1 : 0), "загрузка gojni");
                diagnosticsActivity.c(20000L, new yo(i2), "загрузка tun2proxy_jni");
                diagnosticsActivity.c(30000L, new yo(i9), "загрузка novaxrayjni");
                diagnosticsActivity.d(6000L, new ry() { // from class: xo
                    @Override // defpackage.ry
                    public final Object b() {
                        ActivityInfo activityInfo;
                        int i82 = i7;
                        str = null;
                        String str = null;
                        DiagnosticsActivity diagnosticsActivity2 = diagnosticsActivity;
                        switch (i82) {
                            case 0:
                                int i92 = DiagnosticsActivity.k;
                                Object systemService = diagnosticsActivity2.getSystemService("uimode");
                                UiModeManager uiModeManager = systemService instanceof UiModeManager ? (UiModeManager) systemService : null;
                                return String.valueOf(uiModeManager != null && uiModeManager.getCurrentModeType() == 4);
                            case 1:
                                int i10 = DiagnosticsActivity.k;
                                DisplayMetrics displayMetrics = diagnosticsActivity2.getResources().getDisplayMetrics();
                                StringBuilder sb = new StringBuilder();
                                sb.append(displayMetrics.widthPixels);
                                sb.append('x');
                                sb.append(displayMetrics.heightPixels);
                                sb.append('@');
                                return gg0.g(sb, displayMetrics.densityDpi, "dpi");
                            case 2:
                                int i11 = DiagnosticsActivity.k;
                                File file = new File(diagnosticsActivity2.getFilesDir(), "nova_last_crash.txt");
                                if (!file.isFile()) {
                                    return "нет";
                                }
                                String strReplace = rv.i0(file, rd.a).replace('\n', ' ');
                                strReplace.getClass();
                                return pw0.J0(strReplace, 400);
                            case 3:
                                int i12 = DiagnosticsActivity.k;
                                File file2 = new File(diagnosticsActivity2.getFilesDir(), "nova_diagnostic_log.txt");
                                if (!file2.isFile()) {
                                    return "нет";
                                }
                                String strReplace2 = pw0.K0(rv.i0(file2, rd.a), 240).replace('\n', ' ');
                                strReplace2.getClass();
                                return strReplace2;
                            case 4:
                                int i13 = DiagnosticsActivity.k;
                                Intent intentPrepare = VpnService.prepare(diagnosticsActivity2);
                                if (intentPrepare == null) {
                                    return "уже выдано";
                                }
                                if (diagnosticsActivity2.getPackageManager().resolveActivity(intentPrepare, 0) == null) {
                                    return "НЕТ ОКНА СОГЛАСИЯ в прошивке";
                                }
                                StringBuilder sb2 = new StringBuilder("окно есть: ");
                                ResolveInfo resolveInfoResolveActivity = diagnosticsActivity2.getPackageManager().resolveActivity(intentPrepare, 0);
                                if (resolveInfoResolveActivity != null && (activityInfo = resolveInfoResolveActivity.activityInfo) != null) {
                                    str = activityInfo.packageName;
                                }
                                sb2.append(str);
                                return sb2.toString();
                            case 5:
                                int i14 = DiagnosticsActivity.k;
                                File[] fileArrListFiles = new File(diagnosticsActivity2.getApplicationInfo().nativeLibraryDir).listFiles();
                                return fileArrListFiles != null ? o8.V(fileArrListFiles, new j7(19), 30) : "каталог не читается";
                            case 6:
                                int i15 = DiagnosticsActivity.k;
                                return new ContextThemeWrapper(diagnosticsActivity2, R.style.Theme_Portal).getTheme().resolveAttribute(android.R.attr.colorBackground, new TypedValue(), true) ? "ok" : "атрибут не разрешился";
                            default:
                                int i16 = DiagnosticsActivity.k;
                                return "ok, корень=".concat(LayoutInflater.from(new ContextThemeWrapper(diagnosticsActivity2, R.style.Theme_Portal)).inflate(R.layout.activity_main, (ViewGroup) null, false).getClass().getSimpleName());
                        }
                    }
                }, "тема Theme.Portal");
                final int i10 = 7;
                diagnosticsActivity.d(15000L, new ry() { // from class: xo
                    @Override // defpackage.ry
                    public final Object b() {
                        ActivityInfo activityInfo;
                        int i82 = i10;
                        str = null;
                        String str = null;
                        DiagnosticsActivity diagnosticsActivity2 = diagnosticsActivity;
                        switch (i82) {
                            case 0:
                                int i92 = DiagnosticsActivity.k;
                                Object systemService = diagnosticsActivity2.getSystemService("uimode");
                                UiModeManager uiModeManager = systemService instanceof UiModeManager ? (UiModeManager) systemService : null;
                                return String.valueOf(uiModeManager != null && uiModeManager.getCurrentModeType() == 4);
                            case 1:
                                int i102 = DiagnosticsActivity.k;
                                DisplayMetrics displayMetrics = diagnosticsActivity2.getResources().getDisplayMetrics();
                                StringBuilder sb = new StringBuilder();
                                sb.append(displayMetrics.widthPixels);
                                sb.append('x');
                                sb.append(displayMetrics.heightPixels);
                                sb.append('@');
                                return gg0.g(sb, displayMetrics.densityDpi, "dpi");
                            case 2:
                                int i11 = DiagnosticsActivity.k;
                                File file = new File(diagnosticsActivity2.getFilesDir(), "nova_last_crash.txt");
                                if (!file.isFile()) {
                                    return "нет";
                                }
                                String strReplace = rv.i0(file, rd.a).replace('\n', ' ');
                                strReplace.getClass();
                                return pw0.J0(strReplace, 400);
                            case 3:
                                int i12 = DiagnosticsActivity.k;
                                File file2 = new File(diagnosticsActivity2.getFilesDir(), "nova_diagnostic_log.txt");
                                if (!file2.isFile()) {
                                    return "нет";
                                }
                                String strReplace2 = pw0.K0(rv.i0(file2, rd.a), 240).replace('\n', ' ');
                                strReplace2.getClass();
                                return strReplace2;
                            case 4:
                                int i13 = DiagnosticsActivity.k;
                                Intent intentPrepare = VpnService.prepare(diagnosticsActivity2);
                                if (intentPrepare == null) {
                                    return "уже выдано";
                                }
                                if (diagnosticsActivity2.getPackageManager().resolveActivity(intentPrepare, 0) == null) {
                                    return "НЕТ ОКНА СОГЛАСИЯ в прошивке";
                                }
                                StringBuilder sb2 = new StringBuilder("окно есть: ");
                                ResolveInfo resolveInfoResolveActivity = diagnosticsActivity2.getPackageManager().resolveActivity(intentPrepare, 0);
                                if (resolveInfoResolveActivity != null && (activityInfo = resolveInfoResolveActivity.activityInfo) != null) {
                                    str = activityInfo.packageName;
                                }
                                sb2.append(str);
                                return sb2.toString();
                            case 5:
                                int i14 = DiagnosticsActivity.k;
                                File[] fileArrListFiles = new File(diagnosticsActivity2.getApplicationInfo().nativeLibraryDir).listFiles();
                                return fileArrListFiles != null ? o8.V(fileArrListFiles, new j7(19), 30) : "каталог не читается";
                            case 6:
                                int i15 = DiagnosticsActivity.k;
                                return new ContextThemeWrapper(diagnosticsActivity2, R.style.Theme_Portal).getTheme().resolveAttribute(android.R.attr.colorBackground, new TypedValue(), true) ? "ok" : "атрибут не разрешился";
                            default:
                                int i16 = DiagnosticsActivity.k;
                                return "ok, корень=".concat(LayoutInflater.from(new ContextThemeWrapper(diagnosticsActivity2, R.style.Theme_Portal)).inflate(R.layout.activity_main, (ViewGroup) null, false).getClass().getSimpleName());
                        }
                    }
                }, "разметка главного экрана");
                StringBuilder sb = new StringBuilder("NOVA-DIAG3 ");
                for (Map.Entry entry : diagnosticsActivity.e.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    sb.append(str);
                    sb.append('=');
                    sb.append(pw0.J0(xw0.g0(str2, '\n', ' '), 160));
                    sb.append('\n');
                }
                String string = sb.toString();
                try {
                    rv.j0(new File(diagnosticsActivity.getFilesDir(), "nova_diag_report.txt"), string, rd.a);
                } catch (Throwable unused2) {
                }
                try {
                    rv.j0(new File(diagnosticsActivity.getExternalFilesDir(null), "nova_diag_report.txt"), string, rd.a);
                } catch (Throwable unused3) {
                }
                String strJ0 = pw0.J0(string, 1200);
                int iA = diagnosticsActivity.a(320);
                try {
                    Class<?> cls = Class.forName("com.google.zxing.qrcode.QRCodeWriter");
                    Class<?> cls2 = Class.forName("com.google.zxing.BarcodeFormat");
                    Class<?> cls3 = Class.forName("com.google.zxing.EncodeHintType");
                    ug0[] ug0VarArr = {new ug0(DiagnosticsActivity.b(cls3, "ERROR_CORRECTION"), DiagnosticsActivity.b(Class.forName("com.google.zxing.qrcode.decoder.ErrorCorrectionLevel"), "M")), new ug0(DiagnosticsActivity.b(cls3, "CHARACTER_SET"), "UTF-8"), new ug0(DiagnosticsActivity.b(cls3, "MARGIN"), 2)};
                    HashMap map = new HashMap(na0.U(3));
                    na0.V(map, ug0VarArr);
                    Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                    Class cls4 = Integer.TYPE;
                    Object objInvoke = cls.getMethod("encode", String.class, cls2, cls4, cls4, Map.class).invoke(objNewInstance, strJ0, DiagnosticsActivity.b(cls2, "QR_CODE"), Integer.valueOf(iA), Integer.valueOf(iA), map);
                    objInvoke.getClass();
                    Class<?> cls5 = objInvoke.getClass();
                    Object objInvoke2 = cls5.getMethod("getWidth", null).invoke(objInvoke, null);
                    objInvoke2.getClass();
                    int iIntValue = ((Integer) objInvoke2).intValue();
                    Object objInvoke3 = cls5.getMethod("getHeight", null).invoke(objInvoke, null);
                    objInvoke3.getClass();
                    int iIntValue2 = ((Integer) objInvoke3).intValue();
                    Method method2 = cls5.getMethod("get", cls4, cls4);
                    int[] iArr = new int[iIntValue * iIntValue2];
                    for (int i11 = 0; i11 < iIntValue2; i11++) {
                        for (int i12 = 0; i12 < iIntValue; i12++) {
                            int i13 = (i11 * iIntValue) + i12;
                            Object objInvoke4 = method2.invoke(objInvoke, Integer.valueOf(i12), Integer.valueOf(i11));
                            objInvoke4.getClass();
                            iArr[i13] = ((Boolean) objInvoke4).booleanValue() ? -16777216 : -1;
                        }
                    }
                    rq0Var = Bitmap.createBitmap(iArr, iIntValue, iIntValue2, Bitmap.Config.ARGB_8888);
                } catch (Throwable th3) {
                    rq0Var = new rq0(th3);
                }
                diagnosticsActivity.d.post(new t4((Bitmap) (rq0Var instanceof rq0 ? null : rq0Var), i9, diagnosticsActivity));
                return;
            case 7:
                DirectFlowActivity directFlowActivity = (DirectFlowActivity) obj2;
                directFlowActivity.O = false;
                if (directFlowActivity.isFinishing() || directFlowActivity.isDestroyed()) {
                    return;
                }
                boolean z2 = os0.a;
                tf tfVar = directFlowActivity.B;
                if (tfVar == null) {
                    a40.H("clientData");
                    throw null;
                }
                if (os0.b(directFlowActivity, tfVar)) {
                    return;
                }
                Toast.makeText(directFlowActivity, "Не удалось применить изменения к текущему сеансу", 1).show();
                return;
            case 8:
                DnsSettingsActivity dnsSettingsActivity = (DnsSettingsActivity) obj2;
                RecyclerView recyclerView = dnsSettingsActivity.D;
                if (recyclerView == null) {
                    a40.H("rvDnsRules");
                    throw null;
                }
                uq uqVar = dnsSettingsActivity.G;
                if (uqVar != null) {
                    recyclerView.c0(uqVar.g.size() - 1);
                    return;
                } else {
                    a40.H("dnsRuleAdapter");
                    throw null;
                }
            case 9:
                ms msVar = (ms) obj2;
                boolean zIsPopupShowing = msVar.h.isPopupShowing();
                msVar.s(zIsPopupShowing);
                msVar.m = zIsPopupShowing;
                return;
            case 10:
                mw mwVar = (mw) obj2;
                synchronized (mwVar.g) {
                    try {
                        if (mwVar.k == null) {
                            return;
                        }
                        try {
                            xw xwVarB = mwVar.b();
                            int i14 = xwVarB.e;
                            if (i14 == 2) {
                                synchronized (mwVar.g) {
                                }
                            }
                            if (i14 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i14 + ")");
                            }
                            try {
                                int i15 = s01.a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                gq gqVar = mwVar.f;
                                Context context = mwVar.d;
                                gqVar.getClass();
                                Typeface typefaceL = a21.a.l(context, new xw[]{xwVarB}, 0);
                                MappedByteBuffer mappedByteBufferP = jc1.P(mwVar.d, xwVarB.a);
                                if (mappedByteBufferP == null || typefaceL == null) {
                                    throw new RuntimeException("Unable to open file.");
                                }
                                try {
                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    vx0 vx0Var = new vx0(typefaceL, a40.C(mappedByteBufferP));
                                    Trace.endSection();
                                    Trace.endSection();
                                    synchronized (mwVar.g) {
                                        try {
                                            a40 a40Var = mwVar.k;
                                            if (a40Var != null) {
                                                a40Var.A(vx0Var);
                                            }
                                        } finally {
                                        }
                                    }
                                    mwVar.a();
                                    return;
                                } finally {
                                    int i16 = s01.a;
                                    Trace.endSection();
                                }
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        } catch (Throwable th5) {
                            synchronized (mwVar.g) {
                                try {
                                    a40 a40Var2 = mwVar.k;
                                    if (a40Var2 != null) {
                                        a40Var2.x(th5);
                                    }
                                    mwVar.a();
                                    return;
                                } finally {
                                }
                            }
                        }
                    } finally {
                    }
                }
            case 11:
                d50 d50Var = (d50) obj2;
                if (d50Var != null) {
                    d50Var.i(null);
                    return;
                }
                return;
            case 12:
                hl0 hl0Var = (hl0) obj2;
                a aVar = hl0Var.i;
                if (hl0Var.e == 0) {
                    hl0Var.f = true;
                    aVar.d(z50.ON_PAUSE);
                }
                if (hl0Var.d == 0 && hl0Var.f) {
                    aVar.d(z50.ON_STOP);
                    hl0Var.g = true;
                    return;
                }
                return;
            case 13:
                ((mn0) obj2).m();
                return;
            case 14:
                RecyclerView recyclerView2 = (RecyclerView) obj2;
                int i17 = SettingsActivity.N0;
                recyclerView2.requestFocus();
                recyclerView2.requestFocusFromTouch();
                return;
            case 15:
                va vaVar = (va) obj2;
                vaVar.c = false;
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) vaVar.e;
                b51 b51Var = sideSheetBehavior.i;
                if (b51Var != null && b51Var.f()) {
                    vaVar.a(vaVar.b);
                    return;
                } else {
                    if (sideSheetBehavior.h == 2) {
                        sideSheetBehavior.r(vaVar.b);
                        return;
                    }
                    return;
                }
            case 16:
                ((TextInputLayout) obj2).g.requestLayout();
                return;
            default:
                View view = (View) obj2;
                ((InputMethodManager) kk.b(view.getContext(), InputMethodManager.class)).showSoftInput(view, 1);
                return;
        }
    }
}
