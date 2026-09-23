package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class vq0 implements lx0, kx0 {
    public static final TreeMap l = new TreeMap();
    public final int d;
    public volatile String e;
    public final long[] f;
    public final double[] g;
    public final String[] h;
    public final byte[][] i;
    public final int[] j;
    public int k;

    public vq0(int i) {
        this.d = i;
        int i2 = i + 1;
        this.j = new int[i2];
        this.f = new long[i2];
        this.g = new double[i2];
        this.h = new String[i2];
        this.i = new byte[i2][];
    }

    public static final vq0 j(String str, int i) {
        TreeMap treeMap = l;
        synchronized (treeMap) {
            Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i));
            if (entryCeilingEntry == null) {
                vq0 vq0Var = new vq0(i);
                vq0Var.e = str;
                vq0Var.k = i;
                return vq0Var;
            }
            treeMap.remove(entryCeilingEntry.getKey());
            vq0 vq0Var2 = (vq0) entryCeilingEntry.getValue();
            vq0Var2.getClass();
            vq0Var2.e = str;
            vq0Var2.k = i;
            return vq0Var2;
        }
    }

    @Override // defpackage.lx0
    public final String e() {
        String str = this.e;
        if (str != null) {
            return str;
        }
        s7.q("Required value was null.");
        return null;
    }

    @Override // defpackage.kx0
    public final void f(int i) {
        this.j[i] = 1;
    }

    @Override // defpackage.lx0
    public final void h(kx0 kx0Var) {
        int i = this.k;
        if (1 > i) {
            return;
        }
        int i2 = 1;
        while (true) {
            int i3 = this.j[i2];
            if (i3 == 1) {
                kx0Var.f(i2);
            } else if (i3 == 2) {
                kx0Var.n(i2, this.f[i2]);
            } else if (i3 == 3) {
                kx0Var.i(i2, this.g[i2]);
            } else if (i3 == 4) {
                String str = this.h[i2];
                if (str == null) {
                    s7.h("Required value was null.");
                    return;
                }
                kx0Var.r(str, i2);
            } else if (i3 == 5) {
                byte[] bArr = this.i[i2];
                if (bArr == null) {
                    s7.h("Required value was null.");
                    return;
                }
                kx0Var.q(i2, bArr);
            }
            if (i2 == i) {
                return;
            } else {
                i2++;
            }
        }
    }

    @Override // defpackage.kx0
    public final void i(int i, double d) {
        this.j[i] = 3;
        this.g[i] = d;
    }

    public final void l() {
        TreeMap treeMap = l;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.d), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                it.getClass();
                while (true) {
                    int i = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i;
                }
            }
        }
    }

    @Override // defpackage.kx0
    public final void n(int i, long j) {
        this.j[i] = 2;
        this.f[i] = j;
    }

    @Override // defpackage.kx0
    public final void q(int i, byte[] bArr) {
        this.j[i] = 5;
        this.i[i] = bArr;
    }

    @Override // defpackage.kx0
    public final void r(String str, int i) {
        str.getClass();
        this.j[i] = 4;
        this.h[i] = str;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
