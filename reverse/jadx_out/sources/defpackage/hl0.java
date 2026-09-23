package defpackage;

import android.os.Handler;
import androidx.lifecycle.a;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class hl0 implements f60 {
    public static final hl0 l = new hl0();
    public int d;
    public int e;
    public Handler h;
    public boolean f = true;
    public boolean g = true;
    public final a i = new a(this);
    public final e2 j = new e2(12, this);
    public final mf0 k = new mf0(this);

    public final void b() {
        int i = this.e + 1;
        this.e = i;
        if (i == 1) {
            if (this.f) {
                this.i.d(z50.ON_RESUME);
                this.f = false;
            } else {
                Handler handler = this.h;
                handler.getClass();
                handler.removeCallbacks(this.j);
            }
        }
    }

    @Override // defpackage.f60
    public final a e() {
        return this.i;
    }
}
