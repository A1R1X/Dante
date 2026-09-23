package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class l8 extends zu0 implements Map {
    public k8 k;

    public l8(zu0 zu0Var) {
        int i = zu0Var.f;
        b(i);
        if (this.f != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(zu0Var.h(i2), zu0Var.j(i2));
            }
        } else if (i > 0) {
            System.arraycopy(zu0Var.d, 0, this.d, 0, i);
            System.arraycopy(zu0Var.e, 0, this.e, 0, i << 1);
            this.f = i;
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        int i = 0;
        if (this.k == null) {
            this.k = new k8(0, this);
        }
        k8 k8Var = this.k;
        if (((ja0) k8Var.a) == null) {
            k8Var.a = new ja0(k8Var, i);
        }
        return (ja0) k8Var.a;
    }

    @Override // java.util.Map
    public final Set keySet() {
        if (this.k == null) {
            this.k = new k8(0, this);
        }
        k8 k8Var = this.k;
        if (((ja0) k8Var.b) == null) {
            k8Var.b = new ja0(k8Var, 1);
        }
        return (ja0) k8Var.b;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.f);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        if (this.k == null) {
            this.k = new k8(0, this);
        }
        k8 k8Var = this.k;
        if (((la0) k8Var.c) == null) {
            k8Var.c = new la0(k8Var);
        }
        return (la0) k8Var.c;
    }
}
