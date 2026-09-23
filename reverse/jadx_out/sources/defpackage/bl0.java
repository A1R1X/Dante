package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.view.ActionMode;
import android.view.Menu;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.work.impl.WorkDatabase;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class bl0 implements ve0 {
    public Object d;
    public Object e;

    public bl0(om omVar) {
        this.d = omVar;
        this.e = new Object();
    }

    public boolean a(aa1 aa1Var) {
        boolean zContainsKey;
        synchronized (this.e) {
            zContainsKey = ((om) this.d).a.containsKey(aa1Var);
        }
        return zContainsKey;
    }

    public Long b(String str) {
        vq0 vq0VarJ = vq0.j("SELECT long_value FROM Preference where `key`=?", 1);
        vq0VarJ.r(str, 1);
        WorkDatabase workDatabase = (WorkDatabase) this.d;
        workDatabase.b();
        Cursor cursorM = workDatabase.m(vq0VarJ);
        try {
            Long lValueOf = null;
            if (cursorM.moveToFirst() && !cursorM.isNull(0)) {
                lValueOf = Long.valueOf(cursorM.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorM.close();
            vq0VarJ.l();
        }
    }

    public void c(al0 al0Var) {
        WorkDatabase workDatabase = (WorkDatabase) this.d;
        workDatabase.b();
        workDatabase.c();
        try {
            ((lo) this.e).p(al0Var);
            workDatabase.p();
        } finally {
            workDatabase.k();
        }
    }

    public void d(c2 c2Var) {
        vx0 vx0Var = (vx0) this.d;
        ((ActionMode.Callback) vx0Var.e).onDestroyActionMode(vx0Var.h(c2Var));
        j5 j5Var = (j5) this.e;
        if (j5Var.y != null) {
            j5Var.o.getDecorView().removeCallbacks(j5Var.z);
        }
        if (j5Var.x != null) {
            l51 l51Var = j5Var.A;
            if (l51Var != null) {
                l51Var.b();
            }
            l51 l51VarA = w41.a(j5Var.x);
            l51VarA.a(0.0f);
            j5Var.A = l51VarA;
            l51VarA.d(new y4(2, this));
        }
        j5Var.w = null;
        ViewGroup viewGroup = j5Var.C;
        WeakHashMap weakHashMap = w41.a;
        j41.c(viewGroup);
        j5Var.H();
    }

    public boolean e(c2 c2Var, Menu menu) {
        ViewGroup viewGroup = ((j5) this.e).C;
        WeakHashMap weakHashMap = w41.a;
        j41.c(viewGroup);
        vx0 vx0Var = (vx0) this.d;
        ActionMode.Callback callback = (ActionMode.Callback) vx0Var.e;
        cx0 cx0VarH = vx0Var.h(c2Var);
        zu0 zu0Var = (zu0) vx0Var.h;
        Menu nc0Var = (Menu) zu0Var.getOrDefault(menu, null);
        if (nc0Var == null) {
            nc0Var = new nc0((Context) vx0Var.f, (tb0) menu);
            zu0Var.put(menu, nc0Var);
        }
        return callback.onPrepareActionMode(cx0VarH, nc0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x0209, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0110 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0109 A[Catch: IOException -> 0x0091, XmlPullParserException -> 0x0094, TryCatch #2 {IOException -> 0x0091, XmlPullParserException -> 0x0094, blocks: (B:20:0x0062, B:97:0x0209, B:28:0x0074, B:29:0x0082, B:31:0x0087, B:38:0x0097, B:46:0x00b1, B:41:0x00a0, B:44:0x00a9, B:47:0x00bf, B:51:0x00ce, B:53:0x00d6, B:54:0x00e0, B:63:0x0109, B:64:0x0110, B:65:0x0128, B:57:0x00e9, B:59:0x00f1, B:60:0x00ff, B:66:0x0129, B:68:0x0131, B:69:0x013f, B:72:0x0149, B:73:0x0154, B:74:0x016c, B:75:0x016d, B:78:0x0177, B:79:0x0182, B:80:0x019a, B:81:0x019b, B:83:0x01a3, B:84:0x01ac, B:87:0x01b6, B:88:0x01c0, B:89:0x01d8, B:90:0x01d9, B:93:0x01e3, B:94:0x01ed, B:95:0x0205, B:96:0x0206), top: B:105:0x0062 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void f(android.content.Context r12, android.content.res.XmlResourceParser r13) {
        /*
            Method dump skipped, instructions count: 608
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl0.f(android.content.Context, android.content.res.XmlResourceParser):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0083  */
    @Override // defpackage.ve0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.q91 g(android.view.View r14, defpackage.q91 r15) {
        /*
            r13 = this;
            java.lang.Object r0 = r13.d
            sa r0 = (defpackage.sa) r0
            java.lang.Object r13 = r13.e
            r51 r13 = (defpackage.r51) r13
            int r1 = r13.a
            int r2 = r13.b
            int r13 = r13.c
            n91 r3 = r15.a
            r4 = 7
            t30 r4 = r3.f(r4)
            r5 = 32
            t30 r3 = r3.f(r5)
            java.lang.Object r5 = r0.b
            com.google.android.material.bottomsheet.BottomSheetBehavior r5 = (com.google.android.material.bottomsheet.BottomSheetBehavior) r5
            int r6 = r4.b
            int r7 = r4.c
            int r8 = r4.a
            r5.w = r6
            boolean r6 = defpackage.sn0.x(r14)
            int r9 = r14.getPaddingBottom()
            int r10 = r14.getPaddingLeft()
            int r11 = r14.getPaddingRight()
            boolean r12 = r5.o
            if (r12 == 0) goto L42
            int r9 = r15.a()
            r5.v = r9
            int r9 = r9 + r13
        L42:
            boolean r13 = r5.p
            if (r13 == 0) goto L4d
            if (r6 == 0) goto L4a
            r13 = r2
            goto L4b
        L4a:
            r13 = r1
        L4b:
            int r10 = r13 + r8
        L4d:
            boolean r13 = r5.q
            if (r13 == 0) goto L57
            if (r6 == 0) goto L54
            goto L55
        L54:
            r1 = r2
        L55:
            int r11 = r1 + r7
        L57:
            android.view.ViewGroup$LayoutParams r13 = r14.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r13 = (android.view.ViewGroup.MarginLayoutParams) r13
            boolean r1 = r5.s
            r2 = 1
            if (r1 == 0) goto L6a
            int r1 = r13.leftMargin
            if (r1 == r8) goto L6a
            r13.leftMargin = r8
            r1 = r2
            goto L6b
        L6a:
            r1 = 0
        L6b:
            boolean r6 = r5.t
            if (r6 == 0) goto L76
            int r6 = r13.rightMargin
            if (r6 == r7) goto L76
            r13.rightMargin = r7
            r1 = r2
        L76:
            boolean r6 = r5.u
            if (r6 == 0) goto L83
            int r6 = r13.topMargin
            int r4 = r4.b
            if (r6 == r4) goto L83
            r13.topMargin = r4
            goto L84
        L83:
            r2 = r1
        L84:
            if (r2 == 0) goto L89
            r14.setLayoutParams(r13)
        L89:
            int r13 = r14.getPaddingTop()
            r14.setPadding(r10, r13, r11, r9)
            boolean r13 = r0.a
            if (r13 == 0) goto L98
            int r14 = r3.d
            r5.m = r14
        L98:
            if (r12 != 0) goto L9e
            if (r13 == 0) goto L9d
            goto L9e
        L9d:
            return r15
        L9e:
            r5.I()
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl0.g(android.view.View, q91):q91");
    }

    public iw0 h(aa1 aa1Var) {
        iw0 iw0VarE;
        aa1Var.getClass();
        synchronized (this.e) {
            iw0VarE = ((om) this.d).e(aa1Var);
        }
        return iw0VarE;
    }

    public List i(String str) {
        List listF;
        str.getClass();
        synchronized (this.e) {
            listF = ((om) this.d).f(str);
        }
        return listF;
    }

    public iw0 j(aa1 aa1Var) {
        iw0 iw0VarG;
        synchronized (this.e) {
            iw0VarG = ((om) this.d).g(aa1Var);
        }
        return iw0VarG;
    }

    public /* synthetic */ bl0(Object obj, Object obj2) {
        this.d = obj;
        this.e = obj2;
    }

    public bl0(Animation animation) {
        this.d = animation;
        this.e = null;
    }
}
