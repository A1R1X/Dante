package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import defpackage.ba;
import defpackage.c61;
import defpackage.fn0;
import defpackage.sj;
import defpackage.zv;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class Flow extends c61 {
    public final zv m;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new int[32];
        this.j = new HashMap();
        this.f = context;
        super.g(attributeSet);
        zv zvVar = new zv();
        zvVar.s0 = 0;
        zvVar.t0 = 0;
        zvVar.u0 = 0;
        zvVar.v0 = 0;
        zvVar.w0 = 0;
        zvVar.x0 = 0;
        zvVar.y0 = false;
        zvVar.z0 = 0;
        zvVar.A0 = 0;
        zvVar.B0 = new ba();
        zvVar.C0 = null;
        zvVar.D0 = -1;
        zvVar.E0 = -1;
        zvVar.F0 = -1;
        zvVar.G0 = -1;
        zvVar.H0 = -1;
        zvVar.I0 = -1;
        zvVar.J0 = 0.5f;
        zvVar.K0 = 0.5f;
        zvVar.L0 = 0.5f;
        zvVar.M0 = 0.5f;
        zvVar.N0 = 0.5f;
        zvVar.O0 = 0.5f;
        zvVar.P0 = 0;
        zvVar.Q0 = 0;
        zvVar.R0 = 2;
        zvVar.S0 = 2;
        zvVar.T0 = 0;
        zvVar.U0 = -1;
        zvVar.V0 = 0;
        zvVar.W0 = new ArrayList();
        zvVar.X0 = null;
        zvVar.Y0 = null;
        zvVar.Z0 = null;
        zvVar.b1 = 0;
        this.m = zvVar;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, fn0.b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 0) {
                    this.m.V0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    zv zvVar2 = this.m;
                    int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    zvVar2.s0 = dimensionPixelSize;
                    zvVar2.t0 = dimensionPixelSize;
                    zvVar2.u0 = dimensionPixelSize;
                    zvVar2.v0 = dimensionPixelSize;
                } else if (index == 18) {
                    zv zvVar3 = this.m;
                    int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    zvVar3.u0 = dimensionPixelSize2;
                    zvVar3.w0 = dimensionPixelSize2;
                    zvVar3.x0 = dimensionPixelSize2;
                } else if (index == 19) {
                    this.m.v0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.m.w0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.m.s0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.m.x0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.m.t0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 54) {
                    this.m.T0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 44) {
                    this.m.D0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 53) {
                    this.m.E0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 38) {
                    this.m.F0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 46) {
                    this.m.H0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 40) {
                    this.m.G0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 48) {
                    this.m.I0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 42) {
                    this.m.J0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 37) {
                    this.m.L0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 45) {
                    this.m.N0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 39) {
                    this.m.M0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 47) {
                    this.m.O0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 51) {
                    this.m.K0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 41) {
                    this.m.R0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 50) {
                    this.m.S0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 43) {
                    this.m.P0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 52) {
                    this.m.Q0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 49) {
                    this.m.U0 = typedArrayObtainStyledAttributes.getInt(index, -1);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.g = this.m;
        i();
    }

    @Override // defpackage.si
    public final void h(sj sjVar, boolean z) {
        zv zvVar = this.m;
        int i = zvVar.u0;
        if (i > 0 || zvVar.v0 > 0) {
            if (z) {
                zvVar.w0 = zvVar.v0;
                zvVar.x0 = i;
            } else {
                zvVar.w0 = i;
                zvVar.x0 = zvVar.v0;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0686  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0721  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x072f  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0732  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x074e  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0750  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0108 A[EDGE_INSN: B:426:0x0108->B:61:0x0108 BREAK  A[LOOP:1: B:55:0x00f1->B:60:0x0103], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0139  */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v46 */
    @Override // defpackage.c61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j(defpackage.zv r39, int r40, int r41) {
        /*
            Method dump skipped, instructions count: 1892
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Flow.j(zv, int, int):void");
    }

    @Override // defpackage.si, android.view.View
    public final void onMeasure(int i, int i2) {
        j(this.m, i, i2);
    }

    public void setFirstHorizontalBias(float f) {
        this.m.L0 = f;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i) {
        this.m.F0 = i;
        requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.m.M0 = f;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i) {
        this.m.G0 = i;
        requestLayout();
    }

    public void setHorizontalAlign(int i) {
        this.m.R0 = i;
        requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.m.J0 = f;
        requestLayout();
    }

    public void setHorizontalGap(int i) {
        this.m.P0 = i;
        requestLayout();
    }

    public void setHorizontalStyle(int i) {
        this.m.D0 = i;
        requestLayout();
    }

    public void setLastHorizontalBias(float f) {
        this.m.N0 = f;
        requestLayout();
    }

    public void setLastHorizontalStyle(int i) {
        this.m.H0 = i;
        requestLayout();
    }

    public void setLastVerticalBias(float f) {
        this.m.O0 = f;
        requestLayout();
    }

    public void setLastVerticalStyle(int i) {
        this.m.I0 = i;
        requestLayout();
    }

    public void setMaxElementsWrap(int i) {
        this.m.U0 = i;
        requestLayout();
    }

    public void setOrientation(int i) {
        this.m.V0 = i;
        requestLayout();
    }

    public void setPadding(int i) {
        zv zvVar = this.m;
        zvVar.s0 = i;
        zvVar.t0 = i;
        zvVar.u0 = i;
        zvVar.v0 = i;
        requestLayout();
    }

    public void setPaddingBottom(int i) {
        this.m.t0 = i;
        requestLayout();
    }

    public void setPaddingLeft(int i) {
        this.m.w0 = i;
        requestLayout();
    }

    public void setPaddingRight(int i) {
        this.m.x0 = i;
        requestLayout();
    }

    public void setPaddingTop(int i) {
        this.m.s0 = i;
        requestLayout();
    }

    public void setVerticalAlign(int i) {
        this.m.S0 = i;
        requestLayout();
    }

    public void setVerticalBias(float f) {
        this.m.K0 = f;
        requestLayout();
    }

    public void setVerticalGap(int i) {
        this.m.Q0 = i;
        requestLayout();
    }

    public void setVerticalStyle(int i) {
        this.m.E0 = i;
        requestLayout();
    }

    public void setWrapMode(int i) {
        this.m.T0 = i;
        requestLayout();
    }
}
