package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.os.Trace;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.Character;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.security.cert.Certificate;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import org.xmlpull.v1.XmlSerializer;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class ym {
    public static final Object a = new Object();
    public static final ba b = new ba();
    public static final int[] c = {R.attr.theme, go.kiberportal.gojni.R.attr.theme};
    public static final int[] d = {go.kiberportal.gojni.R.attr.materialThemeOverlay};
    public static final Object e = new Object();
    public static Method f;
    public static boolean g;
    public static volatile String h;
    public static volatile Map i;
    public static long j;
    public static Method k;
    public static Method l;
    public static Method m;

    public static String A(Context context) {
        Object rq0Var;
        context.getClass();
        String str = h;
        if (str != null) {
            return str;
        }
        try {
            InputStream inputStreamOpen = context.getAssets().open("opera_endpoints.json");
            inputStreamOpen.getClass();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, rd.a), 8192);
            try {
                rq0Var = nf0.I(bufferedReader);
                bufferedReader.close();
            } finally {
            }
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        String str2 = null;
        if (rq0Var instanceof rq0) {
            rq0Var = null;
        }
        String str3 = (String) rq0Var;
        if (str3 != null && !pw0.s0(str3)) {
            str2 = str3;
        }
        h = str2;
        return str2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003d, code lost:
    
        r1 = r3.getAttributeValue(null, "application_locales");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String B(android.content.Context r8) {
        /*
            java.lang.Object r0 = defpackage.ym.a
            monitor-enter(r0)
            java.lang.String r1 = ""
            java.lang.String r2 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            java.io.FileInputStream r2 = r8.openFileInput(r2)     // Catch: java.lang.Throwable -> L4a java.io.FileNotFoundException -> L6a
            org.xmlpull.v1.XmlPullParser r3 = android.util.Xml.newPullParser()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            java.lang.String r4 = "UTF-8"
            r3.setInput(r2, r4)     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            int r4 = r3.getDepth()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
        L18:
            int r5 = r3.next()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            r6 = 1
            if (r5 == r6) goto L44
            r6 = 3
            if (r5 != r6) goto L2b
            int r7 = r3.getDepth()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            if (r7 <= r4) goto L44
            goto L2b
        L29:
            r8 = move-exception
            goto L64
        L2b:
            if (r5 == r6) goto L18
            r6 = 4
            if (r5 != r6) goto L31
            goto L18
        L31:
            java.lang.String r5 = r3.getName()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            java.lang.String r6 = "locales"
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            if (r5 == 0) goto L18
            java.lang.String r4 = "application_locales"
            r5 = 0
            java.lang.String r1 = r3.getAttributeValue(r5, r4)     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
        L44:
            if (r2 == 0) goto L56
        L46:
            r2.close()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L56
            goto L56
        L4a:
            r8 = move-exception
            goto L6c
        L4c:
            java.lang.String r3 = "AppLocalesStorageHelper"
            java.lang.String r4 = "Reading app Locales : Unable to parse through file :androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            android.util.Log.w(r3, r4)     // Catch: java.lang.Throwable -> L29
            if (r2 == 0) goto L56
            goto L46
        L56:
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Throwable -> L4a
            if (r2 != 0) goto L5d
            goto L62
        L5d:
            java.lang.String r2 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            r8.deleteFile(r2)     // Catch: java.lang.Throwable -> L4a
        L62:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4a
            return r1
        L64:
            if (r2 == 0) goto L69
            r2.close()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L69
        L69:
            throw r8     // Catch: java.lang.Throwable -> L4a
        L6a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4a
            return r1
        L6c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4a
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ym.B(android.content.Context):java.lang.String");
    }

    public static boolean C(m2 m2Var, Intent intent) {
        Object rq0Var;
        m2Var.getClass();
        try {
            m2Var.X(intent);
            rq0Var = r21.a;
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        Throwable thA = sq0.a(rq0Var);
        if (thA != null) {
            z80 z80Var = z80.a;
            z80.c("Система не смогла показать запрос разрешения на VPN: " + thA.getClass().getSimpleName() + ": " + thA.getMessage() + ". Похоже, в прошивке нет com.android.vpndialogs.");
        }
        return !(rq0Var instanceof rq0);
    }

    public static String D(String str) {
        Character.UnicodeBlock unicodeBlockOf;
        char[] charArray = str.toCharArray();
        char[] cArrCopyOf = charArray.length <= 255 ? charArray : Arrays.copyOf(charArray, 255);
        if (charArray.length > 255) {
            Arrays.fill(cArrCopyOf, 252, 255, '.');
        }
        StringBuilder sb = new StringBuilder();
        for (char c2 : cArrCopyOf) {
            if (Character.isISOControl(c2) || (unicodeBlockOf = Character.UnicodeBlock.of(c2)) == null || unicodeBlockOf == Character.UnicodeBlock.SPECIALS) {
                sb.append('?');
            } else {
                sb.append(c2);
            }
        }
        return sb.toString();
    }

    public static Set E(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        setSingleton.getClass();
        return setSingleton;
    }

    public static void F(final Activity activity) {
        View decorView;
        Dialog dialog = new Dialog(activity);
        final int i2 = 1;
        dialog.requestWindowFeature(1);
        dialog.setCanceledOnTouchOutside(true);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(go.kiberportal.gojni.R.drawable.bg_support_dialog);
        }
        dialog.setOnShowListener(new hm(activity, dialog));
        dialog.setContentView(go.kiberportal.gojni.R.layout.dialog_support_donate);
        Window window2 = dialog.getWindow();
        if (window2 != null && (decorView = window2.getDecorView()) != null) {
            jh0.a(decorView);
        }
        final int i3 = 0;
        ((TextView) dialog.findViewById(go.kiberportal.gojni.R.id.btn_support_spasibomir)).setOnClickListener(new View.OnClickListener() { // from class: km
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                Activity activity2 = activity;
                switch (i4) {
                    case 0:
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://spasibomir.ru/pay/22207"));
                        intent.addFlags(268435456);
                        try {
                            activity2.startActivity(intent);
                            break;
                        } catch (ActivityNotFoundException unused) {
                            return;
                        }
                    case 1:
                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("https://choco.tips/qr/90568834"));
                        intent2.addFlags(268435456);
                        try {
                            activity2.startActivity(intent2);
                            break;
                        } catch (ActivityNotFoundException unused2) {
                            return;
                        }
                    case 2:
                        Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse("https://pay.cloudtips.ru/p/f3e0c6ad"));
                        intent3.addFlags(268435456);
                        try {
                            activity2.startActivity(intent3);
                            break;
                        } catch (ActivityNotFoundException unused3) {
                            return;
                        }
                    case 3:
                        Intent intent4 = new Intent("android.intent.action.VIEW", Uri.parse("https://dalink.to/cyberportal"));
                        intent4.addFlags(268435456);
                        try {
                            activity2.startActivity(intent4);
                            break;
                        } catch (ActivityNotFoundException unused4) {
                            return;
                        }
                    default:
                        Intent intent5 = new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/tribute/app?startapp=dpAE"));
                        intent5.addFlags(268435456);
                        try {
                            activity2.startActivity(intent5);
                            break;
                        } catch (ActivityNotFoundException unused5) {
                            return;
                        }
                }
            }
        });
        ((TextView) dialog.findViewById(go.kiberportal.gojni.R.id.btn_support_choco)).setOnClickListener(new View.OnClickListener() { // from class: km
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i2;
                Activity activity2 = activity;
                switch (i4) {
                    case 0:
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://spasibomir.ru/pay/22207"));
                        intent.addFlags(268435456);
                        try {
                            activity2.startActivity(intent);
                            break;
                        } catch (ActivityNotFoundException unused) {
                            return;
                        }
                    case 1:
                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("https://choco.tips/qr/90568834"));
                        intent2.addFlags(268435456);
                        try {
                            activity2.startActivity(intent2);
                            break;
                        } catch (ActivityNotFoundException unused2) {
                            return;
                        }
                    case 2:
                        Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse("https://pay.cloudtips.ru/p/f3e0c6ad"));
                        intent3.addFlags(268435456);
                        try {
                            activity2.startActivity(intent3);
                            break;
                        } catch (ActivityNotFoundException unused3) {
                            return;
                        }
                    case 3:
                        Intent intent4 = new Intent("android.intent.action.VIEW", Uri.parse("https://dalink.to/cyberportal"));
                        intent4.addFlags(268435456);
                        try {
                            activity2.startActivity(intent4);
                            break;
                        } catch (ActivityNotFoundException unused4) {
                            return;
                        }
                    default:
                        Intent intent5 = new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/tribute/app?startapp=dpAE"));
                        intent5.addFlags(268435456);
                        try {
                            activity2.startActivity(intent5);
                            break;
                        } catch (ActivityNotFoundException unused5) {
                            return;
                        }
                }
            }
        });
        final int i4 = 2;
        ((TextView) dialog.findViewById(go.kiberportal.gojni.R.id.btn_support_cloudtips)).setOnClickListener(new View.OnClickListener() { // from class: km
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i4;
                Activity activity2 = activity;
                switch (i42) {
                    case 0:
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://spasibomir.ru/pay/22207"));
                        intent.addFlags(268435456);
                        try {
                            activity2.startActivity(intent);
                            break;
                        } catch (ActivityNotFoundException unused) {
                            return;
                        }
                    case 1:
                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("https://choco.tips/qr/90568834"));
                        intent2.addFlags(268435456);
                        try {
                            activity2.startActivity(intent2);
                            break;
                        } catch (ActivityNotFoundException unused2) {
                            return;
                        }
                    case 2:
                        Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse("https://pay.cloudtips.ru/p/f3e0c6ad"));
                        intent3.addFlags(268435456);
                        try {
                            activity2.startActivity(intent3);
                            break;
                        } catch (ActivityNotFoundException unused3) {
                            return;
                        }
                    case 3:
                        Intent intent4 = new Intent("android.intent.action.VIEW", Uri.parse("https://dalink.to/cyberportal"));
                        intent4.addFlags(268435456);
                        try {
                            activity2.startActivity(intent4);
                            break;
                        } catch (ActivityNotFoundException unused4) {
                            return;
                        }
                    default:
                        Intent intent5 = new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/tribute/app?startapp=dpAE"));
                        intent5.addFlags(268435456);
                        try {
                            activity2.startActivity(intent5);
                            break;
                        } catch (ActivityNotFoundException unused5) {
                            return;
                        }
                }
            }
        });
        final int i5 = 3;
        ((TextView) dialog.findViewById(go.kiberportal.gojni.R.id.btn_support_dalink)).setOnClickListener(new View.OnClickListener() { // from class: km
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i5;
                Activity activity2 = activity;
                switch (i42) {
                    case 0:
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://spasibomir.ru/pay/22207"));
                        intent.addFlags(268435456);
                        try {
                            activity2.startActivity(intent);
                            break;
                        } catch (ActivityNotFoundException unused) {
                            return;
                        }
                    case 1:
                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("https://choco.tips/qr/90568834"));
                        intent2.addFlags(268435456);
                        try {
                            activity2.startActivity(intent2);
                            break;
                        } catch (ActivityNotFoundException unused2) {
                            return;
                        }
                    case 2:
                        Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse("https://pay.cloudtips.ru/p/f3e0c6ad"));
                        intent3.addFlags(268435456);
                        try {
                            activity2.startActivity(intent3);
                            break;
                        } catch (ActivityNotFoundException unused3) {
                            return;
                        }
                    case 3:
                        Intent intent4 = new Intent("android.intent.action.VIEW", Uri.parse("https://dalink.to/cyberportal"));
                        intent4.addFlags(268435456);
                        try {
                            activity2.startActivity(intent4);
                            break;
                        } catch (ActivityNotFoundException unused4) {
                            return;
                        }
                    default:
                        Intent intent5 = new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/tribute/app?startapp=dpAE"));
                        intent5.addFlags(268435456);
                        try {
                            activity2.startActivity(intent5);
                            break;
                        } catch (ActivityNotFoundException unused5) {
                            return;
                        }
                }
            }
        });
        final int i6 = 4;
        ((TextView) dialog.findViewById(go.kiberportal.gojni.R.id.btn_support_tribute)).setOnClickListener(new View.OnClickListener() { // from class: km
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i6;
                Activity activity2 = activity;
                switch (i42) {
                    case 0:
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://spasibomir.ru/pay/22207"));
                        intent.addFlags(268435456);
                        try {
                            activity2.startActivity(intent);
                            break;
                        } catch (ActivityNotFoundException unused) {
                            return;
                        }
                    case 1:
                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("https://choco.tips/qr/90568834"));
                        intent2.addFlags(268435456);
                        try {
                            activity2.startActivity(intent2);
                            break;
                        } catch (ActivityNotFoundException unused2) {
                            return;
                        }
                    case 2:
                        Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse("https://pay.cloudtips.ru/p/f3e0c6ad"));
                        intent3.addFlags(268435456);
                        try {
                            activity2.startActivity(intent3);
                            break;
                        } catch (ActivityNotFoundException unused3) {
                            return;
                        }
                    case 3:
                        Intent intent4 = new Intent("android.intent.action.VIEW", Uri.parse("https://dalink.to/cyberportal"));
                        intent4.addFlags(268435456);
                        try {
                            activity2.startActivity(intent4);
                            break;
                        } catch (ActivityNotFoundException unused4) {
                            return;
                        }
                    default:
                        Intent intent5 = new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/tribute/app?startapp=dpAE"));
                        intent5.addFlags(268435456);
                        try {
                            activity2.startActivity(intent5);
                            break;
                        } catch (ActivityNotFoundException unused5) {
                            return;
                        }
                }
            }
        });
        ((TextView) dialog.findViewById(go.kiberportal.gojni.R.id.btn_support_donate_cancel)).setOnClickListener(new ne(i2, dialog));
        dialog.show();
    }

    public static void G(int i2, vi viVar, sj sjVar, boolean z) {
        float f2 = sjVar.d0;
        pi piVar = sjVar.I;
        int iD = piVar.f.d();
        pi piVar2 = sjVar.K;
        int iD2 = piVar2.f.d();
        int iE = piVar.e() + iD;
        int iE2 = iD2 - piVar2.e();
        if (iD == iD2) {
            f2 = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iQ = sjVar.q();
        int i3 = (iD2 - iD) - iQ;
        if (iD > iD2) {
            i3 = (iD - iD2) - iQ;
        }
        int i4 = ((int) (i3 > 0 ? (f2 * i3) + 0.5f : f2 * i3)) + iD;
        int i5 = i4 + iQ;
        if (iD > iD2) {
            i5 = i4 - iQ;
        }
        sjVar.J(i4, i5);
        v(i2 + 1, viVar, sjVar, z);
    }

    public static void H(int i2, sj sjVar, vi viVar, sj sjVar2, boolean z) {
        float f2 = sjVar2.d0;
        pi piVar = sjVar2.I;
        int iE = piVar.e() + piVar.f.d();
        pi piVar2 = sjVar2.K;
        int iD = piVar2.f.d() - piVar2.e();
        if (iD >= iE) {
            int iQ = sjVar2.q();
            if (sjVar2.g0 != 8) {
                int i3 = sjVar2.r;
                if (i3 == 2) {
                    iQ = (int) (sjVar2.d0 * 0.5f * (sjVar instanceof tj ? sjVar.q() : sjVar.T.q()));
                } else if (i3 == 0) {
                    iQ = iD - iE;
                }
                iQ = Math.max(sjVar2.u, iQ);
                int i4 = sjVar2.v;
                if (i4 > 0) {
                    iQ = Math.min(i4, iQ);
                }
            }
            int i5 = iE + ((int) ((f2 * ((iD - iE) - iQ)) + 0.5f));
            sjVar2.J(i5, iQ + i5);
            v(i2 + 1, viVar, sjVar2, z);
        }
    }

    public static void I(int i2, vi viVar, sj sjVar) {
        float f2 = sjVar.e0;
        pi piVar = sjVar.J;
        int iD = piVar.f.d();
        pi piVar2 = sjVar.L;
        int iD2 = piVar2.f.d();
        int iE = piVar.e() + iD;
        int iE2 = iD2 - piVar2.e();
        if (iD == iD2) {
            f2 = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iK = sjVar.k();
        int i3 = (iD2 - iD) - iK;
        if (iD > iD2) {
            i3 = (iD - iD2) - iK;
        }
        int i4 = (int) (i3 > 0 ? (f2 * i3) + 0.5f : f2 * i3);
        int i5 = iD + i4;
        int i6 = i5 + iK;
        if (iD > iD2) {
            i5 = iD - i4;
            i6 = i5 - iK;
        }
        sjVar.K(i5, i6);
        R(i2 + 1, viVar, sjVar);
    }

    public static void J(int i2, sj sjVar, vi viVar, sj sjVar2) {
        float f2 = sjVar2.e0;
        pi piVar = sjVar2.J;
        int iE = piVar.e() + piVar.f.d();
        pi piVar2 = sjVar2.L;
        int iD = piVar2.f.d() - piVar2.e();
        if (iD >= iE) {
            int iK = sjVar2.k();
            if (sjVar2.g0 != 8) {
                int i3 = sjVar2.s;
                if (i3 == 2) {
                    iK = (int) (f2 * 0.5f * (sjVar instanceof tj ? sjVar.k() : sjVar.T.k()));
                } else if (i3 == 0) {
                    iK = iD - iE;
                }
                iK = Math.max(sjVar2.x, iK);
                int i4 = sjVar2.y;
                if (i4 > 0) {
                    iK = Math.min(i4, iK);
                }
            }
            int i5 = iE + ((int) ((f2 * ((iD - iE) - iK)) + 0.5f));
            sjVar2.K(i5, iK + i5);
            R(i2 + 1, viVar, sjVar2);
        }
    }

    public static void K(Context context, Intent intent) {
        if (Build.VERSION.SDK_INT >= 26) {
            lk.b(context, intent);
        } else {
            context.startService(intent);
        }
    }

    public static final Object L(xr0 xr0Var, xr0 xr0Var2, gz gzVar) throws Throwable {
        Object chVar;
        Object objK;
        b30 b30Var;
        try {
            z11.c(2, gzVar);
            chVar = gzVar.g(xr0Var2, xr0Var);
        } catch (Throwable th) {
            chVar = new ch(th, false);
        }
        kl klVar = kl.d;
        if (chVar == klVar || (objK = xr0Var.K(chVar)) == c.h) {
            return klVar;
        }
        if (objK instanceof ch) {
            throw ((ch) objK).a;
        }
        c30 c30Var = objK instanceof c30 ? (c30) objK : null;
        return (c30Var == null || (b30Var = c30Var.a) == null) ? objK : b30Var;
    }

    public static u30 M(w30 w30Var, int i2) {
        w30Var.getClass();
        boolean z = i2 > 0;
        Integer numValueOf = Integer.valueOf(i2);
        if (!z) {
            throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
        }
        int i3 = w30Var.d;
        int i4 = w30Var.e;
        if (w30Var.f <= 0) {
            i2 = -i2;
        }
        return new u30(i3, i4, i2);
    }

    public static final String N(ok okVar) {
        Object rq0Var;
        if (okVar instanceof tp) {
            return okVar.toString();
        }
        try {
            rq0Var = okVar + '@' + s(okVar);
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        if (sq0.a(rq0Var) != null) {
            rq0Var = okVar.getClass().getName() + '@' + s(okVar);
        }
        return (String) rq0Var;
    }

    public static String O(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }

    public static w30 P(int i2, int i3) {
        if (i3 > Integer.MIN_VALUE) {
            return new w30(i2, i3 - 1, 1);
        }
        w30 w30Var = w30.g;
        return w30.g;
    }

    public static boolean Q(byte[] bArr) {
        if (bArr == null || ((int) a40.r(bArr, 24, 4)) != 60012) {
            return false;
        }
        int iR = (int) a40.r(bArr, 28, 4);
        int iR2 = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            iR2 += (int) a40.r(bArr, i2 * 4, 4);
        }
        return iR == 84446 - (iR2 - ((int) a40.r(bArr, 28, 4)));
    }

    public static void R(int i2, vi viVar, sj sjVar) {
        boolean z;
        pi piVar;
        pi piVar2;
        pi piVar3;
        pi piVar4;
        if (sjVar.n) {
            return;
        }
        if (!(sjVar instanceof tj) && sjVar.z() && d(sjVar)) {
            tj.V(sjVar, viVar, new ba());
        }
        pi piVarI = sjVar.i(3);
        pi piVarI2 = sjVar.i(5);
        int iD = piVarI.d();
        int iD2 = piVarI2.d();
        HashSet hashSet = piVarI.a;
        if (hashSet != null && piVarI.c) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                pi piVar5 = (pi) it.next();
                sj sjVar2 = piVar5.d;
                int i3 = i2 + 1;
                boolean zD = d(sjVar2);
                pi piVar6 = sjVar2.J;
                pi piVar7 = sjVar2.L;
                if (sjVar2.z() && zD) {
                    tj.V(sjVar2, viVar, new ba());
                }
                boolean z2 = (piVar5 == piVar6 && (piVar4 = piVar7.f) != null && piVar4.c) || (piVar5 == piVar7 && (piVar3 = piVar6.f) != null && piVar3.c);
                int i4 = sjVar2.p0[1];
                if (i4 != 3 || zD) {
                    if (!sjVar2.z()) {
                        if (piVar5 == piVar6 && piVar7.f == null) {
                            int iE = piVar6.e() + iD;
                            sjVar2.K(iE, sjVar2.k() + iE);
                            R(i3, viVar, sjVar2);
                        } else if (piVar5 == piVar7 && piVar6.f == null) {
                            int iE2 = iD - piVar7.e();
                            sjVar2.K(iE2 - sjVar2.k(), iE2);
                            R(i3, viVar, sjVar2);
                        } else if (z2 && !sjVar2.y()) {
                            I(i3, viVar, sjVar2);
                        }
                    }
                } else if (i4 == 3 && sjVar2.y >= 0 && sjVar2.x >= 0 && (sjVar2.g0 == 8 || (sjVar2.s == 0 && sjVar2.W == 0.0f))) {
                    if (!sjVar2.y() && !sjVar2.F && z2 && !sjVar2.y()) {
                        J(i3, sjVar, viVar, sjVar2);
                    }
                }
            }
        }
        boolean z3 = true;
        z3 = true;
        z3 = true;
        if (sjVar instanceof h00) {
            return;
        }
        HashSet hashSet2 = piVarI2.a;
        if (hashSet2 != null && piVarI2.c) {
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                pi piVar8 = (pi) it2.next();
                sj sjVar3 = piVar8.d;
                int i5 = i2 + 1;
                boolean zD2 = d(sjVar3);
                pi piVar9 = sjVar3.J;
                pi piVar10 = sjVar3.L;
                if (sjVar3.z() && zD2) {
                    tj.V(sjVar3, viVar, new ba());
                }
                boolean z4 = (piVar8 == piVar9 && (piVar2 = piVar10.f) != null && piVar2.c) || (piVar8 == piVar10 && (piVar = piVar9.f) != null && piVar.c);
                int i6 = sjVar3.p0[1];
                if (i6 != 3 || zD2) {
                    if (!sjVar3.z()) {
                        if (piVar8 == piVar9 && piVar10.f == null) {
                            int iE3 = piVar9.e() + iD2;
                            sjVar3.K(iE3, sjVar3.k() + iE3);
                            R(i5, viVar, sjVar3);
                        } else if (piVar8 == piVar10 && piVar9.f == null) {
                            int iE4 = iD2 - piVar10.e();
                            sjVar3.K(iE4 - sjVar3.k(), iE4);
                            R(i5, viVar, sjVar3);
                        } else if (z4 && !sjVar3.y()) {
                            I(i5, viVar, sjVar3);
                        }
                    }
                } else if (i6 == 3 && sjVar3.y >= 0 && sjVar3.x >= 0 && (sjVar3.g0 == 8 || (sjVar3.s == 0 && sjVar3.W == 0.0f))) {
                    if (!sjVar3.y() && !sjVar3.F && z4 && !sjVar3.y()) {
                        J(i5, sjVar, viVar, sjVar3);
                    }
                }
            }
        }
        pi piVarI3 = sjVar.i(6);
        if (piVarI3.a != null && piVarI3.c) {
            int iD3 = piVarI3.d();
            Iterator it3 = piVarI3.a.iterator();
            while (it3.hasNext()) {
                pi piVar11 = (pi) it3.next();
                sj sjVar4 = piVar11.d;
                int i7 = i2 + 1;
                boolean zD3 = d(sjVar4);
                pi piVar12 = sjVar4.M;
                if (sjVar4.z() && zD3) {
                    tj.V(sjVar4, viVar, new ba());
                }
                if (sjVar4.p0[z3 ? 1 : 0] != 3 || zD3) {
                    if (!sjVar4.z()) {
                        if (piVar11 == piVar12) {
                            int iE5 = piVar11.e() + iD3;
                            if (sjVar4.E) {
                                int i8 = iE5 - sjVar4.a0;
                                int i9 = sjVar4.V + i8;
                                sjVar4.Z = i8;
                                sjVar4.J.l(i8);
                                sjVar4.L.l(i9);
                                piVar12.l(iE5);
                                z = z3 ? 1 : 0;
                                sjVar4.l = z;
                            } else {
                                z = z3 ? 1 : 0;
                            }
                            R(i7, viVar, sjVar4);
                        }
                        z3 = z;
                    }
                }
                z = z3 ? 1 : 0;
                z3 = z;
            }
        }
        sjVar.n = z3;
    }

    public static Context S(Context context, AttributeSet attributeSet, int i2, int i3) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d, i2, i3);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        boolean z = (context instanceof nk) && ((nk) context).a == resourceId;
        if (resourceId == 0 || z) {
            return context;
        }
        nk nkVar = new nk(context, resourceId);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, c);
        int resourceId2 = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
        int resourceId3 = typedArrayObtainStyledAttributes2.getResourceId(1, 0);
        typedArrayObtainStyledAttributes2.recycle();
        if (resourceId2 == 0) {
            resourceId2 = resourceId3;
        }
        if (resourceId2 != 0) {
            nkVar.getTheme().applyStyle(resourceId2, true);
        }
        return nkVar;
    }

    public static lb a(int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = 1;
        }
        if (i2 == -2) {
            if (i3 != 1) {
                return new ci(1, i3);
            }
            jd.b.getClass();
            return new lb(id.b);
        }
        if (i2 != -1) {
            return i2 != 0 ? i2 != Integer.MAX_VALUE ? i3 == 1 ? new lb(i2) : new ci(i2, i3) : new lb(Integer.MAX_VALUE) : i3 == 1 ? new lb(0) : new ci(1, i3);
        }
        if (i3 == 1) {
            return new ci(1, 2);
        }
        s7.h("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }

    public static final Object b(i70 i70Var, mx0 mx0Var) throws Throwable {
        try {
            if (i70Var.isDone()) {
                return g0.f(i70Var);
            }
            mc mcVar = new mc(1, wa.k(mx0Var));
            i70Var.a(new yz0(i70Var, mcVar, 1), lp.d);
            mcVar.t(new m70(0, i70Var));
            return mcVar.q();
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause != null) {
                throw cause;
            }
            j50 j50Var = new j50();
            a40.E(j50Var, a40.class.getName());
            throw j50Var;
        }
    }

    public static ps0 c(ps0 ps0Var) {
        fa0 fa0Var = ps0Var.d;
        fa0Var.b();
        fa0Var.p = true;
        if (fa0Var.l <= 0) {
            fa0.q.getClass();
        }
        return fa0Var.l > 0 ? ps0Var : ps0.e;
    }

    public static boolean d(sj sjVar) {
        int[] iArr = sjVar.p0;
        int i2 = iArr[0];
        int i3 = iArr[1];
        sj sjVar2 = sjVar.T;
        tj tjVar = sjVar2 != null ? (tj) sjVar2 : null;
        if (tjVar != null) {
            int i4 = tjVar.p0[0];
        }
        if (tjVar != null) {
            int i5 = tjVar.p0[1];
        }
        boolean z = i2 == 1 || sjVar.A() || i2 == 2 || (i2 == 3 && sjVar.r == 0 && sjVar.W == 0.0f && sjVar.t(0)) || (i2 == 3 && sjVar.r == 1 && sjVar.u(0, sjVar.q()));
        boolean z2 = i3 == 1 || sjVar.B() || i3 == 2 || (i3 == 3 && sjVar.s == 0 && sjVar.W == 0.0f && sjVar.t(1)) || (i3 == 3 && sjVar.s == 1 && sjVar.u(1, sjVar.k()));
        return (sjVar.W > 0.0f && (z || z2)) || (z && z2);
    }

    public static void e(boolean z, String str) {
        if (z) {
            return;
        }
        s7.h(str);
    }

    public static void f(int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException();
        }
    }

    public static void g(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void h(int i2, int i3, int i4) {
        if (i2 >= 0 && i3 <= i4) {
            if (i2 <= i3) {
                return;
            }
            s7.h(c40.j(i2, i3, "fromIndex: ", " > toIndex: "));
        } else {
            throw new IndexOutOfBoundsException("fromIndex: " + i2 + ", toIndex: " + i3 + ", size: " + i4);
        }
    }

    public static int i(j4 j4Var, String str) {
        if (str != null) {
            return (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? j4Var.checkPermission(str, Process.myPid(), Process.myUid()) : je0.a(new oe0(j4Var).a) ? 0 : -1;
        }
        throw new NullPointerException("permission must be non-null");
    }

    public static int j(int i2, int i3, int i4) {
        return i2 < i3 ? i3 : i2 > i4 ? i4 : i2;
    }

    public static int k(int i2, int i3) {
        return i2 < i3 ? i3 : i2;
    }

    public static float l(float f2, float f3, float f4) {
        if (f3 <= f4) {
            return f2 < f3 ? f3 : f2 > f4 ? f4 : f2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f4 + " is less than minimum " + f3 + '.');
    }

    public static int m(int i2, int i3, int i4) {
        if (i3 <= i4) {
            return i2 < i3 ? i3 : i2 > i4 ? i4 : i2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i4 + " is less than minimum " + i3 + '.');
    }

    public static long n(long j2, long j3, long j4) {
        if (j3 <= j4) {
            return j2 < j3 ? j3 : j2 > j4 ? j4 : j2;
        }
        StringBuilder sb = new StringBuilder("Cannot coerce value to an empty range: maximum ");
        sb.append(j4);
        sb.append(" is less than minimum ");
        s7.h(gg0.h(sb, j3, '.'));
        return 0L;
    }

    public static String o(td0 td0Var, byte[] bArr, int i2, int i3) throws IOException {
        int i4 = i3 + i2;
        if (i2 <= i4) {
            return td0Var.b(Arrays.copyOfRange(bArr, i2, i4));
        }
        s7.x("Invalid offset/length combination");
        return null;
    }

    public static final fl p(Executor executor) {
        return new vu(executor);
    }

    public static p00 q(SSLSession sSLSession) throws IOException {
        Certificate[] peerCertificates;
        List listK = au.d;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            s7.q("cipherSuite == null");
            return null;
        }
        if (cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") ? true : cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
            s7.x("cipherSuite == ".concat(cipherSuite));
            return null;
        }
        fe feVarM = fe.b.m(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            s7.q("tlsVersion == null");
            return null;
        }
        if ("NONE".equals(protocol)) {
            s7.x("tlsVersion == NONE");
            return null;
        }
        xz0 xz0VarZ = jc1.z(protocol);
        try {
            peerCertificates = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused) {
        }
        List listK2 = peerCertificates != null ? j31.k(Arrays.copyOf(peerCertificates, peerCertificates.length)) : listK;
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        if (localCertificates != null) {
            listK = j31.k(Arrays.copyOf(localCertificates, localCertificates.length));
        }
        return new p00(xz0VarZ, feVarM, listK, new jc(2, listK2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        if (r5.c == r8.hashCode()) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.res.ColorStateList r(android.content.Context r8, int r9) throws android.content.res.Resources.NotFoundException {
        /*
            android.content.res.Resources r0 = r8.getResources()
            android.content.res.Resources$Theme r8 = r8.getTheme()
            fq0 r1 = new fq0
            r1.<init>(r0, r8)
            java.lang.Object r2 = defpackage.iq0.c
            monitor-enter(r2)
            java.util.WeakHashMap r3 = defpackage.iq0.b     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r3 = r3.get(r1)     // Catch: java.lang.Throwable -> L3c
            android.util.SparseArray r3 = (android.util.SparseArray) r3     // Catch: java.lang.Throwable -> L3c
            r4 = 0
            if (r3 == 0) goto L50
            int r5 = r3.size()     // Catch: java.lang.Throwable -> L3c
            if (r5 <= 0) goto L50
            java.lang.Object r5 = r3.get(r9)     // Catch: java.lang.Throwable -> L3c
            eq0 r5 = (defpackage.eq0) r5     // Catch: java.lang.Throwable -> L3c
            if (r5 == 0) goto L50
            android.content.res.Configuration r6 = r5.b     // Catch: java.lang.Throwable -> L3c
            android.content.res.Configuration r7 = r0.getConfiguration()     // Catch: java.lang.Throwable -> L3c
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Throwable -> L3c
            if (r6 == 0) goto L4d
            if (r8 != 0) goto L3f
            int r6 = r5.c     // Catch: java.lang.Throwable -> L3c
            if (r6 == 0) goto L49
            goto L3f
        L3c:
            r8 = move-exception
            goto Lb8
        L3f:
            if (r8 == 0) goto L4d
            int r6 = r5.c     // Catch: java.lang.Throwable -> L3c
            int r7 = r8.hashCode()     // Catch: java.lang.Throwable -> L3c
            if (r6 != r7) goto L4d
        L49:
            android.content.res.ColorStateList r3 = r5.a     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3c
            goto L52
        L4d:
            r3.remove(r9)     // Catch: java.lang.Throwable -> L3c
        L50:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3c
            r3 = r4
        L52:
            if (r3 == 0) goto L55
            return r3
        L55:
            java.lang.ThreadLocal r2 = defpackage.iq0.a
            java.lang.Object r3 = r2.get()
            android.util.TypedValue r3 = (android.util.TypedValue) r3
            if (r3 != 0) goto L67
            android.util.TypedValue r3 = new android.util.TypedValue
            r3.<init>()
            r2.set(r3)
        L67:
            r2 = 1
            r0.getValue(r9, r3, r2)
            int r2 = r3.type
            r3 = 28
            if (r2 < r3) goto L76
            r3 = 31
            if (r2 > r3) goto L76
            goto L87
        L76:
            android.content.res.XmlResourceParser r2 = r0.getXml(r9)
            android.content.res.ColorStateList r4 = defpackage.qg.a(r0, r2, r8)     // Catch: java.lang.Exception -> L7f
            goto L87
        L7f:
            r2 = move-exception
            java.lang.String r3 = "ResourcesCompat"
            java.lang.String r5 = "Failed to inflate ColorStateList, leaving it to the framework"
            android.util.Log.w(r3, r5, r2)
        L87:
            if (r4 == 0) goto Lb3
            java.lang.Object r2 = defpackage.iq0.c
            monitor-enter(r2)
            java.util.WeakHashMap r0 = defpackage.iq0.b     // Catch: java.lang.Throwable -> L9f
            java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Throwable -> L9f
            android.util.SparseArray r3 = (android.util.SparseArray) r3     // Catch: java.lang.Throwable -> L9f
            if (r3 != 0) goto La1
            android.util.SparseArray r3 = new android.util.SparseArray     // Catch: java.lang.Throwable -> L9f
            r3.<init>()     // Catch: java.lang.Throwable -> L9f
            r0.put(r1, r3)     // Catch: java.lang.Throwable -> L9f
            goto La1
        L9f:
            r8 = move-exception
            goto Lb1
        La1:
            eq0 r0 = new eq0     // Catch: java.lang.Throwable -> L9f
            android.content.res.Resources r1 = r1.a     // Catch: java.lang.Throwable -> L9f
            android.content.res.Configuration r1 = r1.getConfiguration()     // Catch: java.lang.Throwable -> L9f
            r0.<init>(r4, r1, r8)     // Catch: java.lang.Throwable -> L9f
            r3.append(r9, r0)     // Catch: java.lang.Throwable -> L9f
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L9f
            goto Lb7
        Lb1:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L9f
            throw r8
        Lb3:
            android.content.res.ColorStateList r4 = defpackage.dq0.b(r0, r9, r8)
        Lb7:
            return r4
        Lb8:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3c
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ym.r(android.content.Context, int):android.content.res.ColorStateList");
    }

    public static final String s(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static String t(String str, String str2) {
        str.getClass();
        str2.getClass();
        StringBuilder sb = new StringBuilder("`room_table_modification_trigger_");
        sb.append(str);
        sb.append('_');
        return c40.l(sb, str2, '`');
    }

    public static void u(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    public static void v(int i2, vi viVar, sj sjVar, boolean z) {
        pi piVar;
        pi piVar2;
        boolean z2;
        pi piVar3;
        pi piVar4;
        if (sjVar.m) {
            return;
        }
        if (!(sjVar instanceof tj) && sjVar.z() && d(sjVar)) {
            tj.V(sjVar, viVar, new ba());
        }
        pi piVarI = sjVar.i(2);
        pi piVarI2 = sjVar.i(4);
        int iD = piVarI.d();
        int iD2 = piVarI2.d();
        HashSet hashSet = piVarI.a;
        if (hashSet != null && piVarI.c) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                pi piVar5 = (pi) it.next();
                sj sjVar2 = piVar5.d;
                int i3 = i2 + 1;
                boolean zD = d(sjVar2);
                pi piVar6 = sjVar2.I;
                pi piVar7 = sjVar2.K;
                if (sjVar2.z() && zD) {
                    z2 = true;
                    tj.V(sjVar2, viVar, new ba());
                } else {
                    z2 = true;
                }
                boolean z3 = ((piVar5 == piVar6 && (piVar4 = piVar7.f) != null && piVar4.c) || (piVar5 == piVar7 && (piVar3 = piVar6.f) != null && piVar3.c)) ? z2 : false;
                int i4 = sjVar2.p0[0];
                if (i4 != 3 || zD) {
                    if (!sjVar2.z()) {
                        if (piVar5 == piVar6 && piVar7.f == null) {
                            int iE = piVar6.e() + iD;
                            sjVar2.J(iE, sjVar2.q() + iE);
                            v(i3, viVar, sjVar2, z);
                        } else if (piVar5 == piVar7 && piVar6.f == null) {
                            int iE2 = iD - piVar7.e();
                            sjVar2.J(iE2 - sjVar2.q(), iE2);
                            v(i3, viVar, sjVar2, z);
                        } else if (z3 && !sjVar2.x()) {
                            G(i3, viVar, sjVar2, z);
                        }
                    }
                } else if (i4 == 3 && sjVar2.v >= 0 && sjVar2.u >= 0 && (sjVar2.g0 == 8 || (sjVar2.r == 0 && sjVar2.W == 0.0f))) {
                    if (!sjVar2.x() && !sjVar2.F && z3 && !sjVar2.x()) {
                        H(i3, sjVar, viVar, sjVar2, z);
                    }
                }
            }
        }
        if (sjVar instanceof h00) {
            return;
        }
        HashSet hashSet2 = piVarI2.a;
        if (hashSet2 != null && piVarI2.c) {
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                pi piVar8 = (pi) it2.next();
                sj sjVar3 = piVar8.d;
                int i5 = i2 + 1;
                boolean zD2 = d(sjVar3);
                pi piVar9 = sjVar3.I;
                pi piVar10 = sjVar3.K;
                if (sjVar3.z() && zD2) {
                    tj.V(sjVar3, viVar, new ba());
                }
                boolean z4 = (piVar8 == piVar9 && (piVar2 = piVar10.f) != null && piVar2.c) || (piVar8 == piVar10 && (piVar = piVar9.f) != null && piVar.c);
                int i6 = sjVar3.p0[0];
                if (i6 != 3 || zD2) {
                    if (!sjVar3.z()) {
                        if (piVar8 == piVar9 && piVar10.f == null) {
                            int iE3 = piVar9.e() + iD2;
                            sjVar3.J(iE3, sjVar3.q() + iE3);
                            v(i5, viVar, sjVar3, z);
                        } else if (piVar8 == piVar10 && piVar9.f == null) {
                            int iE4 = iD2 - piVar10.e();
                            sjVar3.J(iE4 - sjVar3.q(), iE4);
                            v(i5, viVar, sjVar3, z);
                        } else if (z4 && !sjVar3.x()) {
                            G(i5, viVar, sjVar3, z);
                        }
                    }
                } else if (i6 == 3 && sjVar3.v >= 0 && sjVar3.u >= 0) {
                    if (sjVar3.g0 == 8 || (sjVar3.r == 0 && sjVar3.W == 0.0f)) {
                        if (!sjVar3.x() && !sjVar3.F && z4 && !sjVar3.x()) {
                            H(i5, sjVar, viVar, sjVar3, z);
                        }
                    }
                }
            }
        }
        sjVar.m = true;
    }

    public static boolean w() {
        if (Build.VERSION.SDK_INT >= 29) {
            return r01.c();
        }
        try {
            if (k == null) {
                j = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                k = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) k.invoke(null, Long.valueOf(j))).booleanValue();
        } catch (Exception e2) {
            u("isTagEnabled", e2);
            return false;
        }
    }

    public static boolean x(String str, byte[] bArr, int i2, int i3) {
        byte[] bytes = str.getBytes(StandardCharsets.US_ASCII);
        int length = bytes.length;
        int iMin = Math.min(length, i3);
        int i4 = 0;
        while (true) {
            if (i4 < iMin) {
                if (bytes[i4] != bArr[i2 + i4]) {
                    break;
                }
                i4++;
            } else if (length == i3) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.tb y(defpackage.t00 r26) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ym.y(t00):tb");
    }

    public static void z(Context context, String str) {
        synchronized (a) {
            if (str.equals("")) {
                context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                return;
            }
            try {
                FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file", 0);
                XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                try {
                    try {
                        xmlSerializerNewSerializer.setOutput(fileOutputStreamOpenFileOutput, null);
                        xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
                        xmlSerializerNewSerializer.startTag(null, "locales");
                        xmlSerializerNewSerializer.attribute(null, "application_locales", str);
                        xmlSerializerNewSerializer.endTag(null, "locales");
                        xmlSerializerNewSerializer.endDocument();
                    } catch (Throwable th) {
                        if (fileOutputStreamOpenFileOutput != null) {
                            try {
                                fileOutputStreamOpenFileOutput.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    Log.w("AppLocalesStorageHelper", "Storing App Locales : Failed to persist app-locales in storage ", e2);
                    if (fileOutputStreamOpenFileOutput != null) {
                    }
                }
                if (fileOutputStreamOpenFileOutput != null) {
                    try {
                        fileOutputStreamOpenFileOutput.close();
                    } catch (IOException unused2) {
                    }
                }
            } catch (FileNotFoundException unused3) {
                Log.w("AppLocalesStorageHelper", "Storing App Locales : FileNotFoundException: Cannot open file androidx.appcompat.app.AppCompatDelegate.application_locales_record_file for writing ");
            }
        }
    }
}
