package defpackage;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.util.AtomicFile;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import go.kiberportal.gojni.R;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class z11 {
    public static final pt b;
    public static final pt c;
    public static volatile String f = "";
    public static volatile long g = 0;
    public static volatile boolean h = false;
    public static boolean i = true;
    public static Field j;
    public static boolean k;
    public static final Object[] a = new Object[0];
    public static final boolean[] d = new boolean[3];
    public static final Object e = new Object();

    static {
        int i2 = 3;
        b = new pt("REMOVED_TASK", i2);
        c = new pt("CLOSED_EMPTY", i2);
    }

    public z11() {
        new ConcurrentHashMap();
    }

    public static int A(String str, int i2) throws IOException {
        try {
            return Integer.parseInt(str, i2);
        } catch (NumberFormatException unused) {
            s7.y(str, "Unable to parse int from string value: ");
            return 0;
        }
    }

    public static long B(String str, int i2) throws IOException {
        try {
            return Long.parseLong(str, i2);
        } catch (NumberFormatException unused) {
            s7.y(str, "Unable to parse long from string value: ");
            return 0L;
        }
    }

    public static int C(String str, int i2, int i3, cz czVar) throws Throwable {
        InetSocketAddress inetSocketAddress;
        str.getClass();
        int i4 = -1;
        Socket socket = null;
        try {
            try {
                inetSocketAddress = new InetSocketAddress(str, i2);
            } catch (Throwable unused) {
            }
        } catch (Exception unused2) {
        } catch (Throwable th) {
            th = th;
        }
        if (inetSocketAddress.isUnresolved()) {
            return -1;
        }
        Socket socket2 = new Socket();
        try {
            czVar.h(socket2);
            long jNanoTime = System.nanoTime();
            socket2.connect(inetSocketAddress, i3);
            int iNanoTime = (int) ((System.nanoTime() - jNanoTime) / 1000000);
            i4 = iNanoTime < 1 ? 1 : iNanoTime;
            socket2.close();
        } catch (Exception unused3) {
            socket = socket2;
            if (socket != null) {
                socket.close();
            }
            return i4;
        } catch (Throwable th2) {
            th = th2;
            socket = socket2;
            if (socket != null) {
                try {
                    socket.close();
                } catch (Throwable unused4) {
                }
            }
            throw th;
        }
        return i4;
    }

    public static q01 E(Context context) {
        Object rq0Var;
        Object rq0Var2;
        Object rq0Var3;
        m01 m01Var;
        Context applicationContext;
        File filesDir;
        AtomicFile atomicFile = (context == null || (applicationContext = context.getApplicationContext()) == null || (filesDir = applicationContext.getFilesDir()) == null) ? null : new AtomicFile(new File(filesDir, "tor_bridges.json"));
        au auVar = au.d;
        if (atomicFile == null) {
            return new q01(auVar, 0L, "", "");
        }
        try {
            File baseFile = atomicFile.getBaseFile();
            baseFile.getClass();
            rq0Var = rv.i0(baseFile, rd.a);
        } catch (Throwable th) {
            rq0Var = new rq0(th);
        }
        if (rq0Var instanceof rq0) {
            rq0Var = null;
        }
        String str = (String) rq0Var;
        if (str == null || pw0.s0(str)) {
            File file = new File(atomicFile.getBaseFile().getPath() + ".bak");
            try {
                if (!file.exists()) {
                    file = null;
                }
                rq0Var2 = file != null ? rv.i0(file, rd.a) : null;
            } catch (Throwable th2) {
                rq0Var2 = new rq0(th2);
            }
            if (rq0Var2 instanceof rq0) {
                rq0Var2 = null;
            }
            str = (String) rq0Var2;
        }
        if (str == null) {
            return new q01(auVar, 0L, "", "");
        }
        try {
            rq0Var3 = new JSONObject(str);
        } catch (Throwable th3) {
            rq0Var3 = new rq0(th3);
        }
        if (rq0Var3 instanceof rq0) {
            rq0Var3 = null;
        }
        JSONObject jSONObject = (JSONObject) rq0Var3;
        if (jSONObject == null) {
            return new q01(auVar, 0L, "", "");
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("bridges");
        w60 w60VarG = sn0.g();
        int length = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0;
        for (int i2 = 0; i2 < length; i2++) {
            jSONArrayOptJSONArray.getClass();
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
            if (jSONObjectOptJSONObject != null) {
                List list = m01.f;
                String strOptString = jSONObjectOptJSONObject.optString("line");
                strOptString.getClass();
                String str2 = !pw0.s0(strOptString) ? strOptString : null;
                if (str2 == null) {
                    m01Var = null;
                } else {
                    String strOptString2 = jSONObjectOptJSONObject.optString("transport");
                    if (pw0.s0(strOptString2)) {
                        strOptString2 = "vanilla";
                    }
                    String strOptString3 = jSONObjectOptJSONObject.optString("endpoint");
                    strOptString3.getClass();
                    String strOptString4 = jSONObjectOptJSONObject.optString("fingerprint");
                    strOptString4.getClass();
                    String strOptString5 = jSONObjectOptJSONObject.optString("url");
                    strOptString5.getClass();
                    m01Var = new m01(strOptString2, str2, strOptString3, strOptString4, strOptString5);
                }
                if (m01Var != null) {
                    w60VarG.add(m01Var);
                }
            }
        }
        w60 w60VarD = sn0.d(w60VarG);
        long jOptLong = jSONObject.optLong("updated_at", 0L);
        String strOptString6 = jSONObject.optString("source");
        strOptString6.getClass();
        String strOptString7 = jSONObject.optString("last_error");
        strOptString7.getClass();
        return new q01(w60VarD, jOptLong, strOptString6, strOptString7);
    }

    public static byte[] F(InputStream inputStream, int i2) throws IOException {
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            int i4 = inputStream.read(bArr, i3, i2 - i3);
            if (i4 < 0) {
                s7.q(c40.k("Not enough bytes to read: ", i2));
                return null;
            }
            i3 += i4;
        }
        return bArr;
    }

    public static List G(Resources resources, int i2) {
        if (i2 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i2);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (sw.a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i3 = 0; i3 < typedArrayObtainTypedArray.length(); i3++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i3, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i2);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    public static byte[] H(FileInputStream fileInputStream, int i2, int i3) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i3];
            byte[] bArr2 = new byte[2048];
            int i4 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i4 < i2) {
                int i5 = fileInputStream.read(bArr2);
                if (i5 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i2 + " bytes");
                }
                inflater.setInput(bArr2, 0, i5);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i3 - iInflate);
                    i4 += i5;
                } catch (DataFormatException e2) {
                    throw new IllegalStateException(e2.getMessage());
                }
            }
            if (i4 == i2) {
                if (inflater.finished()) {
                    return bArr;
                }
                throw new IllegalStateException("Inflater did not finish");
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i2 + " actual=" + i4);
        } finally {
            inflater.end();
        }
    }

    public static long I(InputStream inputStream, int i2) {
        byte[] bArrF = F(inputStream, i2);
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j2 += (bArrF[i3] & 255) << (i3 * 8);
        }
        return j2;
    }

    public static TypedValue J(Context context, int i2) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i2, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static boolean K(Context context, int i2, boolean z) {
        TypedValue typedValueJ = J(context, i2);
        return (typedValueJ == null || typedValueJ.type != 18) ? z : typedValueJ.data != 0;
    }

    public static TypedValue L(int i2, Context context, String str) {
        TypedValue typedValueJ = J(context, i2);
        if (typedValueJ != null) {
            return typedValueJ;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i2)));
    }

    public static void N(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i2 = 1;
        while (i2 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i2++;
            } else if (next == 3) {
                i2--;
            }
        }
    }

    public static nz0 P(String str, ry ryVar) {
        nz0 nz0Var = new nz0(ryVar);
        nz0Var.setDaemon(true);
        nz0Var.setName(str);
        nz0Var.start();
        return nz0Var;
    }

    public static void Q(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
        a40.E(classCastException, z11.class.getName());
        throw classCastException;
    }

    public static final void R(Object obj) {
        if (obj instanceof rq0) {
            throw ((rq0) obj).d;
        }
    }

    public static final Object[] S(Collection collection) {
        int size = collection.size();
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                Object[] objArrCopyOf = new Object[size];
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    objArrCopyOf[i2] = it.next();
                    if (i3 >= objArrCopyOf.length) {
                        if (!it.hasNext()) {
                            return objArrCopyOf;
                        }
                        int i4 = ((i3 * 3) + 1) >>> 1;
                        if (i4 <= i3) {
                            i4 = 2147483645;
                            if (i3 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i4);
                    } else if (!it.hasNext()) {
                        return Arrays.copyOf(objArrCopyOf, i3);
                    }
                    i2 = i3;
                }
            }
        }
        return a;
    }

    public static final Object[] T(Collection collection, Object[] objArr) throws NegativeArraySizeException {
        Object[] objArrCopyOf;
        int size = collection.size();
        int i2 = 0;
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                if (size <= objArr.length) {
                    objArrCopyOf = objArr;
                } else {
                    Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    objNewInstance.getClass();
                    objArrCopyOf = (Object[]) objNewInstance;
                }
                while (true) {
                    int i3 = i2 + 1;
                    objArrCopyOf[i2] = it.next();
                    if (i3 >= objArrCopyOf.length) {
                        if (!it.hasNext()) {
                            return objArrCopyOf;
                        }
                        int i4 = ((i3 * 3) + 1) >>> 1;
                        if (i4 <= i3) {
                            i4 = 2147483645;
                            if (i3 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i4);
                    } else if (!it.hasNext()) {
                        if (objArrCopyOf != objArr) {
                            return Arrays.copyOf(objArrCopyOf, i3);
                        }
                        objArr[i3] = null;
                        return objArr;
                    }
                    i2 = i3;
                }
            } else if (objArr.length > 0) {
                objArr[0] = null;
            }
        } else if (objArr.length > 0) {
            objArr[0] = null;
            return objArr;
        }
        return objArr;
    }

    public static boolean U(Context context, q01 q01Var) throws JSONException {
        Context applicationContext;
        File filesDir;
        FileOutputStream fileOutputStreamStartWrite = null;
        AtomicFile atomicFile = (context == null || (applicationContext = context.getApplicationContext()) == null || (filesDir = applicationContext.getFilesDir()) == null) ? null : new AtomicFile(new File(filesDir, "tor_bridges.json"));
        boolean z = false;
        if (atomicFile == null) {
            return false;
        }
        JSONObject jSONObjectPut = new JSONObject().put("version", 1).put("updated_at", q01Var.b).put("source", q01Var.c).put("last_error", q01Var.d);
        JSONArray jSONArray = new JSONArray();
        for (m01 m01Var : q01Var.a) {
            m01Var.getClass();
            JSONObject jSONObjectPut2 = new JSONObject().put("transport", m01Var.a).put("line", m01Var.b).put("endpoint", m01Var.c).put("fingerprint", m01Var.d).put("url", m01Var.e);
            jSONObjectPut2.getClass();
            jSONArray.put(jSONObjectPut2);
        }
        JSONObject jSONObjectPut3 = jSONObjectPut.put("bridges", jSONArray);
        synchronized (e) {
            try {
                fileOutputStreamStartWrite = atomicFile.startWrite();
                String string = jSONObjectPut3.toString();
                string.getClass();
                byte[] bytes = string.getBytes(rd.a);
                bytes.getClass();
                fileOutputStreamStartWrite.write(bytes);
                atomicFile.finishWrite(fileOutputStreamStartWrite);
                z = true;
            } catch (Exception e2) {
                if (fileOutputStreamStartWrite != null) {
                    try {
                        atomicFile.failWrite(fileOutputStreamStartWrite);
                    } catch (Throwable unused) {
                    }
                }
                z80 z80Var = z80.a;
                z80.c("Tor: список мостов не записался — " + e2.getMessage());
            }
        }
        return z;
    }

    public static void V(ByteArrayOutputStream byteArrayOutputStream, long j2, int i2) {
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i3] = (byte) ((j2 >> (i3 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void W(ByteArrayOutputStream byteArrayOutputStream, int i2) {
        V(byteArrayOutputStream, i2, 2);
    }

    public static void a(StringBuilder sb, Object obj, cz czVar) {
        if (czVar != null) {
            sb.append((CharSequence) czVar.h(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) obj.toString());
        }
    }

    public static void c(int i2, Object obj) {
        if (obj != null) {
            if (obj instanceof nz) {
                if ((obj instanceof oz ? ((oz) obj).d() : obj instanceof ry ? 0 : obj instanceof cz ? 1 : obj instanceof gz ? 2 : obj instanceof hz ? 3 : obj instanceof iz ? 4 : obj instanceof ca1 ? 6 : -1) == i2) {
                    return;
                }
            }
            Q(obj, "kotlin.jvm.functions.Function" + i2);
            throw null;
        }
    }

    public static byte[] d() {
        List listB0 = pw0.B0("www.google.com", new char[]{'.'}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB0) {
            if (!pw0.s0((String) obj)) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int length = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            length += ((String) obj2).length() + 1;
        }
        byte[] bArr = new byte[length + 17];
        int iD = on0.d.d(0, 65535);
        bArr[0] = (byte) ((iD >> 8) & 255);
        bArr[1] = (byte) (iD & 255);
        bArr[2] = 1;
        bArr[3] = 0;
        bArr[4] = 0;
        bArr[5] = 1;
        int size2 = arrayList.size();
        int length2 = 12;
        int i3 = 0;
        while (i3 < size2) {
            int i4 = i3 + 1;
            String str = (String) arrayList.get(i3);
            int i5 = length2 + 1;
            bArr[length2] = (byte) str.length();
            byte[] bytes = str.getBytes(rd.b);
            bytes.getClass();
            o8.O(bytes, bArr, i5, 0, 0, 12);
            length2 = str.length() + i5;
            i3 = i4;
        }
        bArr[length2] = 0;
        bArr[length2 + 1] = 0;
        bArr[length2 + 2] = 1;
        bArr[length2 + 3] = 0;
        bArr[length2 + 4] = 1;
        return bArr;
    }

    public static void e(tj tjVar, r60 r60Var, sj sjVar) {
        sjVar.o = -1;
        pi piVar = sjVar.M;
        int[] iArr = sjVar.p0;
        pi piVar2 = sjVar.L;
        pi piVar3 = sjVar.J;
        pi piVar4 = sjVar.K;
        pi piVar5 = sjVar.I;
        sjVar.p = -1;
        int[] iArr2 = tjVar.p0;
        if (iArr2[0] != 2 && iArr[0] == 4) {
            int i2 = piVar5.g;
            int iQ = tjVar.q() - piVar4.g;
            piVar5.i = r60Var.k(piVar5);
            piVar4.i = r60Var.k(piVar4);
            r60Var.d(piVar5.i, i2);
            r60Var.d(piVar4.i, iQ);
            sjVar.o = 2;
            sjVar.Y = i2;
            int i3 = iQ - i2;
            sjVar.U = i3;
            int i4 = sjVar.b0;
            if (i3 < i4) {
                sjVar.U = i4;
            }
        }
        if (iArr2[1] == 2 || iArr[1] != 4) {
            return;
        }
        int i5 = piVar3.g;
        int iK = tjVar.k() - piVar2.g;
        piVar3.i = r60Var.k(piVar3);
        piVar2.i = r60Var.k(piVar2);
        r60Var.d(piVar3.i, i5);
        r60Var.d(piVar2.i, iK);
        if (sjVar.a0 > 0 || sjVar.g0 == 8) {
            mv0 mv0VarK = r60Var.k(piVar);
            piVar.i = mv0VarK;
            r60Var.d(mv0VarK, sjVar.a0 + i5);
        }
        sjVar.p = 2;
        sjVar.Z = i5;
        int i6 = iK - i5;
        sjVar.V = i6;
        int i7 = sjVar.c0;
        if (i6 < i7) {
            sjVar.V = i7;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [zg] */
    public static zg g(final cz... czVarArr) {
        if (czVarArr.length > 0) {
            return new Comparator() { // from class: zg
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    for (cz czVar : czVarArr) {
                        int iH = z11.h((Comparable) czVar.h(obj), (Comparable) czVar.h(obj2));
                        if (iH != 0) {
                            return iH;
                        }
                    }
                    return 0;
                }
            };
        }
        s7.h("Failed requirement.");
        return null;
    }

    public static int h(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static byte[] i(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    public static final rq0 j(Throwable th) {
        th.getClass();
        return new rq0(th);
    }

    public static final ba1 n(Context context, ai aiVar) throws Resources.NotFoundException, ClassNotFoundException {
        uq0 uq0Var;
        boolean zContainsKey;
        boolean z;
        context.getClass();
        vx0 vx0Var = new vx0(aiVar.c);
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        js0 js0Var = (js0) vx0Var.e;
        js0Var.getClass();
        gq gqVar = aiVar.d;
        boolean z2 = context.getResources().getBoolean(R.bool.workmanager_test_configuration);
        gqVar.getClass();
        if (z2) {
            uq0Var = new uq0(applicationContext, null);
            uq0Var.i = true;
        } else {
            if (pw0.s0("androidx.work.workdb")) {
                s7.h("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
                return null;
            }
            uq0 uq0Var2 = new uq0(applicationContext, "androidx.work.workdb");
            uq0Var2.h = new ls(applicationContext);
            uq0Var = uq0Var2;
        }
        uq0Var.f = js0Var;
        me meVar = new me(gqVar);
        ArrayList arrayList = uq0Var.c;
        arrayList.add(meVar);
        uq0Var.a(uc0.h);
        uq0Var.a(new vp0(applicationContext, 2, 3));
        uq0Var.a(uc0.i);
        uq0Var.a(uc0.j);
        uq0Var.a(new vp0(applicationContext, 5, 6));
        uq0Var.a(uc0.k);
        uq0Var.a(uc0.l);
        uq0Var.a(uc0.m);
        uq0Var.a(new vp0(applicationContext));
        int i2 = 10;
        uq0Var.a(new vp0(applicationContext, 10, 11));
        uq0Var.a(uc0.d);
        uq0Var.a(uc0.e);
        uq0Var.a(uc0.f);
        uq0Var.a(uc0.g);
        uq0Var.a(new vp0(applicationContext, 21, 22));
        uq0Var.k = false;
        uq0Var.l = true;
        Executor executor = uq0Var.f;
        if (executor == null && uq0Var.g == null) {
            u7 u7Var = v7.p;
            uq0Var.g = u7Var;
            uq0Var.f = u7Var;
        } else if (executor != null && uq0Var.g == null) {
            uq0Var.g = executor;
        } else if (executor == null) {
            uq0Var.f = uq0Var.g;
        }
        HashSet hashSet = uq0Var.p;
        LinkedHashSet linkedHashSet = uq0Var.o;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (linkedHashSet.contains(Integer.valueOf(iIntValue))) {
                    s7.c(c40.k("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: ", iIntValue));
                    return null;
                }
            }
        }
        ix0 gqVar2 = uq0Var.h;
        if (gqVar2 == null) {
            gqVar2 = new gq(i2);
        }
        ix0 ix0Var = gqVar2;
        if (uq0Var.m > 0) {
            if (uq0Var.b != null) {
                s7.h("Required value was null.");
                return null;
            }
            s7.h("Cannot create auto-closing database for an in-memory database.");
            return null;
        }
        boolean z3 = uq0Var.i;
        int i3 = uq0Var.j;
        if (i3 == 0) {
            throw null;
        }
        Context context2 = uq0Var.a;
        if (i3 == 1) {
            Object systemService = context2.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            i3 = (activityManager == null || activityManager.isLowRamDevice()) ? 2 : 3;
        }
        Executor executor2 = uq0Var.f;
        if (executor2 == null) {
            s7.h("Required value was null.");
            return null;
        }
        Executor executor3 = uq0Var.g;
        if (executor3 == null) {
            s7.h("Required value was null.");
            return null;
        }
        boolean z4 = uq0Var.k;
        boolean z5 = uq0Var.l;
        String str = uq0Var.b;
        int i4 = i3;
        om omVar = uq0Var.n;
        ArrayList arrayList2 = uq0Var.d;
        ArrayList arrayList3 = uq0Var.e;
        boolean z6 = false;
        sm smVar = new sm(context2, str, ix0Var, omVar, arrayList, z3, i4, executor2, executor3, z4, z5, linkedHashSet, arrayList2, arrayList3);
        Package r8 = WorkDatabase.class.getPackage();
        r8.getClass();
        String name = r8.getName();
        String canonicalName = WorkDatabase.class.getCanonicalName();
        canonicalName.getClass();
        name.getClass();
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
        }
        String strReplace = canonicalName.replace('.', '_');
        strReplace.getClass();
        String strConcat = strReplace.concat("_Impl");
        try {
            Class<?> cls = Class.forName(name.length() == 0 ? strConcat : name + '.' + strConcat, true, WorkDatabase.class.getClassLoader());
            cls.getClass();
            WorkDatabase workDatabase = (WorkDatabase) cls.getDeclaredConstructor(null).newInstance(null);
            f40 f40Var = workDatabase.d;
            LinkedHashMap linkedHashMap = workDatabase.g;
            workDatabase.c = workDatabase.e(smVar);
            Set setI = workDatabase.i();
            BitSet bitSet = new BitSet();
            Iterator it2 = setI.iterator();
            while (true) {
                int i5 = -1;
                if (!it2.hasNext()) {
                    boolean z7 = z6;
                    int size = arrayList3.size() - 1;
                    if (size >= 0) {
                        while (true) {
                            int i6 = size - 1;
                            if (!bitSet.get(size)) {
                                s7.h("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                                return null;
                            }
                            if (i6 < 0) {
                                break;
                            }
                            size = i6;
                        }
                    }
                    for (tc0 tc0Var : workDatabase.g(linkedHashMap)) {
                        int i7 = tc0Var.a;
                        int i8 = tc0Var.b;
                        LinkedHashMap linkedHashMap2 = omVar.a;
                        if (linkedHashMap2.containsKey(Integer.valueOf(i7))) {
                            Map map = (Map) linkedHashMap2.get(Integer.valueOf(i7));
                            if (map == null) {
                                map = bu.d;
                            }
                            zContainsKey = map.containsKey(Integer.valueOf(i8));
                        } else {
                            zContainsKey = z7 ? 1 : 0;
                        }
                        if (!zContainsKey) {
                            omVar.a(tc0Var);
                        }
                    }
                    workDatabase.h().setWriteAheadLoggingEnabled(smVar.g == 3 ? true : z7 ? 1 : 0);
                    workDatabase.f = smVar.e;
                    workDatabase.b = smVar.h;
                    new js0(smVar.i, 1);
                    workDatabase.e = smVar.f;
                    Map mapJ = workDatabase.j();
                    BitSet bitSet2 = new BitSet();
                    for (Map.Entry entry : mapJ.entrySet()) {
                        Class cls2 = (Class) entry.getKey();
                        for (Class cls3 : (List) entry.getValue()) {
                            int size2 = arrayList2.size() - 1;
                            if (size2 >= 0) {
                                while (true) {
                                    int i9 = size2 - 1;
                                    if (cls3.isAssignableFrom(arrayList2.get(size2).getClass())) {
                                        bitSet2.set(size2);
                                        break;
                                    }
                                    if (i9 < 0) {
                                        break;
                                    }
                                    size2 = i9;
                                }
                                size2 = -1;
                            } else {
                                size2 = -1;
                            }
                            if (!(size2 >= 0 ? true : z7 ? 1 : 0)) {
                                StringBuilder sb = new StringBuilder("A required type converter (");
                                sb.append(cls3);
                                String canonicalName2 = cls2.getCanonicalName();
                                sb.append(") for ");
                                sb.append(canonicalName2);
                                sb.append(" is missing in the database configuration.");
                                throw new IllegalArgumentException(sb.toString().toString());
                            }
                            workDatabase.k.put(cls3, arrayList2.get(size2));
                        }
                    }
                    int size3 = arrayList2.size() - 1;
                    if (size3 >= 0) {
                        while (true) {
                            int i10 = size3 - 1;
                            if (!bitSet2.get(size3)) {
                                throw new IllegalArgumentException("Unexpected type converter " + arrayList2.get(size3) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                            }
                            if (i10 < 0) {
                                break;
                            }
                            size3 = i10;
                        }
                    }
                    Context applicationContext2 = context.getApplicationContext();
                    applicationContext2.getClass();
                    yh yhVar = new yh(applicationContext2, vx0Var);
                    kl0 kl0Var = new kl0(context.getApplicationContext(), aiVar, vx0Var, workDatabase);
                    String str2 = wr0.a;
                    yx0 yx0Var = new yx0(context, workDatabase, aiVar);
                    og0.a(context, SystemJobService.class, true);
                    sb.g().c(wr0.a, "Created SystemJobScheduler and enabled SystemJobService");
                    e00 e00Var = new e00(context, aiVar, yhVar, kl0Var, new mo(kl0Var, vx0Var), vx0Var);
                    ur0[] ur0VarArr = new ur0[2];
                    ur0VarArr[z7 ? 1 : 0] = yx0Var;
                    ur0VarArr[1] = e00Var;
                    return new ba1(context.getApplicationContext(), aiVar, vx0Var, workDatabase, jg.c0(ur0VarArr), kl0Var, yhVar);
                }
                Class cls4 = (Class) it2.next();
                int size4 = arrayList3.size() - 1;
                if (size4 >= 0) {
                    while (true) {
                        int i11 = size4 - 1;
                        z = z6;
                        if (cls4.isAssignableFrom(arrayList3.get(size4).getClass())) {
                            bitSet.set(size4);
                            i5 = size4;
                            break;
                        }
                        if (i11 < 0) {
                            break;
                        }
                        size4 = i11;
                        z6 = z;
                    }
                } else {
                    z = z6;
                }
                if (i5 < 0) {
                    throw new IllegalArgumentException(("A required auto migration spec (" + cls4.getCanonicalName() + ") is missing in the database configuration.").toString());
                }
                linkedHashMap.put(cls4, arrayList3.get(i5));
                z6 = z;
            }
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("Cannot find implementation for " + WorkDatabase.class.getCanonicalName() + ". " + strConcat + " does not exist");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException("Cannot access the constructor " + WorkDatabase.class.getCanonicalName());
        } catch (InstantiationException unused3) {
            throw new RuntimeException("Failed to create an instance of " + WorkDatabase.class.getCanonicalName());
        }
    }

    public static boolean o(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : fileArrListFiles) {
            z = o(file2) && z;
        }
        return z;
    }

    public static final boolean p(int i2, int i3) {
        return (i2 & i3) == i3;
    }

    public static xw q(int i2, xw[] xwVarArr) {
        int i3 = (i2 & 1) == 0 ? 400 : 700;
        boolean z = (i2 & 2) != 0;
        xw xwVar = null;
        int i4 = Integer.MAX_VALUE;
        for (xw xwVar2 : xwVarArr) {
            int iAbs = (Math.abs(xwVar2.c - i3) * 2) + (xwVar2.d == z ? 0 : 1);
            if (xwVar == null || i4 > iAbs) {
                xwVar = xwVar2;
                i4 = iAbs;
            }
        }
        return xwVar;
    }

    public static Intent r(j4 j4Var) {
        Intent parentActivityIntent = j4Var.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        try {
            String strT = t(j4Var, j4Var.getComponentName());
            if (strT == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(j4Var, strT);
            try {
                return t(j4Var, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("NavUtils", "getParentActivityIntent: bad parentActivityName '" + strT + "' in manifest");
                return null;
            }
        } catch (PackageManager.NameNotFoundException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static Intent s(j4 j4Var, ComponentName componentName) {
        String strT = t(j4Var, componentName);
        if (strT == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strT);
        return t(j4Var, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    public static String t(Context context, ComponentName componentName) {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, Build.VERSION.SDK_INT >= 29 ? 269222528 : 787072);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    public static final void v(bl blVar, Throwable th) {
        Throwable runtimeException;
        Iterator it = gl.a.iterator();
        while (it.hasNext()) {
            try {
                ((g3) it.next()).z(th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    wa.b(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            wa.b(th, new to(blVar));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x011e A[Catch: all -> 0x014b, TRY_LEAVE, TryCatch #1 {all -> 0x014b, blocks: (B:59:0x0111, B:62:0x011e), top: B:85:0x0111, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0153 A[LOOP:3: B:54:0x00f8->B:72:0x0153, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean x(android.content.Context r16, java.util.List r17, java.lang.String r18, defpackage.cz r19, defpackage.cz r20) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z11.x(android.content.Context, java.util.List, java.lang.String, cz, cz):boolean");
    }

    public static s50 y(ry ryVar) {
        vs vsVar = vs.o;
        z21 z21Var = new z21();
        z21Var.d = ryVar;
        z21Var.e = vsVar;
        return z21Var;
    }

    public static tw z(XmlResourceParser xmlResourceParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        xmlResourceParser.require(2, null, "font-family");
        if (!xmlResourceParser.getName().equals("font-family")) {
            N(xmlResourceParser);
            return null;
        }
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), hn0.b);
        String string = typedArrayObtainAttributes.getString(0);
        String string2 = typedArrayObtainAttributes.getString(4);
        String string3 = typedArrayObtainAttributes.getString(5);
        int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
        int integer = typedArrayObtainAttributes.getInteger(2, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(3, 500);
        String string4 = typedArrayObtainAttributes.getString(6);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlResourceParser.next() != 3) {
                N(xmlResourceParser);
            }
            return new ww(new yh(string, string2, string3, G(resources, resourceId)), integer, integer2, string4);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlResourceParser.next() != 3) {
            if (xmlResourceParser.getEventType() == 2) {
                if (xmlResourceParser.getName().equals("font")) {
                    TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), hn0.c);
                    int i2 = typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(8) ? 8 : 1, 400);
                    boolean z = 1 == typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(6) ? 6 : 2, 0);
                    int i3 = typedArrayObtainAttributes2.hasValue(9) ? 9 : 3;
                    String string5 = typedArrayObtainAttributes2.getString(typedArrayObtainAttributes2.hasValue(7) ? 7 : 4);
                    int i4 = typedArrayObtainAttributes2.getInt(i3, 0);
                    int i5 = typedArrayObtainAttributes2.hasValue(5) ? 5 : 0;
                    int resourceId2 = typedArrayObtainAttributes2.getResourceId(i5, 0);
                    String string6 = typedArrayObtainAttributes2.getString(i5);
                    typedArrayObtainAttributes2.recycle();
                    while (xmlResourceParser.next() != 3) {
                        N(xmlResourceParser);
                    }
                    arrayList.add(new vw(i2, i4, resourceId2, string6, string5, z));
                } else {
                    N(xmlResourceParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new uw((vw[]) arrayList.toArray(new vw[0]));
    }

    public abstract int D(byte[] bArr, int i2, int i3);

    public void M(View view, float f2) {
        if (i) {
            try {
                v51.b(view, f2);
                return;
            } catch (NoSuchMethodError unused) {
                i = false;
            }
        }
        view.setAlpha(f2);
    }

    public abstract int O();

    public abstract int b();

    public abstract List f(String str, List list);

    public abstract Typeface k(Context context, uw uwVar, Resources resources, int i2);

    public abstract Typeface l(Context context, xw[] xwVarArr, int i2);

    public Typeface m(Context context, Resources resources, int i2, String str, int i3) {
        File fileH = jc1.H(context);
        if (fileH == null) {
            return null;
        }
        try {
            if (jc1.n(fileH, resources, i2)) {
                return Typeface.createFromFile(fileH.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileH.delete();
        }
    }

    public float u(View view) {
        if (i) {
            try {
                return v51.a(view);
            } catch (NoSuchMethodError unused) {
                i = false;
            }
        }
        return view.getAlpha();
    }

    public abstract boolean w();
}
