package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class bv extends g81 {
    public final /* synthetic */ de g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bv(de deVar) {
        super(1, (byte) 0);
        this.g = deVar;
    }

    @Override // defpackage.g81
    public final boolean A(int i, int i2, Bundle bundle) {
        int i3;
        de deVar = this.g;
        Chip chip = deVar.i;
        if (i == -1) {
            WeakHashMap weakHashMap = w41.a;
            return chip.performAccessibilityAction(i2, bundle);
        }
        if (i2 == 1) {
            return deVar.o(i);
        }
        if (i2 == 2) {
            return deVar.j(i);
        }
        boolean z = false;
        if (i2 == 64) {
            AccessibilityManager accessibilityManager = deVar.h;
            if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i3 = deVar.k) == i) {
                return false;
            }
            if (i3 != Integer.MIN_VALUE) {
                deVar.k = Integer.MIN_VALUE;
                chip.invalidate();
                deVar.p(i3, 65536);
            }
            deVar.k = i;
            chip.invalidate();
            deVar.p(i, 32768);
            return true;
        }
        if (i2 == 128) {
            if (deVar.k != i) {
                return false;
            }
            deVar.k = Integer.MIN_VALUE;
            chip.invalidate();
            deVar.p(i, 65536);
            return true;
        }
        Chip chip2 = deVar.n;
        if (i2 == 16) {
            if (i == 0) {
                return chip2.performClick();
            }
            if (i == 1) {
                chip2.playSoundEffect(0);
                View.OnClickListener onClickListener = chip2.k;
                if (onClickListener != null) {
                    onClickListener.onClick(chip2);
                    z = true;
                }
                if (chip2.v) {
                    chip2.u.p(1, 1);
                }
            }
        }
        return z;
    }

    @Override // defpackage.g81
    public final z0 s(int i) {
        return new z0(AccessibilityNodeInfo.obtain(this.g.n(i).a));
    }

    @Override // defpackage.g81
    public final z0 v(int i) {
        de deVar = this.g;
        int i2 = i == 2 ? deVar.k : deVar.l;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return s(i2);
    }
}
