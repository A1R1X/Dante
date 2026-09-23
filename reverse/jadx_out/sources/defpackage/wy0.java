package defpackage;

import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class wy0 {
    public float c;
    public final WeakReference e;
    public uy0 f;
    public final TextPaint a = new TextPaint(1);
    public final be b = new be(1, this);
    public boolean d = true;

    public wy0(ee eeVar) {
        this.e = new WeakReference(null);
        this.e = new WeakReference(eeVar);
    }

    public final float a(String str) {
        if (!this.d) {
            return this.c;
        }
        TextPaint textPaint = this.a;
        this.c = str == null ? 0.0f : textPaint.measureText((CharSequence) str, 0, str.length());
        if (str != null) {
            Math.abs(textPaint.getFontMetrics().ascent);
        }
        this.d = false;
        return this.c;
    }
}
