package defpackage;

import java.io.FilterInputStream;
import java.io.InputStream;
import java.util.zip.CRC32;
import java.util.zip.CheckedInputStream;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class vd extends bn0 {
    public static final /* synthetic */ int g = 0;
    public long d;
    public final long e;
    public final long f;

    public vd(InputStream inputStream, CRC32 crc32, long j, long j2) {
        super(new CheckedInputStream(inputStream, crc32));
        this.f = j2;
        this.e = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x002a A[Catch: all -> 0x0023, TryCatch #0 {, blocks: (B:3:0x0001, B:10:0x000f, B:11:0x0010, B:13:0x0018, B:15:0x001b, B:16:0x001c, B:26:0x002a, B:29:0x003d, B:30:0x0044, B:24:0x0027, B:9:0x000e, B:14:0x0019, B:6:0x0005), top: B:35:0x0001, inners: #1, #2 }] */
    @Override // defpackage.bn0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void e(int r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L23
            r0 = -1
            if (r6 == r0) goto Lf
            long r1 = r5.d     // Catch: java.lang.Throwable -> Lc
            long r3 = (long) r6     // Catch: java.lang.Throwable -> Lc
            long r1 = r1 + r3
            r5.d = r1     // Catch: java.lang.Throwable -> Lc
            goto Lf
        Lc:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lc
            throw r6     // Catch: java.lang.Throwable -> L23
        Lf:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L23
            long r1 = r5.f     // Catch: java.lang.Throwable -> L23
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L28
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L23
            long r1 = r5.d     // Catch: java.lang.Throwable -> L25
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L23
            long r3 = r5.f     // Catch: java.lang.Throwable -> L23
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L2a
            goto L28
        L23:
            r6 = move-exception
            goto L47
        L25:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L25
            throw r6     // Catch: java.lang.Throwable -> L23
        L28:
            if (r6 != r0) goto L45
        L2a:
            long r0 = r5.e     // Catch: java.lang.Throwable -> L23
            java.io.InputStream r6 = r5.in     // Catch: java.lang.Throwable -> L23
            java.util.zip.CheckedInputStream r6 = (java.util.zip.CheckedInputStream) r6     // Catch: java.lang.Throwable -> L23
            java.util.zip.Checksum r6 = r6.getChecksum()     // Catch: java.lang.Throwable -> L23
            long r2 = r6.getValue()     // Catch: java.lang.Throwable -> L23
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 != 0) goto L3d
            goto L45
        L3d:
            java.io.IOException r6 = new java.io.IOException     // Catch: java.lang.Throwable -> L23
            java.lang.String r0 = "Checksum verification failed."
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L23
            throw r6     // Catch: java.lang.Throwable -> L23
        L45:
            monitor-exit(r5)
            return
        L47:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L23
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd.e(int):void");
    }

    @Override // defpackage.bn0, java.io.FilterInputStream, java.io.InputStream
    public final synchronized long skip(long j) {
        long jSkip;
        jSkip = ((FilterInputStream) this).in.skip(j);
        this.d += jSkip;
        return jSkip;
    }
}
