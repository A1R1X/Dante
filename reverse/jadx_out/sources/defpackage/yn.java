package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class yn implements jv0 {
    public final xn a;
    public jv0 b;

    public yn(xn xnVar) {
        this.a = xnVar;
    }

    @Override // defpackage.jv0
    public final String a(SSLSocket sSLSocket) {
        jv0 jv0VarE = e(sSLSocket);
        if (jv0VarE != null) {
            return jv0VarE.a(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.jv0
    public final boolean b(SSLSocket sSLSocket) {
        return this.a.b(sSLSocket);
    }

    @Override // defpackage.jv0
    public final boolean c() {
        return true;
    }

    @Override // defpackage.jv0
    public final void d(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
        jv0 jv0VarE = e(sSLSocket);
        if (jv0VarE != null) {
            jv0VarE.d(sSLSocket, str, list);
        }
    }

    public final synchronized jv0 e(SSLSocket sSLSocket) {
        try {
            if (this.b == null && this.a.b(sSLSocket)) {
                this.b = this.a.c(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }
}
