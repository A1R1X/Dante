package defpackage;

import java.net.ServerSocket;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class g80 {
    public final String a;
    public final ServerSocket b;
    public final nz0 c;

    public g80(String str, ServerSocket serverSocket, nz0 nz0Var) {
        str.getClass();
        this.a = str;
        this.b = serverSocket;
        this.c = nz0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g80) {
            g80 g80Var = (g80) obj;
            return a40.a(this.a, g80Var.a) && this.b.equals(g80Var.b) && this.c == g80Var.c;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "BoundListener(host=" + this.a + ", socket=" + this.b + ", worker=" + this.c + ')';
    }
}
