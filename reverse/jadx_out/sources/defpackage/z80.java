package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.Locale;
import java.util.TimeZone;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class z80 {
    public static final z80 a = new z80();
    public static final SimpleDateFormat b;
    public static final ArrayDeque c;
    public static volatile Context d;
    public static volatile wo e;
    public static long f;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        b = simpleDateFormat;
        c = new ArrayDeque(1000);
        e = new wo();
    }

    public static void a(String str, Exception exc) {
        StringBuilder sbO = c40.o(str, " (");
        sbO.append(exc.getClass().getSimpleName());
        sbO.append(": ");
        String message = exc.getMessage();
        if (message == null) {
            message = "без сообщения";
        }
        d(uo.f, "WarpClient", c40.l(sbO, message, ')'));
    }

    public static String b() {
        String rq0Var;
        File fileF = f(d);
        if (fileF == null) {
            return "";
        }
        try {
            rq0Var = !fileF.exists() ? "" : pw0.K0(rv.i0(fileF, rd.a), 160000);
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        return (String) (rq0Var instanceof rq0 ? "" : rq0Var);
    }

    public static void c(String str) {
        str.getClass();
        d(uo.h, "PortalApp", str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void d(defpackage.uo r16, java.lang.String r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z80.d(uo, java.lang.String, java.lang.String):void");
    }

    public static void e() {
        Object rq0Var;
        Context context = d;
        if (context == null) {
            return;
        }
        try {
            rq0Var = new tf(context).h0();
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        Object woVar = new wo();
        if (rq0Var instanceof rq0) {
            rq0Var = woVar;
        }
        e = (wo) rq0Var;
    }

    public static File f(Context context) {
        if (context == null) {
            return null;
        }
        return new File(context.getFilesDir(), "nova_diagnostic_log.txt");
    }

    public static void g(ContextWrapper contextWrapper) {
        d = contextWrapper.getApplicationContext();
        e();
    }
}
