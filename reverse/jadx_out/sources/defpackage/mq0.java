package defpackage;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class mq0 extends Reader {
    public final pb d;
    public final Charset e;
    public boolean f;
    public InputStreamReader g;

    public mq0(pb pbVar, Charset charset) {
        pbVar.getClass();
        charset.getClass();
        this.d = pbVar;
        this.e = charset;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        r21 r21Var;
        this.f = true;
        InputStreamReader inputStreamReader = this.g;
        if (inputStreamReader != null) {
            inputStreamReader.close();
            r21Var = r21.a;
        } else {
            r21Var = null;
        }
        if (r21Var == null) {
            this.d.close();
        }
    }

    @Override // java.io.Reader
    public final int read(char[] cArr, int i, int i2) throws IOException {
        cArr.getClass();
        if (this.f) {
            s7.x("Stream closed");
            return 0;
        }
        InputStreamReader inputStreamReader = this.g;
        if (inputStreamReader == null) {
            pb pbVar = this.d;
            inputStreamReader = new InputStreamReader(pbVar.y(), j31.r(pbVar, this.e));
            this.g = inputStreamReader;
        }
        return inputStreamReader.read(cArr, i, i2);
    }
}
