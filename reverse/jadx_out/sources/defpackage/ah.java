package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ah {
    public final Object a;
    public final hc b;
    public final cz c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ ah(Object obj, hc hcVar, cz czVar, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : hcVar, (i & 4) != 0 ? null : czVar, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static ah a(ah ahVar, hc hcVar, CancellationException cancellationException, int i) {
        Object obj = ahVar.a;
        if ((i & 2) != 0) {
            hcVar = ahVar.b;
        }
        hc hcVar2 = hcVar;
        cz czVar = ahVar.c;
        Object obj2 = ahVar.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = ahVar.e;
        }
        return new ah(obj, hcVar2, czVar, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ah)) {
            return false;
        }
        ah ahVar = (ah) obj;
        return a40.a(this.a, ahVar.a) && a40.a(this.b, ahVar.b) && a40.a(this.c, ahVar.c) && a40.a(this.d, ahVar.d) && a40.a(this.e, ahVar.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        hc hcVar = this.b;
        int iHashCode2 = (iHashCode + (hcVar == null ? 0 : hcVar.hashCode())) * 31;
        cz czVar = this.c;
        int iHashCode3 = (iHashCode2 + (czVar == null ? 0 : czVar.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public ah(Object obj, hc hcVar, cz czVar, Object obj2, Throwable th) {
        this.a = obj;
        this.b = hcVar;
        this.c = czVar;
        this.d = obj2;
        this.e = th;
    }
}
