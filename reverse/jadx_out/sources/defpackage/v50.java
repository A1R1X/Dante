package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class v50 extends z30 {
    public final /* synthetic */ int l;
    public final SideSheetBehavior m;

    public /* synthetic */ v50(SideSheetBehavior sideSheetBehavior, int i) {
        this.l = i;
        this.m = sideSheetBehavior;
    }

    @Override // defpackage.z30
    public final int A() {
        switch (this.l) {
            case 0:
                return -this.m.l;
            default:
                return v();
        }
    }

    @Override // defpackage.z30
    public final int B(View view) {
        int i = this.l;
        SideSheetBehavior sideSheetBehavior = this.m;
        switch (i) {
            case 0:
                return view.getRight() + sideSheetBehavior.o;
            default:
                return view.getLeft() - sideSheetBehavior.o;
        }
    }

    @Override // defpackage.z30
    public final int C(CoordinatorLayout coordinatorLayout) {
        switch (this.l) {
            case 0:
                return coordinatorLayout.getLeft();
            default:
                return coordinatorLayout.getRight();
        }
    }

    @Override // defpackage.z30
    public final int E() {
        switch (this.l) {
            case 0:
                return 1;
            default:
                return 0;
        }
    }

    @Override // defpackage.z30
    public final boolean J(float f) {
        switch (this.l) {
            case 0:
                if (f > 0.0f) {
                }
                break;
            default:
                if (f < 0.0f) {
                }
                break;
        }
        return false;
    }

    @Override // defpackage.z30
    public final boolean K(View view) {
        switch (this.l) {
            case 0:
                if (view.getRight() < (v() - y()) / 2) {
                    break;
                }
                break;
            default:
                if (view.getLeft() > (v() + this.m.m) / 2) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // defpackage.z30
    public final boolean L(float f, float f2) {
        switch (this.l) {
            case 0:
                if (Math.abs(f) <= Math.abs(f2) || Math.abs(f) <= 500.0f) {
                }
                break;
            default:
                if (Math.abs(f) <= Math.abs(f2) || Math.abs(f) <= 500.0f) {
                }
                break;
        }
        return false;
    }

    @Override // defpackage.z30
    public final boolean a0(View view, float f) {
        int i = this.l;
        SideSheetBehavior sideSheetBehavior = this.m;
        switch (i) {
            case 0:
                if (Math.abs((f * sideSheetBehavior.k) + view.getLeft()) > 0.5f) {
                    break;
                }
                break;
            default:
                if (Math.abs((f * sideSheetBehavior.k) + view.getRight()) > 0.5f) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // defpackage.z30
    public final int d(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.l) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    @Override // defpackage.z30
    public final float e(int i) {
        switch (this.l) {
            case 0:
                float fY = y();
                return (i - fY) / (v() - fY);
            default:
                float f = this.m.m;
                return (f - i) / (f - v());
        }
    }

    @Override // defpackage.z30
    public final void e0(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2) {
        int i3 = this.l;
        SideSheetBehavior sideSheetBehavior = this.m;
        switch (i3) {
            case 0:
                if (i <= sideSheetBehavior.m) {
                    marginLayoutParams.leftMargin = i2;
                    break;
                }
                break;
            default:
                int i4 = sideSheetBehavior.m;
                if (i <= i4) {
                    marginLayoutParams.rightMargin = i4 - i;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.z30
    public final int v() {
        int i = this.l;
        SideSheetBehavior sideSheetBehavior = this.m;
        switch (i) {
            case 0:
                return Math.max(0, sideSheetBehavior.n + sideSheetBehavior.o);
            default:
                return Math.max(0, (sideSheetBehavior.m - sideSheetBehavior.l) - sideSheetBehavior.o);
        }
    }

    @Override // defpackage.z30
    public final int y() {
        int i = this.l;
        SideSheetBehavior sideSheetBehavior = this.m;
        switch (i) {
            case 0:
                return (-sideSheetBehavior.l) - sideSheetBehavior.o;
            default:
                return sideSheetBehavior.m;
        }
    }

    @Override // defpackage.z30
    public final int z() {
        int i = this.l;
        SideSheetBehavior sideSheetBehavior = this.m;
        switch (i) {
            case 0:
                return sideSheetBehavior.o;
            default:
                return sideSheetBehavior.m;
        }
    }
}
