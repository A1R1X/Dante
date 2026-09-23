package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.BitSet;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ju0 {
    public final ru0[] a = new ru0[4];
    public final Matrix[] b = new Matrix[4];
    public final Matrix[] c = new Matrix[4];
    public final PointF d = new PointF();
    public final Path e = new Path();
    public final Path f = new Path();
    public final ru0 g = new ru0();
    public final float[] h = new float[2];
    public final float[] i = new float[2];
    public final Path j = new Path();
    public final Path k = new Path();
    public final boolean l = true;

    public ju0() {
        for (int i = 0; i < 4; i++) {
            this.a[i] = new ru0();
            this.b[i] = new Matrix();
            this.c[i] = new Matrix();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v5 */
    public final void a(hu0 hu0Var, float f, RectF rectF, g81 g81Var, Path path) {
        Matrix[] matrixArr;
        float[] fArr;
        int i;
        ru0[] ru0VarArr;
        Matrix[] matrixArr2;
        boolean z;
        float f2;
        boolean z2;
        int i2;
        path.rewind();
        Path path2 = this.e;
        path2.rewind();
        Path path3 = this.f;
        path3.rewind();
        path3.addRect(rectF, Path.Direction.CW);
        int i3 = 0;
        while (true) {
            matrixArr = this.c;
            fArr = this.h;
            ru0VarArr = this.a;
            matrixArr2 = this.b;
            z = 0;
            if (i3 >= 4) {
                break;
            }
            yk ykVar = i3 != 1 ? i3 != 2 ? i3 != 3 ? hu0Var.f : hu0Var.e : hu0Var.h : hu0Var.g;
            a40 a40Var = i3 != 1 ? i3 != 2 ? i3 != 3 ? hu0Var.b : hu0Var.a : hu0Var.d : hu0Var.c;
            ru0 ru0Var = ru0VarArr[i3];
            a40Var.getClass();
            a40Var.s(ru0Var, f, ykVar.a(rectF));
            int i4 = i3 + 1;
            float f3 = (i4 % 4) * 90;
            matrixArr2[i3].reset();
            PointF pointF = this.d;
            if (i3 == 1) {
                i2 = i3;
                pointF.set(rectF.right, rectF.bottom);
            } else if (i3 == 2) {
                i2 = i3;
                pointF.set(rectF.left, rectF.bottom);
            } else if (i3 != 3) {
                i2 = i3;
                pointF.set(rectF.right, rectF.top);
            } else {
                i2 = i3;
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i2].setTranslate(pointF.x, pointF.y);
            matrixArr2[i2].preRotate(f3);
            ru0 ru0Var2 = ru0VarArr[i2];
            fArr[0] = ru0Var2.b;
            fArr[1] = ru0Var2.c;
            matrixArr2[i2].mapPoints(fArr);
            matrixArr[i2].reset();
            matrixArr[i2].setTranslate(fArr[0], fArr[1]);
            matrixArr[i2].preRotate(f3);
            i3 = i4;
        }
        int i5 = 0;
        for (i = 4; i5 < i; i = 4) {
            ru0 ru0Var3 = ru0VarArr[i5];
            ru0Var3.getClass();
            fArr[z] = 0.0f;
            fArr[1] = ru0Var3.a;
            matrixArr2[i5].mapPoints(fArr);
            if (i5 == 0) {
                path.moveTo(fArr[z], fArr[1]);
            } else {
                path.lineTo(fArr[z], fArr[1]);
            }
            ru0VarArr[i5].b(matrixArr2[i5], path);
            if (g81Var != null) {
                ru0 ru0Var4 = ru0VarArr[i5];
                Matrix matrix = matrixArr2[i5];
                mb0 mb0Var = (mb0) g81Var.e;
                f2 = 0.0f;
                BitSet bitSet = mb0Var.g;
                ru0Var4.getClass();
                bitSet.set(i5, z);
                qu0[] qu0VarArr = mb0Var.e;
                ru0Var4.a(ru0Var4.e);
                qu0VarArr[i5] = new ku0(new ArrayList(ru0Var4.g), new Matrix(matrix));
            } else {
                f2 = 0.0f;
            }
            int i6 = i5 + 1;
            int i7 = i6 % 4;
            ru0 ru0Var5 = ru0VarArr[i5];
            fArr[0] = ru0Var5.b;
            fArr[1] = ru0Var5.c;
            matrixArr2[i5].mapPoints(fArr);
            ru0 ru0Var6 = ru0VarArr[i7];
            ru0Var6.getClass();
            float[] fArr2 = this.i;
            fArr2[0] = f2;
            fArr2[1] = ru0Var6.a;
            matrixArr2[i7].mapPoints(fArr2);
            Matrix[] matrixArr3 = matrixArr;
            ru0[] ru0VarArr2 = ru0VarArr;
            float fMax = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, f2);
            ru0 ru0Var7 = ru0VarArr2[i5];
            fArr[0] = ru0Var7.b;
            fArr[1] = ru0Var7.c;
            matrixArr2[i5].mapPoints(fArr);
            if (i5 == 1 || i5 == 3) {
                Math.abs(rectF.centerX() - fArr[0]);
            } else {
                Math.abs(rectF.centerY() - fArr[1]);
            }
            ru0 ru0Var8 = this.g;
            ru0Var8.d(0.0f, 270.0f, 0.0f);
            (i5 != 1 ? i5 != 2 ? i5 != 3 ? hu0Var.j : hu0Var.i : hu0Var.l : hu0Var.k).getClass();
            ru0Var8.c(fMax, 0.0f);
            Path path4 = this.j;
            path4.reset();
            ru0Var8.b(matrixArr3[i5], path4);
            if (this.l && (b(path4, i5) || b(path4, i7))) {
                path4.op(path4, path3, Path.Op.DIFFERENCE);
                fArr[0] = 0.0f;
                fArr[1] = ru0Var8.a;
                matrixArr3[i5].mapPoints(fArr);
                path2.moveTo(fArr[0], fArr[1]);
                ru0Var8.b(matrixArr3[i5], path2);
            } else {
                ru0Var8.b(matrixArr3[i5], path);
            }
            if (g81Var != null) {
                Matrix matrix2 = matrixArr3[i5];
                mb0 mb0Var2 = (mb0) g81Var.e;
                z2 = false;
                mb0Var2.g.set(i5 + 4, false);
                qu0[] qu0VarArr2 = mb0Var2.f;
                ru0Var8.a(ru0Var8.e);
                qu0VarArr2[i5] = new ku0(new ArrayList(ru0Var8.g), new Matrix(matrix2));
            } else {
                z2 = false;
            }
            i5 = i6;
            z = z2;
            ru0VarArr = ru0VarArr2;
            matrixArr = matrixArr3;
        }
        path.close();
        path2.close();
        if (path2.isEmpty()) {
            return;
        }
        path.op(path2, Path.Op.UNION);
    }

    public final boolean b(Path path, int i) {
        Path path2 = this.k;
        path2.reset();
        this.a[i].b(this.b[i], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }
}
