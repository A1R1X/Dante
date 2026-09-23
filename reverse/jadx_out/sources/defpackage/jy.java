package defpackage;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import java.io.Closeable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class jy implements Closeable {
    public static final String[] e = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    public static final String[] f = new String[0];
    public final SQLiteDatabase d;

    public jy(SQLiteDatabase sQLiteDatabase) {
        this.d = sQLiteDatabase;
    }

    public final boolean A() {
        return this.d.inTransaction();
    }

    public final boolean B() {
        return this.d.isWriteAheadLoggingEnabled();
    }

    public final Cursor C(lx0 lx0Var) {
        final iy iyVar = new iy(lx0Var);
        Cursor cursorRawQueryWithFactory = this.d.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: hy
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return (Cursor) iyVar.j(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, lx0Var.e(), f, null);
        cursorRawQueryWithFactory.getClass();
        return cursorRawQueryWithFactory;
    }

    public final void D() {
        this.d.setTransactionSuccessful();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.d.close();
    }

    public final void e() {
        this.d.beginTransaction();
    }

    public final void h() {
        this.d.beginTransactionNonExclusive();
    }

    public final py j(String str) throws SQLException {
        SQLiteStatement sQLiteStatementCompileStatement = this.d.compileStatement(str);
        sQLiteStatementCompileStatement.getClass();
        return new py(sQLiteStatementCompileStatement);
    }

    public final void l() {
        this.d.endTransaction();
    }

    public final void p(String str) throws SQLException {
        this.d.execSQL(str);
    }

    public final void z(Object[] objArr) throws SQLException {
        objArr.getClass();
        this.d.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", objArr);
    }
}
