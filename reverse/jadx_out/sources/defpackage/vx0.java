package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.a;
import androidx.work.impl.WorkDatabase_Impl;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class vx0 implements nc {
    public final /* synthetic */ int d;
    public Object e;
    public final Object f;
    public final Object g;
    public Object h;

    public vx0(Typeface typeface, rc0 rc0Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.d = 6;
        this.h = typeface;
        this.e = rc0Var;
        this.g = new sc0(1024);
        int iA = rc0Var.a(6);
        if (iA != 0) {
            int i5 = iA + rc0Var.d;
            i = ((ByteBuffer) rc0Var.g).getInt(((ByteBuffer) rc0Var.g).getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.f = new char[i * 2];
        int iA2 = rc0Var.a(6);
        if (iA2 != 0) {
            int i6 = iA2 + rc0Var.d;
            i2 = ((ByteBuffer) rc0Var.g).getInt(((ByteBuffer) rc0Var.g).getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            g21 g21Var = new g21(this, i7);
            qc0 qc0VarB = g21Var.b();
            int iA3 = qc0VarB.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) qc0VarB.g).getInt(iA3 + qc0VarB.d) : 0, (char[]) this.f, i7 * 2);
            qc0 qc0VarB2 = g21Var.b();
            int iA4 = qc0VarB2.a(16);
            if (iA4 != 0) {
                int i8 = iA4 + qc0VarB2.d;
                i3 = ((ByteBuffer) qc0VarB2.g).getInt(((ByteBuffer) qc0VarB2.g).getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            ym.e(i3 > 0, "invalid metadata codepoint length");
            sc0 sc0Var = (sc0) this.g;
            qc0 qc0VarB3 = g21Var.b();
            int iA5 = qc0VarB3.a(16);
            if (iA5 != 0) {
                int i9 = iA5 + qc0VarB3.d;
                i4 = ((ByteBuffer) qc0VarB3.g).getInt(((ByteBuffer) qc0VarB3.g).getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            sc0Var.a(g21Var, 0, i4 - 1);
        }
    }

    public void a(hx hxVar) {
        if (((ArrayList) this.e).contains(hxVar)) {
            s7.A(hxVar, "Fragment already added: ");
            return;
        }
        synchronized (((ArrayList) this.e)) {
            ((ArrayList) this.e).add(hxVar);
        }
        hxVar.n = true;
    }

    public void b(iw0 iw0Var) {
        Runnable runnable;
        iw0Var.getClass();
        synchronized (this.g) {
            runnable = (Runnable) ((LinkedHashMap) this.h).remove(iw0Var);
        }
        if (runnable != null) {
            ((Handler) ((g81) this.e).e).removeCallbacks(runnable);
        }
    }

    public void c(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            s7.z("This graph contains cyclic dependencies");
            return;
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((zu0) this.f).getOrDefault(obj, null);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                c(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    public void d(Runnable runnable) {
        ((js0) this.e).execute(runnable);
    }

    public hx e(String str) {
        a aVar = (a) ((HashMap) this.f).get(str);
        if (aVar != null) {
            return aVar.c;
        }
        return null;
    }

    public hx f(String str) {
        for (a aVar : ((HashMap) this.f).values()) {
            if (aVar != null) {
                hx hxVarF = aVar.c;
                if (!str.equals(hxVarF.h)) {
                    hxVarF = hxVarF.w.c.f(str);
                }
                if (hxVarF != null) {
                    return hxVarF;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void g(defpackage.xn0 r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.h
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0
            monitor-enter(r11)
            boolean r12 = r0.remove(r12)     // Catch: java.lang.Throwable -> Lb5
            if (r12 == 0) goto Lad
            monitor-exit(r11)
            byte[] r12 = defpackage.j31.a
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            monitor-enter(r11)
            java.lang.Object r0 = r11.f     // Catch: java.lang.Throwable -> L3a
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0     // Catch: java.lang.Throwable -> L3a
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L3a
            r0.getClass()     // Catch: java.lang.Throwable -> L3a
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L3a
            r2 = 0
            if (r1 == 0) goto L43
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L3a
            if (r0 != 0) goto L3d
            java.lang.Object r0 = r11.g     // Catch: java.lang.Throwable -> L3a
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0     // Catch: java.lang.Throwable -> L3a
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L3a
            r1 = 64
            if (r0 < r1) goto L39
            goto L43
        L39:
            throw r2     // Catch: java.lang.Throwable -> L3a
        L3a:
            r0 = move-exception
            r12 = r0
            goto Lab
        L3d:
            java.lang.ClassCastException r12 = new java.lang.ClassCastException     // Catch: java.lang.Throwable -> L3a
            r12.<init>()     // Catch: java.lang.Throwable -> L3a
            throw r12     // Catch: java.lang.Throwable -> L3a
        L43:
            monitor-enter(r11)     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r0 = r11.g     // Catch: java.lang.Throwable -> La7
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0     // Catch: java.lang.Throwable -> La7
            r0.size()     // Catch: java.lang.Throwable -> La7
            java.lang.Object r0 = r11.h     // Catch: java.lang.Throwable -> La7
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0     // Catch: java.lang.Throwable -> La7
            r0.size()     // Catch: java.lang.Throwable -> La7
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L3a
            monitor-exit(r11)
            int r0 = r12.size()
            if (r0 <= 0) goto La6
            r0 = 0
            java.lang.Object r12 = r12.get(r0)
            if (r12 != 0) goto La3
            monitor-enter(r11)
            java.lang.Object r12 = r11.e     // Catch: java.lang.Throwable -> L95
            java.util.concurrent.ThreadPoolExecutor r12 = (java.util.concurrent.ThreadPoolExecutor) r12     // Catch: java.lang.Throwable -> L95
            if (r12 != 0) goto L98
            java.util.concurrent.ThreadPoolExecutor r3 = new java.util.concurrent.ThreadPoolExecutor     // Catch: java.lang.Throwable -> L95
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> L95
            java.util.concurrent.SynchronousQueue r9 = new java.util.concurrent.SynchronousQueue     // Catch: java.lang.Throwable -> L95
            r9.<init>()     // Catch: java.lang.Throwable -> L95
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L95
            r12.<init>()     // Catch: java.lang.Throwable -> L95
            java.lang.String r1 = defpackage.j31.g     // Catch: java.lang.Throwable -> L95
            r12.append(r1)     // Catch: java.lang.Throwable -> L95
            java.lang.String r1 = " Dispatcher"
            r12.append(r1)     // Catch: java.lang.Throwable -> L95
            java.lang.String r12 = r12.toString()     // Catch: java.lang.Throwable -> L95
            i31 r10 = new i31     // Catch: java.lang.Throwable -> L95
            r10.<init>(r0, r12)     // Catch: java.lang.Throwable -> L95
            r4 = 0
            r5 = 2147483647(0x7fffffff, float:NaN)
            r6 = 60
            r3.<init>(r4, r5, r6, r8, r9, r10)     // Catch: java.lang.Throwable -> L95
            r11.e = r3     // Catch: java.lang.Throwable -> L95
            goto L98
        L95:
            r0 = move-exception
            r12 = r0
            goto La1
        L98:
            java.lang.Object r12 = r11.e     // Catch: java.lang.Throwable -> L95
            java.util.concurrent.ThreadPoolExecutor r12 = (java.util.concurrent.ThreadPoolExecutor) r12     // Catch: java.lang.Throwable -> L95
            r12.getClass()     // Catch: java.lang.Throwable -> L95
            monitor-exit(r11)
            throw r2
        La1:
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L95
            throw r12
        La3:
            defpackage.s7.m()
        La6:
            return
        La7:
            r0 = move-exception
            r12 = r0
            monitor-exit(r11)     // Catch: java.lang.Throwable -> La7
            throw r12     // Catch: java.lang.Throwable -> L3a
        Lab:
            monitor-exit(r11)
            throw r12
        Lad:
            java.lang.AssertionError r12 = new java.lang.AssertionError     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r0 = "Call wasn't in-flight!"
            r12.<init>(r0)     // Catch: java.lang.Throwable -> Lb5
            throw r12     // Catch: java.lang.Throwable -> Lb5
        Lb5:
            r0 = move-exception
            r12 = r0
            monitor-exit(r11)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vx0.g(xn0):void");
    }

    public cx0 h(c2 c2Var) {
        ArrayList arrayList = (ArrayList) this.g;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            cx0 cx0Var = (cx0) arrayList.get(i);
            if (cx0Var != null && cx0Var.b == c2Var) {
                return cx0Var;
            }
        }
        cx0 cx0Var2 = new cx0((Context) this.f, c2Var);
        arrayList.add(cx0Var2);
        return cx0Var2;
    }

    public ArrayList i() {
        ArrayList arrayList = new ArrayList();
        for (a aVar : ((HashMap) this.f).values()) {
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    public ArrayList j() {
        ArrayList arrayList = new ArrayList();
        for (a aVar : ((HashMap) this.f).values()) {
            if (aVar != null) {
                arrayList.add(aVar.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public List k() {
        ArrayList arrayList;
        if (((ArrayList) this.e).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.e)) {
            arrayList = new ArrayList((ArrayList) this.e);
        }
        return arrayList;
    }

    public tx0 l(aa1 aa1Var) {
        tx0 tx0Var;
        aa1Var.getClass();
        String str = aa1Var.a;
        int i = aa1Var.b;
        vq0 vq0VarJ = vq0.j("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?", 2);
        vq0VarJ.r(str, 1);
        vq0VarJ.n(2, i);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.e;
        workDatabase_Impl.b();
        Cursor cursorM = workDatabase_Impl.m(vq0VarJ);
        try {
            int iH = wa.h(cursorM, "work_spec_id");
            int iH2 = wa.h(cursorM, "generation");
            int iH3 = wa.h(cursorM, "system_id");
            if (cursorM.moveToFirst()) {
                tx0Var = new tx0(cursorM.getInt(iH2), cursorM.getInt(iH3), cursorM.getString(iH));
            } else {
                tx0Var = null;
            }
            return tx0Var;
        } finally {
            cursorM.close();
            vq0VarJ.l();
        }
    }

    public void m(tx0 tx0Var) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.e;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            ((lo) this.f).p(tx0Var);
            workDatabase_Impl.p();
        } finally {
            workDatabase_Impl.k();
        }
    }

    public void n(a aVar) {
        hx hxVar = aVar.c;
        String str = hxVar.h;
        HashMap map = (HashMap) this.f;
        if (map.get(str) != null) {
            return;
        }
        map.put(hxVar.h, aVar);
        if (wx.F(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + hxVar);
        }
    }

    public void o(a aVar) {
        hx hxVar = aVar.c;
        if (hxVar.D) {
            ((yx) this.h).d(hxVar);
        }
        if (((a) ((HashMap) this.f).put(hxVar.h, null)) != null && wx.F(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + hxVar);
        }
    }

    @Override // defpackage.nc
    public void onCancel() {
        View view = (View) this.e;
        view.clearAnimation();
        ((ViewGroup) this.f).endViewTransition(view);
        ((sn) this.g).d();
        if (wx.F(2)) {
            Log.v("FragmentManager", "Animation from operation " + ((sv0) this.h) + " has been cancelled.");
        }
    }

    public boolean p(c2 c2Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.e).onActionItemClicked(h(c2Var), new bc0((Context) this.f, (gx0) menuItem));
    }

    public boolean q(c2 c2Var, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.e;
        cx0 cx0VarH = h(c2Var);
        zu0 zu0Var = (zu0) this.h;
        Menu nc0Var = (Menu) zu0Var.getOrDefault(menu, null);
        if (nc0Var == null) {
            nc0Var = new nc0((Context) this.f, (tb0) menu);
            zu0Var.put(menu, nc0Var);
        }
        return callback.onCreateActionMode(cx0VarH, nc0Var);
    }

    public void r(iw0 iw0Var) {
        iw0Var.getClass();
        t4 t4Var = new t4(this, 14, iw0Var);
        synchronized (this.g) {
        }
        ((Handler) ((g81) this.e).e).postDelayed(t4Var, 5400000L);
    }

    public String toString() {
        switch (this.d) {
            case 7:
                StringBuilder sb = new StringBuilder("StreamMap with indices of ");
                sb.append(((int[]) this.e).length);
                sb.append(" folders, offsets of ");
                sb.append(((long[]) this.f).length);
                sb.append(" packed streams, first files of ");
                sb.append(((int[]) this.g).length);
                sb.append(" folders and folder indices for ");
                return gg0.g(sb, ((int[]) this.h).length, " files");
            default:
                return super.toString();
        }
    }

    public vx0(g81 g81Var, mo moVar) {
        this.d = 9;
        g81Var.getClass();
        this.e = g81Var;
        this.f = moVar;
        this.g = new Object();
        this.h = new LinkedHashMap();
    }

    public vx0(WorkDatabase_Impl workDatabase_Impl) {
        this.d = 0;
        this.e = workDatabase_Impl;
        this.f = new lo(workDatabase_Impl, 2);
        this.g = new ux0(workDatabase_Impl, 0);
        this.h = new ux0(workDatabase_Impl, 1);
    }

    public vx0(int i) {
        this.d = i;
        switch (i) {
            case 3:
                this.f = new ArrayDeque();
                this.g = new ArrayDeque();
                this.h = new ArrayDeque();
                break;
            case 4:
                this.e = new int[10];
                this.f = new int[10];
                this.g = new int[10];
                this.h = new int[10];
                break;
            case 5:
                this.e = new ArrayList();
                this.f = new HashMap();
                this.g = new HashMap();
                break;
            case 10:
                this.e = new l8();
                this.f = new SparseArray();
                this.g = new c90();
                this.h = new l8();
                break;
            default:
                this.e = new gh0(10);
                this.f = new zu0();
                this.g = new ArrayList();
                this.h = new HashSet();
                break;
        }
    }

    public vx0(ExecutorService executorService) {
        this.d = 11;
        this.g = new Handler(Looper.getMainLooper());
        this.h = new da1(this);
        js0 js0Var = new js0(executorService, 0);
        this.e = js0Var;
        this.f = ym.p(js0Var);
    }

    public /* synthetic */ vx0(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.d = i;
        this.e = obj;
        this.f = obj2;
        this.g = obj3;
        this.h = obj4;
    }

    public vx0(Context context, ActionMode.Callback callback) {
        this.d = 8;
        this.f = context;
        this.e = callback;
        this.g = new ArrayList();
        this.h = new zu0();
    }
}
