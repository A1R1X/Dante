package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class bh implements ok {
    public static final bh e = new bh(0);
    public static final bh f = new bh(1);
    public final /* synthetic */ int d;

    public /* synthetic */ bh(int i) {
        this.d = i;
    }

    @Override // defpackage.ok
    public final bl e() {
        switch (this.d) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return yt.d;
        }
    }

    @Override // defpackage.ok
    public final void f(Object obj) {
        switch (this.d) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return;
        }
    }

    public String toString() {
        switch (this.d) {
            case 0:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }

    private final void a(Object obj) {
    }
}
