package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EdgeEffect;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class z30 {
    public static final pt a;
    public static final pt b;
    public static final pt c;
    public static final pa1 d;
    public static pa1 e;
    public static final int[] f = {1559614445, 1477600026, -1560830762, 350157278, 0, 0, 0, 268435456};
    public static volatile List g;
    public static volatile List h;
    public static volatile List i;
    public static volatile List j;
    public static volatile List k;

    static {
        int i2 = 3;
        a = new pt("NO_DECISION", i2);
        b = new pt("UNDEFINED", i2);
        c = new pt("REUSABLE_CLAIMED", i2);
        Object obj = null;
        d = new pa1(obj, obj, obj, 5);
    }

    public static List D(Context context) throws IOException {
        context.getClass();
        List list = g;
        if (list != null) {
            return list;
        }
        List listN = N(context, "traffic_mask_russia.sni", true);
        g = listN;
        return listN;
    }

    public static List H(Context context) throws IOException {
        context.getClass();
        List list = i;
        if (list != null) {
            return list;
        }
        List listN = N(context, "white.sni", false);
        i = listN;
        return listN;
    }

    public static boolean M(char c2) {
        return Character.isWhitespace(c2) || Character.isSpaceChar(c2);
    }

    public static List N(Context context, String str, boolean z) throws IOException {
        List listZ;
        au auVar = au.d;
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            inputStreamOpen.getClass();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, rd.a), 8192);
            try {
                int i2 = 1;
                eq eqVar = new eq(new vv(new fq(new vv(new fq(new fq(new oi(new p8(3, bufferedReader)), new gj0(9), i2), new gj0(10), i2), true, new gj0(11)), new gj0(12), i2), true, new gj0(13)).iterator(), new gj0(5));
                if (eqVar.hasNext()) {
                    Object next = eqVar.next();
                    if (eqVar.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (eqVar.hasNext()) {
                            arrayList.add(eqVar.next());
                        }
                        listZ = arrayList;
                    } else {
                        listZ = sn0.z(next);
                    }
                } else {
                    listZ = auVar;
                }
                bufferedReader.close();
            } finally {
            }
        } catch (Exception unused) {
            listZ = auVar;
        }
        return !listZ.isEmpty() ? listZ : z ? sn0.z("ads.max.ru") : auVar;
    }

    public static t00 O(String... strArr) {
        if (strArr.length % 2 != 0) {
            s7.h("Expected alternating header names and values");
            return null;
        }
        String[] strArr2 = (String[]) strArr.clone();
        int length = strArr2.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            String str = strArr2[i3];
            if (str == null) {
                s7.h("Headers cannot be null");
                return null;
            }
            strArr2[i3] = pw0.L0(str).toString();
        }
        int iR = nf0.r(0, strArr2.length - 1, 2);
        if (iR >= 0) {
            while (true) {
                String str2 = strArr2[i2];
                String str3 = strArr2[i2 + 1];
                i(str2);
                k(str3, str2);
                if (i2 == iR) {
                    break;
                }
                i2 += 2;
            }
        }
        return new t00(strArr2);
    }

    public static float P(EdgeEffect edgeEffect, float f2, float f3) {
        if (Build.VERSION.SDK_INT >= 31) {
            return us.c(edgeEffect, f2, f3);
        }
        ts.a(edgeEffect, f2, f3);
        return f2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long U(java.lang.String r13, int r14) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z30.U(java.lang.String, int):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008f A[Catch: all -> 0x006e, DONT_GENERATE, TryCatch #2 {all -> 0x006e, blocks: (B:16:0x004a, B:18:0x0058, B:20:0x005e, B:33:0x0092, B:23:0x0070, B:25:0x007e, B:30:0x0089, B:32:0x008f, B:38:0x009f, B:41:0x00a8, B:40:0x00a5, B:28:0x0084), top: B:54:0x004a, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void X(defpackage.ok r9, java.lang.Object r10) {
        /*
            boolean r0 = r9 instanceof defpackage.tp
            if (r0 == 0) goto Lb3
            tp r9 = (defpackage.tp) r9
            fl r0 = r9.g
            pk r1 = r9.h
            java.lang.Throwable r2 = defpackage.sq0.a(r10)
            if (r2 != 0) goto L12
            r3 = r10
            goto L18
        L12:
            ch r3 = new ch
            r4 = 0
            r3.<init>(r2, r4)
        L18:
            bl r2 = r1.e()
            boolean r2 = r0.B(r2)
            r4 = 1
            if (r2 == 0) goto L2f
            r9.i = r3
            r9.f = r4
            bl r10 = r1.e()
            r0.z(r10, r9)
            return
        L2f:
            nu r0 = defpackage.kz0.a()
            long r5 = r0.f
            r7 = 4294967296(0x100000000, double:2.121995791E-314)
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 < 0) goto L46
            r9.i = r3
            r9.f = r4
            r0.D(r9)
            goto Lad
        L46:
            r0.H(r4)
            r2 = 0
            bl r4 = r1.e()     // Catch: java.lang.Throwable -> L6e
            vs r5 = defpackage.vs.h     // Catch: java.lang.Throwable -> L6e
            zk r4 = r4.l(r5)     // Catch: java.lang.Throwable -> L6e
            d50 r4 = (defpackage.d50) r4     // Catch: java.lang.Throwable -> L6e
            if (r4 == 0) goto L70
            boolean r5 = r4.H()     // Catch: java.lang.Throwable -> L6e
            if (r5 != 0) goto L70
            java.util.concurrent.CancellationException r10 = r4.y()     // Catch: java.lang.Throwable -> L6e
            r9.b(r3, r10)     // Catch: java.lang.Throwable -> L6e
            rq0 r1 = new rq0     // Catch: java.lang.Throwable -> L6e
            r1.<init>(r10)     // Catch: java.lang.Throwable -> L6e
            r9.f(r1)     // Catch: java.lang.Throwable -> L6e
            goto L92
        L6e:
            r10 = move-exception
            goto La9
        L70:
            java.lang.Object r3 = r9.j     // Catch: java.lang.Throwable -> L6e
            bl r4 = r1.e()     // Catch: java.lang.Throwable -> L6e
            java.lang.Object r3 = defpackage.nf0.R(r4, r3)     // Catch: java.lang.Throwable -> L6e
            pt r5 = defpackage.nf0.r     // Catch: java.lang.Throwable -> L6e
            if (r3 == r5) goto L83
            l21 r5 = defpackage.sn0.Y(r1, r4, r3)     // Catch: java.lang.Throwable -> L6e
            goto L84
        L83:
            r5 = r2
        L84:
            r1.f(r10)     // Catch: java.lang.Throwable -> L9c
            if (r5 == 0) goto L8f
            boolean r10 = r5.V()     // Catch: java.lang.Throwable -> L6e
            if (r10 == 0) goto L92
        L8f:
            defpackage.nf0.J(r4, r3)     // Catch: java.lang.Throwable -> L6e
        L92:
            boolean r10 = r0.K()     // Catch: java.lang.Throwable -> L6e
            if (r10 != 0) goto L92
        L98:
            r0.C()
            goto Lad
        L9c:
            r10 = move-exception
            if (r5 == 0) goto La5
            boolean r1 = r5.V()     // Catch: java.lang.Throwable -> L6e
            if (r1 == 0) goto La8
        La5:
            defpackage.nf0.J(r4, r3)     // Catch: java.lang.Throwable -> L6e
        La8:
            throw r10     // Catch: java.lang.Throwable -> L6e
        La9:
            r9.i(r10, r2)     // Catch: java.lang.Throwable -> Lae
            goto L98
        Lad:
            return
        Lae:
            r9 = move-exception
            r0.C()
            throw r9
        Lb3:
            r9.f(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z30.X(ok, java.lang.Object):void");
    }

    public static void Z(Window window, boolean z) {
        if (Build.VERSION.SDK_INT >= 30) {
            s81.a(window, z);
            return;
        }
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
    }

    public static final ra0 a(Matcher matcher, int i2, CharSequence charSequence) {
        if (matcher.find(i2)) {
            return new ra0(matcher, charSequence);
        }
        return null;
    }

    public static final void b(my0 my0Var, py0 py0Var, String str) {
        qy0.i.fine(py0Var.b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + my0Var.a);
    }

    public static byte[] b0(pm pmVar) throws IOException {
        pmVar.getClass();
        HashMap map = pmVar.a;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeShort(-21521);
                dataOutputStream.writeShort(1);
                dataOutputStream.writeInt(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    c0(dataOutputStream, (String) entry.getKey(), entry.getValue());
                }
                dataOutputStream.flush();
                if (dataOutputStream.size() > 10240) {
                    throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                dataOutputStream.close();
                byteArray.getClass();
                return byteArray;
            } finally {
            }
        } catch (IOException e2) {
            sb.g().f(rm.a, "Error in Data#toByteArray: ", e2);
            return new byte[0];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(defpackage.ml0 r4, defpackage.ry r5, defpackage.pk r6) {
        /*
            boolean r0 = r6 instanceof defpackage.ll0
            if (r0 == 0) goto L13
            r0 = r6
            ll0 r0 = (defpackage.ll0) r0
            int r1 = r0.i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.i = r1
            goto L18
        L13:
            ll0 r0 = new ll0
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.h
            int r1 = r0.i
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L33
            if (r1 != r3) goto L2d
            p50 r4 = r0.g
            r5 = r4
            ry r5 = (defpackage.ry) r5
            defpackage.z11.R(r6)     // Catch: java.lang.Throwable -> L2b
            goto L67
        L2b:
            r4 = move-exception
            goto L6d
        L2d:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.s7.q(r4)
            return r2
        L33:
            defpackage.z11.R(r6)
            bl r6 = r0.e
            r6.getClass()
            vs r1 = defpackage.vs.h
            zk r6 = r6.l(r1)
            if (r6 != r4) goto L71
            r6 = r5
            p50 r6 = (defpackage.p50) r6     // Catch: java.lang.Throwable -> L2b
            r0.g = r6     // Catch: java.lang.Throwable -> L2b
            r0.i = r3     // Catch: java.lang.Throwable -> L2b
            mc r6 = new mc     // Catch: java.lang.Throwable -> L2b
            ok r0 = defpackage.wa.k(r0)     // Catch: java.lang.Throwable -> L2b
            r6.<init>(r3, r0)     // Catch: java.lang.Throwable -> L2b
            r6.r()     // Catch: java.lang.Throwable -> L2b
            m70 r0 = new m70     // Catch: java.lang.Throwable -> L2b
            r0.<init>(r3, r6)     // Catch: java.lang.Throwable -> L2b
            r4.V(r0)     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r4 = r6.q()     // Catch: java.lang.Throwable -> L2b
            kl r6 = defpackage.kl.d
            if (r4 != r6) goto L67
            return r6
        L67:
            r5.b()
            r21 r4 = defpackage.r21.a
            return r4
        L6d:
            r5.b()
            throw r4
        L71:
            java.lang.String r4 = "awaitClose() can only be invoked from the producer context"
            defpackage.s7.q(r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z30.c(ml0, ry, pk):java.lang.Object");
    }

    public static final void c0(DataOutputStream dataOutputStream, String str, Object obj) throws IOException {
        String strI;
        int i2;
        if (obj == null) {
            dataOutputStream.writeByte(0);
        } else if (obj instanceof Boolean) {
            dataOutputStream.writeByte(1);
            dataOutputStream.writeBoolean(((Boolean) obj).booleanValue());
        } else if (obj instanceof Byte) {
            dataOutputStream.writeByte(2);
            dataOutputStream.writeByte(((Number) obj).byteValue());
        } else if (obj instanceof Integer) {
            dataOutputStream.writeByte(3);
            dataOutputStream.writeInt(((Number) obj).intValue());
        } else if (obj instanceof Long) {
            dataOutputStream.writeByte(4);
            dataOutputStream.writeLong(((Number) obj).longValue());
        } else if (obj instanceof Float) {
            dataOutputStream.writeByte(5);
            dataOutputStream.writeFloat(((Number) obj).floatValue());
        } else if (obj instanceof Double) {
            dataOutputStream.writeByte(6);
            dataOutputStream.writeDouble(((Number) obj).doubleValue());
        } else if (obj instanceof String) {
            dataOutputStream.writeByte(7);
            dataOutputStream.writeUTF((String) obj);
        } else {
            if (!(obj instanceof Object[])) {
                throw new IllegalArgumentException("Unsupported value type " + jp0.a(obj.getClass()).b());
            }
            Object[] objArr = (Object[]) obj;
            ie ieVarA = jp0.a(objArr.getClass());
            String strI2 = null;
            if (ieVarA.equals(jp0.a(Boolean[].class))) {
                i2 = 8;
            } else if (ieVarA.equals(jp0.a(Byte[].class))) {
                i2 = 9;
            } else if (ieVarA.equals(jp0.a(Integer[].class))) {
                i2 = 10;
            } else if (ieVarA.equals(jp0.a(Long[].class))) {
                i2 = 11;
            } else if (ieVarA.equals(jp0.a(Float[].class))) {
                i2 = 12;
            } else if (ieVarA.equals(jp0.a(Double[].class))) {
                i2 = 13;
            } else {
                if (!ieVarA.equals(jp0.a(String[].class))) {
                    StringBuilder sb = new StringBuilder("Unsupported value type ");
                    ie ieVarA2 = jp0.a(objArr.getClass());
                    int i3 = ie.b;
                    Class cls = ieVarA2.a;
                    cls.getClass();
                    if (!cls.isAnonymousClass() && !cls.isLocalClass()) {
                        if (cls.isArray()) {
                            Class<?> componentType = cls.getComponentType();
                            if (componentType.isPrimitive() && (strI = a40.i(componentType.getName())) != null) {
                                strI2 = strI.concat("Array");
                            }
                            if (strI2 == null) {
                                strI2 = "kotlin.Array";
                            }
                        } else {
                            strI2 = a40.i(cls.getName());
                            if (strI2 == null) {
                                strI2 = cls.getCanonicalName();
                            }
                        }
                    }
                    sb.append(strI2);
                    throw new IllegalArgumentException(sb.toString());
                }
                i2 = 14;
            }
            dataOutputStream.writeByte(i2);
            dataOutputStream.writeInt(objArr.length);
            for (Object obj2 : objArr) {
                if (i2 == 8) {
                    Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
                    dataOutputStream.writeBoolean(bool != null ? bool.booleanValue() : false);
                } else if (i2 == 9) {
                    Byte b2 = obj2 instanceof Byte ? (Byte) obj2 : null;
                    dataOutputStream.writeByte(b2 != null ? b2.byteValue() : (byte) 0);
                } else if (i2 == 10) {
                    Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
                    dataOutputStream.writeInt(num != null ? num.intValue() : 0);
                } else if (i2 == 11) {
                    Long l = obj2 instanceof Long ? (Long) obj2 : null;
                    dataOutputStream.writeLong(l != null ? l.longValue() : 0L);
                } else if (i2 == 12) {
                    Float f2 = obj2 instanceof Float ? (Float) obj2 : null;
                    dataOutputStream.writeFloat(f2 != null ? f2.floatValue() : 0.0f);
                } else if (i2 == 13) {
                    Double d2 = obj2 instanceof Double ? (Double) obj2 : null;
                    dataOutputStream.writeDouble(d2 != null ? d2.doubleValue() : 0.0d);
                } else if (i2 == 14) {
                    String str2 = obj2 instanceof String ? (String) obj2 : null;
                    if (str2 == null) {
                        str2 = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d";
                    }
                    dataOutputStream.writeUTF(str2);
                }
            }
        }
        dataOutputStream.writeUTF(str);
    }

    public static void i(String str) {
        if (str.length() <= 0) {
            s7.h("name is empty");
            return;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if ('!' > cCharAt || cCharAt >= 127) {
                s7.c(j31.h("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i2), str));
                return;
            }
        }
    }

    public static void j(int i2) {
        if (2 > i2 || i2 >= 37) {
            throw new IllegalArgumentException("radix " + i2 + " was not in valid range " + new w30(2, 36, 1));
        }
    }

    public static void k(String str, String str2) {
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                s7.c(j31.h("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i2), str2).concat(j31.p(str2) ? "" : ": ".concat(str)));
                return;
            }
        }
    }

    public static byte[] n(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return (byte[]) bArr.clone();
    }

    public static int o(int i2, int i3, String str, boolean z) {
        while (i2 < i3) {
            char cCharAt = str.charAt(i2);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (!z)) {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    public static final boolean p(char c2, char c3, boolean z) {
        if (c2 == c3) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c2);
        char upperCase2 = Character.toUpperCase(c3);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static final String q(long j2) {
        String str;
        if (j2 <= -999500000) {
            str = ((j2 - 500000000) / 1000000000) + " s ";
        } else if (j2 <= -999500) {
            str = ((j2 - 500000) / 1000000) + " ms";
        } else if (j2 <= 0) {
            str = ((j2 - 500) / 1000) + " µs";
        } else if (j2 < 999500) {
            str = ((j2 + 500) / 1000) + " µs";
        } else if (j2 < 999500000) {
            str = ((j2 + 500000) / 1000000) + " ms";
        } else {
            str = ((j2 + 500000000) / 1000000000) + " s ";
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{str}, 1));
    }

    public static final void r(DataInputStream dataInputStream) throws IOException {
        short s = dataInputStream.readShort();
        if (s != -21521) {
            xy0.a(c40.k("Magic number doesn't match: ", s));
            return;
        }
        short s2 = dataInputStream.readShort();
        if (s2 == 1) {
            return;
        }
        xy0.a(c40.k("Unsupported version number: ", s2));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.Serializable, java.lang.Double[]] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Serializable, java.lang.Float[]] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Serializable, java.lang.Long[]] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.Serializable, java.lang.Integer[]] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Serializable, java.lang.Byte[]] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Serializable, java.lang.Boolean[]] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.io.Serializable, java.lang.String[]] */
    public static final Serializable s(DataInputStream dataInputStream, byte b2) throws IOException {
        if (b2 == 0) {
            return null;
        }
        if (b2 == 1) {
            return Boolean.valueOf(dataInputStream.readBoolean());
        }
        if (b2 == 2) {
            return Byte.valueOf(dataInputStream.readByte());
        }
        if (b2 == 3) {
            return Integer.valueOf(dataInputStream.readInt());
        }
        if (b2 == 4) {
            return Long.valueOf(dataInputStream.readLong());
        }
        if (b2 == 5) {
            return Float.valueOf(dataInputStream.readFloat());
        }
        if (b2 == 6) {
            return Double.valueOf(dataInputStream.readDouble());
        }
        if (b2 == 7) {
            return dataInputStream.readUTF();
        }
        int i2 = 0;
        if (b2 == 8) {
            int i3 = dataInputStream.readInt();
            ?? r0 = new Boolean[i3];
            while (i2 < i3) {
                r0[i2] = Boolean.valueOf(dataInputStream.readBoolean());
                i2++;
            }
            return r0;
        }
        if (b2 == 9) {
            int i4 = dataInputStream.readInt();
            ?? r02 = new Byte[i4];
            while (i2 < i4) {
                r02[i2] = Byte.valueOf(dataInputStream.readByte());
                i2++;
            }
            return r02;
        }
        if (b2 == 10) {
            int i5 = dataInputStream.readInt();
            ?? r03 = new Integer[i5];
            while (i2 < i5) {
                r03[i2] = Integer.valueOf(dataInputStream.readInt());
                i2++;
            }
            return r03;
        }
        if (b2 == 11) {
            int i6 = dataInputStream.readInt();
            ?? r04 = new Long[i6];
            while (i2 < i6) {
                r04[i2] = Long.valueOf(dataInputStream.readLong());
                i2++;
            }
            return r04;
        }
        if (b2 == 12) {
            int i7 = dataInputStream.readInt();
            ?? r05 = new Float[i7];
            while (i2 < i7) {
                r05[i2] = Float.valueOf(dataInputStream.readFloat());
                i2++;
            }
            return r05;
        }
        if (b2 == 13) {
            int i8 = dataInputStream.readInt();
            ?? r06 = new Double[i8];
            while (i2 < i8) {
                r06[i2] = Double.valueOf(dataInputStream.readDouble());
                i2++;
            }
            return r06;
        }
        if (b2 != 14) {
            s7.q(c40.k("Unsupported type ", b2));
            return null;
        }
        int i9 = dataInputStream.readInt();
        ?? r1 = new String[i9];
        while (i2 < i9) {
            String utf = dataInputStream.readUTF();
            if (a40.a(utf, "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d")) {
                utf = null;
            }
            r1[i2] = utf;
            i2++;
        }
        return r1;
    }

    public static pb0 t(String str) {
        str.getClass();
        Matcher matcher = pb0.c.matcher(str);
        if (!matcher.lookingAt()) {
            s7.p(str, "No subtype found for: \"");
            return null;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        Locale locale = Locale.US;
        locale.getClass();
        strGroup.toLowerCase(locale).getClass();
        String strGroup2 = matcher.group(2);
        strGroup2.getClass();
        strGroup2.toLowerCase(locale).getClass();
        ArrayList arrayList = new ArrayList();
        Matcher matcher2 = pb0.d.matcher(str);
        int iEnd = matcher.end();
        while (iEnd < str.length()) {
            matcher2.region(iEnd, str.length());
            if (!matcher2.lookingAt()) {
                throw new IllegalArgumentException(("Parameter is not formatted correctly: \"" + str.substring(iEnd) + "\" for: \"" + str + '\"').toString());
            }
            String strGroup3 = matcher2.group(1);
            if (strGroup3 == null) {
                iEnd = matcher2.end();
            } else {
                String strGroup4 = matcher2.group(2);
                if (strGroup4 == null) {
                    strGroup4 = matcher2.group(3);
                } else if (xw0.j0(strGroup4, "'", false) && xw0.c0(strGroup4, "'", false) && strGroup4.length() > 2) {
                    strGroup4 = strGroup4.substring(1, strGroup4.length() - 1);
                }
                arrayList.add(strGroup3);
                arrayList.add(strGroup4);
                iEnd = matcher2.end();
            }
        }
        return new pb0(str, (String[]) arrayList.toArray(new String[0]));
    }

    public static float u(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return us.b(edgeEffect);
        }
        return 0.0f;
    }

    public static ec w(cc ccVar) {
        bc bcVar = new bc();
        bcVar.c = new xp0();
        ec ecVar = new ec(bcVar);
        bcVar.b = ecVar;
        bcVar.a = ccVar.getClass();
        try {
            Object objA = ccVar.a(bcVar);
            if (objA == null) {
                return ecVar;
            }
            bcVar.a = objA;
            return ecVar;
        } catch (Exception e2) {
            ecVar.e.i(e2);
            return ecVar;
        }
    }

    public static List x(Context context) throws IOException {
        context.getClass();
        List list = h;
        if (list != null) {
            return list;
        }
        List listN = N(context, "traffic_mask_global.sni", true);
        h = listN;
        return listN;
    }

    public abstract int A();

    public abstract int B(View view);

    public abstract int C(CoordinatorLayout coordinatorLayout);

    public abstract int E();

    public int F(View view) {
        return 0;
    }

    public int G() {
        return 0;
    }

    public abstract boolean J(float f2);

    public abstract boolean K(View view);

    public abstract boolean L(float f2, float f3);

    public abstract void R(int i2);

    public abstract void S(View view, int i2, int i3);

    public abstract void T(View view, float f2, float f3);

    public abstract void V(f0 f0Var, f0 f0Var2);

    public abstract void W(f0 f0Var, Thread thread);

    public abstract boolean a0(View view, float f2);

    public abstract int d(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract boolean d0(View view, int i2);

    public abstract float e(int i2);

    public abstract void e0(ViewGroup.MarginLayoutParams marginLayoutParams, int i2, int i3);

    public abstract boolean f(g0 g0Var, c0 c0Var, c0 c0Var2);

    public abstract boolean g(g0 g0Var, Object obj, Object obj2);

    public abstract boolean h(g0 g0Var, f0 f0Var, f0 f0Var2);

    public abstract int l(View view, int i2);

    public abstract int m(View view, int i2);

    public abstract int v();

    public abstract int y();

    public abstract int z();

    public void Q(View view, int i2) {
    }
}
