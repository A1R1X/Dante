package defpackage;

import android.R;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import java.io.File;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class g4 {
    public static final g4 a = new g4();
    public static final vu b;
    public static final mk c;
    public static final mk d;
    public static final Object e;
    public static final ConcurrentHashMap f;
    public static volatile String g;
    public static volatile List h;

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new y3(0));
        executorServiceNewSingleThreadExecutor.getClass();
        vu vuVar = new vu(executorServiceNewSingleThreadExecutor);
        b = vuVar;
        c = c.c(nf0.C(new bx0(), vuVar));
        d = c.c(nf0.C(new bx0(), xp.b));
        e = new Object();
        f = new ConcurrentHashMap();
        g = "";
        h = au.d;
    }

    public static final String a(PackageManager packageManager) throws NoSuchAlgorithmException {
        int i = 0;
        List<PackageInfo> installedPackages = packageManager.getInstalledPackages(0);
        installedPackages.getClass();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = "include-system-apps-v3".getBytes(rd.a);
        bytes.getClass();
        messageDigest.update(bytes);
        messageDigest.update((byte) 0);
        for (PackageInfo packageInfo : ig.G0(installedPackages, new c4(i))) {
            String str = packageInfo.packageName;
            str.getClass();
            Charset charset = rd.a;
            byte[] bytes2 = str.getBytes(charset);
            bytes2.getClass();
            messageDigest.update(bytes2);
            messageDigest.update((byte) 0);
            byte[] bytes3 = String.valueOf(packageInfo.lastUpdateTime).getBytes(charset);
            bytes3.getClass();
            messageDigest.update(bytes3);
            messageDigest.update((byte) 0);
            byte[] bytes4 = String.valueOf(Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode).getBytes(charset);
            bytes4.getClass();
            messageDigest.update(bytes4);
            messageDigest.update((byte) 0);
        }
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int length = bArrDigest.length;
        int i2 = 0;
        while (i < length) {
            byte b2 = bArrDigest[i];
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) "");
            }
            sb.append((CharSequence) String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b2)}, 1)));
            i++;
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static final void b(Context context, String str, List list) {
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                z3 z3Var = (z3) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("package", z3Var.a);
                jSONObject.put("label", z3Var.b);
                jSONObject.put("system", z3Var.c);
                jSONArray.put(jSONObject);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("fingerprint", str);
            jSONObject2.put("apps", jSONArray);
            File file = new File(context.getFilesDir(), "installed_apps_cache.json");
            String string = jSONObject2.toString();
            string.getClass();
            rv.j0(file, string, rd.a);
        } catch (Throwable unused) {
        }
    }

    public static void c(ImageView imageView, e7 e7Var) {
        imageView.getClass();
        String str = e7Var.a;
        imageView.setTag(str);
        Context applicationContext = imageView.getContext().getApplicationContext();
        Drawable.ConstantState constantState = (Drawable.ConstantState) f.get(str);
        Drawable drawable = e7Var.c;
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
            return;
        }
        if (constantState != null) {
            Drawable drawableNewDrawable = constantState.newDrawable(imageView.getResources());
            drawableNewDrawable.getClass();
            e7Var.c = drawableNewDrawable;
            imageView.setImageDrawable(drawableNewDrawable);
            return;
        }
        imageView.setImageResource(R.drawable.sym_def_app_icon);
        c.C(d, null, 0, new b4(applicationContext, e7Var, imageView, (ok) null, 0), 3);
    }

    public static List e(j4 j4Var, Set set) {
        List<z3> list;
        set.getClass();
        Context applicationContext = j4Var.getApplicationContext();
        synchronized (e) {
            try {
                if (h.isEmpty()) {
                    applicationContext.getClass();
                    ug0 ug0VarG = g(applicationContext);
                    list = ug0VarG != null ? (List) ug0VarG.e : null;
                    if (list == null) {
                        list = au.d;
                    }
                } else {
                    list = h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (list.isEmpty()) {
            return au.d;
        }
        ArrayList arrayList = new ArrayList(kg.h0(list, 10));
        for (z3 z3Var : list) {
            String str = z3Var.a;
            String str2 = z3Var.b;
            Drawable.ConstantState constantState = (Drawable.ConstantState) f.get(str);
            arrayList.add(new e7(str, str2, constantState != null ? constantState.newDrawable(applicationContext.getResources()) : null, set.contains(z3Var.a), z3Var.c));
        }
        return arrayList;
    }

    public static void f(Context context) {
        c.C(c, null, 0, new f4(context.getApplicationContext(), null, 0), 3);
    }

    public static ug0 g(Context context) {
        try {
            File file = new File(context.getFilesDir(), "installed_apps_cache.json");
            if (!file.exists()) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(rv.i0(file, rd.a));
            String strOptString = jSONObject.optString("fingerprint");
            strOptString.getClass();
            if (pw0.s0(strOptString)) {
                return null;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("apps");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            w60 w60VarG = sn0.g();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString2 = jSONObjectOptJSONObject.optString("package");
                    String strOptString3 = jSONObjectOptJSONObject.optString("label");
                    strOptString2.getClass();
                    if (!pw0.s0(strOptString2)) {
                        strOptString3.getClass();
                        if (!pw0.s0(strOptString3)) {
                            w60VarG.add(new z3(strOptString2, strOptString3, jSONObjectOptJSONObject.optBoolean("system", false)));
                        }
                    }
                }
            }
            return new ug0(strOptString, sn0.d(w60VarG));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable d(android.content.Context r9, java.util.Set r10, defpackage.pk r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof defpackage.d4
            if (r0 == 0) goto L13
            r0 = r11
            d4 r0 = (defpackage.d4) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            d4 r0 = new d4
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r8 = r0.i
            int r11 = r0.k
            r1 = 0
            r2 = 1
            if (r11 == 0) goto L30
            if (r11 != r2) goto L2a
            android.content.Context r9 = r0.h
            java.util.Set r10 = r0.g
            defpackage.z11.R(r8)
            goto L51
        L2a:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.s7.q(r8)
            return r1
        L30:
            defpackage.z11.R(r8)
            android.content.Context r9 = r9.getApplicationContext()
            r9.getClass()
            r0.g = r10
            r0.h = r9
            r0.k = r2
            e4 r8 = new e4
            r11 = 0
            r8.<init>(r9, r1, r11)
            vu r11 = defpackage.g4.b
            java.lang.Object r8 = defpackage.c.U(r11, r8, r0)
            kl r11 = defpackage.kl.d
            if (r8 != r11) goto L51
            return r11
        L51:
            java.util.List r8 = (java.util.List) r8
            java.util.ArrayList r11 = new java.util.ArrayList
            r0 = 10
            int r0 = defpackage.kg.h0(r8, r0)
            r11.<init>(r0)
            java.util.Iterator r8 = r8.iterator()
        L62:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L97
            java.lang.Object r0 = r8.next()
            z3 r0 = (defpackage.z3) r0
            e7 r2 = new e7
            java.lang.String r3 = r0.a
            java.lang.String r4 = r0.b
            java.util.concurrent.ConcurrentHashMap r5 = defpackage.g4.f
            java.lang.Object r5 = r5.get(r3)
            android.graphics.drawable.Drawable$ConstantState r5 = (android.graphics.drawable.Drawable.ConstantState) r5
            if (r5 == 0) goto L87
            android.content.res.Resources r6 = r9.getResources()
            android.graphics.drawable.Drawable r5 = r5.newDrawable(r6)
            goto L88
        L87:
            r5 = r1
        L88:
            java.lang.String r6 = r0.a
            boolean r6 = r10.contains(r6)
            boolean r7 = r0.c
            r2.<init>(r3, r4, r5, r6, r7)
            r11.add(r2)
            goto L62
        L97:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4.d(android.content.Context, java.util.Set, pk):java.io.Serializable");
    }
}
