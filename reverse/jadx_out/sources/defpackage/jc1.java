package defpackage;

import android.R;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.LinkProperties;
import android.net.Network;
import android.net.Uri;
import android.net.VpnService;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import androidx.lifecycle.a;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.net.URI;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class jc1 {
    public static final pt a = new pt("CLOSED", 3);
    public static final l7 b = new l7(2);
    public static final byte[] c = {112, 114, 111, 0};
    public static final byte[] d = {112, 114, 109, 0};
    public static final int[] e = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};
    public static volatile List f;

    public static String A(String str, String str2, byte[] bArr) {
        byte[] bArr2 = c.q;
        byte[] bArr3 = c.r;
        String str3 = (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(str3)) {
                return str2.replace(":", "!");
            }
            if (":".equals(str3)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(str3)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(str3)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                return gg0.i(sb, (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static final aa1 B(la1 la1Var) {
        la1Var.getClass();
        return new aa1(la1Var.a, la1Var.t);
    }

    public static int C(Context context, int i, int i2) {
        Integer numValueOf;
        TypedValue typedValueJ = z11.J(context, i);
        if (typedValueJ != null) {
            int i3 = typedValueJ.resourceId;
            numValueOf = Integer.valueOf(i3 != 0 ? kk.a(context, i3) : typedValueJ.data);
        } else {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i2;
    }

    public static int D(View view, int i) {
        Context context = view.getContext();
        TypedValue typedValueL = z11.L(i, view.getContext(), view.getClass().getCanonicalName());
        int i2 = typedValueL.resourceId;
        return i2 != 0 ? kk.a(context, i2) : typedValueL.data;
    }

    public static ir E(Context context, yh yhVar) throws PackageManager.NameNotFoundException {
        Cursor cursorQuery;
        PackageManager packageManager = context.getPackageManager();
        Resources resources = context.getResources();
        String str = (String) yhVar.c;
        String str2 = (String) yhVar.d;
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(str, 0);
        if (providerInfoResolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException("No package found for authority: " + str);
        }
        if (!providerInfoResolveContentProvider.packageName.equals(str2)) {
            throw new PackageManager.NameNotFoundException("Found content provider " + str + ", but package was not " + str2);
        }
        Signature[] signatureArr = packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures;
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        l7 l7Var = b;
        Collections.sort(arrayList, l7Var);
        List listG = (List) yhVar.b;
        if (listG == null) {
            listG = z11.G(resources, 0);
        }
        int i = 0;
        loop1: while (true) {
            cursorQuery = null;
            if (i >= listG.size()) {
                providerInfoResolveContentProvider = null;
                break;
            }
            ArrayList arrayList2 = new ArrayList((Collection) listG.get(i));
            Collections.sort(arrayList2, l7Var);
            if (arrayList.size() == arrayList2.size()) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (!Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                        break;
                    }
                }
                break loop1;
            }
            i++;
        }
        if (providerInfoResolveContentProvider == null) {
            return new ir(1, (xw[]) null);
        }
        String str3 = providerInfoResolveContentProvider.authority;
        ArrayList arrayList3 = new ArrayList();
        Uri uriBuild = new Uri.Builder().scheme("content").authority(str3).build();
        Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str3).appendPath("file").build();
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
        try {
            String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            String[] strArr2 = {(String) yhVar.e};
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                try {
                    cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, strArr, "query = ?", strArr2, null, null);
                } catch (RemoteException e2) {
                    Log.w("FontsProvider", "Unable to query the content provider", e2);
                }
            }
            if (cursorQuery != null && cursorQuery.getCount() > 0) {
                int columnIndex = cursorQuery.getColumnIndex("result_code");
                arrayList3 = new ArrayList();
                int columnIndex2 = cursorQuery.getColumnIndex("_id");
                int columnIndex3 = cursorQuery.getColumnIndex("file_id");
                int columnIndex4 = cursorQuery.getColumnIndex("font_ttc_index");
                int columnIndex5 = cursorQuery.getColumnIndex("font_weight");
                int columnIndex6 = cursorQuery.getColumnIndex("font_italic");
                while (cursorQuery.moveToNext()) {
                    arrayList3.add(new xw(columnIndex3 == -1 ? ContentUris.withAppendedId(uriBuild, cursorQuery.getLong(columnIndex2)) : ContentUris.withAppendedId(uriBuild2, cursorQuery.getLong(columnIndex3)), columnIndex4 != -1 ? cursorQuery.getInt(columnIndex4) : 0, columnIndex5 != -1 ? cursorQuery.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursorQuery.getInt(columnIndex6) == 1, columnIndex != -1 ? cursorQuery.getInt(columnIndex) : 0));
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                contentProviderClientAcquireUnstableContentProviderClient.close();
            }
            return new ir(0, (xw[]) arrayList3.toArray(new xw[0]));
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                contentProviderClientAcquireUnstableContentProviderClient.close();
            }
            throw th;
        }
    }

    public static final LifecycleCoroutineScopeImpl F(f60 f60Var) {
        f60Var.getClass();
        a aVarE = f60Var.e();
        aVarE.getClass();
        AtomicReference atomicReference = aVarE.a;
        while (true) {
            LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl = (LifecycleCoroutineScopeImpl) atomicReference.get();
            if (lifecycleCoroutineScopeImpl != null) {
                return lifecycleCoroutineScopeImpl;
            }
            bx0 bx0Var = new bx0();
            pn pnVar = xp.a;
            LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl2 = new LifecycleCoroutineScopeImpl(aVarE, nf0.C(bx0Var, y90.a.h));
            while (!atomicReference.compareAndSet(null, lifecycleCoroutineScopeImpl2)) {
                if (atomicReference.get() != null) {
                    break;
                }
            }
            pn pnVar2 = xp.a;
            c.C(lifecycleCoroutineScopeImpl2, y90.a.h, 0, new kr(lifecycleCoroutineScopeImpl2, null), 2);
            return lifecycleCoroutineScopeImpl2;
        }
    }

    public static String G(Context context) {
        Object rq0Var;
        Object next;
        context.getClass();
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                rq0Var = Application.getProcessName();
                if (rq0Var == null) {
                    rq0Var = "";
                }
            } catch (Throwable th) {
                rq0Var = new rq0(th);
            }
            return (String) (rq0Var instanceof rq0 ? "" : rq0Var);
        }
        Object systemService = context.getSystemService("activity");
        String str = null;
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager != null) {
            int iMyPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
            if (runningAppProcesses != null) {
                Iterator<T> it = runningAppProcesses.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((ActivityManager.RunningAppProcessInfo) next).pid == iMyPid) {
                        break;
                    }
                }
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) next;
                if (runningAppProcessInfo != null) {
                    str = runningAppProcessInfo.processName;
                }
            }
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    public static File H(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i = 0; i < 100; i++) {
            File file = new File(cacheDir, str + i);
            if (file.createNewFile()) {
                return file;
            }
        }
        return null;
    }

    public static final void I(bl blVar, Throwable th) {
        try {
            g3 g3Var = (g3) blVar.l(vs.f);
            if (g3Var != null) {
                g3Var.z(th);
            } else {
                z11.v(blVar, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                wa.b(runtimeException, th);
                th = runtimeException;
            }
            z11.v(blVar, th);
        }
    }

    public static void J(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[10];
        int[] iArr4 = new int[8];
        int i = 0;
        l(0, 0, iArr, iArr3);
        S(iArr3);
        w(0, 0, iArr3, iArr4);
        w(5, 4, iArr3, iArr4);
        int[] iArr5 = e;
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(iArr5[7]);
        int i2 = 256 - iNumberOfLeadingZeros;
        int i3 = 30;
        int i4 = (285 - iNumberOfLeadingZeros) / 30;
        int[] iArr6 = new int[i4];
        int[] iArr7 = new int[i4];
        int[] iArr8 = new int[i4];
        int[] iArr9 = new int[i4];
        int[] iArr10 = new int[i4];
        iArr7[0] = 1;
        nf0.l(i2, iArr4, iArr9);
        nf0.l(i2, iArr5, iArr10);
        System.arraycopy(iArr10, 0, iArr8, 0, i4);
        int i5 = iArr10[0];
        int i6 = (2 - (i5 * i5)) * i5;
        int i7 = (2 - (i5 * i6)) * i6;
        int i8 = (2 - (i5 * i7)) * i7;
        int i9 = i8 * (2 - (i5 * i8));
        int i10 = (int) (((i2 * 150964) + 99243) >>> 16);
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10) {
            int i13 = iArr8[i];
            int i14 = iArr9[i];
            int i15 = i9;
            int i16 = i4;
            int i17 = 1073741824;
            int i18 = 1073741824;
            int i19 = i;
            int i20 = i19;
            while (i < i3) {
                int i21 = i3;
                int i22 = i12 >> 31;
                int i23 = i;
                int i24 = -(i14 & 1);
                int i25 = i14 - ((i13 ^ i22) & i24);
                int i26 = i20 - ((i17 ^ i22) & i24);
                int i27 = i18 - ((i19 ^ i22) & i24);
                int i28 = i24 & (~i22);
                i12 = (i12 ^ i28) + 1;
                i13 += i25 & i28;
                i17 += i26 & i28;
                i19 += i28 & i27;
                i14 = i25 >> 1;
                i20 = i26 >> 1;
                i18 = i27 >> 1;
                i = i23 + 1;
                i3 = i21;
            }
            int[] iArr11 = {i17, i19, i20, i18};
            i4 = i16;
            nf0.P(i4, iArr6, iArr7, iArr11, i15, iArr10);
            i9 = i15;
            nf0.Q(i4, iArr8, iArr9, iArr11);
            i11 += 30;
            i10 = i10;
            i = 0;
        }
        int i29 = i4 - 1;
        int i30 = iArr8[i29] >> 31;
        int i31 = 0;
        for (int i32 = 0; i32 < i29; i32++) {
            int i33 = ((iArr8[i32] ^ i30) - i30) + i31;
            iArr8[i32] = i33 & 1073741823;
            i31 = i33 >> 30;
        }
        iArr8[i29] = ((iArr8[i29] ^ i30) - i30) + i31;
        int i34 = iArr6[i29] >> 31;
        int i35 = 0;
        for (int i36 = 0; i36 < i29; i36++) {
            int i37 = (((iArr6[i36] + (iArr10[i36] & i34)) ^ i30) - i30) + i35;
            iArr6[i36] = i37 & 1073741823;
            i35 = i37 >> 30;
        }
        int i38 = (((iArr6[i29] + (i34 & iArr10[i29])) ^ i30) - i30) + i35;
        iArr6[i29] = i38;
        int i39 = i38 >> 31;
        int i40 = 0;
        for (int i41 = 0; i41 < i29; i41++) {
            int i42 = iArr6[i41] + (iArr10[i41] & i39) + i40;
            iArr6[i41] = i42 & 1073741823;
            i40 = i42 >> 30;
        }
        iArr6[i29] = iArr6[i29] + (i39 & iArr10[i29]) + i40;
        nf0.i(i2, iArr6, iArr4);
        nf0.m(i4, 1, iArr8);
        nf0.m(i4, 0, iArr9);
        t(0, 0, iArr4, iArr2);
        t(4, 5, iArr4, iArr2);
        iArr2[9] = iArr2[9] & 16777215;
    }

    public static boolean K(int i) {
        if (i == 0) {
            return false;
        }
        ThreadLocal threadLocal = rg.a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        int iRed = Color.red(i);
        int iGreen = Color.green(i);
        int iBlue = Color.blue(i);
        if (dArr.length != 3) {
            s7.h("outXyz must have a length of 3.");
            return false;
        }
        double d2 = iRed / 255.0d;
        double dPow = d2 < 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
        double d3 = iGreen / 255.0d;
        double dPow2 = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
        double d4 = iBlue / 255.0d;
        double dPow3 = d4 < 0.04045d ? d4 / 12.92d : Math.pow((d4 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.1805d * dPow3) + (0.3576d * dPow2) + (0.4124d * dPow)) * 100.0d;
        double d5 = ((0.0722d * dPow3) + (0.7152d * dPow2) + (0.2126d * dPow)) * 100.0d;
        dArr[1] = d5;
        dArr[2] = ((dPow3 * 0.9505d) + (dPow2 * 0.1192d) + (dPow * 0.0193d)) * 100.0d;
        return d5 / 100.0d > 0.5d;
    }

    public static boolean L(LinkProperties linkProperties) {
        Method method;
        if (linkProperties != null) {
            try {
                Method[] methods = linkProperties.getClass().getMethods();
                methods.getClass();
                int length = methods.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        method = null;
                        break;
                    }
                    method = methods[i];
                    if (a40.a(method.getName(), "isPrivateDnsActive") && method.getParameterTypes().length == 0) {
                        break;
                    }
                    i++;
                }
                if (method != null) {
                    Object objInvoke = method.invoke(linkProperties, null);
                    Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
                    if (bool != null) {
                        return bool.booleanValue();
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static int M(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 10; i2++) {
            i |= iArr[i2];
        }
        return (((i >>> 1) | (i & 1)) - 1) >> 31;
    }

    public static int N(int i, int i2, float f2) {
        return rg.b(rg.d(i2, Math.round(Color.alpha(i2) * f2)), i);
    }

    public static List O(Context context) {
        Object rq0Var;
        context.getClass();
        List list = f;
        if (list != null) {
            return list;
        }
        try {
            rq0Var = W(context);
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        Throwable thA = sq0.a(rq0Var);
        if (thA != null) {
            z80 z80Var = z80.a;
            gg0.q(thA, new StringBuilder("Proton: встроенный список узлов не прочитался — "));
            rq0Var = au.d;
        }
        List list2 = (List) rq0Var;
        f = list2;
        return list2;
    }

    public static MappedByteBuffer P(Context context, Uri uri) throws IOException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        try {
            parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
        } catch (IOException unused) {
        }
        if (parcelFileDescriptorOpenFileDescriptor == null) {
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                parcelFileDescriptorOpenFileDescriptor.close();
                return null;
            }
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
            try {
                FileChannel channel = fileInputStream.getChannel();
                MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                fileInputStream.close();
                parcelFileDescriptorOpenFileDescriptor.close();
                return map;
            } finally {
            }
        } finally {
        }
    }

    public static void Q(int[] iArr, int[] iArr2) {
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int i8 = iArr[7];
        int i9 = iArr[8];
        long j = i3 * 121666;
        int i10 = ((int) j) & 33554431;
        long j2 = j >> 25;
        long j3 = i5 * 121666;
        int i11 = ((int) j3) & 33554431;
        long j4 = i8 * 121666;
        long j5 = iArr[9] * 121666;
        int i12 = ((int) j5) & 33554431;
        long j6 = (i * 121666) + ((j5 >> 25) * 38);
        iArr2[0] = ((int) j6) & 67108863;
        long j7 = (i6 * 121666) + (j3 >> 25);
        iArr2[5] = ((int) j7) & 67108863;
        long j8 = (i2 * 121666) + (j6 >> 26);
        iArr2[1] = ((int) j8) & 67108863;
        long j9 = (i4 * 121666) + j2;
        iArr2[3] = ((int) j9) & 67108863;
        long j10 = (i7 * 121666) + (j7 >> 26);
        iArr2[6] = ((int) j10) & 67108863;
        long j11 = (i9 * 121666) + (j4 >> 25);
        iArr2[8] = ((int) j11) & 67108863;
        iArr2[2] = ((int) (j8 >> 26)) + i10;
        iArr2[4] = i11 + ((int) (j9 >> 26));
        iArr2[7] = (((int) j4) & 33554431) + ((int) (j10 >> 26));
        iArr2[9] = i12 + ((int) (j11 >> 26));
    }

    public static void R(int[] iArr, int[] iArr2, int[] iArr3) {
        int i = iArr[0];
        int i2 = iArr2[0];
        int i3 = iArr[1];
        int i4 = iArr2[1];
        int i5 = iArr[2];
        int i6 = iArr2[2];
        int i7 = iArr[3];
        int i8 = iArr2[3];
        int i9 = iArr[4];
        int i10 = iArr2[4];
        int i11 = iArr[5];
        int i12 = iArr2[5];
        int i13 = iArr[6];
        int i14 = iArr2[6];
        int i15 = iArr[7];
        int i16 = iArr2[7];
        int i17 = iArr[8];
        int i18 = iArr2[8];
        int i19 = iArr[9];
        int i20 = iArr2[9];
        long j = i;
        long j2 = i2;
        long j3 = j * j2;
        long j4 = i4;
        long j5 = j * j4;
        long j6 = i3;
        long j7 = (j6 * j2) + j5;
        long j8 = i6;
        long j9 = (j6 * j4) + (j * j8);
        long j10 = i5;
        long j11 = (j10 * j2) + j9;
        long j12 = ((j10 * j4) + (j6 * j8)) << 1;
        long j13 = i8;
        long j14 = j * j13;
        long j15 = i7;
        long j16 = (j15 * j2) + j14 + j12;
        long j17 = (j10 * j8) << 1;
        long j18 = i10;
        long j19 = i9;
        long j20 = (j2 * j19) + (j15 * j4) + (j6 * j13) + (j * j18) + j17;
        long j21 = ((j19 * j4) + ((j15 * j8) + ((j10 * j13) + (j6 * j18)))) << 1;
        long j22 = (j15 * j13) + (((j19 * j8) + (j10 * j18)) << 1);
        long j23 = (j19 * j13) + (j15 * j18);
        long j24 = (j19 * j18) << 1;
        long j25 = i11;
        long j26 = i12;
        long j27 = j25 * j26;
        long j28 = i14;
        long j29 = j25 * j28;
        long j30 = i13;
        long j31 = (j30 * j26) + j29;
        long j32 = i16;
        long j33 = (j30 * j28) + (j25 * j32);
        long j34 = i15;
        long j35 = i18;
        long j36 = j25 * j35;
        long j37 = i17;
        long j38 = (j37 * j26) + j36;
        long j39 = i20;
        long j40 = (j37 * j28) + (j30 * j35) + (j25 * j39);
        long j41 = i19;
        long j42 = (j26 * j41) + j40 + ((j34 * j32) << 1);
        long j43 = j3 - (((j41 * j28) + ((j37 * j32) + ((j34 * j35) + (j30 * j39)))) * 76);
        long j44 = j7 - (((j37 * j35) + (((j41 * j32) + (j34 * j39)) << 1)) * 38);
        long j45 = j11 - (((j41 * j35) + (j37 * j39)) * 38);
        long j46 = j16 - ((j41 * j39) * 76);
        long j47 = j21 - j27;
        long j48 = j22 - j31;
        long j49 = j23 - ((j34 * j26) + j33);
        long j50 = j24 - (j38 + (((j34 * j28) + (j30 * j32)) << 1));
        int i21 = i2 + i12;
        int i22 = i3 + i13;
        long j51 = i + i11;
        long j52 = i21;
        long j53 = j51 * j52;
        long j54 = i4 + i14;
        long j55 = j51 * j54;
        long j56 = i22;
        long j57 = (j56 * j52) + j55;
        long j58 = i6 + i16;
        long j59 = i5 + i15;
        long j60 = (j59 * j52) + (j56 * j54) + (j51 * j58);
        long j61 = ((j59 * j54) + (j56 * j58)) << 1;
        long j62 = i8 + i18;
        long j63 = i7 + i17;
        long j64 = (j63 * j52) + (j51 * j62) + j61;
        long j65 = i10 + i20;
        long j66 = i9 + i19;
        long j67 = j52 * j66;
        long j68 = j67 + (j63 * j54) + (j56 * j62) + (j51 * j65) + ((j59 * j58) << 1);
        long j69 = ((j66 * j54) + ((j63 * j58) + ((j59 * j62) + (j56 * j65)))) << 1;
        long j70 = (j63 * j62) + (((j58 * j66) + (j59 * j65)) << 1);
        long j71 = (j66 * j62) + (j63 * j65);
        long j72 = (j64 - j46) + j50;
        int i23 = ((int) j72) & 67108863;
        long j73 = ((j68 - j20) - j42) + (j72 >> 26);
        int i24 = ((int) j73) & 33554431;
        long j74 = ((((j73 >> 25) + j69) - j47) * 38) + j43;
        iArr3[0] = ((int) j74) & 67108863;
        long j75 = ((j70 - j48) * 38) + j44 + (j74 >> 26);
        iArr3[1] = ((int) j75) & 67108863;
        long j76 = ((j71 - j49) * 38) + j45 + (j75 >> 26);
        iArr3[2] = ((int) j76) & 33554431;
        long j77 = ((((j66 * j65) << 1) - j50) * 38) + j46 + (j76 >> 25);
        iArr3[3] = ((int) j77) & 67108863;
        long j78 = (j42 * 38) + j20 + (j77 >> 26);
        iArr3[4] = ((int) j78) & 33554431;
        long j79 = (j53 - j43) + j47 + (j78 >> 25);
        iArr3[5] = ((int) j79) & 67108863;
        long j80 = (j57 - j44) + j48 + (j79 >> 26);
        iArr3[6] = ((int) j80) & 67108863;
        long j81 = (j60 - j45) + j49 + (j80 >> 26);
        iArr3[7] = ((int) j81) & 33554431;
        long j82 = (j81 >> 25) + i23;
        iArr3[8] = ((int) j82) & 67108863;
        iArr3[9] = i24 + ((int) (j82 >> 26));
    }

    public static void S(int[] iArr) {
        int i = (iArr[9] >>> 23) & 1;
        f0(iArr, i);
        f0(iArr, -i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0080, code lost:
    
        r3 = java.lang.Integer.parseInt(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0084, code lost:
    
        if (r3 < 0) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0088, code lost:
    
        if (r3 >= 256) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String T(java.lang.String r7) throws java.lang.NumberFormatException {
        /*
            r0 = 0
            if (r7 == 0) goto Lc
            java.lang.CharSequence r7 = defpackage.pw0.L0(r7)
            java.lang.String r7 = r7.toString()
            goto Ld
        Lc:
            r7 = r0
        Ld:
            if (r7 != 0) goto L11
            java.lang.String r7 = ""
        L11:
            int r1 = r7.length()
            if (r1 != 0) goto L19
            goto Lb8
        L19:
            r1 = 44
            boolean r1 = defpackage.pw0.m0(r7, r1)
            if (r1 != 0) goto Lb8
            r1 = 124(0x7c, float:1.74E-43)
            boolean r1 = defpackage.pw0.m0(r7, r1)
            if (r1 == 0) goto L2b
            goto Lb8
        L2b:
            r1 = 0
            r2 = r1
            r3 = r2
        L2e:
            int r4 = r7.length()
            r5 = 46
            if (r2 >= r4) goto L41
            char r4 = r7.charAt(r2)
            if (r4 != r5) goto L3e
            int r3 = r3 + 1
        L3e:
            int r2 = r2 + 1
            goto L2e
        L41:
            r2 = 3
            r4 = 1
            if (r3 != r2) goto L8d
            char[] r2 = new char[r4]
            r2[r1] = r5
            r3 = 6
            java.util.List r2 = defpackage.pw0.B0(r7, r2, r3)
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L55
            goto L8b
        L55:
            java.util.Iterator r2 = r2.iterator()
        L59:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L8b
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            int r5 = r3.length()
            if (r5 <= 0) goto L8d
            r5 = r1
        L6c:
            int r6 = r3.length()
            if (r5 >= r6) goto L80
            char r6 = r3.charAt(r5)
            boolean r6 = java.lang.Character.isDigit(r6)
            if (r6 != 0) goto L7d
            goto L8d
        L7d:
            int r5 = r5 + 1
            goto L6c
        L80:
            int r3 = java.lang.Integer.parseInt(r3)
            if (r3 < 0) goto L8d
            r5 = 256(0x100, float:3.59E-43)
            if (r3 >= r5) goto L8d
            goto L59
        L8b:
            r2 = r4
            goto L8e
        L8d:
            r2 = r1
        L8e:
            r3 = 58
            boolean r3 = defpackage.pw0.m0(r7, r3)
            if (r3 == 0) goto Lb3
            r3 = r1
        L97:
            int r5 = r7.length()
            if (r3 >= r5) goto Lb2
            char r5 = r7.charAt(r3)
            boolean r6 = java.lang.Character.isDigit(r5)
            if (r6 != 0) goto Laf
            java.lang.String r6 = "abcdefABCDEF:."
            boolean r5 = defpackage.pw0.m0(r6, r5)
            if (r5 == 0) goto Lb3
        Laf:
            int r3 = r3 + 1
            goto L97
        Lb2:
            r1 = r4
        Lb3:
            if (r2 != 0) goto Lb7
            if (r1 == 0) goto Lb8
        Lb7:
            return r7
        Lb8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc1.T(java.lang.String):java.lang.String");
    }

    public static String U(oq oqVar, String str) {
        Object rq0Var;
        String host;
        String string = str != null ? pw0.L0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() != 0 && !pw0.m0(string, ',') && !pw0.m0(string, '|')) {
            int iOrdinal = oqVar.ordinal();
            if (iOrdinal == 0) {
                return T(string);
            }
            if (iOrdinal != 1) {
                int i = 0;
                if (iOrdinal == 2) {
                    if (xw0.j0(string, "tls://", true)) {
                        string = string.substring(6);
                    }
                    String strM0 = pw0.M0(gg0.c(string, ':'), '[', ']');
                    if (strM0.length() != 0) {
                        while (i < strM0.length()) {
                            if (!z30.M(strM0.charAt(i))) {
                                i++;
                            }
                        }
                        return "tls://".concat(string);
                    }
                } else {
                    if (iOrdinal != 3) {
                        if (iOrdinal == 4) {
                            return "provider";
                        }
                        s7.s();
                        return null;
                    }
                    String strH0 = pw0.H0(pw0.E0(string, "://", string), '/');
                    if (strH0.length() > 0) {
                        while (i < strH0.length()) {
                            if (!z30.M(strH0.charAt(i))) {
                                i++;
                            }
                        }
                        return strH0;
                    }
                }
            } else if (xw0.j0(string, "https://", true)) {
                try {
                    rq0Var = new URI(string);
                } catch (Throwable th) {
                    rq0Var = new rq0(th);
                }
                if (rq0Var instanceof rq0) {
                    rq0Var = null;
                }
                URI uri = (URI) rq0Var;
                if (uri != null && (host = uri.getHost()) != null && !pw0.s0(host)) {
                    return string;
                }
            }
        }
        return null;
    }

    public static void V(int[] iArr) {
        iArr[0] = 1;
        for (int i = 1; i < 10; i++) {
            iArr[i] = 0;
        }
    }

    public static List W(Context context) throws IOException {
        InputStream inputStreamOpen = context.getAssets().open("proton_nodes.json");
        inputStreamOpen.getClass();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, rd.a), 8192);
        try {
            String strI = nf0.I(bufferedReader);
            bufferedReader.close();
            JSONArray jSONArrayOptJSONArray = new JSONObject(strI).optJSONArray("nodes");
            if (jSONArrayOptJSONArray == null) {
                return au.d;
            }
            ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("entry_ip");
                    strOptString.getClass();
                    String string = pw0.L0(strOptString).toString();
                    String strOptString2 = jSONObjectOptJSONObject.optString("peer_public_key");
                    strOptString2.getClass();
                    String string2 = pw0.L0(strOptString2).toString();
                    if (string.length() != 0 && string2.length() != 0) {
                        String strOptString3 = jSONObjectOptJSONObject.optString("server_name");
                        strOptString3.getClass();
                        String string3 = pw0.L0(strOptString3).toString();
                        String strOptString4 = jSONObjectOptJSONObject.optString("country");
                        strOptString4.getClass();
                        String string4 = pw0.L0(strOptString4).toString();
                        String strOptString5 = jSONObjectOptJSONObject.optString("city");
                        strOptString5.getClass();
                        arrayList.add(new cm0(string3, string4, pw0.L0(strOptString5).toString(), string, string2, 50, 0.0d));
                    }
                }
            }
            return arrayList;
        } finally {
        }
    }

    public static String X(X509Certificate x509Certificate) throws NoSuchAlgorithmException {
        StringBuilder sb = new StringBuilder("sha256/");
        rb rbVar = rb.g;
        byte[] encoded = x509Certificate.getPublicKey().getEncoded();
        encoded.getClass();
        int length = encoded.length;
        wa.d(encoded.length, 0L, length);
        byte[] bArrP = o8.P(encoded, 0, length);
        rb rbVar2 = new rb(bArrP);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(bArrP, 0, rbVar2.b());
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        sb.append(new rb(bArrDigest).a());
        return sb.toString();
    }

    public static int[] Y(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int I = 0;
        for (int i2 = 0; i2 < i; i2++) {
            I += (int) z11.I(byteArrayInputStream, 2);
            iArr[i2] = I;
        }
        return iArr;
    }

    public static so[] Z(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, so[] soVarArr) throws IOException {
        byte[] bArr3 = c.s;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, c.t)) {
                s7.q("Unsupported meta version");
                return null;
            }
            int I = (int) z11.I(fileInputStream, 2);
            byte[] bArrH = z11.H(fileInputStream, (int) z11.I(fileInputStream, 4), (int) z11.I(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                s7.q("Content found after the end of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrH);
            try {
                so[] soVarArrB0 = b0(byteArrayInputStream, bArr2, I, soVarArr);
                byteArrayInputStream.close();
                return soVarArrB0;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(c.n, bArr2)) {
            s7.q("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            s7.q("Unsupported meta version");
            return null;
        }
        int I2 = (int) z11.I(fileInputStream, 1);
        byte[] bArrH2 = z11.H(fileInputStream, (int) z11.I(fileInputStream, 4), (int) z11.I(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            s7.q("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrH2);
        try {
            so[] soVarArrA0 = a0(byteArrayInputStream2, I2, soVarArr);
            byteArrayInputStream2.close();
            return soVarArrA0;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        for (int i = 0; i < 10; i++) {
            iArr3[i] = iArr[i] + iArr2[i];
        }
    }

    public static so[] a0(ByteArrayInputStream byteArrayInputStream, int i, so[] soVarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new so[0];
        }
        if (i != soVarArr.length) {
            s7.q("Mismatched number of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int I = (int) z11.I(byteArrayInputStream, 2);
            iArr[i2] = (int) z11.I(byteArrayInputStream, 2);
            strArr[i2] = new String(z11.F(byteArrayInputStream, I), StandardCharsets.UTF_8);
        }
        for (int i3 = 0; i3 < i; i3++) {
            so soVar = soVarArr[i3];
            if (!soVar.b.equals(strArr[i3])) {
                s7.q("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            int i4 = iArr[i3];
            soVar.e = i4;
            soVar.h = Y(byteArrayInputStream, i4);
        }
        return soVarArr;
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        for (int i = 0; i < 10; i++) {
            int i2 = iArr[i];
            int i3 = iArr2[i];
            iArr3[i] = i2 + i3;
            iArr4[i] = i2 - i3;
        }
    }

    public static so[] b0(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, so[] soVarArr) {
        so soVar;
        if (byteArrayInputStream.available() == 0) {
            return new so[0];
        }
        if (i != soVarArr.length) {
            s7.q("Mismatched number of dex files found in metadata");
            return null;
        }
        for (int i2 = 0; i2 < i; i2++) {
            z11.I(byteArrayInputStream, 2);
            String str = new String(z11.F(byteArrayInputStream, (int) z11.I(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jI = z11.I(byteArrayInputStream, 4);
            int I = (int) z11.I(byteArrayInputStream, 2);
            if (soVarArr.length > 0) {
                int iIndexOf = str.indexOf("!");
                if (iIndexOf < 0) {
                    iIndexOf = str.indexOf(":");
                }
                String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
                for (int i3 = 0; i3 < soVarArr.length; i3++) {
                    if (soVarArr[i3].b.equals(strSubstring)) {
                        soVar = soVarArr[i3];
                        break;
                    }
                }
                soVar = null;
            } else {
                soVar = null;
            }
            if (soVar == null) {
                s7.q("Missing profile key: ".concat(str));
                return null;
            }
            soVar.d = jI;
            int[] iArrY = Y(byteArrayInputStream, I);
            if (Arrays.equals(bArr, c.r)) {
                soVar.e = I;
                soVar.h = iArrY;
            }
        }
        return soVarArr;
    }

    public static void c(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                sr.h(drawable, colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
                sr.h(drawable, ColorStateList.valueOf(colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                sr.i(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public static so[] c0(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, c.o)) {
            s7.q("Unsupported version");
            return null;
        }
        int I = (int) z11.I(fileInputStream, 1);
        byte[] bArrH = z11.H(fileInputStream, (int) z11.I(fileInputStream, 4), (int) z11.I(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            s7.q("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrH);
        try {
            so[] soVarArrD0 = d0(byteArrayInputStream, str, I);
            byteArrayInputStream.close();
            return soVarArrD0;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static int d(int i, int i2, int i3) {
        int i4 = i2 & ((i >>> i3) ^ i);
        return i ^ (i4 ^ (i4 << i3));
    }

    public static so[] d0(ByteArrayInputStream byteArrayInputStream, String str, int i) throws IOException {
        int i2 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new so[0];
        }
        so[] soVarArr = new so[i];
        for (int i3 = 0; i3 < i; i3++) {
            int I = (int) z11.I(byteArrayInputStream, 2);
            int I2 = (int) z11.I(byteArrayInputStream, 2);
            soVarArr[i3] = new so(str, new String(z11.F(byteArrayInputStream, I), StandardCharsets.UTF_8), z11.I(byteArrayInputStream, 4), I2, (int) z11.I(byteArrayInputStream, 4), (int) z11.I(byteArrayInputStream, 4), new int[I2], new TreeMap());
        }
        int i4 = 0;
        while (i4 < i) {
            so soVar = soVarArr[i4];
            int iAvailable = byteArrayInputStream.available();
            int i5 = soVar.f;
            int i6 = soVar.g;
            TreeMap treeMap = soVar.i;
            int i7 = iAvailable - i5;
            int I3 = i2;
            while (byteArrayInputStream.available() > i7) {
                I3 += (int) z11.I(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(I3), 1);
                int I4 = (int) z11.I(byteArrayInputStream, 2);
                while (I4 > 0) {
                    z11.I(byteArrayInputStream, 2);
                    int I5 = (int) z11.I(byteArrayInputStream, 1);
                    if (I5 != 6 && I5 != 7) {
                        while (I5 > 0) {
                            z11.I(byteArrayInputStream, 1);
                            int i8 = i2;
                            int i9 = i4;
                            for (int I6 = (int) z11.I(byteArrayInputStream, 1); I6 > 0; I6--) {
                                z11.I(byteArrayInputStream, 2);
                            }
                            I5--;
                            i2 = i8;
                            i4 = i9;
                        }
                    }
                    I4--;
                    i2 = i2;
                    i4 = i4;
                }
            }
            int i10 = i2;
            int i11 = i4;
            if (byteArrayInputStream.available() != i7) {
                s7.q("Read too much data during profile line parse");
                return null;
            }
            soVar.h = Y(byteArrayInputStream, soVar.e);
            BitSet bitSetValueOf = BitSet.valueOf(z11.F(byteArrayInputStream, (((i6 * 2) + 7) & (-8)) / 8));
            for (int i12 = i10; i12 < i6; i12++) {
                int i13 = bitSetValueOf.get(i12) ? 2 : i10;
                if (bitSetValueOf.get(i12 + i6)) {
                    i13 |= 4;
                }
                if (i13 != 0) {
                    Integer numValueOf = (Integer) treeMap.get(Integer.valueOf(i12));
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i10);
                    }
                    treeMap.put(Integer.valueOf(i12), Integer.valueOf(i13 | numValueOf.intValue()));
                }
            }
            i4 = i11 + 1;
            i2 = i10;
        }
        return soVarArr;
    }

    public static final void e(WorkDatabase workDatabase, ai aiVar, w91 w91Var) {
        int i;
        workDatabase.getClass();
        aiVar.getClass();
        ArrayList arrayListD0 = jg.d0(w91Var);
        int i2 = 0;
        while (!arrayListD0.isEmpty()) {
            List list = ((w91) og.l0(arrayListD0)).d;
            list.getClass();
            if (list.isEmpty()) {
                i = 0;
            } else {
                Iterator it = list.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (!((ja1) it.next()).b.j.i.isEmpty() && (i = i + 1) < 0) {
                        jg.f0();
                        throw null;
                    }
                }
            }
            i2 += i;
        }
        if (i2 == 0) {
            return;
        }
        na1 na1VarU = workDatabase.u();
        na1VarU.getClass();
        vq0 vq0VarJ = vq0.j("Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)", 0);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) na1VarU.a;
        workDatabase_Impl.b();
        Cursor cursorM = workDatabase_Impl.m(vq0VarJ);
        try {
            int i3 = cursorM.moveToFirst() ? cursorM.getInt(0) : 0;
            cursorM.close();
            vq0VarJ.l();
            int i4 = aiVar.j;
            if (i3 + i2 <= i4) {
                return;
            }
            StringBuilder sb = new StringBuilder("Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: ");
            sb.append(i4);
            sb.append(";\nalready enqueued count: ");
            sb.append(i3);
            sb.append(";\ncurrent enqueue operation count: ");
            s7.h(gg0.g(sb, i2, ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed."));
        } catch (Throwable th) {
            cursorM.close();
            vq0VarJ.l();
            throw th;
        }
    }

    public static final Object e0(Object obj) {
        return obj instanceof ch ? z11.j(((ch) obj).a) : obj;
    }

    public static void f(int i, int i2, int[] iArr, int[] iArr2) {
        for (int i3 = 0; i3 < 10; i3++) {
            int i4 = iArr2[i3];
            iArr2[i3] = i4 ^ ((iArr[i2 + i3] ^ i4) & i);
        }
    }

    public static void f0(int[] iArr, int i) {
        int i2 = iArr[9];
        long j = (((i2 >> 24) + i) * 19) + iArr[0];
        iArr[0] = ((int) j) & 67108863;
        long j2 = (j >> 26) + iArr[1];
        iArr[1] = ((int) j2) & 67108863;
        long j3 = (j2 >> 26) + iArr[2];
        iArr[2] = ((int) j3) & 33554431;
        long j4 = (j3 >> 25) + iArr[3];
        iArr[3] = ((int) j4) & 67108863;
        long j5 = (j4 >> 26) + iArr[4];
        iArr[4] = ((int) j5) & 33554431;
        long j6 = (j5 >> 25) + iArr[5];
        iArr[5] = ((int) j6) & 67108863;
        long j7 = (j6 >> 26) + iArr[6];
        iArr[6] = ((int) j7) & 67108863;
        long j8 = (j7 >> 26) + iArr[7];
        iArr[7] = 33554431 & ((int) j8);
        long j9 = (j8 >> 25) + iArr[8];
        iArr[8] = 67108863 & ((int) j9);
        iArr[9] = (16777215 & i2) + ((int) (j9 >> 26));
    }

    public static void g(int[] iArr, int i) {
        int i2 = 0 - i;
        for (int i3 = 0; i3 < 10; i3++) {
            iArr[i3] = (iArr[i3] ^ i2) - i2;
        }
    }

    public static void g0(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor());
        Drawable drawableMutate = drawable.mutate();
        sr.h(drawableMutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    public static int h(bp0 bp0Var, bt btVar, View view, View view2, oo0 oo0Var, boolean z) {
        if (oo0Var.v() == 0 || bp0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(oo0.L(view) - oo0.L(view2)) + 1;
        }
        return Math.min(btVar.l(), btVar.b(view2) - btVar.e(view));
    }

    public static String h0(String str) {
        String string;
        String strM0 = (str == null || (string = pw0.L0(str).toString()) == null) ? null : pw0.M0(string, '\"');
        if (strM0 == null) {
            strM0 = "";
        }
        return (strM0.length() == 0 || strM0.equals("<unknown ssid>") || strM0.equals("02:00:00:00:00:00")) ? "" : strM0;
    }

    public static int i(bp0 bp0Var, bt btVar, View view, View view2, oo0 oo0Var, boolean z, boolean z2) {
        if (oo0Var.v() == 0 || bp0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z2 ? Math.max(0, (bp0Var.b() - Math.max(oo0.L(view), oo0.L(view2))) - 1) : Math.max(0, Math.min(oo0.L(view), oo0.L(view2)));
        if (z) {
            return Math.round((iMax * (Math.abs(btVar.b(view2) - btVar.e(view)) / (Math.abs(oo0.L(view) - oo0.L(view2)) + 1))) + (btVar.k() - btVar.e(view)));
        }
        return iMax;
    }

    public static void i0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap weakHashMap = w41.a;
        boolean zHasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z = onLongClickListener != null;
        boolean z2 = zHasOnClickListeners || z;
        checkableImageButton.setFocusable(z2);
        checkableImageButton.setClickable(zHasOnClickListeners);
        checkableImageButton.setPressable(zHasOnClickListeners);
        checkableImageButton.setLongClickable(z);
        checkableImageButton.setImportantForAccessibility(z2 ? 1 : 2);
    }

    public static int j(bp0 bp0Var, bt btVar, View view, View view2, oo0 oo0Var, boolean z) {
        if (oo0Var.v() == 0 || bp0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return bp0Var.b();
        }
        return (int) (((btVar.b(view2) - btVar.e(view)) / (Math.abs(oo0.L(view) - oo0.L(view2)) + 1)) * bp0Var.b());
    }

    public static void j0(VpnService.Builder builder, Network[] networkArr) {
        Method method;
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        try {
            Method[] methods = builder.getClass().getMethods();
            methods.getClass();
            int length = methods.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    method = null;
                    break;
                }
                method = methods[i];
                if (a40.a(method.getName(), "setUnderlyingNetworks") && method.getParameterTypes().length == 1) {
                    break;
                } else {
                    i++;
                }
            }
            if (method == null) {
                return;
            }
            method.invoke(builder, networkArr);
        } catch (Throwable unused) {
        }
    }

    public static ImageView.ScaleType k(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 5 ? i != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE : ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_END : ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.FIT_START : ImageView.ScaleType.FIT_XY;
    }

    public static void k0(int[] iArr, int[] iArr2) {
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int i8 = iArr[7];
        int i9 = iArr[8];
        int i10 = iArr[9];
        long j = i;
        long j2 = j * j;
        long j3 = i2 * 2;
        long j4 = j * j3;
        long j5 = i3 * 2;
        long j6 = j * j5;
        long j7 = i2;
        long j8 = (j7 * j7) + j6;
        long j9 = i4 * 2;
        long j10 = (j * j9) + (j3 * j5);
        long j11 = i5 * 2;
        long j12 = (j7 * j9) + (j * j11) + (i3 * j5);
        long j13 = (j5 * j9) + (j3 * j11);
        long j14 = j5 * j11;
        long j15 = i4;
        long j16 = (j15 * j15) + j14;
        long j17 = j15 * j11;
        long j18 = i6;
        long j19 = j18 * j18;
        long j20 = i7 * 2;
        long j21 = j18 * j20;
        long j22 = i8 * 2;
        long j23 = j18 * j22;
        long j24 = i7;
        long j25 = (j24 * j24) + j23;
        long j26 = j20 * j22;
        long j27 = i9 * 2;
        long j28 = i10 * 2;
        long j29 = (j24 * j27) + (j18 * j28) + (i8 * j22);
        long j30 = (j22 * j27) + (j20 * j28);
        long j31 = j22 * j28;
        long j32 = i9;
        long j33 = j2 - (j30 * 38);
        long j34 = j4 - (((j32 * j32) + j31) * 38);
        long j35 = j8 - ((j32 * j28) * 38);
        long j36 = j10 - ((i10 * j28) * 38);
        long j37 = j13 - j19;
        long j38 = j16 - j21;
        long j39 = j17 - j25;
        long j40 = (i5 * j11) - ((j18 * j27) + j26);
        int i11 = i2 + i7;
        int i12 = i3 + i8;
        int i13 = i4 + i9;
        int i14 = i5 + i10;
        long j41 = i + i6;
        long j42 = i11 * 2;
        long j43 = j41 * j42;
        long j44 = i12 * 2;
        long j45 = i11;
        long j46 = (j45 * j45) + (j41 * j44);
        long j47 = i13 * 2;
        long j48 = i14 * 2;
        long j49 = i13;
        long j50 = i14 * j48;
        long j51 = (((j41 * j47) + (j42 * j44)) - j36) + j40;
        int i15 = ((int) j51) & 67108863;
        long j52 = ((((j45 * j47) + ((j41 * j48) + (i12 * j44))) - j12) - j29) + (j51 >> 26);
        int i16 = ((int) j52) & 33554431;
        long j53 = ((((j52 >> 25) + ((j47 * j44) + (j42 * j48))) - j37) * 38) + j33;
        iArr2[0] = ((int) j53) & 67108863;
        long j54 = ((((j49 * j49) + (j44 * j48)) - j38) * 38) + j34 + (j53 >> 26);
        iArr2[1] = ((int) j54) & 67108863;
        long j55 = (((j49 * j48) - j39) * 38) + j35 + (j54 >> 26);
        iArr2[2] = ((int) j55) & 33554431;
        long j56 = ((j50 - j40) * 38) + j36 + (j55 >> 25);
        iArr2[3] = ((int) j56) & 67108863;
        long j57 = (j29 * 38) + j12 + (j56 >> 26);
        iArr2[4] = ((int) j57) & 33554431;
        long j58 = ((j41 * j41) - j33) + j37 + (j57 >> 25);
        iArr2[5] = ((int) j58) & 67108863;
        long j59 = (j43 - j34) + j38 + (j58 >> 26);
        iArr2[6] = ((int) j59) & 67108863;
        long j60 = (j46 - j35) + j39 + (j59 >> 26);
        iArr2[7] = ((int) j60) & 33554431;
        long j61 = (j60 >> 25) + i15;
        iArr2[8] = ((int) j61) & 67108863;
        iArr2[9] = i16 + ((int) (j61 >> 26));
    }

    public static void l(int i, int i2, int[] iArr, int[] iArr2) {
        for (int i3 = 0; i3 < 10; i3++) {
            iArr2[i2 + i3] = iArr[i + i3];
        }
    }

    public static void l0(int[] iArr, int[] iArr2, int[] iArr3) {
        for (int i = 0; i < 10; i++) {
            iArr3[i] = iArr[i] - iArr2[i];
        }
    }

    public static float[] m(float[] fArr, int i) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int iMin = Math.min(i, length);
        float[] fArr2 = new float[i];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    public static final long m0(String str, long j, long j2, long j3) {
        String property;
        int i = ay0.a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j;
        }
        Long lB0 = ww0.b0(property);
        if (lB0 == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lB0.longValue();
        if (j2 <= jLongValue && jLongValue <= j3) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j2 + ".." + j3 + ", but is '" + jLongValue + '\'').toString());
    }

    public static boolean n(File file, Resources resources, int i) throws Throwable {
        InputStream inputStreamOpenRawResource;
        try {
            inputStreamOpenRawResource = resources.openRawResource(i);
        } catch (Throwable th) {
            th = th;
            inputStreamOpenRawResource = null;
        }
        try {
            boolean zO = o(file, inputStreamOpenRawResource);
            if (inputStreamOpenRawResource != null) {
                try {
                    inputStreamOpenRawResource.close();
                } catch (IOException unused) {
                }
            }
            return zO;
        } catch (Throwable th2) {
            th = th2;
            if (inputStreamOpenRawResource != null) {
                try {
                    inputStreamOpenRawResource.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    public static int n0(int i, int i2, String str) {
        return (int) m0(str, i, 1L, (i2 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
    }

    public static boolean o(File file, InputStream inputStream) throws Throwable {
        FileOutputStream fileOutputStream;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file, false);
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr);
                if (i != -1) {
                    fileOutputStream.write(bArr, 0, i);
                } else {
                    try {
                        break;
                    } catch (IOException unused) {
                    }
                }
            }
            fileOutputStream.close();
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
            return true;
        } catch (IOException e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused2) {
                }
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
            throw th;
        }
    }

    public static int o0(Context context, int i) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static byte[] p(so[] soVarArr, byte[] bArr) throws IOException {
        int i = 0;
        int length = 0;
        for (so soVar : soVarArr) {
            length += ((((soVar.g * 2) + 7) & (-8)) / 8) + (soVar.e * 2) + A(soVar.a, soVar.b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + soVar.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, c.p)) {
            int length2 = soVarArr.length;
            while (i < length2) {
                so soVar2 = soVarArr[i];
                s0(byteArrayOutputStream, soVar2, A(soVar2.a, soVar2.b, bArr));
                r0(byteArrayOutputStream, soVar2);
                i++;
            }
        } else {
            for (so soVar3 : soVarArr) {
                s0(byteArrayOutputStream, soVar3, A(soVar3.a, soVar3.b, bArr));
            }
            int length3 = soVarArr.length;
            while (i < length3) {
                r0(byteArrayOutputStream, soVarArr[i]);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    /* JADX WARN: Finally extract failed */
    public static boolean p0(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, so[] soVarArr) throws IOException {
        int i;
        long j;
        int length;
        byte[] bArr2 = c.r;
        byte[] bArr3 = c.q;
        byte[] bArr4 = c.n;
        int i2 = 0;
        if (!Arrays.equals(bArr, bArr4)) {
            byte[] bArr5 = c.o;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrP = p(soVarArr, bArr5);
                z11.V(byteArrayOutputStream, soVarArr.length, 1);
                z11.V(byteArrayOutputStream, bArrP.length, 4);
                byte[] bArrI = z11.i(bArrP);
                z11.V(byteArrayOutputStream, bArrI.length, 4);
                byteArrayOutputStream.write(bArrI);
                return true;
            }
            if (Arrays.equals(bArr, bArr3)) {
                z11.V(byteArrayOutputStream, soVarArr.length, 1);
                for (so soVar : soVarArr) {
                    int size = soVar.i.size() * 4;
                    String strA = A(soVar.a, soVar.b, bArr3);
                    Charset charset = StandardCharsets.UTF_8;
                    z11.W(byteArrayOutputStream, strA.getBytes(charset).length);
                    z11.W(byteArrayOutputStream, soVar.h.length);
                    z11.V(byteArrayOutputStream, size, 4);
                    z11.V(byteArrayOutputStream, soVar.c, 4);
                    byteArrayOutputStream.write(strA.getBytes(charset));
                    Iterator it = soVar.i.keySet().iterator();
                    while (it.hasNext()) {
                        z11.W(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        z11.W(byteArrayOutputStream, 0);
                    }
                    for (int i3 : soVar.h) {
                        z11.W(byteArrayOutputStream, i3);
                    }
                }
                return true;
            }
            byte[] bArr6 = c.p;
            if (Arrays.equals(bArr, bArr6)) {
                byte[] bArrP2 = p(soVarArr, bArr6);
                z11.V(byteArrayOutputStream, soVarArr.length, 1);
                z11.V(byteArrayOutputStream, bArrP2.length, 4);
                byte[] bArrI2 = z11.i(bArrP2);
                z11.V(byteArrayOutputStream, bArrI2.length, 4);
                byteArrayOutputStream.write(bArrI2);
                return true;
            }
            if (!Arrays.equals(bArr, bArr2)) {
                return false;
            }
            z11.W(byteArrayOutputStream, soVarArr.length);
            for (so soVar2 : soVarArr) {
                String str = soVar2.a;
                TreeMap treeMap = soVar2.i;
                String strA2 = A(str, soVar2.b, bArr2);
                Charset charset2 = StandardCharsets.UTF_8;
                z11.W(byteArrayOutputStream, strA2.getBytes(charset2).length);
                z11.W(byteArrayOutputStream, treeMap.size());
                z11.W(byteArrayOutputStream, soVar2.h.length);
                z11.V(byteArrayOutputStream, soVar2.c, 4);
                byteArrayOutputStream.write(strA2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    z11.W(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i4 : soVar2.h) {
                    z11.W(byteArrayOutputStream, i4);
                }
            }
            return true;
        }
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            z11.W(byteArrayOutputStream2, soVarArr.length);
            int i5 = 2;
            int i6 = 2;
            for (so soVar3 : soVarArr) {
                z11.V(byteArrayOutputStream2, soVar3.c, 4);
                z11.V(byteArrayOutputStream2, soVar3.d, 4);
                z11.V(byteArrayOutputStream2, soVar3.g, 4);
                String strA3 = A(soVar3.a, soVar3.b, bArr4);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strA3.getBytes(charset3).length;
                z11.W(byteArrayOutputStream2, length2);
                i6 = i6 + 14 + length2;
                byteArrayOutputStream2.write(strA3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i6 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i6 + ", does not match actual size " + byteArray.length);
            }
            gb1 gb1Var = new gb1(1, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList.add(gb1Var);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i7 = 0;
            int i8 = 0;
            while (i7 < soVarArr.length) {
                try {
                    so soVar4 = soVarArr[i7];
                    z11.W(byteArrayOutputStream3, i7);
                    z11.W(byteArrayOutputStream3, soVar4.e);
                    i8 = i8 + 4 + (soVar4.e * i5);
                    int[] iArr = soVar4.h;
                    int length3 = iArr.length;
                    int i9 = i2;
                    while (i2 < length3) {
                        int i10 = iArr[i2];
                        z11.W(byteArrayOutputStream3, i10 - i9);
                        i2++;
                        i5 = i5;
                        i9 = i10;
                    }
                    i7++;
                    i2 = 0;
                } catch (Throwable th) {
                }
            }
            int i11 = i5;
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i8 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i8 + ", does not match actual size " + byteArray2.length);
            }
            gb1 gb1Var2 = new gb1(3, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList.add(gb1Var2);
            byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i12 = 0;
            for (int i13 = 0; i13 < soVarArr.length; i13++) {
                try {
                    so soVar5 = soVarArr[i13];
                    Iterator it3 = soVar5.i.entrySet().iterator();
                    int iIntValue = 0;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        t0(byteArrayOutputStream4, iIntValue, soVar5);
                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                        byteArrayOutputStream4.close();
                        byteArrayOutputStream4 = new ByteArrayOutputStream();
                        try {
                            u0(byteArrayOutputStream4, soVar5);
                            byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                            byteArrayOutputStream4.close();
                            z11.W(byteArrayOutputStream3, i13);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i14 = i12 + 6;
                            z11.V(byteArrayOutputStream3, length4, 4);
                            z11.W(byteArrayOutputStream3, iIntValue);
                            byteArrayOutputStream3.write(byteArray3);
                            byteArrayOutputStream3.write(byteArray4);
                            i12 = i14 + length4;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
            }
            byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
            if (i12 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i12 + ", does not match actual size " + byteArray5.length);
            }
            gb1 gb1Var3 = new gb1(4, byteArray5, true);
            byteArrayOutputStream3.close();
            arrayList.add(gb1Var3);
            long size2 = 12 + (arrayList.size() * 16);
            z11.V(byteArrayOutputStream, arrayList.size(), 4);
            int i15 = 0;
            while (i15 < arrayList.size()) {
                gb1 gb1Var4 = (gb1) arrayList.get(i15);
                int i16 = gb1Var4.a;
                byte[] bArr7 = gb1Var4.b;
                if (i16 != 1) {
                    i = i11;
                    if (i16 == i) {
                        j = 1;
                    } else if (i16 == 3) {
                        j = 2;
                    } else if (i16 == 4) {
                        j = 3;
                    } else {
                        if (i16 != 5) {
                            throw null;
                        }
                        j = 4;
                    }
                } else {
                    i = i11;
                    j = 0;
                }
                z11.V(byteArrayOutputStream, j, 4);
                z11.V(byteArrayOutputStream, size2, 4);
                if (gb1Var4.c) {
                    long length5 = bArr7.length;
                    byte[] bArrI3 = z11.i(bArr7);
                    arrayList2.add(bArrI3);
                    z11.V(byteArrayOutputStream, bArrI3.length, 4);
                    z11.V(byteArrayOutputStream, length5, 4);
                    length = bArrI3.length;
                } else {
                    arrayList2.add(bArr7);
                    z11.V(byteArrayOutputStream, bArr7.length, 4);
                    z11.V(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += length;
                i15++;
                i11 = i;
            }
            for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                byteArrayOutputStream.write((byte[]) arrayList2.get(i17));
            }
            return true;
        } catch (Throwable th3) {
            try {
                byteArrayOutputStream2.close();
                throw th3;
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
                throw th3;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0096 A[Catch: NumberFormatException -> 0x00aa, LOOP:3: B:25:0x0068->B:44:0x0096, LOOP_END, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009c A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b1 A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0095 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.xg0[] q(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc1.q(java.lang.String):xg0[]");
    }

    public static final la1 q0(List list, la1 la1Var) {
        la1 la1VarB;
        list.getClass();
        la1Var.getClass();
        boolean zC = la1Var.e.c("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME");
        boolean zC2 = la1Var.e.c("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME");
        boolean zC3 = la1Var.e.c("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME");
        if (!zC && zC2 && zC3) {
            String str = la1Var.c;
            om omVar = new om(0);
            pm pmVar = la1Var.e;
            pmVar.getClass();
            omVar.d(pmVar.a);
            omVar.a.put("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", str);
            la1VarB = la1.b(la1Var, null, 0, "androidx.work.multiprocess.RemoteListenableDelegatingWorker", omVar.b(), 0, 0L, 0, 0, 0L, 0, 16777195);
        } else {
            la1VarB = la1Var;
        }
        if (Build.VERSION.SDK_INT < 26) {
            vj vjVar = la1VarB.j;
            String str2 = la1VarB.c;
            if (!a40.a(str2, ConstraintTrackingWorker.class.getName()) && (vjVar.e || vjVar.f)) {
                om omVar2 = new om(0);
                pm pmVar2 = la1VarB.e;
                pmVar2.getClass();
                omVar2.d(pmVar2.a);
                omVar2.a.put("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str2);
                return la1.b(la1VarB, null, 0, ConstraintTrackingWorker.class.getName(), omVar2.b(), 0, 0L, 0, 0, 0L, 0, 16777195);
            }
        }
        return la1VarB;
    }

    public static void r(int i, int[] iArr, int[] iArr2) {
        int i2 = 0 - i;
        for (int i3 = 0; i3 < 10; i3++) {
            int i4 = iArr[i3];
            int i5 = iArr2[i3];
            int i6 = (i4 ^ i5) & i2;
            iArr[i3] = i4 ^ i6;
            iArr2[i3] = i5 ^ i6;
        }
    }

    public static void r0(ByteArrayOutputStream byteArrayOutputStream, so soVar) throws IOException {
        u0(byteArrayOutputStream, soVar);
        int i = soVar.g;
        int[] iArr = soVar.h;
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = iArr[i2];
            z11.W(byteArrayOutputStream, i4 - i3);
            i2++;
            i3 = i4;
        }
        byte[] bArr = new byte[(((i * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : soVar.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i5 = iIntValue / 8;
                bArr[i5] = (byte) (bArr[i5] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i6 = iIntValue + i;
                int i7 = i6 / 8;
                bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void s(int i, int i2, byte[] bArr, int[] iArr) {
        int iU = u(i, bArr);
        int iU2 = u(i + 4, bArr);
        int iU3 = u(i + 8, bArr);
        int iU4 = u(i + 12, bArr);
        iArr[i2] = iU & 67108863;
        iArr[i2 + 1] = ((iU >>> 26) | (iU2 << 6)) & 67108863;
        iArr[i2 + 2] = ((iU2 >>> 20) | (iU3 << 12)) & 33554431;
        iArr[i2 + 3] = 67108863 & ((iU4 << 19) | (iU3 >>> 13));
        iArr[i2 + 4] = iU4 >>> 7;
    }

    public static void s0(ByteArrayOutputStream byteArrayOutputStream, so soVar, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        z11.W(byteArrayOutputStream, str.getBytes(charset).length);
        z11.W(byteArrayOutputStream, soVar.e);
        z11.V(byteArrayOutputStream, soVar.f, 4);
        z11.V(byteArrayOutputStream, soVar.c, 4);
        z11.V(byteArrayOutputStream, soVar.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void t(int i, int i2, int[] iArr, int[] iArr2) {
        int i3 = iArr[i];
        int i4 = iArr[i + 1];
        int i5 = iArr[i + 2];
        int i6 = iArr[i + 3];
        iArr2[i2] = i3 & 67108863;
        iArr2[i2 + 1] = ((i3 >>> 26) | (i4 << 6)) & 67108863;
        iArr2[i2 + 2] = ((i4 >>> 20) | (i5 << 12)) & 33554431;
        iArr2[i2 + 3] = 67108863 & ((i6 << 19) | (i5 >>> 13));
        iArr2[i2 + 4] = i6 >>> 7;
    }

    public static void t0(ByteArrayOutputStream byteArrayOutputStream, int i, so soVar) throws IOException {
        int i2 = soVar.g;
        byte[] bArr = new byte[(((Integer.bitCount(i & (-2)) * i2) + 7) & (-8)) / 8];
        for (Map.Entry entry : soVar.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i3 = 0;
            for (int i4 = 1; i4 <= 4; i4 <<= 1) {
                if (i4 != 1 && (i4 & i) != 0) {
                    if ((i4 & iIntValue2) == i4) {
                        int i5 = (i3 * i2) + iIntValue;
                        int i6 = i5 / 8;
                        bArr[i6] = (byte) ((1 << (i5 % 8)) | bArr[i6]);
                    }
                    i3++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static int u(int i, byte[] bArr) {
        return (bArr[i + 3] << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public static void u0(ByteArrayOutputStream byteArrayOutputStream, so soVar) {
        int i = 0;
        for (Map.Entry entry : soVar.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                z11.W(byteArrayOutputStream, iIntValue - i);
                z11.W(byteArrayOutputStream, 0);
                i = iIntValue;
            }
        }
    }

    public static void v(int i, int i2, byte[] bArr, int[] iArr) {
        int i3 = iArr[i];
        int i4 = iArr[i + 1];
        int i5 = iArr[i + 2];
        int i6 = iArr[i + 3];
        int i7 = iArr[i + 4];
        x(bArr, (i4 << 26) | i3, i2);
        x(bArr, (i4 >>> 6) | (i5 << 20), i2 + 4);
        x(bArr, (i5 >>> 12) | (i6 << 13), i2 + 8);
        x(bArr, (i7 << 7) | (i6 >>> 19), i2 + 12);
    }

    public static void w(int i, int i2, int[] iArr, int[] iArr2) {
        int i3 = iArr[i];
        int i4 = iArr[i + 1];
        int i5 = iArr[i + 2];
        int i6 = iArr[i + 3];
        int i7 = iArr[i + 4];
        iArr2[i2] = (i4 << 26) | i3;
        iArr2[i2 + 1] = (i4 >>> 6) | (i5 << 20);
        iArr2[i2 + 2] = (i5 >>> 12) | (i6 << 13);
        iArr2[i2 + 3] = (i7 << 7) | (i6 >>> 19);
    }

    public static void x(byte[] bArr, int i, int i2) {
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >>> 8);
        bArr[i2 + 2] = (byte) (i >>> 16);
        bArr[i2 + 3] = (byte) (i >>> 24);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [bs0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [bs0] */
    public static final Object y(long j, pd pdVar) {
        mb mbVar = mb.l;
        while (true) {
            long j2 = pdVar.f;
            if (j2 >= j && !pdVar.c()) {
                return pdVar;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = th.d;
            Object obj = atomicReferenceFieldUpdater.get(pdVar);
            pt ptVar = a;
            if (obj == ptVar) {
                return ptVar;
            }
            ?? r4 = (bs0) ((th) obj);
            if (r4 != 0) {
                pdVar = r4;
            } else {
                ?? r1 = (bs0) mbVar.g(Long.valueOf(j2 + 1), pdVar);
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(pdVar, null, r1)) {
                        if (pdVar.c()) {
                            pdVar.d();
                        }
                        pdVar = r1;
                    } else if (atomicReferenceFieldUpdater.get(pdVar) != null) {
                        break;
                    }
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static xz0 z(String str) {
        str.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode != 79201641) {
            if (iHashCode != 79923350) {
                switch (iHashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return xz0.g;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return xz0.f;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return xz0.e;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return xz0.h;
            }
        } else if (str.equals("SSLv3")) {
            return xz0.i;
        }
        s7.h("Unexpected TLS version: ".concat(str));
        return null;
    }
}
