package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class hi {
    public static final hi e;
    public static final hi f;
    public final boolean a;
    public final boolean b;
    public final String[] c;
    public final String[] d;

    static {
        fe feVar = fe.r;
        fe feVar2 = fe.s;
        fe feVar3 = fe.t;
        fe feVar4 = fe.l;
        fe feVar5 = fe.n;
        fe feVar6 = fe.m;
        fe feVar7 = fe.o;
        fe feVar8 = fe.q;
        fe feVar9 = fe.p;
        fe[] feVarArr = {feVar, feVar2, feVar3, feVar4, feVar5, feVar6, feVar7, feVar8, feVar9};
        fe[] feVarArr2 = {feVar, feVar2, feVar3, feVar4, feVar5, feVar6, feVar7, feVar8, feVar9, fe.j, fe.k, fe.h, fe.i, fe.f, fe.g, fe.e};
        gi giVar = new gi();
        giVar.b((fe[]) Arrays.copyOf(feVarArr, 9));
        xz0 xz0Var = xz0.e;
        xz0 xz0Var2 = xz0.f;
        giVar.d(xz0Var, xz0Var2);
        giVar.b = true;
        giVar.a();
        gi giVar2 = new gi();
        giVar2.b((fe[]) Arrays.copyOf(feVarArr2, 16));
        giVar2.d(xz0Var, xz0Var2);
        giVar2.b = true;
        e = giVar2.a();
        gi giVar3 = new gi();
        giVar3.b((fe[]) Arrays.copyOf(feVarArr2, 16));
        giVar3.d(xz0Var, xz0Var2, xz0.g, xz0.h);
        giVar3.b = true;
        giVar3.a();
        f = new hi(false, false, null, null);
    }

    public hi(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.a = z;
        this.b = z2;
        this.c = strArr;
        this.d = strArr2;
    }

    public final List a() {
        String[] strArr = this.c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(fe.b.m(str));
        }
        return ig.M0(arrayList);
    }

    public final boolean b(SSLSocket sSLSocket) {
        if (!this.a) {
            return false;
        }
        String[] strArr = this.d;
        if (strArr != null && !j31.i(strArr, sSLSocket.getEnabledProtocols(), fd0.b)) {
            return false;
        }
        String[] strArr2 = this.c;
        return strArr2 == null || j31.i(strArr2, sSLSocket.getEnabledCipherSuites(), fe.c);
    }

    public final List c() {
        String[] strArr = this.d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(jc1.z(str));
        }
        return ig.M0(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hi)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        hi hiVar = (hi) obj;
        boolean z = hiVar.a;
        boolean z2 = this.a;
        if (z2 != z) {
            return false;
        }
        if (z2) {
            return Arrays.equals(this.c, hiVar.c) && Arrays.equals(this.d, hiVar.d) && this.b == hiVar.b;
        }
        return true;
    }

    public final int hashCode() {
        if (!this.a) {
            return 17;
        }
        String[] strArr = this.c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.b ? 1 : 0);
    }

    public final String toString() {
        if (!this.a) {
            return "ConnectionSpec()";
        }
        StringBuilder sb = new StringBuilder("ConnectionSpec(cipherSuites=");
        sb.append(Objects.toString(a(), "[all enabled]"));
        sb.append(", tlsVersions=");
        sb.append(Objects.toString(c(), "[all enabled]"));
        sb.append(", supportsTlsExtensions=");
        return c40.m(sb, this.b, ')');
    }
}
