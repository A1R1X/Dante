package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class uq0 {
    public final Context a;
    public final String b;
    public Executor f;
    public Executor g;
    public ls h;
    public boolean i;
    public boolean l;
    public HashSet p;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final int j = 1;
    public boolean k = true;
    public final long m = -1;
    public final om n = new om(1);
    public final LinkedHashSet o = new LinkedHashSet();

    public uq0(Context context, String str) {
        this.a = context;
        this.b = str;
    }

    public final void a(tc0... tc0VarArr) {
        if (this.p == null) {
            this.p = new HashSet();
        }
        for (tc0 tc0Var : tc0VarArr) {
            HashSet hashSet = this.p;
            hashSet.getClass();
            hashSet.add(Integer.valueOf(tc0Var.a));
            HashSet hashSet2 = this.p;
            hashSet2.getClass();
            hashSet2.add(Integer.valueOf(tc0Var.b));
        }
        this.n.a((tc0[]) Arrays.copyOf(tc0VarArr, tc0VarArr.length));
    }
}
