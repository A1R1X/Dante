package defpackage;

import androidx.work.impl.WorkDatabase;
import java.lang.reflect.Array;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class ma0 {
    public Object a;
    public Object b;
    public Object c;

    public ma0(WorkDatabase workDatabase) {
        workDatabase.getClass();
        this.a = workDatabase;
        this.b = new AtomicBoolean(false);
        this.c = new ox0(new jc(4, this));
    }

    public static boolean l(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set2 = (Set) obj;
        try {
            if (set.size() == set2.size()) {
                return set.containsAll(set2);
            }
            return false;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public py a() {
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.a();
        if (((AtomicBoolean) this.b).compareAndSet(false, true)) {
            return (py) ((ox0) this.c).getValue();
        }
        String strK = k();
        workDatabase.getClass();
        workDatabase.a();
        workDatabase.b();
        return workDatabase.h().u().j(strK);
    }

    public abstract void b();

    public abstract Object c(int i, int i2);

    public abstract Map d();

    public abstract int e();

    public abstract int f(Object obj);

    public abstract int g(Object obj);

    public abstract void h(Object obj, Object obj2);

    public abstract void i(int i);

    public abstract Object j(int i, Object obj);

    public abstract String k();

    public void m(py pyVar) {
        pyVar.getClass();
        if (pyVar == ((py) ((ox0) this.c).getValue())) {
            ((AtomicBoolean) this.b).set(false);
        }
    }

    public Object[] n(Object[] objArr, int i) {
        int iE = e();
        if (objArr.length < iE) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), iE);
        }
        for (int i2 = 0; i2 < iE; i2++) {
            objArr[i2] = c(i2, i);
        }
        if (objArr.length > iE) {
            objArr[iE] = null;
        }
        return objArr;
    }
}
