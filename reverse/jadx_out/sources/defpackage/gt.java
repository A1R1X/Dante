package defpackage;

import android.os.Trace;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class gt implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i = s01.a;
            Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
            if (et.k != null) {
                et.a().c();
            }
            Trace.endSection();
        } catch (Throwable th) {
            int i2 = s01.a;
            Trace.endSection();
            throw th;
        }
    }
}
