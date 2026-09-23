package defpackage;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class qs0 extends ym {
    public static LinkedHashSet T(String str, Set set) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(na0.U(set.size()));
        boolean z = false;
        for (Object obj : set) {
            boolean z2 = true;
            if (!z && a40.a(obj, str)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                linkedHashSet.add(obj);
            }
        }
        return linkedHashSet;
    }

    public static LinkedHashSet U(Set set, Iterable iterable) {
        set.getClass();
        iterable.getClass();
        Integer numValueOf = iterable instanceof Collection ? Integer.valueOf(((Collection) iterable).size()) : null;
        LinkedHashSet linkedHashSet = new LinkedHashSet(na0.U(numValueOf != null ? set.size() + numValueOf.intValue() : set.size() * 2));
        linkedHashSet.addAll(set);
        og.i0(iterable, linkedHashSet);
        return linkedHashSet;
    }

    public static Set V(Object... objArr) {
        int length = objArr.length;
        if (length == 0) {
            return du.d;
        }
        if (length == 1) {
            return ym.E(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(na0.U(objArr.length));
        o8.Y(objArr, linkedHashSet);
        return linkedHashSet;
    }
}
