package defpackage;

import com.kiberportal.lite.DomainBypassActivity;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class or implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ DomainBypassActivity e;

    public /* synthetic */ or(DomainBypassActivity domainBypassActivity, int i) {
        this.d = i;
        this.e = domainBypassActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.d;
        DomainBypassActivity domainBypassActivity = this.e;
        switch (i) {
            case 0:
                domainBypassActivity.K = false;
                if (!domainBypassActivity.isFinishing() && !domainBypassActivity.isDestroyed()) {
                    domainBypassActivity.w();
                    break;
                }
                break;
            default:
                int i2 = DomainBypassActivity.Q;
                if (!domainBypassActivity.isFinishing() && !domainBypassActivity.isDestroyed()) {
                    domainBypassActivity.z();
                    break;
                }
                break;
        }
    }
}
