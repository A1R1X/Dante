package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class cc1 {
    public static final td0 a = b(StandardCharsets.UTF_8);

    public static td0 a(String str) {
        Charset charsetDefaultCharset = Charset.defaultCharset();
        try {
            int i = qd.a;
            charsetDefaultCharset = str == null ? Charset.defaultCharset() : Charset.forName(str);
        } catch (UnsupportedCharsetException unused) {
        }
        Charset charsetDefaultCharset2 = Charset.defaultCharset();
        try {
            int i2 = qd.a;
            charsetDefaultCharset2 = str == null ? Charset.defaultCharset() : Charset.forName(str);
        } catch (UnsupportedCharsetException unused2) {
        }
        String strName = charsetDefaultCharset2.name();
        if (strName == null) {
            strName = Charset.defaultCharset().name();
        }
        return new td0(charsetDefaultCharset, c(strName));
    }

    public static td0 b(Charset charset) {
        int i = qd.a;
        Charset charsetDefaultCharset = charset == null ? Charset.defaultCharset() : charset;
        if (charset == null) {
            charset = Charset.defaultCharset();
        }
        if (charset == null) {
            charset = Charset.defaultCharset();
        }
        return new td0(charsetDefaultCharset, c(charset.name()));
    }

    public static boolean c(String str) {
        Charset charset = StandardCharsets.UTF_8;
        return charset.name().equalsIgnoreCase(str) || charset.aliases().stream().anyMatch(new l(1, str));
    }
}
