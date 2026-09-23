package defpackage;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class hs0 extends is0 {
    public static vv B(gs0 gs0Var, cz czVar) {
        return new vv(gs0Var, true, czVar);
    }

    public static String C(gs0 gs0Var, String str) {
        gs0Var.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        for (Object obj : gs0Var) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) str);
            }
            z11.a(sb, obj, null);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static fq D(gs0 gs0Var, cz czVar) {
        return new fq(gs0Var, czVar, 1);
    }

    public static vv E(gs0 gs0Var, cz czVar) {
        return new vv(new fq(gs0Var, czVar, 1), false, new gj0(4));
    }

    public static fq F(gs0 gs0Var, Comparator comparator) {
        return new fq(gs0Var, comparator, 2);
    }

    public static gs0 G(gs0 gs0Var, int i) {
        if (i >= 0) {
            return i == 0 ? cu.a : gs0Var instanceof hs ? ((hs) gs0Var).a(i) : new gs(gs0Var, i, 1);
        }
        s7.c(gg0.b(i, "Requested element count ", " is less than zero."));
        return null;
    }

    public static List H(gs0 gs0Var) {
        gs0Var.getClass();
        Iterator it = gs0Var.iterator();
        if (!it.hasNext()) {
            return au.d;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return sn0.z(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static LinkedHashSet I(fq fqVar) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = fqVar.b.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((cz) fqVar.c).h(it.next()));
        }
        return linkedHashSet;
    }

    public static Set J(vv vvVar) {
        uv uvVar = new uv(vvVar);
        if (!uvVar.hasNext()) {
            return du.d;
        }
        Object next = uvVar.next();
        if (!uvVar.hasNext()) {
            return ym.E(next);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(next);
        while (uvVar.hasNext()) {
            linkedHashSet.add(uvVar.next());
        }
        return linkedHashSet;
    }
}
