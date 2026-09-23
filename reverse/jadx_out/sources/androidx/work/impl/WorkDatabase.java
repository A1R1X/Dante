package androidx.work.impl;

import android.database.Cursor;
import android.os.Looper;
import defpackage.a40;
import defpackage.au;
import defpackage.bl0;
import defpackage.bu;
import defpackage.du;
import defpackage.f40;
import defpackage.fa1;
import defpackage.fo;
import defpackage.ga1;
import defpackage.jx0;
import defpackage.jy;
import defpackage.lx0;
import defpackage.mo;
import defpackage.na1;
import defpackage.pa1;
import defpackage.s7;
import defpackage.sm;
import defpackage.vx0;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class WorkDatabase {
    public volatile jy a;
    public Executor b;
    public jx0 c;
    public boolean e;
    public List f;
    public final Map j;
    public final LinkedHashMap k;
    public final f40 d = d();
    public final LinkedHashMap g = new LinkedHashMap();
    public final ReentrantReadWriteLock h = new ReentrantReadWriteLock();
    public final ThreadLocal i = new ThreadLocal();

    public WorkDatabase() {
        Map mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        mapSynchronizedMap.getClass();
        this.j = mapSynchronizedMap;
        this.k = new LinkedHashMap();
    }

    public static Object r(Class cls, jx0 jx0Var) {
        if (cls.isInstance(jx0Var)) {
            return jx0Var;
        }
        if (jx0Var instanceof fo) {
            return r(cls, ((fo) jx0Var).e());
        }
        return null;
    }

    public final void a() {
        if (!this.e && Looper.getMainLooper().getThread() == Thread.currentThread()) {
            s7.q("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public final void b() {
        if (h().u().A() || this.i.get() == null) {
            return;
        }
        s7.q("Cannot access database on a different coroutine context inherited from a suspending transaction.");
    }

    public final void c() {
        a();
        a();
        jy jyVarU = h().u();
        this.d.d(jyVarU);
        if (jyVarU.B()) {
            jyVarU.h();
        } else {
            jyVarU.e();
        }
    }

    public abstract f40 d();

    public abstract jx0 e(sm smVar);

    public abstract mo f();

    public List g(Map map) {
        map.getClass();
        return au.d;
    }

    public final jx0 h() {
        jx0 jx0Var = this.c;
        if (jx0Var != null) {
            return jx0Var;
        }
        a40.H("internalOpenHelper");
        throw null;
    }

    public Set i() {
        return du.d;
    }

    public Map j() {
        return bu.d;
    }

    public final void k() {
        h().u().l();
        if (h().u().A()) {
            return;
        }
        f40 f40Var = this.d;
        if (f40Var.f.compareAndSet(false, true)) {
            Executor executor = f40Var.a.b;
            if (executor != null) {
                executor.execute(f40Var.m);
            } else {
                a40.H("internalQueryExecutor");
                throw null;
            }
        }
    }

    public abstract bl0 l();

    public final Cursor m(lx0 lx0Var) {
        a();
        b();
        return h().u().C(lx0Var);
    }

    public final Object n(Callable callable) {
        c();
        try {
            Object objCall = callable.call();
            p();
            return objCall;
        } finally {
            k();
        }
    }

    public final void o(Runnable runnable) {
        c();
        try {
            runnable.run();
            p();
        } finally {
            k();
        }
    }

    public final void p() {
        h().u().D();
    }

    public abstract vx0 q();

    public abstract fa1 s();

    public abstract ga1 t();

    public abstract na1 u();

    public abstract pa1 v();
}
