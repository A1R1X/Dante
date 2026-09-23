package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class o10 extends my0 {
    public final /* synthetic */ s10 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ hb g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o10(String str, s10 s10Var, int i, hb hbVar, int i2, boolean z) {
        super(true, str);
        this.e = s10Var;
        this.f = i;
        this.g = hbVar;
        this.h = i2;
    }

    @Override // defpackage.my0
    public final long a() {
        try {
            vs vsVar = this.e.n;
            hb hbVar = this.g;
            int i = this.h;
            vsVar.getClass();
            hbVar.skip(i);
            this.e.z.A(this.f, 9);
            synchronized (this.e) {
                this.e.B.remove(Integer.valueOf(this.f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
