package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class gi {
    public boolean a = true;
    public boolean b;
    public Object c;
    public Serializable d;

    public hi a() {
        return new hi(this.a, this.b, (String[]) this.c, (String[]) this.d);
    }

    public void b(fe... feVarArr) {
        if (!this.a) {
            s7.h("no cipher suites for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(feVarArr.length);
        for (fe feVar : feVarArr) {
            arrayList.add(feVar.a);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        c((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public void c(String... strArr) {
        if (!this.a) {
            s7.h("no cipher suites for cleartext connections");
        } else if (strArr.length != 0) {
            this.c = (String[]) strArr.clone();
        } else {
            s7.h("At least one cipher suite is required");
        }
    }

    public void d(xz0... xz0VarArr) {
        if (!this.a) {
            s7.h("no TLS versions for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(xz0VarArr.length);
        for (xz0 xz0Var : xz0VarArr) {
            arrayList.add(xz0Var.d);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        e((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Serializable, java.lang.String[]] */
    public void e(String... strArr) {
        if (!this.a) {
            s7.h("no TLS versions for cleartext connections");
        } else if (strArr.length != 0) {
            this.d = (String[]) strArr.clone();
        } else {
            s7.h("At least one TLS version is required");
        }
    }
}
