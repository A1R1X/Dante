package defpackage;

import java.io.DataInputStream;
import java.io.InputStream;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class rn0 extends pn0 {
    public final DataInputStream c;

    public rn0(InputStream inputStream) throws ql {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.c = dataInputStream;
        if (dataInputStream.readUnsignedByte() != 0) {
            throw new ql();
        }
        this.b = dataInputStream.readInt();
        this.a = -1;
    }

    @Override // defpackage.pn0
    public final void d() {
        if ((this.a & (-16777216)) == 0) {
            this.b = (this.b << 8) | this.c.readUnsignedByte();
            this.a <<= 8;
        }
    }
}
