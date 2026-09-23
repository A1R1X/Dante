package defpackage;

import android.database.sqlite.SQLiteProgram;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class oy implements kx0 {
    public final SQLiteProgram d;

    public oy(SQLiteProgram sQLiteProgram) {
        sQLiteProgram.getClass();
        this.d = sQLiteProgram;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.d.close();
    }

    @Override // defpackage.kx0
    public final void f(int i) {
        this.d.bindNull(i);
    }

    @Override // defpackage.kx0
    public final void i(int i, double d) {
        this.d.bindDouble(i, d);
    }

    @Override // defpackage.kx0
    public final void n(int i, long j) {
        this.d.bindLong(i, j);
    }

    @Override // defpackage.kx0
    public final void q(int i, byte[] bArr) {
        this.d.bindBlob(i, bArr);
    }

    @Override // defpackage.kx0
    public final void r(String str, int i) {
        str.getClass();
        this.d.bindString(i, str);
    }
}
