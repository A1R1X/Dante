package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class g00 extends View {
    public boolean d;

    public g00(Context context) {
        super(context);
        this.d = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z) {
        this.d = z;
    }

    public void setGuidelineBegin(int i) {
        ui uiVar = (ui) getLayoutParams();
        if (this.d && uiVar.a == i) {
            return;
        }
        uiVar.a = i;
        setLayoutParams(uiVar);
    }

    public void setGuidelineEnd(int i) {
        ui uiVar = (ui) getLayoutParams();
        if (this.d && uiVar.b == i) {
            return;
        }
        uiVar.b = i;
        setLayoutParams(uiVar);
    }

    public void setGuidelinePercent(float f) {
        ui uiVar = (ui) getLayoutParams();
        if (this.d && uiVar.c == f) {
            return;
        }
        uiVar.c = f;
        setLayoutParams(uiVar);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public void setVisibility(int i) {
    }
}
