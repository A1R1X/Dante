package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.SavedStateHandleController;
import androidx.lifecycle.a;
import defpackage.d60;
import defpackage.f51;
import defpackage.f60;
import defpackage.gg0;
import defpackage.h4;
import defpackage.h51;
import defpackage.i51;
import defpackage.p4;
import defpackage.rr0;
import defpackage.s7;
import defpackage.tr0;
import defpackage.w50;
import defpackage.z50;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class Recreator implements d60 {
    public final tr0 d;

    public Recreator(tr0 tr0Var) {
        this.d = tr0Var;
    }

    @Override // defpackage.d60
    public final void c(f60 f60Var, z50 z50Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Object obj;
        boolean z;
        if (z50Var != z50.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        f60Var.e().f(this);
        Bundle bundleC = this.d.a().c("androidx.savedstate.Restarter");
        if (bundleC == null) {
            return;
        }
        ArrayList<String> stringArrayList = bundleC.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            s7.q("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
            return;
        }
        int size = stringArrayList.size();
        int i = 0;
        while (i < size) {
            String str = stringArrayList.get(i);
            i++;
            String str2 = str;
            try {
                Class<? extends U> clsAsSubclass = Class.forName(str2, false, Recreator.class.getClassLoader()).asSubclass(rr0.class);
                clsAsSubclass.getClass();
                try {
                    Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                    declaredConstructor.setAccessible(true);
                    try {
                        Object objNewInstance = declaredConstructor.newInstance(null);
                        objNewInstance.getClass();
                        tr0 tr0Var = this.d;
                        if (!(tr0Var instanceof i51)) {
                            s7.q("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                            return;
                        }
                        h51 h51VarD = ((i51) tr0Var).d();
                        p4 p4VarA = tr0Var.a();
                        h51VarD.getClass();
                        Iterator it = new HashSet(h51VarD.a.keySet()).iterator();
                        while (it.hasNext()) {
                            String str3 = (String) it.next();
                            str3.getClass();
                            f51 f51Var = (f51) h51VarD.a.get(str3);
                            f51Var.getClass();
                            a aVarE = tr0Var.e();
                            p4VarA.getClass();
                            aVarE.getClass();
                            HashMap map = f51Var.a;
                            if (map == null) {
                                obj = null;
                            } else {
                                synchronized (map) {
                                    obj = f51Var.a.get("androidx.lifecycle.savedstate.vm.tag");
                                }
                            }
                            SavedStateHandleController savedStateHandleController = (SavedStateHandleController) obj;
                            if (savedStateHandleController != null && !(z = savedStateHandleController.d)) {
                                if (z) {
                                    s7.q("Already attached to lifecycleOwner");
                                    return;
                                } else {
                                    savedStateHandleController.d = true;
                                    aVarE.a(savedStateHandleController);
                                    throw null;
                                }
                            }
                        }
                        if (!new HashSet(h51VarD.a.keySet()).isEmpty()) {
                            if (!p4VarA.e) {
                                s7.q("Can not perform this action after onSaveInstanceState");
                                return;
                            }
                            h4 h4Var = (h4) p4VarA.b;
                            if (h4Var == null) {
                                h4Var = new h4(p4VarA);
                            }
                            p4VarA.b = h4Var;
                            try {
                                w50.class.getDeclaredConstructor(null);
                                h4 h4Var2 = (h4) p4VarA.b;
                                if (h4Var2 != null) {
                                    ((LinkedHashSet) h4Var2.b).add(w50.class.getName());
                                }
                            } catch (NoSuchMethodException e) {
                                throw new IllegalArgumentException("Class " + w50.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
                            }
                        }
                    } catch (Exception e2) {
                        throw new RuntimeException("Failed to instantiate " + str2, e2);
                    }
                } catch (NoSuchMethodException e3) {
                    throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e3);
                }
            } catch (ClassNotFoundException e4) {
                throw new RuntimeException(gg0.s("Class ", str2, " wasn't found"), e4);
            }
        }
    }
}
