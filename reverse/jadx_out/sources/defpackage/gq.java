package defpackage;

import android.graphics.Path;
import android.os.Build;
import android.util.Log;
import android.view.View;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class gq implements hq, ix0, nl0, bc1, al {
    public final /* synthetic */ int d;

    public gq(View view, int i) {
        this.d = i;
        switch (i) {
            case 25:
                if (Build.VERSION.SDK_INT < 30) {
                    new gq(view, 24);
                    break;
                } else {
                    new lv0(view, 24);
                    break;
                }
        }
    }

    public static final String f(byte[] bArr, byte[][] bArr2, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        byte[] bArr3 = PublicSuffixDatabase.e;
        int length = bArr.length;
        int i5 = 0;
        while (i5 < length) {
            int i6 = (i5 + length) / 2;
            while (i6 > -1 && bArr[i6] != 10) {
                i6--;
            }
            int i7 = i6 + 1;
            int i8 = 1;
            while (true) {
                i2 = i7 + i8;
                if (bArr[i2] == 10) {
                    break;
                }
                i8++;
            }
            int i9 = i2 - i7;
            int i10 = i;
            boolean z2 = false;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (z2) {
                    i3 = 46;
                    z = false;
                } else {
                    byte b = bArr2[i10][i11];
                    byte[] bArr4 = j31.a;
                    int i13 = b & 255;
                    z = z2;
                    i3 = i13;
                }
                byte b2 = bArr[i7 + i12];
                byte[] bArr5 = j31.a;
                i4 = i3 - (b2 & 255);
                if (i4 != 0) {
                    break;
                }
                i12++;
                i11++;
                if (i12 == i9) {
                    break;
                }
                if (bArr2[i10].length != i11) {
                    z2 = z;
                } else {
                    if (i10 == bArr2.length - 1) {
                        break;
                    }
                    i10++;
                    i11 = -1;
                    z2 = true;
                }
            }
            if (i4 >= 0) {
                if (i4 <= 0) {
                    int i14 = i9 - i12;
                    int length2 = bArr2[i10].length - i11;
                    int length3 = bArr2.length;
                    for (int i15 = i10 + 1; i15 < length3; i15++) {
                        length2 += bArr2[i15].length;
                    }
                    if (length2 >= i14) {
                        if (length2 <= i14) {
                            Charset charset = StandardCharsets.UTF_8;
                            charset.getClass();
                            return new String(bArr, i7, i9, charset);
                        }
                    }
                }
                i5 = i2 + 1;
            }
            length = i6;
        }
        return null;
    }

    public static ArrayList g(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((xl0) obj) != xl0.e) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kg.h0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((xl0) obj2).d);
        }
        return arrayList2;
    }

    public static String h(String str, int i, int i2, String str2, int i3) {
        int i4 = (i3 & 1) != 0 ? 0 : i;
        int length = (i3 & 2) != 0 ? str.length() : i2;
        boolean z = (i3 & 8) == 0;
        boolean z2 = (i3 & 16) == 0;
        boolean z3 = (i3 & 32) == 0;
        boolean z4 = (i3 & 64) == 0;
        str.getClass();
        int iCharCount = i4;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i5 = 128;
            int i6 = 32;
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z4) || pw0.m0(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z || (z2 && !m(iCharCount, length, str)))) || (iCodePointAt == 43 && z3)))) {
                hb hbVar = new hb();
                hbVar.I(i4, iCharCount, str);
                hb hbVar2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == 43 && z3) {
                            hbVar.J(z ? "+" : "%2B");
                        } else if (iCodePointAt2 < i6 || iCodePointAt2 == 127 || ((iCodePointAt2 >= i5 && !z4) || pw0.m0(str2, (char) iCodePointAt2) || (iCodePointAt2 == 37 && (!z || (z2 && !m(iCharCount, length, str)))))) {
                            if (hbVar2 == null) {
                                hbVar2 = new hb();
                            }
                            hbVar2.K(iCodePointAt2);
                            while (!hbVar2.h()) {
                                byte b = hbVar2.readByte();
                                hbVar.E(37);
                                char[] cArr = d20.j;
                                hbVar.E(cArr[((b & 255) >> 4) & 15]);
                                hbVar.E(cArr[b & 15]);
                            }
                        } else {
                            hbVar.K(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i5 = 128;
                    i6 = 32;
                }
                return hbVar.z(hbVar.e, rd.a);
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i4, length);
    }

    public static byte[] i(List list) {
        list.getClass();
        hb hbVar = new hb();
        ArrayList arrayListG = g(list);
        int size = arrayListG.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListG.get(i);
            i++;
            String str = (String) obj;
            hbVar.E(str.length());
            hbVar.J(str);
        }
        return hbVar.p(hbVar.e);
    }

    public static Path j(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(f, f2);
        path.lineTo(f3, f4);
        return path;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0045, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0082, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) != false) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x006c A[EDGE_INSN: B:92:0x006c->B:46:0x006c BREAK  A[LOOP:2: B:47:0x006e->B:58:0x0085], EDGE_INSN: B:93:0x006c->B:46:0x006c BREAK  A[LOOP:2: B:47:0x006e->B:58:0x0085, LOOP_LABEL: LOOP:2: B:47:0x006e->B:58:0x0085]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00a2 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean k(defpackage.kt r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq.k(kt, android.text.Editable, int, int, boolean):boolean");
    }

    public static boolean l() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    public static boolean m(int i, int i2, String str) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && j31.q(str.charAt(i + 1)) != -1 && j31.q(str.charAt(i3)) != -1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
    
        if (r2.equals("vpn") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        if (r2.equals("isp") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0041, code lost:
    
        if (r2.equals("tunnel") != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0045, code lost:
    
        return defpackage.nq.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
    
        if (r2.equals("direct") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
    
        return defpackage.nq.e;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.nq p(java.lang.String r2) {
        /*
            if (r2 == 0) goto L16
            java.lang.CharSequence r2 = defpackage.pw0.L0(r2)
            java.lang.String r2 = r2.toString()
            if (r2 == 0) goto L16
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toLowerCase(r0)
            r2.getClass()
            goto L17
        L16:
            r2 = 0
        L17:
            nq r0 = defpackage.nq.g
            if (r2 == 0) goto L55
            int r1 = r2.hashCode()
            switch(r1) {
                case -1331586071: goto L49;
                case -1077115990: goto L46;
                case -862547864: goto L3b;
                case 104582: goto L32;
                case 116980: goto L29;
                case 3005871: goto L23;
                default: goto L22;
            }
        L22:
            goto L55
        L23:
            java.lang.String r1 = "auto"
        L25:
            r2.equals(r1)
            goto L55
        L29:
            java.lang.String r1 = "vpn"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L43
            goto L55
        L32:
            java.lang.String r1 = "isp"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L52
            goto L55
        L3b:
            java.lang.String r1 = "tunnel"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L55
        L43:
            nq r2 = defpackage.nq.f
            return r2
        L46:
            java.lang.String r1 = "fastest"
            goto L25
        L49:
            java.lang.String r1 = "direct"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L52
            goto L55
        L52:
            nq r2 = defpackage.nq.e
            return r2
        L55:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq.p(java.lang.String):nq");
    }

    public static String q(int i, int i2, int i3, String str) {
        int i4;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        boolean z = (i3 & 4) == 0;
        str.getClass();
        int iCharCount = i;
        while (iCharCount < i2) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                hb hbVar = new hb();
                hbVar.I(i, iCharCount, str);
                while (iCharCount < i2) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i4 = iCharCount + 2) < i2) {
                        int iQ = j31.q(str.charAt(iCharCount + 1));
                        int iQ2 = j31.q(str.charAt(i4));
                        if (iQ == -1 || iQ2 == -1) {
                            hbVar.K(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            hbVar.E((iQ << 4) + iQ2);
                            iCharCount = Character.charCount(iCodePointAt) + i4;
                        }
                    } else if (iCodePointAt == 43 && z) {
                        hbVar.E(32);
                        iCharCount++;
                    } else {
                        hbVar.K(iCodePointAt);
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return hbVar.z(hbVar.e, rd.a);
            }
            iCharCount++;
        }
        return str.substring(i, i2);
    }

    public static ArrayList r(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iP0 = pw0.p0(str, '&', i, 4);
            if (iP0 == -1) {
                iP0 = str.length();
            }
            int iP02 = pw0.p0(str, '=', i, 4);
            if (iP02 == -1 || iP02 > iP0) {
                arrayList.add(str.substring(i, iP0));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, iP02));
                arrayList.add(str.substring(iP02 + 1, iP0));
            }
            i = iP0 + 1;
        }
        return arrayList;
    }

    @Override // defpackage.ix0
    public jx0 a(hx0 hx0Var) {
        return new ny(hx0Var.a, hx0Var.b, hx0Var.c, hx0Var.d, hx0Var.e);
    }

    @Override // defpackage.bc1
    public String b(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length);
        for (byte b : bArr) {
            if (b == 0) {
                break;
            }
            sb.append((char) (b & 255));
        }
        return sb.toString();
    }

    @Override // defpackage.hq
    public List c(String str) throws UnknownHostException {
        str.getClass();
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            allByName.getClass();
            return o8.a0(allByName);
        } catch (NullPointerException e) {
            UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(str));
            unknownHostException.initCause(e);
            throw unknownHostException;
        }
    }

    @Override // defpackage.nl0
    public void d() {
        switch (this.d) {
            case 16:
                break;
            default:
                Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
                break;
        }
    }

    @Override // defpackage.nl0
    public void e(int i, Object obj) {
        String str;
        switch (this.d) {
            case 16:
                break;
            default:
                switch (i) {
                    case 1:
                        str = "RESULT_INSTALL_SUCCESS";
                        break;
                    case 2:
                        str = "RESULT_ALREADY_INSTALLED";
                        break;
                    case 3:
                        str = "RESULT_UNSUPPORTED_ART_VERSION";
                        break;
                    case 4:
                        str = "RESULT_NOT_WRITABLE";
                        break;
                    case 5:
                        str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                        break;
                    case 6:
                        str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                        break;
                    case 7:
                        str = "RESULT_IO_EXCEPTION";
                        break;
                    case 8:
                        str = "RESULT_PARSE_EXCEPTION";
                        break;
                    case 9:
                    default:
                        str = "";
                        break;
                    case 10:
                        str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                        break;
                    case 11:
                        str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                        break;
                }
                if (i != 6 && i != 7 && i != 8) {
                    Log.d("ProfileInstaller", str);
                    break;
                } else {
                    Log.e("ProfileInstaller", str, (Throwable) obj);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ gq(int i) {
        this.d = i;
    }

    private final void n() {
    }

    private final void o(int i, Object obj) {
    }
}
