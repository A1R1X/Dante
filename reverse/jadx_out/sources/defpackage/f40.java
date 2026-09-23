package defpackage;

import android.database.SQLException;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class f40 {
    public static final String[] n = {"UPDATE", "DELETE", "INSERT"};
    public final WorkDatabase_Impl a;
    public final HashMap b;
    public final HashMap c;
    public final LinkedHashMap d;
    public final String[] e;
    public final AtomicBoolean f = new AtomicBoolean(false);
    public volatile boolean g;
    public volatile py h;
    public final d40 i;
    public final mr0 j;
    public final Object k;
    public final Object l;
    public final z8 m;

    public f40(WorkDatabase_Impl workDatabase_Impl, HashMap map, HashMap map2, String... strArr) {
        String lowerCase;
        this.a = workDatabase_Impl;
        this.b = map;
        this.c = map2;
        this.i = new d40(strArr.length);
        Collections.newSetFromMap(new IdentityHashMap()).getClass();
        this.j = new mr0();
        this.k = new Object();
        this.l = new Object();
        this.d = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.US;
            String strJ = gg0.j(locale, str, locale);
            this.d.put(strJ, Integer.valueOf(i));
            String str2 = (String) this.b.get(strArr[i]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                strJ = lowerCase;
            }
            strArr2[i] = strJ;
        }
        this.e = strArr2;
        for (Map.Entry entry : this.b.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.US;
            String strJ2 = gg0.j(locale2, str3, locale2);
            if (this.d.containsKey(strJ2)) {
                String lowerCase2 = ((String) entry.getKey()).toLowerCase(locale2);
                lowerCase2.getClass();
                LinkedHashMap linkedHashMap = this.d;
                linkedHashMap.put(lowerCase2, na0.T(linkedHashMap, strJ2));
            }
        }
        this.m = new z8(9, this);
    }

    public final boolean a() {
        jy jyVar = this.a.a;
        if (jyVar == null || !jyVar.d.isOpen()) {
            return false;
        }
        if (!this.g) {
            this.a.h().u();
        }
        if (this.g) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    public final void b(fa1 fa1Var) {
        e40 e40Var;
        boolean z;
        WorkDatabase_Impl workDatabase_Impl;
        jy jyVar;
        synchronized (this.j) {
            e40Var = (e40) this.j.b(fa1Var);
        }
        if (e40Var != null) {
            d40 d40Var = this.i;
            int[] iArr = e40Var.b;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            d40Var.getClass();
            synchronized (d40Var) {
                z = false;
                for (int i : iArrCopyOf) {
                    long[] jArr = d40Var.a;
                    long j = jArr[i];
                    jArr[i] = j - 1;
                    if (j == 1) {
                        d40Var.d = true;
                        z = true;
                    }
                }
            }
            if (z && (jyVar = (workDatabase_Impl = this.a).a) != null && jyVar.d.isOpen()) {
                d(workDatabase_Impl.h().u());
            }
        }
    }

    public final void c(jy jyVar, int i) throws SQLException {
        jyVar.p("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i + ", 0)");
        String str = this.e[i];
        for (int i2 = 0; i2 < 3; i2++) {
            String str2 = n[i2];
            jyVar.p("CREATE TEMP TRIGGER IF NOT EXISTS " + ym.t(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i + " AND invalidated = 0; END");
        }
    }

    public final void d(jy jyVar) {
        jyVar.getClass();
        if (jyVar.A()) {
            return;
        }
        try {
            ReentrantReadWriteLock.ReadLock lock = this.a.h.readLock();
            lock.getClass();
            lock.lock();
            try {
                synchronized (this.k) {
                    int[] iArrA = this.i.a();
                    if (iArrA != null) {
                        if (jyVar.B()) {
                            jyVar.h();
                        } else {
                            jyVar.e();
                        }
                        try {
                            int length = iArrA.length;
                            int i = 0;
                            int i2 = 0;
                            while (i < length) {
                                int i3 = iArrA[i];
                                int i4 = i2 + 1;
                                if (i3 == 1) {
                                    c(jyVar, i2);
                                } else if (i3 == 2) {
                                    String str = this.e[i2];
                                    String[] strArr = n;
                                    for (int i5 = 0; i5 < 3; i5++) {
                                        jyVar.p("DROP TRIGGER IF EXISTS ".concat(ym.t(str, strArr[i5])));
                                    }
                                }
                                i++;
                                i2 = i4;
                            }
                            jyVar.D();
                            jyVar.l();
                        } catch (Throwable th) {
                            jyVar.l();
                            throw th;
                        }
                    }
                }
            } finally {
                lock.unlock();
            }
        } catch (SQLiteException e) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
        } catch (IllegalStateException e2) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e2);
        }
    }
}
