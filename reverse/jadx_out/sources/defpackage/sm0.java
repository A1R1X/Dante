package defpackage;

import android.util.Base64;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class sm0 {
    public final byte[] a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final im0 f;

    public sm0(byte[] bArr, String str, String str2, String str3, long j, im0 im0Var) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = j;
        this.f = im0Var;
    }

    public final String a() {
        SecureRandom secureRandom = hm0.a;
        byte[] bArrDigest = MessageDigest.getInstance("SHA-512").digest(this.a);
        bArrDigest.getClass();
        byte[] bArrCopyOf = Arrays.copyOf(bArrDigest, 32);
        bArrCopyOf[0] = (byte) (bArrCopyOf[0] & 248);
        byte b = (byte) (bArrCopyOf[31] & 127);
        bArrCopyOf[31] = b;
        bArrCopyOf[31] = (byte) (b | 64);
        String strEncodeToString = Base64.encodeToString(bArrCopyOf, 2);
        strEncodeToString.getClass();
        return strEncodeToString;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sm0)) {
            return false;
        }
        sm0 sm0Var = (sm0) obj;
        return this.a.equals(sm0Var.a) && this.b.equals(sm0Var.b) && this.c.equals(sm0Var.c) && this.d.equals(sm0Var.d) && this.e == sm0Var.e && this.f.equals(sm0Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + c40.f(c40.g(c40.g(c40.g(Arrays.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        return "Account(seed=" + Arrays.toString(this.a) + ", uid=" + this.b + ", accessToken=" + this.c + ", refreshToken=" + this.d + ", certExpiresAt=" + this.e + ", device=" + this.f + ')';
    }
}
