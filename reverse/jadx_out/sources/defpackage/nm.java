package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class nm {
    public final byte[] a;
    public final int b;

    public nm(int i, byte[] bArr) {
        this.a = z30.n(bArr);
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nm)) {
            return false;
        }
        nm nmVar = (nm) obj;
        if (nmVar.b != this.b) {
            return false;
        }
        return Arrays.equals(this.a, nmVar.a);
    }

    public final int hashCode() {
        int i;
        byte[] bArr = this.a;
        if (bArr == null) {
            i = 0;
        } else {
            int length = bArr.length;
            int i2 = length + 1;
            while (true) {
                length--;
                if (length < 0) {
                    break;
                }
                i2 = (i2 * 257) ^ bArr[length];
            }
            i = i2;
        }
        return this.b ^ i;
    }
}
