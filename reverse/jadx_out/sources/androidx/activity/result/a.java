package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import defpackage.a60;
import defpackage.d60;
import defpackage.f60;
import defpackage.gg0;
import defpackage.j2;
import defpackage.k2;
import defpackage.m2;
import defpackage.n2;
import defpackage.o2;
import defpackage.on0;
import defpackage.p2;
import defpackage.sn0;
import defpackage.z50;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class a {
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public final transient HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final Bundle g = new Bundle();

    public final boolean a(int i, int i2, Intent intent) {
        String str = (String) this.a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        o2 o2Var = (o2) this.e.get(str);
        if (o2Var != null) {
            k2 k2Var = o2Var.a;
            if (this.d.contains(str)) {
                k2Var.a(o2Var.b.I(intent, i2));
                this.d.remove(str);
                return true;
            }
        }
        this.f.remove(str);
        this.g.putParcelable(str, new j2(intent, i2));
        return true;
    }

    public abstract void b(int i, sn0 sn0Var, Object obj);

    public final m2 c(final String str, androidx.activity.a aVar, final sn0 sn0Var, final k2 k2Var) {
        androidx.lifecycle.a aVar2 = aVar.g;
        if (aVar2.d.compareTo(a60.g) >= 0) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(aVar);
            a60 a60Var = aVar2.d;
            sb.append(" is attempting to register while current state is ");
            sb.append(a60Var);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString());
        }
        e(str);
        HashMap map = this.c;
        p2 p2Var = (p2) map.get(str);
        if (p2Var == null) {
            p2Var = new p2(aVar2);
        }
        d60 d60Var = new d60() { // from class: androidx.activity.result.ActivityResultRegistry$1
            @Override // defpackage.d60
            public final void c(f60 f60Var, z50 z50Var) {
                boolean zEquals = z50.ON_START.equals(z50Var);
                String str2 = str;
                a aVar3 = this.g;
                if (!zEquals) {
                    if (z50.ON_STOP.equals(z50Var)) {
                        aVar3.e.remove(str2);
                        return;
                    } else {
                        if (z50.ON_DESTROY.equals(z50Var)) {
                            aVar3.f(str2);
                            return;
                        }
                        return;
                    }
                }
                HashMap map2 = aVar3.e;
                Bundle bundle = aVar3.g;
                HashMap map3 = aVar3.f;
                k2 k2Var2 = k2Var;
                sn0 sn0Var2 = sn0Var;
                map2.put(str2, new o2(k2Var2, sn0Var2));
                if (map3.containsKey(str2)) {
                    Object obj = map3.get(str2);
                    map3.remove(str2);
                    k2Var2.a(obj);
                }
                j2 j2Var = (j2) bundle.getParcelable(str2);
                if (j2Var != null) {
                    bundle.remove(str2);
                    k2Var2.a(sn0Var2.I(j2Var.e, j2Var.d));
                }
            }
        };
        p2Var.a.a(d60Var);
        p2Var.b.add(d60Var);
        map.put(str, p2Var);
        return new m2(this, str, sn0Var);
    }

    public final n2 d(String str, sn0 sn0Var, k2 k2Var) {
        e(str);
        this.e.put(str, new o2(k2Var, sn0Var));
        HashMap map = this.f;
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            map.remove(str);
            k2Var.a(obj);
        }
        Bundle bundle = this.g;
        j2 j2Var = (j2) bundle.getParcelable(str);
        if (j2Var != null) {
            bundle.remove(str);
            k2Var.a(sn0Var.I(j2Var.e, j2Var.d));
        }
        return new n2(this, str, sn0Var);
    }

    public final void e(String str) {
        HashMap map = this.b;
        if (((Integer) map.get(str)) != null) {
            return;
        }
        int iH = on0.d.h(2147418112);
        while (true) {
            int i = iH + 65536;
            Integer numValueOf = Integer.valueOf(i);
            HashMap map2 = this.a;
            if (!map2.containsKey(numValueOf)) {
                map2.put(Integer.valueOf(i), str);
                map.put(str, Integer.valueOf(i));
                return;
            }
            iH = on0.d.h(2147418112);
        }
    }

    public final void f(String str) {
        Integer num;
        if (!this.d.contains(str) && (num = (Integer) this.b.remove(str)) != null) {
            this.a.remove(num);
        }
        this.e.remove(str);
        HashMap map = this.f;
        if (map.containsKey(str)) {
            StringBuilder sbK = gg0.k("Dropping pending result for request ", str, ": ");
            sbK.append(map.get(str));
            Log.w("ActivityResultRegistry", sbK.toString());
            map.remove(str);
        }
        Bundle bundle = this.g;
        if (bundle.containsKey(str)) {
            StringBuilder sbK2 = gg0.k("Dropping pending result for request ", str, ": ");
            sbK2.append(bundle.getParcelable(str));
            Log.w("ActivityResultRegistry", sbK2.toString());
            bundle.remove(str);
        }
        HashMap map2 = this.c;
        p2 p2Var = (p2) map2.get(str);
        if (p2Var != null) {
            ArrayList arrayList = p2Var.b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                p2Var.a.f((d60) obj);
            }
            arrayList.clear();
            map2.remove(str);
        }
    }
}
