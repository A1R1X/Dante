package defpackage;

import android.animation.TimeInterpolator;
import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.EditorInfo;
import android.widget.TextView;
import com.google.android.material.appbar.MaterialToolbar;
import go.kiberportal.gojni.R;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class sn0 {
    public static volatile ServerSocket d = null;
    public static volatile nz0 e = null;
    public static volatile String f = "";
    public static volatile String g = "";
    public static boolean i = false;
    public static Method j = null;
    public static boolean k = false;
    public static Field l;
    public static Field m;
    public static boolean n;
    public static Class o;
    public static boolean p;
    public static Field q;
    public static boolean r;
    public static Field s;
    public static boolean t;
    public static final pt a = new pt("RESUME_TOKEN", 3);
    public static final String[] b = new String[0];
    public static final Object c = new Object();
    public static final xk0 h = new xk0(10);

    public static int A(int i2, byte[] bArr) {
        return (bArr[i2 + 3] << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    public static void B(int i2, long j2, byte[] bArr) {
        t(bArr, (int) (j2 >>> 32), i2);
        t(bArr, (int) (j2 & 4294967295L), i2 + 4);
    }

    public static int C(int i2, Rect rect, Rect rect2) {
        int i3;
        int i4;
        if (i2 == 17) {
            i3 = rect.left;
            i4 = rect2.right;
        } else if (i2 == 33) {
            i3 = rect.top;
            i4 = rect2.bottom;
        } else if (i2 == 66) {
            i3 = rect2.left;
            i4 = rect.right;
        } else {
            if (i2 != 130) {
                s7.h("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                return 0;
            }
            i3 = rect2.top;
            i4 = rect.bottom;
        }
        return Math.max(0, i3 - i4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.lang.Object, java.util.Map] */
    public static final void D(Context context) {
        LinkedHashMap linkedHashMap;
        context.getClass();
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        databasePath.getClass();
        if (databasePath.exists()) {
            sb.g().c(x91.a, "Migrating WorkDatabase to the no-backup directory");
            File databasePath2 = context.getDatabasePath("androidx.work.workdb");
            databasePath2.getClass();
            File noBackupFilesDir = context.getNoBackupFilesDir();
            noBackupFilesDir.getClass();
            File file = new File(noBackupFilesDir, "androidx.work.workdb");
            String[] strArr = x91.b;
            int iU = na0.U(strArr.length);
            if (iU < 16) {
                iU = 16;
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(iU);
            for (String str : strArr) {
                linkedHashMap2.put(new File(databasePath2.getPath() + str), new File(file.getPath() + str));
            }
            if (linkedHashMap2.isEmpty()) {
                ?? SingletonMap = Collections.singletonMap(databasePath2, file);
                SingletonMap.getClass();
                linkedHashMap = SingletonMap;
            } else {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(linkedHashMap2);
                linkedHashMap3.put(databasePath2, file);
                linkedHashMap = linkedHashMap3;
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                File file2 = (File) entry.getKey();
                File file3 = (File) entry.getValue();
                if (file2.exists()) {
                    if (file3.exists()) {
                        sb.g().k(x91.a, "Over-writing contents of " + file3);
                    }
                    sb.g().c(x91.a, file2.renameTo(file3) ? "Migrated " + file2 + "to " + file3 : "Renaming " + file2 + " to " + file3 + " failed");
                }
            }
        }
    }

    public static int E(int i2, Rect rect, Rect rect2) {
        if (i2 != 17) {
            if (i2 != 33) {
                if (i2 != 66) {
                    if (i2 != 130) {
                        s7.h("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        return 0;
                    }
                }
            }
            return Math.abs(((rect.width() / 2) + rect.left) - ((rect2.width() / 2) + rect2.left));
        }
        return Math.abs(((rect.height() / 2) + rect.top) - ((rect2.height() / 2) + rect2.top));
    }

    public static TypedArray F(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static Socket G(qf0 qf0Var) throws IOException {
        boolean z = qf0Var.d;
        int i2 = qf0Var.b;
        String str = qf0Var.a;
        if (!z) {
            Socket socketCreateSocket = SocketFactory.getDefault().createSocket();
            socketCreateSocket.setTcpNoDelay(true);
            socketCreateSocket.setSoTimeout(45000);
            socketCreateSocket.connect(new InetSocketAddress(str, i2), 8000);
            return socketCreateSocket;
        }
        Socket socketCreateSocket2 = SocketFactory.getDefault().createSocket();
        socketCreateSocket2.setTcpNoDelay(true);
        socketCreateSocket2.connect(new InetSocketAddress(str, i2), 8000);
        SocketFactory socketFactory = SSLSocketFactory.getDefault();
        socketFactory.getClass();
        Socket socketCreateSocket3 = ((SSLSocketFactory) socketFactory).createSocket(socketCreateSocket2, str, i2, true);
        socketCreateSocket3.getClass();
        SSLSocket sSLSocket = (SSLSocket) socketCreateSocket3;
        sSLSocket.setSoTimeout(45000);
        try {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            sSLParameters.setEndpointIdentificationAlgorithm("HTTPS");
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (Throwable unused) {
        }
        sSLSocket.startHandshake();
        if (HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSocket.getSession())) {
            return sSLSocket;
        }
        try {
            sSLSocket.close();
        } catch (Throwable unused2) {
        }
        s7.x("сертификат релея не соответствует имени ".concat(str));
        return null;
    }

    public static r5 H(String str) throws ProtocolException, NumberFormatException {
        int i2;
        String strSubstring;
        boolean zJ0 = xw0.j0(str, "HTTP/1.", false);
        int i3 = 4;
        xl0 xl0Var = xl0.e;
        if (zJ0) {
            i2 = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt != 0) {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                xl0Var = xl0.f;
            }
        } else {
            if (!xw0.j0(str, "ICY ", false)) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            i2 = 4;
        }
        int i4 = i2 + 3;
        if (str.length() < i4) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            int i5 = Integer.parseInt(str.substring(i2, i4));
            if (str.length() <= i4) {
                strSubstring = "";
            } else {
                if (str.charAt(i4) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                strSubstring = str.substring(i2 + 4);
            }
            return new r5(xl0Var, i5, strSubstring, i3);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }

    public static PorterDuff.Mode J(int i2, PorterDuff.Mode mode) {
        if (i2 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i2 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i2 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i2) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static final boolean K(String str) {
        str.getClass();
        return (str.equals("GET") || str.equals("HEAD")) ? false : true;
    }

    public static int L(Context context, int i2, int i3) {
        TypedValue typedValueJ = z11.J(context, i2);
        return (typedValueJ == null || typedValueJ.type != 16) ? i3 : typedValueJ.data;
    }

    public static TimeInterpolator M(Context context, int i2, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i2, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            s7.h("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
            return null;
        }
        String strValueOf = String.valueOf(typedValue.string);
        if (!y(strValueOf, "cubic-bezier") && !y(strValueOf, "path")) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (y(strValueOf, "cubic-bezier")) {
            String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
            if (strArrSplit.length == 4) {
                return wg0.b(n(strArrSplit, 0), n(strArrSplit, 1), n(strArrSplit, 2), n(strArrSplit, 3));
            }
            throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + strArrSplit.length);
        }
        if (!y(strValueOf, "path")) {
            s7.h("Invalid motion easing type: ".concat(strValueOf));
            return null;
        }
        String strSubstring = strValueOf.substring(5, strValueOf.length() - 1);
        Path path = new Path();
        try {
            xg0.b(jc1.q(strSubstring), path);
            return wg0.c(path);
        } catch (RuntimeException e2) {
            throw new RuntimeException("Error in parsing ".concat(strSubstring), e2);
        }
    }

    public static final void N(mc mcVar, ok okVar, boolean z) {
        Object obj = mc.j.get(mcVar);
        Throwable thG = mcVar.g(obj);
        Object rq0Var = thG != null ? new rq0(thG) : mcVar.h(obj);
        if (!z) {
            okVar.f(rq0Var);
            return;
        }
        okVar.getClass();
        tp tpVar = (tp) okVar;
        pk pkVar = tpVar.h;
        Object obj2 = tpVar.j;
        bl blVarE = pkVar.e();
        Object objR = nf0.R(blVarE, obj2);
        l21 l21VarY = objR != nf0.r ? Y(pkVar, blVarE, objR) : null;
        try {
            pkVar.f(rq0Var);
            if (l21VarY == null || l21VarY.V()) {
                nf0.J(blVarE, objR);
            }
        } catch (Throwable th) {
            if (l21VarY == null || l21VarY.V()) {
                nf0.J(blVarE, objR);
            }
            throw th;
        }
    }

    public static void Q(TextView textView, int i2) {
        ym.f(i2);
        if (Build.VERSION.SDK_INT >= 28) {
            ez0.d(textView, i2);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i3 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i2 > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), i2 + i3, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void R(TextView textView, int i2) {
        ym.f(i2);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i3 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i2 > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i2 - i3);
        }
    }

    public static void S(TextView textView, int i2) {
        ym.f(i2);
        if (i2 != textView.getPaint().getFontMetricsInt(null)) {
            textView.setLineSpacing(i2 - r0, 1.0f);
        }
    }

    public static void T(EditorInfo editorInfo, CharSequence charSequence, int i2, int i3) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i2);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String U(java.lang.String r13, defpackage.cz r14) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sn0.U(java.lang.String, cz):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void V(gz gzVar, o oVar, o oVar2) {
        try {
            z30.X(wa.k(((pk) gzVar).k(oVar2, oVar)), r21.a);
        } catch (Throwable th) {
            oVar2.f(new rq0(th));
            throw th;
        }
    }

    public static void W(cz czVar) {
        ServerSocket serverSocket = d;
        nz0 nz0Var = e;
        d = null;
        e = null;
        f = "";
        g = "";
        if (serverSocket == null) {
            return;
        }
        try {
            serverSocket.close();
        } catch (Throwable unused) {
        }
        if (nz0Var != null) {
            nz0Var.interrupt();
        }
        czVar.h("Мост до релея API остановлен.");
    }

    public static ActionMode.Callback X(ActionMode.Callback callback) {
        return (!(callback instanceof gz0) || Build.VERSION.SDK_INT < 26) ? callback : ((gz0) callback).a;
    }

    public static final l21 Y(ok okVar, bl blVar, Object obj) {
        l21 l21Var = null;
        if ((okVar instanceof ll) && blVar.l(m21.d) != null) {
            ll llVarC = (ll) okVar;
            while (true) {
                if ((llVarC instanceof up) || (llVarC = llVarC.c()) == null) {
                    break;
                }
                if (llVarC instanceof l21) {
                    l21Var = (l21) llVarC;
                    break;
                }
            }
            if (l21Var != null) {
                l21Var.W(blVar, obj);
            }
        }
        return l21Var;
    }

    public static ActionMode.Callback Z(ActionMode.Callback callback, TextView textView) {
        int i2 = Build.VERSION.SDK_INT;
        return (i2 < 26 || i2 > 27 || (callback instanceof gz0) || callback == null) ? callback : new gz0(callback, textView);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(int r9, android.graphics.Rect r10, android.graphics.Rect r11, android.graphics.Rect r12) {
        /*
            boolean r0 = b(r9, r10, r11)
            boolean r1 = b(r9, r10, r12)
            r2 = 0
            if (r1 != 0) goto L72
            if (r0 != 0) goto Lf
            goto L72
        Lf:
            java.lang.String r0 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            r1 = 130(0x82, float:1.82E-43)
            r3 = 33
            r4 = 66
            r5 = 17
            r6 = 1
            if (r9 == r5) goto L3b
            if (r9 == r3) goto L34
            if (r9 == r4) goto L2d
            if (r9 != r1) goto L29
            int r7 = r10.bottom
            int r8 = r12.top
            if (r7 > r8) goto L71
            goto L41
        L29:
            defpackage.s7.h(r0)
            return r2
        L2d:
            int r7 = r10.right
            int r8 = r12.left
            if (r7 > r8) goto L71
            goto L41
        L34:
            int r7 = r10.top
            int r8 = r12.bottom
            if (r7 < r8) goto L71
            goto L41
        L3b:
            int r7 = r10.left
            int r8 = r12.right
            if (r7 < r8) goto L71
        L41:
            if (r9 == r5) goto L71
            if (r9 != r4) goto L46
            goto L71
        L46:
            int r11 = C(r9, r10, r11)
            if (r9 == r5) goto L66
            if (r9 == r3) goto L61
            if (r9 == r4) goto L5c
            if (r9 != r1) goto L58
            int r9 = r12.bottom
            int r10 = r10.bottom
        L56:
            int r9 = r9 - r10
            goto L6b
        L58:
            defpackage.s7.h(r0)
            return r2
        L5c:
            int r9 = r12.right
            int r10 = r10.right
            goto L56
        L61:
            int r9 = r10.top
            int r10 = r12.top
            goto L56
        L66:
            int r9 = r10.left
            int r10 = r12.left
            goto L56
        L6b:
            int r9 = java.lang.Math.max(r6, r9)
            if (r11 >= r9) goto L72
        L71:
            return r6
        L72:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sn0.a(int, android.graphics.Rect, android.graphics.Rect, android.graphics.Rect):boolean");
    }

    public static boolean b(int i2, Rect rect, Rect rect2) {
        if (i2 != 17) {
            if (i2 != 33) {
                if (i2 != 66) {
                    if (i2 != 130) {
                        s7.h("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        return false;
                    }
                }
                if (rect2.bottom < rect.top) {
                }
            }
            if (rect2.right >= rect.left && rect2.left <= rect.right) {
                return true;
            }
        } else if (rect2.bottom < rect.top && rect2.top <= rect.bottom) {
            return true;
        }
        return false;
    }

    public static int c(int i2, byte[] bArr) {
        return (bArr[i2 + 3] & 255) | (bArr[i2] << 24) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2 + 2] & 255) << 8);
    }

    public static w60 d(w60 w60Var) {
        w60Var.f();
        w60Var.f = true;
        return w60Var.e > 0 ? w60Var : w60.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void e(FileLock fileLock, Throwable th) throws Exception {
        boolean zIsTerminated;
        if (fileLock != 0) {
            if (th != null) {
                try {
                    gg0.r(fileLock);
                    return;
                } catch (Throwable th2) {
                    wa.b(th, th2);
                    return;
                }
            }
            if (fileLock instanceof AutoCloseable) {
                fileLock.close();
                return;
            }
            if (!(fileLock instanceof ExecutorService)) {
                throw new IllegalArgumentException();
            }
            ExecutorService executorService = (ExecutorService) fileLock;
            if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
                return;
            }
            executorService.shutdown();
            boolean z = false;
            while (!zIsTerminated) {
                try {
                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        executorService.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static w60 g() {
        return new w60(10);
    }

    public static oa0 h(pa0 pa0Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = pa0Var.h;
        boolean z5 = pa0Var.d;
        boolean z6 = pa0Var.f;
        boolean z7 = pa0Var.e;
        boolean z8 = pa0Var.n;
        int i2 = pa0Var.m;
        boolean z9 = pa0Var.i;
        boolean z10 = pa0Var.k;
        boolean z11 = pa0Var.j;
        boolean z12 = pa0Var.a;
        boolean z13 = false;
        boolean z14 = true;
        boolean z15 = !z12 && i2 >= 2 && z8;
        boolean z16 = (z12 || pa0Var.b || !pa0Var.c) ? false : true;
        if ((z12 || !(!z16 || !z7 || z6 || z9 || z11 || z10)) && !z15) {
            z = false;
            z13 = true;
        } else {
            z = false;
        }
        if (z12 || !z6 || z11 || z10) {
            z2 = true;
            z14 = z;
        } else {
            z2 = true;
        }
        if (z12 || z5 || z4 || z9 || z11 || z10) {
            z3 = z;
        } else {
            z3 = z;
            z = z2;
        }
        boolean z17 = (z12 && i2 >= 3 && z8) ? z2 : z3;
        return new oa0(z13, z14, false, z, (z17 || z15 || (!z12 && ((z4 || z9) && pa0Var.l && !pa0Var.o && !z7))) ? z2 : z3, z17, (!z12 || z5) ? z3 : z2, z12);
    }

    public static boolean i(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        WeakHashMap weakHashMap = w41.a;
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList2 = v41.d;
            v41 v41Var = (v41) view.getTag(R.id.tag_unhandled_key_event_manager);
            WeakReference weakReference = null;
            if (v41Var == null) {
                v41Var = new v41();
                v41Var.a = null;
                v41Var.b = null;
                v41Var.c = null;
                view.setTag(R.id.tag_unhandled_key_event_manager, v41Var);
            }
            WeakReference weakReference2 = v41Var.c;
            if (weakReference2 == null || weakReference2.get() != keyEvent) {
                v41Var.c = new WeakReference(keyEvent);
                if (v41Var.b == null) {
                    v41Var.b = new SparseArray();
                }
                SparseArray sparseArray = v41Var.b;
                if (keyEvent.getAction() == 1 && (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
                    weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
                    sparseArray.removeAt(iIndexOfKey);
                }
                if (weakReference == null) {
                    weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
                }
                if (weakReference != null) {
                    View view2 = (View) weakReference.get();
                    if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
                        return true;
                    }
                    arrayList.get(size).getClass();
                    s7.m();
                    return false;
                }
            }
        }
        return false;
    }

    public static boolean j(h50 h50Var, View view, Window.Callback callback, KeyEvent keyEvent) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        DialogInterface.OnKeyListener onKeyListener;
        boolean zBooleanValue = false;
        if (h50Var != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                return h50Var.b(keyEvent);
            }
            if (callback instanceof Activity) {
                Activity activity = (Activity) callback;
                activity.onUserInteraction();
                Window window = activity.getWindow();
                if (window.hasFeature(8)) {
                    ActionBar actionBar = activity.getActionBar();
                    if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                        if (!i) {
                            try {
                                j = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                            } catch (NoSuchMethodException unused) {
                            }
                            i = true;
                        }
                        Method method = j;
                        if (method != null) {
                            try {
                                Object objInvoke = method.invoke(actionBar, keyEvent);
                                if (objInvoke != null) {
                                    zBooleanValue = ((Boolean) objInvoke).booleanValue();
                                }
                            } catch (IllegalAccessException | InvocationTargetException unused2) {
                            }
                        }
                        if (zBooleanValue) {
                            return true;
                        }
                    }
                }
                if (window.superDispatchKeyEvent(keyEvent)) {
                    return true;
                }
                View decorView = window.getDecorView();
                if (w41.b(decorView, keyEvent)) {
                    return true;
                }
                return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
            }
            if (callback instanceof Dialog) {
                Dialog dialog = (Dialog) callback;
                if (!k) {
                    try {
                        Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                        l = declaredField;
                        declaredField.setAccessible(true);
                    } catch (NoSuchFieldException unused3) {
                    }
                    k = true;
                }
                Field field = l;
                if (field != null) {
                    try {
                        onKeyListener = (DialogInterface.OnKeyListener) field.get(dialog);
                    } catch (IllegalAccessException unused4) {
                    }
                } else {
                    onKeyListener = null;
                }
                if (onKeyListener != null && onKeyListener.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
                    return true;
                }
                Window window2 = dialog.getWindow();
                if (window2.superDispatchKeyEvent(keyEvent)) {
                    return true;
                }
                View decorView2 = window2.getDecorView();
                if (w41.b(decorView2, keyEvent)) {
                    return true;
                }
                return keyEvent.dispatch(dialog, decorView2 != null ? decorView2.getKeyDispatcherState() : null, dialog);
            }
            if ((view != null && w41.b(view, keyEvent)) || h50Var.b(keyEvent)) {
                return true;
            }
        }
        return false;
    }

    public static final bl k(bl blVar, bl blVar2, boolean z) {
        Boolean bool = Boolean.FALSE;
        cl clVar = cl.g;
        boolean zBooleanValue = ((Boolean) blVar.h(bool, clVar)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) blVar2.h(bool, clVar)).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return blVar.j(blVar2);
        }
        cl clVar2 = new cl(2, 6);
        yt ytVar = yt.d;
        bl blVar3 = (bl) blVar.h(ytVar, clVar2);
        Object objH = blVar2;
        if (zBooleanValue2) {
            objH = blVar2.h(ytVar, cl.f);
        }
        return blVar3.j((bl) objH);
    }

    public static xl0 l(String str) throws IOException {
        if (str.equals("http/1.0")) {
            return xl0.e;
        }
        if (str.equals("http/1.1")) {
            return xl0.f;
        }
        if (str.equals("h2_prior_knowledge")) {
            return xl0.i;
        }
        if (str.equals("h2")) {
            return xl0.h;
        }
        if (str.equals("spdy/3.1")) {
            return xl0.g;
        }
        if (str.equals("quic")) {
            return xl0.j;
        }
        s7.x("Unexpected protocol: ".concat(str));
        return null;
    }

    public static float n(String[] strArr, int i2) throws NumberFormatException {
        float f2 = Float.parseFloat(strArr[i2]);
        if (f2 >= 0.0f && f2 <= 1.0f) {
            return f2;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f2);
    }

    public static r5 o(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i2) {
        r5 r5VarB;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i2, typedValue);
            int i3 = typedValue.type;
            if (i3 >= 28 && i3 <= 31) {
                return new r5(null, null, typedValue.data);
            }
            try {
                r5VarB = r5.b(typedArray.getResources(), typedArray.getResourceId(i2, 0), theme);
            } catch (Exception e2) {
                Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e2);
                r5VarB = null;
            }
            if (r5VarB != null) {
                return r5VarB;
            }
        }
        return new r5(null, null, 0);
    }

    public static yk0 q(v6 v6Var) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            return new yk0(ez0.c(v6Var));
        }
        TextPaint textPaint = new TextPaint(v6Var.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int iA = cz0.a(v6Var);
        int iD = cz0.d(v6Var);
        if (v6Var.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else {
            if (i2 < 28 || (v6Var.getInputType() & 15) != 3) {
                boolean z = v6Var.getLayoutDirection() == 1;
                switch (v6Var.getTextDirection()) {
                    case 2:
                        textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                        break;
                    case 3:
                        textDirectionHeuristic = TextDirectionHeuristics.LTR;
                        break;
                    case 4:
                        textDirectionHeuristic = TextDirectionHeuristics.RTL;
                        break;
                    case 5:
                        textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                        break;
                    case 6:
                        break;
                    case 7:
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                        break;
                    default:
                        if (z) {
                            textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                            break;
                        }
                        break;
                }
            } else {
                byte directionality = Character.getDirectionality(ez0.b(dz0.a(v6Var.getTextLocale()))[0].codePointAt(0));
                textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            }
        }
        return new yk0(textPaint, textDirectionHeuristic, iA, iD);
    }

    public static ArrayList r(MaterialToolbar materialToolbar, CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < materialToolbar.getChildCount(); i2++) {
            View childAt = materialToolbar.getChildAt(i2);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), charSequence)) {
                    arrayList.add(textView);
                }
            }
        }
        return arrayList;
    }

    public static boolean s(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    public static void t(byte[] bArr, int i2, int i3) {
        bArr[i3] = (byte) (i2 >>> 24);
        bArr[i3 + 1] = (byte) (i2 >>> 16);
        bArr[i3 + 2] = (byte) (i2 >>> 8);
        bArr[i3 + 3] = (byte) i2;
    }

    public static void u(byte[] bArr, int i2, int i3) {
        bArr[i3] = (byte) i2;
        bArr[i3 + 1] = (byte) (i2 >>> 8);
        bArr[i3 + 2] = (byte) (i2 >>> 16);
        bArr[i3 + 3] = (byte) (i2 >>> 24);
    }

    public static boolean v(int i2, Rect rect, Rect rect2) {
        if (i2 == 17) {
            int i3 = rect.right;
            int i4 = rect2.right;
            if ((i3 > i4 || rect.left >= i4) && rect.left > rect2.left) {
                return true;
            }
        } else if (i2 == 33) {
            int i5 = rect.bottom;
            int i6 = rect2.bottom;
            if ((i5 > i6 || rect.top >= i6) && rect.top > rect2.top) {
                return true;
            }
        } else if (i2 == 66) {
            int i7 = rect.left;
            int i8 = rect2.left;
            if ((i7 < i8 || rect.right <= i8) && rect.right < rect2.right) {
                return true;
            }
        } else {
            if (i2 != 130) {
                s7.h("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                return false;
            }
            int i9 = rect.top;
            int i10 = rect2.top;
            if ((i9 < i10 || rect.bottom <= i10) && rect.bottom < rect2.bottom) {
                return true;
            }
        }
        return false;
    }

    public static boolean x(View view) {
        WeakHashMap weakHashMap = w41.a;
        return view.getLayoutDirection() == 1;
    }

    public static boolean y(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    public static List z(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        listSingletonList.getClass();
        return listSingletonList;
    }

    public abstract Object I(Intent intent, int i2);

    public abstract void O(boolean z);

    public abstract void P(boolean z);

    public abstract TransformationMethod a0(TransformationMethod transformationMethod);

    public abstract Intent f(j4 j4Var, Object obj);

    public abstract InputFilter[] m(InputFilter[] inputFilterArr);

    public g81 p(j4 j4Var, Object obj) {
        return null;
    }

    public abstract boolean w();
}
