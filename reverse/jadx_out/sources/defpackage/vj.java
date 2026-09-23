package defpackage;

import android.net.NetworkRequest;
import java.util.Set;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class vj {
    public static final vj j = new vj();
    public final int a;
    public final od0 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final long g;
    public final long h;
    public final Set i;

    public vj(vj vjVar) {
        vjVar.getClass();
        this.c = vjVar.c;
        this.d = vjVar.d;
        this.b = vjVar.b;
        this.a = vjVar.a;
        this.e = vjVar.e;
        this.f = vjVar.f;
        this.i = vjVar.i;
        this.g = vjVar.g;
        this.h = vjVar.h;
    }

    public final NetworkRequest a() {
        return (NetworkRequest) this.b.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !vj.class.equals(obj.getClass())) {
            return false;
        }
        vj vjVar = (vj) obj;
        if (this.c == vjVar.c && this.d == vjVar.d && this.e == vjVar.e && this.f == vjVar.f && this.g == vjVar.g && this.h == vjVar.h && a40.a(a(), vjVar.a()) && this.a == vjVar.a) {
            return a40.a(this.i, vjVar.i);
        }
        return false;
    }

    public final int hashCode() {
        int iU = ((((((((gg0.u(this.a) * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31;
        long j2 = this.g;
        int i = (iU + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.h;
        int iHashCode = (this.i.hashCode() + ((i + ((int) (j3 ^ (j3 >>> 32)))) * 31)) * 31;
        NetworkRequest networkRequestA = a();
        return iHashCode + (networkRequestA != null ? networkRequestA.hashCode() : 0);
    }

    public final String toString() {
        return "Constraints{requiredNetworkType=" + c40.t(this.a) + ", requiresCharging=" + this.c + ", requiresDeviceIdle=" + this.d + ", requiresBatteryNotLow=" + this.e + ", requiresStorageNotLow=" + this.f + ", contentTriggerUpdateDelayMillis=" + this.g + ", contentTriggerMaxDelayMillis=" + this.h + ", contentUriTriggers=" + this.i + ", }";
    }

    public vj(od0 od0Var, int i, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, Set set) {
        if (i != 0) {
            this.b = od0Var;
            this.a = i;
            this.c = z;
            this.d = z2;
            this.e = z3;
            this.f = z4;
            this.g = j2;
            this.h = j3;
            this.i = set;
            return;
        }
        throw null;
    }

    public vj() {
        this.b = new od0(null);
        this.a = 1;
        this.c = false;
        this.d = false;
        this.e = false;
        this.f = false;
        this.g = -1L;
        this.h = -1L;
        this.i = du.d;
    }
}
