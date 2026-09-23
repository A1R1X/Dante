package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class oq0 implements Closeable {
    public mq0 d;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        j31.d(j());
    }

    public abstract long e();

    public abstract pb0 h();

    public abstract pb j();

    public final String l() throws IOException {
        Charset charsetA;
        pb pbVarJ = j();
        try {
            pb0 pb0VarH = h();
            if (pb0VarH == null || (charsetA = pb0VarH.a(rd.a)) == null) {
                charsetA = rd.a;
            }
            String strX = pbVarJ.x(j31.r(pbVarJ, charsetA));
            pbVarJ.close();
            return strX;
        } finally {
        }
    }
}
