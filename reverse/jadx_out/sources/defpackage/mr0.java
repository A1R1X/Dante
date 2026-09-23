package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class mr0 implements Iterable {
    public jr0 d;
    public jr0 e;
    public final WeakHashMap f = new WeakHashMap();
    public int g = 0;

    public jr0 a(Object obj) {
        jr0 jr0Var = this.d;
        while (jr0Var != null && !jr0Var.d.equals(obj)) {
            jr0Var = jr0Var.f;
        }
        return jr0Var;
    }

    public Object b(Object obj) {
        jr0 jr0VarA = a(obj);
        if (jr0VarA == null) {
            return null;
        }
        this.g--;
        WeakHashMap weakHashMap = this.f;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((lr0) it.next()).a(jr0VarA);
            }
        }
        jr0 jr0Var = jr0VarA.g;
        jr0 jr0Var2 = jr0VarA.f;
        if (jr0Var != null) {
            jr0Var.f = jr0Var2;
        } else {
            this.d = jr0Var2;
        }
        jr0 jr0Var3 = jr0VarA.f;
        if (jr0Var3 != null) {
            jr0Var3.g = jr0Var;
        } else {
            this.e = jr0Var;
        }
        jr0VarA.f = null;
        jr0VarA.g = null;
        return jr0VarA.e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0050, code lost:
    
        if (((defpackage.ir0) r6).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0052, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0053, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 1
            if (r6 != r5) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof defpackage.mr0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            mr0 r6 = (defpackage.mr0) r6
            int r1 = r5.g
            int r3 = r6.g
            if (r1 == r3) goto L13
            return r2
        L13:
            java.util.Iterator r5 = r5.iterator()
            java.util.Iterator r6 = r6.iterator()
        L1b:
            r1 = r5
            ir0 r1 = (defpackage.ir0) r1
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L44
            r3 = r6
            ir0 r3 = (defpackage.ir0) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L44
            java.lang.Object r1 = r1.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r3 = r3.next()
            if (r1 != 0) goto L3b
            if (r3 != 0) goto L43
        L3b:
            if (r1 == 0) goto L1b
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L1b
        L43:
            return r2
        L44:
            boolean r5 = r1.hasNext()
            if (r5 != 0) goto L53
            ir0 r6 = (defpackage.ir0) r6
            boolean r5 = r6.hasNext()
            if (r5 != 0) goto L53
            return r0
        L53:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr0.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            ir0 ir0Var = (ir0) it;
            if (!ir0Var.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) ir0Var.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ir0 ir0Var = new ir0(this.d, this.e, 0);
        this.f.put(ir0Var, Boolean.FALSE);
        return ir0Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            ir0 ir0Var = (ir0) it;
            if (!ir0Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) ir0Var.next()).toString());
            if (ir0Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
