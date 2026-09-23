package defpackage;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.impl.WorkDatabase;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class jc extends p50 implements ry {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jc(int i, Object obj) {
        super(0);
        this.e = i;
        this.f = obj;
    }

    @Override // defpackage.ry
    public final Object b() {
        my myVar;
        int i = this.e;
        int i2 = 0;
        Object obj = this.f;
        switch (i) {
            case 0:
                ba1 ba1Var = (ba1) obj;
                WorkDatabase workDatabase = ba1Var.c;
                workDatabase.getClass();
                workDatabase.o(new ic(workDatabase, "nova_vless_subscription_refresh", ba1Var, i2));
                wr0.b(ba1Var.b, workDatabase, ba1Var.e);
                return r21.a;
            case 1:
                ny nyVar = (ny) obj;
                Context context = nyVar.d;
                String str = nyVar.e;
                if (str == null || !nyVar.g) {
                    myVar = new my(context, nyVar.e, new g81(20, (byte) 0), nyVar.f, nyVar.h);
                } else {
                    File noBackupFilesDir = context.getNoBackupFilesDir();
                    noBackupFilesDir.getClass();
                    myVar = new my(context, new File(noBackupFilesDir, str).getAbsolutePath(), new g81(20, (byte) 0), nyVar.f, nyVar.h);
                }
                myVar.setWriteAheadLoggingEnabled(nyVar.j);
                return myVar;
            case 2:
                return (List) obj;
            case 3:
                i51 i51Var = (i51) obj;
                ArrayList arrayList = new ArrayList();
                Class clsA = jp0.a(pr0.class).a();
                clsA.getClass();
                arrayList.add(new g51(clsA));
                g51[] g51VarArr = (g51[]) arrayList.toArray(new g51[0]);
                g51[] g51VarArr2 = (g51[]) Arrays.copyOf(g51VarArr, g51VarArr.length);
                h51 h51VarD = i51Var.d();
                xl xlVarC = i51Var instanceof q00 ? ((q00) i51Var).c() : wl.b;
                h51VarD.getClass();
                LinkedHashMap linkedHashMap = h51VarD.a;
                xlVarC.getClass();
                f51 f51Var = (f51) linkedHashMap.get("androidx.lifecycle.internal.SavedStateHandlesVM");
                if (pr0.class.isInstance(f51Var)) {
                    f51Var.getClass();
                } else {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.putAll(xlVarC.a);
                    linkedHashMap2.put(vs.s, "androidx.lifecycle.internal.SavedStateHandlesVM");
                    try {
                        int length = g51VarArr2.length;
                        pr0 pr0Var = null;
                        while (i2 < length) {
                            if (g51VarArr2[i2].a.equals(pr0.class)) {
                                pr0Var = new pr0();
                            }
                            i2++;
                        }
                        if (pr0Var == null) {
                            throw new IllegalArgumentException("No initializer set for given class ".concat(pr0.class.getName()));
                        }
                        f51 f51Var2 = (f51) linkedHashMap.put("androidx.lifecycle.internal.SavedStateHandlesVM", pr0Var);
                        if (f51Var2 != null) {
                            f51Var2.a();
                        }
                        f51Var = pr0Var;
                    } catch (AbstractMethodError unused) {
                        s7.u("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
                        return null;
                    }
                }
                return (pr0) f51Var;
            case 4:
                ma0 ma0Var = (ma0) obj;
                String strK = ma0Var.k();
                WorkDatabase workDatabase2 = (WorkDatabase) ma0Var.a;
                workDatabase2.getClass();
                workDatabase2.a();
                workDatabase2.b();
                return workDatabase2.h().u().j(strK);
            case 5:
                return new ak[((yv[]) obj).length];
            default:
                return ((Worker) obj).c();
        }
    }
}
