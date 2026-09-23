package defpackage;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class c {
    public static final pt g;
    public static final pt h;
    public static final pt i;
    public static final pt j;
    public static final pt k;
    public static final char[] d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final int[] e = new int[0];
    public static final Object[] f = new Object[0];
    public static final wt l = new wt(false);
    public static final wt m = new wt(true);
    public static final byte[] n = {48, 49, 53, 0};
    public static final byte[] o = {48, 49, 48, 0};
    public static final byte[] p = {48, 48, 57, 0};
    public static final byte[] q = {48, 48, 53, 0};
    public static final byte[] r = {48, 48, 49, 0};
    public static final byte[] s = {48, 48, 49, 0};
    public static final byte[] t = {48, 48, 50, 0};

    static {
        int i2 = 3;
        g = new pt("COMPLETING_ALREADY", i2);
        h = new pt("COMPLETING_WAITING_CHILDREN", i2);
        i = new pt("COMPLETING_RETRY", i2);
        j = new pt("TOO_LATE_TO_CANCEL", i2);
        k = new pt("SEALED", i2);
    }

    public static final boolean A(Object obj) {
        return obj == jc1.a;
    }

    public static boolean B(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    public static cw0 C(jl jlVar, bl blVar, int i2, gz gzVar, int i3) {
        if ((i3 & 1) != 0) {
            blVar = yt.d;
        }
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        bl blVarK = sn0.k(jlVar.b(), blVar, true);
        pn pnVar = xp.a;
        if (blVarK != pnVar && blVarK.l(vs.d) == null) {
            blVarK = blVarK.j(pnVar);
        }
        if (i2 == 0) {
            throw null;
        }
        cw0 t50Var = i2 == 2 ? new t50(blVarK, gzVar) : new cw0(blVarK, true);
        t50Var.U(i2, t50Var, gzVar);
        return t50Var;
    }

    public static Typeface D(Configuration configuration, Typeface typeface) {
        if (Build.VERSION.SDK_INT < 31 || configuration.fontWeightAdjustment == Integer.MAX_VALUE || configuration.fontWeightAdjustment == 0 || typeface == null) {
            return null;
        }
        return Typeface.create(typeface, ym.j(configuration.fontWeightAdjustment + typeface.getWeight(), 1, 1000), typeface.isItalic());
    }

    public static final int E(int i2) {
        if (i2 == 0) {
            throw null;
        }
        int iU = gg0.u(i2);
        if (iU == 0) {
            return 0;
        }
        int i3 = 1;
        if (iU != 1) {
            i3 = 2;
            if (iU != 2) {
                i3 = 3;
                if (iU != 3) {
                    i3 = 4;
                    if (iU != 4) {
                        if (Build.VERSION.SDK_INT >= 30 && i2 == 6) {
                            return 5;
                        }
                        throw new IllegalArgumentException("Could not convert " + c40.t(i2) + " to int");
                    }
                }
            }
        }
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String F(java.lang.String r2, java.lang.String r3) {
        /*
            r2.getClass()
            r3.getClass()
            java.lang.String r0 = "(?im)^(Jc|Jmin|Jmax|S[1-4]|H[1-4]|I[1-5])\\s*="
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            r0.getClass()
            java.util.regex.Matcher r0 = r0.matcher(r2)
            boolean r0 = r0.find()
            if (r0 != 0) goto L1a
            return r3
        L1a:
            java.lang.String r3 = "(?im)^I[1-5]\\s*="
            java.util.regex.Pattern r3 = java.util.regex.Pattern.compile(r3)
            r3.getClass()
            java.util.regex.Matcher r3 = r3.matcher(r2)
            boolean r3 = r3.find()
            java.lang.String r0 = "(?im)^S[1-4]\\s*="
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            r0.getClass()
            java.util.regex.Matcher r0 = r0.matcher(r2)
            boolean r0 = r0.find()
            r1 = 0
            if (r0 != 0) goto L68
            java.lang.String r0 = "(?im)^H[1-4]\\s*="
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            r0.getClass()
            java.util.regex.Matcher r0 = r0.matcher(r2)
            boolean r0 = r0.find()
            if (r0 != 0) goto L68
            java.lang.String r0 = "(?im)^J(c|min|max)\\s*="
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            r0.getClass()
            java.util.regex.Matcher r0 = r0.matcher(r2)
            boolean r0 = r0.find()
            if (r0 == 0) goto L66
            goto L68
        L66:
            r0 = r1
            goto L69
        L68:
            r0 = 1
        L69:
            if (r3 != 0) goto L88
            if (r0 == 0) goto L6e
            goto L88
        L6e:
            java.util.Locale r3 = java.util.Locale.US
            r3.getClass()
            java.lang.String r2 = r2.toLowerCase(r3)
            r2.getClass()
            java.lang.String r3 = "engage.cloudflareclient.com"
            boolean r2 = defpackage.pw0.l0(r2, r3, r1)
            if (r2 == 0) goto L85
            java.lang.String r2 = "warp-awg-lite"
            return r2
        L85:
            java.lang.String r2 = "warp-awg"
            return r2
        L88:
            java.lang.String r2 = "warp-awg-exact"
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c.F(java.lang.String, java.lang.String):java.lang.String");
    }

    public static void G(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    public static List J(String str, List list) {
        list.getClass();
        String string = pw0.L0(str).toString();
        Locale locale = Locale.US;
        String strN = c40.n(locale, string, locale);
        if (strN.length() != 2) {
            strN = null;
        }
        if (strN != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                String string2 = pw0.L0(((mm0) obj).b).toString();
                Locale locale2 = Locale.US;
                locale2.getClass();
                String upperCase = string2.toUpperCase(locale2);
                upperCase.getClass();
                if (upperCase.equals(strN)) {
                    arrayList.add(obj);
                } else {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                return ig.C0(arrayList, arrayList2);
            }
        }
        return list;
    }

    public static Set K(String str) {
        int i2;
        List listB0 = pw0.B0(str, new char[]{',', ' ', '\n', '\r', '\t'}, 6);
        ArrayList arrayList = new ArrayList(kg.h0(listB0, 10));
        Iterator it = listB0.iterator();
        while (true) {
            i2 = 0;
            if (!it.hasNext()) {
                break;
            }
            String string = pw0.L0((String) it.next()).toString();
            int iQ0 = pw0.q0(string, "://", 0, false, 6);
            if (iQ0 >= 0) {
                string = string.substring(iQ0 + 3);
            }
            int iP0 = pw0.p0(string, '/', 0, 6);
            if (iP0 >= 0) {
                string = string.substring(0, iP0);
            }
            String lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            String strP0 = pw0.P0(pw0.L0(lowerCase).toString(), '.');
            if (xw0.j0(strP0, "www.", false)) {
                strP0 = pw0.x0(strP0, "www.");
            }
            arrayList.add(strP0);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String str2 = (String) obj;
            if (str2.length() > 0 && pw0.m0(str2, '.')) {
                arrayList2.add(obj);
            }
        }
        return ig.P0(arrayList2);
    }

    public static Set L(String str) {
        int i2;
        List listB0 = pw0.B0(str, new char[]{',', ' ', '\n', '\r', '\t'}, 6);
        ArrayList arrayList = new ArrayList(kg.h0(listB0, 10));
        Iterator it = listB0.iterator();
        while (true) {
            i2 = 0;
            if (!it.hasNext()) {
                break;
            }
            String lowerCase = pw0.L0((String) it.next()).toString().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            arrayList.add(pw0.P0(lowerCase, '.'));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return ig.P0(arrayList2);
    }

    public static final Object M(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final void N(Object[] objArr, int i2, int i3) {
        objArr.getClass();
        while (i2 < i3) {
            objArr[i2] = null;
            i2++;
        }
    }

    public static final int O(ds0 ds0Var, int i2) {
        int i3;
        int[] iArr = ds0Var.i;
        int i4 = i2 + 1;
        int length = ds0Var.h.length;
        iArr.getClass();
        int i5 = length - 1;
        int i6 = 0;
        while (true) {
            if (i6 <= i5) {
                i3 = (i6 + i5) >>> 1;
                int i7 = iArr[i3];
                if (i7 >= i4) {
                    if (i7 <= i4) {
                        break;
                    }
                    i5 = i3 - 1;
                } else {
                    i6 = i3 + 1;
                }
            } else {
                i3 = (-i6) - 1;
                break;
            }
        }
        return i3 >= 0 ? i3 : ~i3;
    }

    public static final byte[] P(Set set) throws IOException {
        set.getClass();
        if (set.isEmpty()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeInt(set.size());
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    uj ujVar = (uj) it.next();
                    objectOutputStream.writeUTF(ujVar.a.toString());
                    objectOutputStream.writeBoolean(ujVar.b);
                }
                objectOutputStream.close();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArray.getClass();
                return byteArray;
            } finally {
            }
        } finally {
        }
    }

    public static void Q(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            i01.a(view, charSequence);
            return;
        }
        k01 k01Var = k01.n;
        if (k01Var != null && k01Var.d == view) {
            k01.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new k01(view, charSequence);
            return;
        }
        k01 k01Var2 = k01.o;
        if (k01Var2 != null && k01Var2.d == view) {
            k01Var2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    public static final int R(int i2) {
        if (i2 == 0) {
            throw null;
        }
        int iU = gg0.u(i2);
        if (iU == 0) {
            return 0;
        }
        int i3 = 1;
        if (iU != 1) {
            i3 = 2;
            if (iU != 2) {
                i3 = 3;
                if (iU != 3) {
                    i3 = 4;
                    if (iU != 4) {
                        if (iU == 5) {
                            return 5;
                        }
                        s7.s();
                        return 0;
                    }
                }
            }
        }
        return i3;
    }

    public static final od0 S(byte[] bArr) throws IOException {
        bArr.getClass();
        if (Build.VERSION.SDK_INT < 28 || bArr.length == 0) {
            return new od0(null);
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            try {
                int i2 = objectInputStream.readInt();
                int[] iArr = new int[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    iArr[i3] = objectInputStream.readInt();
                }
                int i4 = objectInputStream.readInt();
                int[] iArr2 = new int[i4];
                for (int i5 = 0; i5 < i4; i5++) {
                    iArr2[i5] = objectInputStream.readInt();
                }
                od0 od0VarP = p(iArr2, iArr);
                objectInputStream.close();
                byteArrayInputStream.close();
                return od0VarP;
            } finally {
            }
        } finally {
        }
    }

    public static List T(List list, String str, String str2) {
        if (pw0.s0(str)) {
            return au.d;
        }
        ArrayList arrayList = new ArrayList(kg.h0(list, 10));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                jg.g0();
                throw null;
            }
            mm0 mm0Var = (mm0) obj;
            int i4 = mm0Var.g;
            int i5 = mm0Var.e;
            String str3 = mm0Var.d;
            double dIntValue = (i4 > 0 ? Integer.valueOf(i4) : null) != null ? r5.intValue() : 0.0d;
            String str4 = "proton|" + str3 + '|' + i5;
            String str5 = mm0Var.d;
            int i6 = mm0Var.e;
            Object obj2 = vm0.f;
            StringBuilder sb = new StringBuilder("\nS1 = 0\nS2 = 0\nS3 = 0\nS4 = 0");
            sb.append("\nJc = " + mm0Var.k + "\nJmin = " + mm0Var.l + "\nJmax = " + mm0Var.m);
            sb.append("\nH1 = 1\nH2 = 2\nH3 = 3\nH4 = 4");
            String str6 = mm0Var.n;
            if (!pw0.s0(str6)) {
                sb.append("\nI1 = ".concat(str6));
            }
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder("[Interface]\n");
            sb2.append("PrivateKey = " + str + '\n');
            sb2.append("Address = 10.2.0.2/32, 2a07:b944::2:2/128\nDNS = 10.2.0.1, 2a07:b944::2:1\nMTU = 1420");
            sb2.append(string);
            sb2.append("\n\n[Peer]\n");
            sb2.append("# " + mm0Var.a + " (" + mm0Var.c + ")\n");
            StringBuilder sb3 = new StringBuilder("PublicKey = ");
            sb3.append(mm0Var.f);
            sb3.append('\n');
            sb2.append(sb3.toString());
            String strI = gg0.i(sb2, "Endpoint = " + str3 + ':' + i5 + '\n', "AllowedIPs = 0.0.0.0/0, ::/0\n");
            long j2 = mm0Var.o;
            arrayList.add(new m81(str4, "wireguard", "warp-awg-exact", str5, i6, "proton", strI, j2, j2, i2, 1, null, true, 1, mm0Var.g > 0 ? 1 : 0, dIntValue, j2, 0, mm0Var.j, null, 200806912));
            i2 = i3;
        }
        return arrayList;
    }

    public static final Object U(bl blVar, gz gzVar, ok okVar) throws Throwable {
        b30 b30Var;
        bl blVarE = okVar.e();
        bl blVarJ = !((Boolean) blVar.h(Boolean.FALSE, cl.g)).booleanValue() ? blVarE.j(blVar) : sn0.k(blVarE, blVar, false);
        a40.p(blVarJ);
        if (blVarJ == blVarE) {
            xr0 xr0Var = new xr0(okVar, blVarJ);
            return ym.L(xr0Var, xr0Var, gzVar);
        }
        vs vsVar = vs.d;
        if (a40.a(blVarJ.l(vsVar), blVarE.l(vsVar))) {
            l21 l21Var = new l21(okVar, blVarJ);
            bl blVar2 = l21Var.f;
            Object objR = nf0.R(blVar2, null);
            try {
                return ym.L(l21Var, l21Var, gzVar);
            } finally {
                nf0.J(blVar2, objR);
            }
        }
        up upVar = new up(okVar, blVarJ);
        sn0.V(gzVar, upVar, upVar);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = up.h;
        do {
            int i2 = atomicIntegerFieldUpdater.get(upVar);
            if (i2 != 0) {
                if (i2 != 2) {
                    s7.q("Already suspended");
                    return null;
                }
                Object objC = upVar.C();
                c30 c30Var = objC instanceof c30 ? (c30) objC : null;
                if (c30Var != null && (b30Var = c30Var.a) != null) {
                    objC = b30Var;
                }
                if (objC instanceof ch) {
                    throw ((ch) objC).a;
                }
                return objC;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(upVar, 0, 1));
        return kl.d;
    }

    public static final mk c(bl blVar) {
        if (blVar.l(vs.h) == null) {
            blVar = blVar.j(new x40());
        }
        return new mk(blVar);
    }

    public static final int f(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('a' <= c && c < 'g') {
            return c - 'W';
        }
        if ('A' <= c && c < 'G') {
            return c - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c);
    }

    public static final String g(Object[] objArr, int i2, int i3, v vVar) {
        StringBuilder sb = new StringBuilder((i3 * 3) + 2);
        sb.append("[");
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i2 + i4];
            if (obj == vVar) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static int h(int i2, long j2) {
        try {
            return Math.addExact(i2, Math.toIntExact(j2));
        } catch (ArithmeticException e2) {
            throw new IllegalArgumentException("Argument too large or result overflows", e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:189:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x06c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:436:0x06e3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void i(defpackage.tj r40, defpackage.r60 r41, java.util.ArrayList r42, int r43) {
        /*
            Method dump skipped, instructions count: 1776
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c.i(tj, r60, java.util.ArrayList, int):void");
    }

    public static int j(int i2, int i3, int[] iArr) {
        int i4 = i2 - 1;
        int i5 = 0;
        while (i5 <= i4) {
            int i6 = (i5 + i4) >>> 1;
            int i7 = iArr[i6];
            if (i7 < i3) {
                i5 = i6 + 1;
            } else {
                if (i7 <= i3) {
                    return i6;
                }
                i4 = i6 - 1;
            }
        }
        return ~i5;
    }

    public static int k(long[] jArr, int i2, long j2) {
        int i3 = i2 - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            long j3 = jArr[i5];
            if (j3 < j2) {
                i4 = i5 + 1;
            } else {
                if (j3 <= j2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static final LinkedHashSet l(byte[] bArr) throws IOException {
        bArr.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bArr.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int i2 = objectInputStream.readInt();
                    for (int i3 = 0; i3 < i2; i3++) {
                        Uri uri = Uri.parse(objectInputStream.readUTF());
                        boolean z = objectInputStream.readBoolean();
                        uri.getClass();
                        linkedHashSet.add(new uj(uri, z));
                    }
                    objectInputStream.close();
                } finally {
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            byteArrayInputStream.close();
            return linkedHashSet;
        } finally {
        }
    }

    public static void m(mk mkVar) {
        d50 d50Var = (d50) mkVar.d.l(vs.h);
        if (d50Var != null) {
            d50Var.i(null);
        } else {
            s7.t(mkVar, "Scope cannot be cancelled because it does not have a job: ");
        }
    }

    public static int n(Context context, String str) {
        int iC;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) != -1) {
            String strD = h7.d(str);
            if (strD != null) {
                if (packageName == null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                    if (packagesForUid != null && packagesForUid.length > 0) {
                        packageName = packagesForUid[0];
                    }
                }
                int iMyUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                if (iMyUid2 == iMyUid && Objects.equals(packageName2, packageName) && Build.VERSION.SDK_INT >= 29) {
                    AppOpsManager appOpsManagerC = i7.c(context);
                    iC = i7.a(appOpsManagerC, strD, Binder.getCallingUid(), packageName);
                    if (iC == 0) {
                        iC = i7.a(appOpsManagerC, strD, iMyUid, i7.b(context));
                    }
                } else {
                    iC = h7.c((AppOpsManager) h7.a(context, AppOpsManager.class), strD, packageName);
                }
                if (iC != 0) {
                    return -2;
                }
            }
            return 0;
        }
        return -1;
    }

    public static HashMap o(List list) {
        list.getClass();
        HashMap map = new HashMap(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            mm0 mm0Var = (mm0) it.next();
            String strM0 = pw0.M0(pw0.L0(mm0Var.d).toString(), '[', ']');
            if (strM0.length() != 0) {
                String str = strM0 + ':' + mm0Var.e;
                String string = pw0.L0(mm0Var.b).toString();
                Locale locale = Locale.US;
                locale.getClass();
                String upperCase = string.toUpperCase(locale);
                upperCase.getClass();
                map.put(str, upperCase);
            }
        }
        return map;
    }

    public static od0 p(int[] iArr, int[] iArr2) {
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        for (int i2 : iArr) {
            try {
                builder.addCapability(i2);
            } catch (IllegalArgumentException e2) {
                sb sbVarG = sb.g();
                String str = od0.b;
                String str2 = od0.b;
                String str3 = "Ignoring adding capability '" + i2 + '\'';
                if (sbVarG.e <= 5) {
                    Log.w(str2, str3, e2);
                }
            }
        }
        int[] iArr3 = a40.c;
        for (int i3 = 0; i3 < 3; i3++) {
            int i4 = iArr3[i3];
            int length = iArr.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    i5 = -1;
                    break;
                }
                if (i4 == iArr[i5]) {
                    break;
                }
                i5++;
            }
            if (!(i5 >= 0)) {
                try {
                    builder.removeCapability(i4);
                } catch (IllegalArgumentException e3) {
                    sb sbVarG2 = sb.g();
                    String str4 = od0.b;
                    String str5 = od0.b;
                    String str6 = "Ignoring removing default capability '" + i4 + '\'';
                    if (sbVarG2.e <= 5) {
                        Log.w(str5, str6, e3);
                    }
                }
            }
        }
        for (int i6 : iArr2) {
            builder.addTransportType(i6);
        }
        NetworkRequest networkRequestBuild = builder.build();
        networkRequestBuild.getClass();
        return new od0(networkRequestBuild);
    }

    public static boolean q(String str, String str2) {
        str.getClass();
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i2 < str.length()) {
                    char cCharAt = str.charAt(i2);
                    int i5 = i4 + 1;
                    if (i4 == 0 && cCharAt != '(') {
                        break;
                    }
                    if (cCharAt != '(') {
                        if (cCharAt == ')' && i3 - 1 == 0 && i4 != str.length() - 1) {
                            break;
                        }
                    } else {
                        i3++;
                    }
                    i2++;
                    i4 = i5;
                } else if (i3 == 0) {
                    return a40.a(pw0.L0(str.substring(1, str.length() - 1)).toString(), str2);
                }
            }
        }
        return false;
    }

    public static final byte[] r(od0 od0Var) throws IOException {
        int[] iArrL0;
        int[] iArrL02;
        od0Var.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 28) {
            return new byte[0];
        }
        NetworkRequest networkRequest = (NetworkRequest) od0Var.a;
        if (networkRequest == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                if (i2 >= 31) {
                    iArrL0 = networkRequest.getTransportTypes();
                    iArrL0.getClass();
                } else {
                    int[] iArr = {2, 0, 3, 6, 10, 9, 8, 4, 1, 5};
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < 10; i3++) {
                        int i4 = iArr[i3];
                        if (networkRequest.hasTransport(i4)) {
                            arrayList.add(Integer.valueOf(i4));
                        }
                    }
                    iArrL0 = ig.L0(arrayList);
                }
                if (Build.VERSION.SDK_INT >= 31) {
                    iArrL02 = networkRequest.getCapabilities();
                    iArrL02.getClass();
                } else {
                    int[] iArr2 = {17, 5, 2, 10, 29, 19, 3, 32, 7, 4, 12, 36, 23, 0, 33, 20, 11, 13, 18, 21, 15, 35, 34, 8, 1, 25, 14, 16, 6, 9};
                    ArrayList arrayList2 = new ArrayList();
                    for (int i5 = 0; i5 < 30; i5++) {
                        int i6 = iArr2[i5];
                        if (networkRequest.hasCapability(i6)) {
                            arrayList2.add(Integer.valueOf(i6));
                        }
                    }
                    iArrL02 = ig.L0(arrayList2);
                }
                objectOutputStream.writeInt(iArrL0.length);
                for (int i7 : iArrL0) {
                    objectOutputStream.writeInt(i7);
                }
                objectOutputStream.writeInt(iArrL02.length);
                for (int i8 : iArrL02) {
                    objectOutputStream.writeInt(i8);
                }
                objectOutputStream.close();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArray.getClass();
                return byteArray;
            } finally {
            }
        } finally {
        }
    }

    public static ColorStateList s(Context context, ga1 ga1Var, int i2) {
        int resourceId;
        ColorStateList colorStateListR;
        TypedArray typedArray = (TypedArray) ga1Var.b;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (colorStateListR = ym.r(context, resourceId)) == null) ? ga1Var.n(i2) : colorStateListR;
    }

    public static ColorStateList t(Context context, TypedArray typedArray, int i2) {
        int resourceId;
        ColorStateList colorStateListR;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (colorStateListR = ym.r(context, resourceId)) == null) ? typedArray.getColorStateList(i2) : colorStateListR;
    }

    public static Drawable u(Context context, TypedArray typedArray, int i2) {
        int resourceId;
        Drawable drawableI;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (drawableI = wa.i(context, resourceId)) == null) ? typedArray.getDrawable(i2) : drawableI;
    }

    public static final bs0 v(Object obj) {
        if (obj != jc1.a) {
            return (bs0) obj;
        }
        s7.q("Does not contain segment");
        return null;
    }

    public static final int w(int i2) {
        if (i2 == 0) {
            return 1;
        }
        if (i2 == 1) {
            return 2;
        }
        s7.h(gg0.b(i2, "Could not convert ", " to BackoffPolicy"));
        return 0;
    }

    public static final int x(int i2) {
        if (i2 == 0) {
            return 1;
        }
        if (i2 == 1) {
            return 2;
        }
        if (i2 == 2) {
            return 3;
        }
        if (i2 == 3) {
            return 4;
        }
        if (i2 == 4) {
            return 5;
        }
        if (Build.VERSION.SDK_INT >= 30 && i2 == 5) {
            return 6;
        }
        s7.h(gg0.b(i2, "Could not convert ", " to NetworkType"));
        return 0;
    }

    public static final int y(int i2) {
        if (i2 == 0) {
            return 1;
        }
        if (i2 == 1) {
            return 2;
        }
        s7.h(gg0.b(i2, "Could not convert ", " to OutOfQuotaPolicy"));
        return 0;
    }

    public static final int z(int i2) {
        if (i2 == 0) {
            return 1;
        }
        if (i2 == 1) {
            return 2;
        }
        if (i2 == 2) {
            return 3;
        }
        if (i2 == 3) {
            return 4;
        }
        if (i2 == 4) {
            return 5;
        }
        if (i2 == 5) {
            return 6;
        }
        s7.h(gg0.b(i2, "Could not convert ", " to State"));
        return 0;
    }

    public abstract View H(int i2);

    public abstract boolean I();
}
