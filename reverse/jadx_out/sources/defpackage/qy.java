package defpackage;

import android.os.Bundle;
import androidx.lifecycle.a;
import androidx.savedstate.Recreator;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class qy {
    public boolean a;
    public final Object b;
    public final Object c;

    public qy(kh khVar, pg pgVar) {
        this.b = new Object();
        this.c = new ArrayList();
    }

    public void a() {
        tr0 tr0Var = (tr0) this.b;
        a aVarE = tr0Var.e();
        if (aVarE.d != a60.e) {
            s7.q("Restarter must be created only during owner's initialization stage");
            return;
        }
        aVarE.a(new Recreator(tr0Var));
        final p4 p4Var = (p4) this.c;
        p4Var.getClass();
        if (p4Var.c) {
            s7.q("SavedStateRegistry was already attached.");
            return;
        }
        aVarE.a(new d60() { // from class: qr0
            @Override // defpackage.d60
            public final void c(f60 f60Var, z50 z50Var) {
                p4 p4Var2 = p4Var;
                p4Var2.getClass();
                if (z50Var == z50.ON_START) {
                    p4Var2.e = true;
                } else if (z50Var == z50.ON_STOP) {
                    p4Var2.e = false;
                }
            }
        });
        p4Var.c = true;
        this.a = true;
    }

    public void b(Bundle bundle) {
        if (!this.a) {
            a();
        }
        a aVarE = ((tr0) this.b).e();
        if (aVarE.d.compareTo(a60.g) >= 0) {
            s7.w(aVarE.d, "performRestore cannot be called when owner is ");
            return;
        }
        p4 p4Var = (p4) this.c;
        if (!p4Var.c) {
            s7.q("You must call performAttach() before calling performRestore(Bundle).");
        } else if (p4Var.d) {
            s7.q("SavedStateRegistry was already restored.");
        } else {
            p4Var.a = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
            p4Var.d = true;
        }
    }

    public void c(Bundle bundle) {
        p4 p4Var = (p4) this.c;
        p4Var.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) p4Var.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        mr0 mr0Var = (mr0) p4Var.f;
        mr0Var.getClass();
        kr0 kr0Var = new kr0(mr0Var);
        mr0Var.f.put(kr0Var, Boolean.FALSE);
        while (kr0Var.hasNext()) {
            Map.Entry entry = (Map.Entry) kr0Var.next();
            bundle2.putBundle((String) entry.getKey(), ((sr0) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public qy(tr0 tr0Var) {
        this.b = tr0Var;
        this.c = new p4();
    }
}
