package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class cg extends m {
    public final e b;

    public cg(e eVar) {
        super(new Class[0]);
        this.b = eVar;
    }

    @Override // defpackage.m
    public final InputStream a(String str, InputStream inputStream, long j, ag agVar, byte[] bArr, int i) throws IOException {
        try {
            e eVar = this.b;
            eVar.getClass();
            return eVar.a(inputStream, h8.a);
        } catch (AssertionError e) {
            throw new IOException(gg0.s("BCJ filter used in ", str, " needs XZ for Java > 1.4 - see https://commons.apache.org/proper/commons-compress/limitations.html#7Z"), e);
        }
    }
}
