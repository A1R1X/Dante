package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.LinkOption;
import java.util.Arrays;
import java.util.Objects;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class s20 {
    public static final /* synthetic */ int a = 0;

    static {
        LinkOption[] linkOptionArr = new LinkOption[0];
    }

    public static int a(InputStream inputStream, byte[] bArr, int i, int i2) throws IOException {
        int i3;
        if (i2 < 0 || i < 0 || (i3 = i2 + i) > bArr.length || i3 < 0) {
            throw new IndexOutOfBoundsException();
        }
        byte[] bArr2 = r20.a;
        if (i2 == 0) {
            return 0;
        }
        Objects.requireNonNull(inputStream);
        if (i2 < 0) {
            s7.h(c40.k("Length must not be negative: ", i2));
            return 0;
        }
        int i4 = i2;
        while (i4 > 0) {
            int i5 = inputStream.read(bArr, (i2 - i4) + i, i4);
            if (-1 == i5) {
                break;
            }
            i4 -= i5;
        }
        return i2 - i4;
    }

    public static byte[] b(InputStream inputStream, int i) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        long j = i;
        byte[] bArr = (byte[]) r20.b.get();
        Arrays.fill(bArr, (byte) 0);
        long j2 = 0;
        if (j != 0) {
            int length = bArr.length;
            int iMin = (j <= 0 || j >= ((long) length)) ? length : (int) j;
            while (iMin > 0) {
                int i2 = inputStream.read(bArr, 0, iMin);
                if (-1 == i2) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i2);
                j2 += i2;
                if (j > 0) {
                    iMin = (int) Math.min(j - j2, length);
                }
            }
        }
        return byteArrayOutputStream.toByteArray();
    }
}
