package defpackage;

import androidx.lifecycle.b;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class w70 {
    public final g81 d;
    public boolean e;
    public int f = -1;
    public final /* synthetic */ b g;

    public w70(b bVar, g81 g81Var) {
        this.g = bVar;
        this.d = g81Var;
    }

    public final void b(boolean z) {
        if (z == this.e) {
            return;
        }
        this.e = z;
        int i = z ? 1 : -1;
        b bVar = this.g;
        int i2 = bVar.c;
        bVar.c = i + i2;
        if (!bVar.d) {
            bVar.d = true;
            while (true) {
                try {
                    int i3 = bVar.c;
                    if (i2 == i3) {
                        break;
                    } else {
                        i2 = i3;
                    }
                } finally {
                    bVar.d = false;
                }
            }
        }
        if (this.e) {
            bVar.c(this);
        }
    }

    public abstract boolean e();

    public void d() {
    }
}
