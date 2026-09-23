package defpackage;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class na0 extends nf0 {
    public static Object T(LinkedHashMap linkedHashMap, String str) {
        linkedHashMap.getClass();
        Object obj = linkedHashMap.get(str);
        if (obj != null || linkedHashMap.containsKey(str)) {
            return obj;
        }
        throw new NoSuchElementException("Key " + ((Object) str) + " is missing in the map.");
    }

    public static int U(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static final void V(AbstractMap abstractMap, ug0[] ug0VarArr) {
        for (ug0 ug0Var : ug0VarArr) {
            abstractMap.put(ug0Var.d, ug0Var.e);
        }
    }

    public static Map W(vv vvVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        uv uvVar = new uv(vvVar);
        while (uvVar.hasNext()) {
            ug0 ug0Var = (ug0) uvVar.next();
            linkedHashMap.put(ug0Var.d, ug0Var.e);
        }
        int size = linkedHashMap.size();
        if (size == 0) {
            return bu.d;
        }
        if (size != 1) {
            return linkedHashMap;
        }
        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public static Map X(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return bu.d;
        }
        int i = 0;
        if (size == 1) {
            ug0 ug0Var = (ug0) arrayList.get(0);
            ug0Var.getClass();
            Map mapSingletonMap = Collections.singletonMap(ug0Var.d, ug0Var.e);
            mapSingletonMap.getClass();
            return mapSingletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(U(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            ug0 ug0Var2 = (ug0) obj;
            linkedHashMap.put(ug0Var2.d, ug0Var2.e);
        }
        return linkedHashMap;
    }
}
