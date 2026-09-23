package defpackage;

import android.database.sqlite.SQLiteStatement;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class py extends oy implements kx0 {
    public final SQLiteStatement e;

    public py(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.e = sQLiteStatement;
    }

    public final int e() {
        return this.e.executeUpdateDelete();
    }
}
