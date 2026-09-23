package defpackage;

import java.lang.ref.Reference;
import java.lang.ref.SoftReference;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class z9 extends h8 {
    public final w9 b = new w9();

    public z9() {
        new w9();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.h8
    public final byte[] a(int i) {
        x9 x9Var;
        Object obj;
        w9 w9Var = this.b;
        Object obj2 = null;
        if (i >= 32768) {
            synchronized (w9Var) {
                x9Var = (x9) w9Var.get(Integer.valueOf(i));
            }
            if (x9Var != null) {
                while (true) {
                    synchronized (x9Var) {
                        Object[] objArr = x9Var.a;
                        int i2 = x9Var.b;
                        obj = objArr[i2];
                        objArr[i2] = null;
                        x9Var.b = (i2 - 1) & 511;
                    }
                    Reference reference = (Reference) obj;
                    if (reference == null) {
                        break;
                    }
                    Object obj3 = reference.get();
                    if (obj3 != null) {
                        obj2 = obj3;
                        break;
                    }
                }
            }
        }
        byte[] bArr = (byte[]) obj2;
        return bArr == null ? new byte[i] : bArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.h8
    public final void b(byte[] bArr) {
        x9 x9Var;
        w9 w9Var = this.b;
        int length = bArr.length;
        if (length < 32768) {
            return;
        }
        synchronized (w9Var) {
            try {
                x9Var = (x9) w9Var.get(Integer.valueOf(length));
                if (x9Var == null) {
                    x9Var = new x9();
                    w9Var.put(Integer.valueOf(length), x9Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        SoftReference softReference = new SoftReference(bArr);
        synchronized (x9Var) {
            int i = (x9Var.b + 1) & 511;
            x9Var.b = i;
            x9Var.a[i] = softReference;
        }
    }
}
