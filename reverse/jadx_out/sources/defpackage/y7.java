package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class y7 extends Exception {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y7(String str, Throwable th) {
        super(str, th);
        this.d = 0;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        switch (this.d) {
            case 1:
                return null;
            default:
                return super.getCause();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y7(String str, int i) {
        super(str);
        this.d = i;
    }
}
