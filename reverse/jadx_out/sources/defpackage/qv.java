package defpackage;

import java.nio.file.attribute.FileTime;
import java.time.Instant;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public abstract class qv {
    public static final long a;
    public static final /* synthetic */ int b = 0;

    static {
        Instant unused = Instant.EPOCH;
        FileTime.from(Instant.EPOCH);
        a = 10000000L;
    }

    public static FileTime a(long j) {
        long jAddExact = Math.addExact(j, -116444736000000000L);
        long j2 = a;
        return FileTime.from(Instant.ofEpochSecond(Math.floorDiv(jAddExact, j2), Math.floorMod(jAddExact, j2) * 100));
    }
}
