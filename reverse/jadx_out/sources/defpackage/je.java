package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class je {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public je(HashMap map) {
        this.b = map;
        for (Map.Entry entry : map.entrySet()) {
            z50 z50Var = (z50) entry.getValue();
            List arrayList = (List) this.a.get(z50Var);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.a.put(z50Var, arrayList);
            }
            arrayList.add((ke) entry.getKey());
        }
    }

    public static void a(List list, f60 f60Var, z50 z50Var, e60 e60Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ke keVar = (ke) list.get(size);
                Method method = keVar.b;
                try {
                    int i = keVar.a;
                    if (i == 0) {
                        method.invoke(e60Var, null);
                    } else if (i == 1) {
                        method.invoke(e60Var, f60Var);
                    } else if (i == 2) {
                        method.invoke(e60Var, f60Var, z50Var);
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e2) {
                    throw new RuntimeException("Failed to call observer method", e2.getCause());
                }
            }
        }
    }
}
