package defpackage;

import android.net.DnsResolver;
import android.net.DnsResolver$Callback;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class qk0 implements DnsResolver$Callback {
    public final /* synthetic */ AtomicBoolean a;
    public final /* synthetic */ CountDownLatch b;

    public qk0(AtomicBoolean atomicBoolean, CountDownLatch countDownLatch) {
        this.a = atomicBoolean;
        this.b = countDownLatch;
    }

    public final void onAnswer(Object obj, int i) {
        ((List) obj).getClass();
        this.a.set(!r1.isEmpty());
        this.b.countDown();
    }

    public final void onError(DnsResolver.DnsException dnsException) {
        dnsException.getClass();
        this.b.countDown();
    }
}
