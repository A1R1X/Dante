package defpackage;

import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.file.OpenOption;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class i0 extends a40 {
    public x g;

    static {
        OpenOption[] openOptionArr = yg0.a;
    }

    public i0() {
        Charset.defaultCharset();
        Charset.defaultCharset();
    }

    public final void K(InputStream inputStream) {
        this.g = new x(inputStream);
    }
}
