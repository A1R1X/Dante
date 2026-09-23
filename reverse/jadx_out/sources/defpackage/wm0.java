package defpackage;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class wm0 {
    public static final byte[] a = {56, 118, 44, -9, -11, 89, 52, -77, 77, 23, -102, -26, -92, -56, 12, -83, -52, -69, 127, 10};
    public static final SecureRandom b = new SecureRandom();

    public static String a(String str) {
        int length;
        String strN0 = pw0.N0(pw0.L0(str).toString(), '.');
        if (!pw0.s0(strN0) && strN0.length() <= 250) {
            try {
                byte[] bArr = new byte[8];
                b.nextBytes(bArr);
                byte[] bArr2 = {0};
                byte[] bArrC = c(strN0);
                byte[] bArrW = o8.W(o8.W(o8.W(new byte[]{6}, f(0)), f(bArrC.length)), bArrC);
                if (b(bArr2, bArrW, 0) < 1250) {
                    length = 1250 - b(bArr2, bArrW, 0);
                    while (length > 0 && b(bArr2, bArrW, length) > 1250) {
                        length--;
                    }
                    if (b(bArr2, bArrW, length) < 1250) {
                        length++;
                    }
                } else {
                    length = 0;
                }
                if (bArrW.length + 1 + length + 16 < 20) {
                    length = 3 - bArrW.length;
                }
                byte[] bArrW2 = o8.W(o8.W(o8.W(o8.W(o8.W(o8.W(new byte[]{-64, 0, 0, 0, 1}, new byte[]{8}), bArr), new byte[]{0}), new byte[]{0}), f(bArrW.length + 1 + length + 16)), bArr2);
                byte[] bArr3 = a;
                Mac mac = Mac.getInstance("HmacSHA256");
                mac.init(new SecretKeySpec(bArr3, "HmacSHA256"));
                byte[] bArrDoFinal = mac.doFinal(bArr);
                bArrDoFinal.getClass();
                byte[] bArrD = d(32, "client in", bArrDoFinal);
                byte[] bArrD2 = d(16, "quic key", bArrD);
                byte[] bArrD3 = d(12, "quic iv", bArrD);
                byte[] bArrD4 = d(16, "quic hp", bArrD);
                int length2 = bArrD3.length - 1;
                bArrD3[length2] = (byte) (bArr2[0] ^ bArrD3[length2]);
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(1, new SecretKeySpec(bArrD2, "AES"), new GCMParameterSpec(128, bArrD3));
                cipher.updateAAD(bArrW2);
                byte[] bArrDoFinal2 = cipher.doFinal(o8.W(bArrW, new byte[length]));
                bArrDoFinal2.getClass();
                byte[] bArrP = o8.P(bArrDoFinal2, 3, 19);
                Cipher cipher2 = Cipher.getInstance("AES/ECB/NoPadding");
                cipher2.init(1, new SecretKeySpec(bArrD4, "AES"));
                byte[] bArrDoFinal3 = cipher2.doFinal(bArrP);
                byte[] bArrCopyOf = Arrays.copyOf(bArrW2, bArrW2.length);
                bArrCopyOf[0] = (byte) (bArrCopyOf[0] ^ (bArrDoFinal3[0] & 15));
                int length3 = bArrCopyOf.length - 1;
                bArrCopyOf[length3] = (byte) (bArrDoFinal3[1] ^ bArrCopyOf[length3]);
                byte[] bArrW3 = o8.W(bArrCopyOf, bArrDoFinal2);
                StringBuilder sb = new StringBuilder(bArrW3.length * 2);
                for (byte b2 : bArrW3) {
                    sb.append(String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b2)}, 1)));
                }
                return "<b 0x" + ((Object) sb) + '>';
            } catch (Exception e) {
                z80 z80Var = z80.a;
                gg0.m(e, gg0.k("Proton I1: не собрали QUIC Initial для ", strN0, " — "));
            }
        }
        return "";
    }

    public static final int b(byte[] bArr, byte[] bArr2, int i) {
        int length = bArr.length + bArr2.length + i + 16;
        return 17 + (length < 64 ? 1 : length < 16384 ? 2 : 4) + bArr2.length + i + 16;
    }

    public static byte[] c(String str) {
        byte[] bytes = str.getBytes(rd.a);
        bytes.getClass();
        byte[] bArrW = o8.W(o8.W(o8.W(e(bytes.length + 3), new byte[]{0}), e(bytes.length)), bytes);
        byte[] bArrW2 = o8.W(o8.W(e(0), e(bArrW.length)), bArrW);
        byte[] bArrW3 = o8.W(e(bArrW2.length), bArrW2);
        byte[] bArr = new byte[32];
        b.nextBytes(bArr);
        byte[] bArrW4 = o8.W(o8.W(o8.W(new byte[]{3, 3}, bArr), new byte[]{0, 0, 0, 0}), bArrW3);
        return o8.W(new byte[]{1, (byte) ((bArrW4.length >> 16) & 255), (byte) ((bArrW4.length >> 8) & 255), (byte) (bArrW4.length & 255)}, bArrW4);
    }

    public static byte[] d(int i, String str, byte[] bArr) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException {
        byte[] bytes = "tls13 ".concat(str).getBytes(rd.a);
        bytes.getClass();
        byte[] bArr2 = new byte[bytes.length + 5];
        bArr2[0] = 0;
        bArr2[1] = (byte) (i & 255);
        bArr2[2] = (byte) bytes.length;
        System.arraycopy(bytes, 0, bArr2, 3, bytes.length);
        bArr2[bytes.length + 3] = 0;
        bArr2[bytes.length + 4] = 1;
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(bArr, "HmacSHA256"));
        byte[] bArrDoFinal = mac.doFinal(bArr2);
        bArrDoFinal.getClass();
        return Arrays.copyOf(bArrDoFinal, i);
    }

    public static byte[] e(int i) {
        return new byte[]{(byte) ((i >> 8) & 255), (byte) (i & 255)};
    }

    public static byte[] f(int i) {
        return i < 64 ? new byte[]{(byte) i} : i < 16384 ? new byte[]{(byte) (64 | ((i >> 8) & 255)), (byte) (i & 255)} : new byte[]{(byte) (((i >> 24) & 255) | 128), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
    }
}
