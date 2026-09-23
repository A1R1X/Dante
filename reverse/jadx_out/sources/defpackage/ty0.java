package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ty0 extends a40 {
    public final /* synthetic */ Context g;
    public final /* synthetic */ TextPaint h;
    public final /* synthetic */ a40 i;
    public final /* synthetic */ uy0 j;

    public ty0(uy0 uy0Var, Context context, TextPaint textPaint, a40 a40Var) {
        this.j = uy0Var;
        this.g = context;
        this.h = textPaint;
        this.i = a40Var;
    }

    @Override // defpackage.a40
    public final void y(int i) {
        this.i.y(i);
    }

    @Override // defpackage.a40
    public final void z(Typeface typeface, boolean z) {
        this.j.g(this.g, this.h, typeface);
        this.i.z(typeface, z);
    }
}
