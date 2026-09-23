package defpackage;

import java.util.zip.CRC32;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ud extends i0 {
    public CRC32 h;
    public long i;
    public long j;

    public final vd L() {
        x xVar = this.g;
        if (xVar != null) {
            return new vd(xVar.g, this.h, this.j, this.i);
        }
        s7.q("origin == null");
        return null;
    }
}
