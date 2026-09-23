package defpackage;

import android.content.res.ColorStateList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class qv0 implements Cloneable {
    public static final Object g = new Object();
    public int[] d;
    public Object[] e;
    public int f;

    public qv0() {
        int i;
        int i2 = 4;
        while (true) {
            i = 40;
            if (i2 >= 32) {
                break;
            }
            int i3 = (1 << i2) - 12;
            if (40 <= i3) {
                i = i3;
                break;
            }
            i2++;
        }
        int i4 = i / 4;
        this.d = new int[i4];
        this.e = new Object[i4];
    }

    public final void a(int i, ColorStateList colorStateList) {
        int i2 = this.f;
        if (i2 != 0 && i <= this.d[i2 - 1]) {
            b(i, colorStateList);
            return;
        }
        if (i2 >= this.d.length) {
            int i3 = (i2 + 1) * 4;
            int i4 = 4;
            while (true) {
                if (i4 >= 32) {
                    break;
                }
                int i5 = (1 << i4) - 12;
                if (i3 <= i5) {
                    i3 = i5;
                    break;
                }
                i4++;
            }
            int i6 = i3 / 4;
            int[] iArr = new int[i6];
            Object[] objArr = new Object[i6];
            int[] iArr2 = this.d;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.e;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.d = iArr;
            this.e = objArr;
        }
        this.d[i2] = i;
        this.e[i2] = colorStateList;
        this.f = i2 + 1;
    }

    public final void b(int i, Object obj) {
        int iJ = c.j(this.f, i, this.d);
        if (iJ >= 0) {
            this.e[iJ] = obj;
            return;
        }
        int i2 = ~iJ;
        int i3 = this.f;
        if (i2 < i3) {
            Object[] objArr = this.e;
            if (objArr[i2] == g) {
                this.d[i2] = i;
                objArr[i2] = obj;
                return;
            }
        }
        if (i3 >= this.d.length) {
            int i4 = (i3 + 1) * 4;
            int i5 = 4;
            while (true) {
                if (i5 >= 32) {
                    break;
                }
                int i6 = (1 << i5) - 12;
                if (i4 <= i6) {
                    i4 = i6;
                    break;
                }
                i5++;
            }
            int i7 = i4 / 4;
            int[] iArr = new int[i7];
            Object[] objArr2 = new Object[i7];
            int[] iArr2 = this.d;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.e;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.d = iArr;
            this.e = objArr2;
        }
        int i8 = this.f - i2;
        if (i8 != 0) {
            int[] iArr3 = this.d;
            int i9 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i9, i8);
            Object[] objArr4 = this.e;
            System.arraycopy(objArr4, i2, objArr4, i9, this.f - i2);
        }
        this.d[i2] = i;
        this.e[i2] = obj;
        this.f++;
    }

    public final Object clone() {
        try {
            qv0 qv0Var = (qv0) super.clone();
            qv0Var.d = (int[]) this.d.clone();
            qv0Var.e = (Object[]) this.e.clone();
            return qv0Var;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final String toString() {
        int i = this.f;
        if (i <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i * 28);
        sb.append('{');
        for (int i2 = 0; i2 < this.f; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(this.d[i2]);
            sb.append('=');
            Object obj = this.e[i2];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
