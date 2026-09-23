package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class w91 {
    public static final String i = sb.i("WorkContinuationImpl");
    public final ba1 a;
    public final String b;
    public final int c;
    public final List d;
    public final ArrayList e;
    public final ArrayList f = new ArrayList();
    public boolean g;
    public vs h;

    public w91(ba1 ba1Var, String str, int i2, List list, int i3) {
        this.a = ba1Var;
        this.b = str;
        this.c = i2;
        this.d = list;
        this.e = new ArrayList(list.size());
        for (int i4 = 0; i4 < list.size(); i4++) {
            if (i2 == 1 && ((ja1) list.get(i4)).b.u != Long.MAX_VALUE) {
                s7.h("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
                throw null;
            }
            String string = ((ja1) list.get(i4)).a.toString();
            string.getClass();
            this.e.add(string);
            this.f.add(string);
        }
    }

    public static HashSet b(w91 w91Var) {
        HashSet hashSet = new HashSet();
        w91Var.getClass();
        return hashSet;
    }

    public final vs a() {
        String str;
        if (this.g) {
            sb.g().k(i, "Already enqueued work ids (" + TextUtils.join(", ", this.e) + ")");
        } else {
            ba1 ba1Var = this.a;
            vs vsVar = ba1Var.b.m;
            int i2 = this.c;
            if (i2 == 1) {
                str = "REPLACE";
            } else if (i2 == 2) {
                str = "KEEP";
            } else if (i2 == 3) {
                str = "APPEND";
            } else {
                if (i2 != 4) {
                    throw null;
                }
                str = "APPEND_OR_REPLACE";
            }
            this.h = a40.v(vsVar, "EnqueueRunnable_".concat(str), (js0) ba1Var.d.e, new pg(8, this));
        }
        return this.h;
    }
}
