package defpackage;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class my extends SQLiteOpenHelper {
    public static final /* synthetic */ int k = 0;
    public final Context d;
    public final g81 e;
    public final r5 f;
    public final boolean g;
    public boolean h;
    public final il0 i;
    public boolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public my(Context context, String str, final g81 g81Var, final r5 r5Var, boolean z) {
        String string;
        super(context, str, null, r5Var.b, new DatabaseErrorHandler() { // from class: ky
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                r5Var.getClass();
                int i = my.k;
                sQLiteDatabase.getClass();
                g81 g81Var2 = g81Var;
                jy jyVar = (jy) g81Var2.e;
                if (jyVar == null || !jyVar.d.equals(sQLiteDatabase)) {
                    jyVar = new jy(sQLiteDatabase);
                    g81Var2.e = jyVar;
                }
                SQLiteDatabase sQLiteDatabase2 = jyVar.d;
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + jyVar + ".path");
                if (!sQLiteDatabase2.isOpen()) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        r5.c(path);
                        return;
                    }
                    return;
                }
                List<Pair<String, String>> attachedDbs = null;
                try {
                    try {
                        attachedDbs = sQLiteDatabase2.getAttachedDbs();
                    } finally {
                        if (attachedDbs != null) {
                            Iterator<T> it = attachedDbs.iterator();
                            while (it.hasNext()) {
                                Object obj = ((Pair) it.next()).second;
                                obj.getClass();
                                r5.c((String) obj);
                            }
                        } else {
                            String path2 = sQLiteDatabase2.getPath();
                            if (path2 != null) {
                                r5.c(path2);
                            }
                        }
                    }
                } catch (SQLiteException unused) {
                }
                try {
                    jyVar.close();
                } catch (IOException unused2) {
                }
                if (attachedDbs != null) {
                    return;
                }
            }
        });
        r5Var.getClass();
        this.d = context;
        this.e = g81Var;
        this.f = r5Var;
        this.g = z;
        if (str == null) {
            string = UUID.randomUUID().toString();
            string.getClass();
        } else {
            string = str;
        }
        this.i = new il0(string, context.getCacheDir(), false);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        il0 il0Var = this.i;
        try {
            il0Var.a(il0Var.a);
            super.close();
            this.e.e = null;
            this.j = false;
        } finally {
            il0Var.b();
        }
    }

    public final jy e(boolean z) throws IOException {
        il0 il0Var = this.i;
        try {
            il0Var.a((this.j || getDatabaseName() == null) ? false : true);
            this.h = false;
            SQLiteDatabase sQLiteDatabaseJ = j(z);
            if (!this.h) {
                jy jyVarH = h(sQLiteDatabaseJ);
                il0Var.b();
                return jyVarH;
            }
            close();
            jy jyVarE = e(z);
            il0Var.b();
            return jyVarE;
        } catch (Throwable th) {
            il0Var.b();
            throw th;
        }
    }

    public final jy h(SQLiteDatabase sQLiteDatabase) {
        g81 g81Var = this.e;
        g81Var.getClass();
        jy jyVar = (jy) g81Var.e;
        if (jyVar != null && jyVar.d.equals(sQLiteDatabase)) {
            return jyVar;
        }
        jy jyVar2 = new jy(sQLiteDatabase);
        g81Var.e = jyVar2;
        return jyVar2;
    }

    public final SQLiteDatabase j(boolean z) throws Throwable {
        SQLiteDatabase readableDatabase;
        SQLiteDatabase readableDatabase2;
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z2 = this.j;
        Context context = this.d;
        if (databaseName != null && !z2 && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
            }
        }
        try {
            if (z) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                writableDatabase.getClass();
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase3 = getReadableDatabase();
            readableDatabase3.getClass();
            return readableDatabase3;
        } catch (Throwable unused) {
            super.close();
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                if (z) {
                    readableDatabase2 = getWritableDatabase();
                    readableDatabase2.getClass();
                } else {
                    readableDatabase2 = getReadableDatabase();
                    readableDatabase2.getClass();
                }
                return readableDatabase2;
            } catch (Throwable th) {
                super.close();
                if (th instanceof ly) {
                    ly lyVar = th;
                    int iU = gg0.u(lyVar.d);
                    Throwable th2 = lyVar.e;
                    if (iU == 0 || iU == 1 || iU == 2 || iU == 3 || !(th2 instanceof SQLiteException)) {
                        throw th2;
                    }
                } else if (!(th instanceof SQLiteException) || databaseName == null || !this.g) {
                    throw th;
                }
                context.deleteDatabase(databaseName);
                try {
                    if (z) {
                        readableDatabase = getWritableDatabase();
                        readableDatabase.getClass();
                    } else {
                        readableDatabase = getReadableDatabase();
                        readableDatabase.getClass();
                    }
                    return readableDatabase;
                } catch (ly e) {
                    throw e.e;
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        boolean z = this.h;
        r5 r5Var = this.f;
        if (!z && r5Var.b != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            h(sQLiteDatabase);
            r5Var.getClass();
        } catch (Throwable th) {
            throw new ly(1, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        try {
            this.f.g(h(sQLiteDatabase));
        } catch (Throwable th) {
            throw new ly(2, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        this.h = true;
        try {
            this.f.i(h(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new ly(4, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        if (!this.h) {
            try {
                this.f.h(h(sQLiteDatabase));
            } catch (Throwable th) {
                throw new ly(5, th);
            }
        }
        this.j = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        this.h = true;
        try {
            this.f.i(h(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new ly(3, th);
        }
    }
}
