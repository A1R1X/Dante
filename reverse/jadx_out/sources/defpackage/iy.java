package defpackage;

import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteQuery;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class iy extends p50 implements iz {
    public final /* synthetic */ lx0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iy(lx0 lx0Var) {
        super(4);
        this.e = lx0Var;
    }

    @Override // defpackage.iz
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
        sQLiteQuery.getClass();
        this.e.h(new oy(sQLiteQuery));
        return new SQLiteCursor((SQLiteCursorDriver) obj2, (String) obj3, sQLiteQuery);
    }
}
