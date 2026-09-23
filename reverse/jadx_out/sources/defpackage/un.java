package defpackage;

import android.animation.Animator;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.a;
import go.kiberportal.gojni.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class un {
    public final ViewGroup a;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public boolean d = false;
    public boolean e = false;

    public un(ViewGroup viewGroup) {
        this.a = viewGroup;
    }

    public static un f(ViewGroup viewGroup, gq gqVar) {
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof un) {
            return (un) tag;
        }
        gqVar.getClass();
        un unVar = new un(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, unVar);
        return unVar;
    }

    public final void a(int i, int i2, a aVar) {
        synchronized (this.b) {
            try {
                oc ocVar = new oc();
                sv0 sv0VarD = d(aVar.c);
                if (sv0VarD != null) {
                    sv0VarD.c(i, i2);
                    return;
                }
                sv0 sv0Var = new sv0(i, i2, aVar, ocVar);
                this.b.add(sv0Var);
                sv0Var.d.add(new rv0(this, sv0Var, 0));
                sv0Var.d.add(new rv0(this, sv0Var, 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(ArrayList arrayList, boolean z) {
        boolean z2;
        int i;
        ViewGroup viewGroup;
        ArrayList arrayList2 = arrayList;
        int size = arrayList2.size();
        sv0 sv0Var = null;
        sv0 sv0Var2 = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            sv0 sv0Var3 = (sv0) obj;
            int iC = c40.c(sv0Var3.c.H);
            int iU = gg0.u(sv0Var3.a);
            if (iU != 0) {
                if (iU != 1) {
                    if (iU == 2 || iU == 3) {
                    }
                } else if (iC != 2) {
                    sv0Var2 = sv0Var3;
                }
            }
            if (iC == 2 && sv0Var == null) {
                sv0Var = sv0Var3;
            }
        }
        if (wx.F(2)) {
            Log.v("FragmentManager", "Executing operations from " + sv0Var + " to " + sv0Var2);
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList(arrayList2);
        hx hxVar = ((sv0) arrayList2.get(arrayList2.size() - 1)).c;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            gx gxVar = ((sv0) obj2).c.K;
            gx gxVar2 = hxVar.K;
            gxVar.b = gxVar2.b;
            gxVar.c = gxVar2.c;
            gxVar.d = gxVar2.d;
            gxVar.e = gxVar2.e;
        }
        int size3 = arrayList2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            sv0 sv0Var4 = (sv0) obj3;
            oc ocVar = new oc();
            sv0Var4.d();
            HashSet hashSet = sv0Var4.e;
            hashSet.add(ocVar);
            sn snVar = new sn(sv0Var4, ocVar);
            snVar.d = false;
            snVar.c = z;
            arrayList3.add(snVar);
            oc ocVar2 = new oc();
            sv0Var4.d();
            hashSet.add(ocVar2);
            boolean z3 = !z ? sv0Var4 != sv0Var2 : sv0Var4 != sv0Var;
            tn tnVar = new tn(sv0Var4, ocVar2);
            int i5 = sv0Var4.a;
            hx hxVar2 = sv0Var4.c;
            if (i5 == 2) {
                if (z) {
                    gx gxVar3 = hxVar2.K;
                } else {
                    hxVar2.getClass();
                }
                if (z) {
                    gx gxVar4 = hxVar2.K;
                } else {
                    gx gxVar5 = hxVar2.K;
                }
            } else if (z) {
                gx gxVar6 = hxVar2.K;
            } else {
                hxVar2.getClass();
            }
            if (z3) {
                if (z) {
                    gx gxVar7 = hxVar2.K;
                } else {
                    hxVar2.getClass();
                }
            }
            arrayList4.add(tnVar);
            sv0Var4.d.add(new w1(this, arrayList5, sv0Var4));
            arrayList2 = arrayList;
        }
        HashMap map = new HashMap();
        int size4 = arrayList4.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj4 = arrayList4.get(i6);
            i6++;
            sv0 sv0Var5 = (sv0) ((tn) obj4).a;
            if (c40.c(sv0Var5.c.H) != sv0Var5.a) {
            }
        }
        int size5 = arrayList4.size();
        int i7 = 0;
        while (i7 < size5) {
            Object obj5 = arrayList4.get(i7);
            i7++;
            tn tnVar2 = (tn) obj5;
            map.put((sv0) tnVar2.a, Boolean.FALSE);
            tnVar2.d();
        }
        boolean zContainsValue = map.containsValue(Boolean.TRUE);
        ViewGroup viewGroup2 = this.a;
        Context context = viewGroup2.getContext();
        ArrayList arrayList6 = new ArrayList();
        int size6 = arrayList3.size();
        boolean z4 = false;
        int i8 = 0;
        while (i8 < size6) {
            Object obj6 = arrayList3.get(i8);
            int i9 = i8 + 1;
            sn snVar2 = (sn) obj6;
            boolean z5 = zContainsValue;
            sv0 sv0Var6 = (sv0) snVar2.a;
            ArrayList arrayList7 = arrayList3;
            int iC2 = c40.c(sv0Var6.c.H);
            int i10 = sv0Var6.a;
            int i11 = size6;
            if (iC2 == i10 || !(iC2 == 2 || i10 == 2)) {
                z2 = z4;
                i = i9;
                viewGroup = viewGroup2;
                snVar2.d();
                size6 = i11;
                zContainsValue = z5;
                viewGroup2 = viewGroup;
                arrayList3 = arrayList7;
                i8 = i;
                z4 = z2;
            } else {
                bl0 bl0VarJ = snVar2.j(context);
                if (bl0VarJ == null) {
                    snVar2.d();
                } else {
                    Animator animator = (Animator) bl0VarJ.e;
                    if (animator == null) {
                        arrayList6.add(snVar2);
                    } else {
                        sv0 sv0Var7 = (sv0) snVar2.a;
                        hx hxVar3 = sv0Var7.c;
                        z2 = z4;
                        i = i9;
                        if (Boolean.TRUE.equals(map.get(sv0Var7))) {
                            if (wx.F(2)) {
                                Log.v("FragmentManager", "Ignoring Animator set on " + hxVar3 + " as this Fragment was involved in a Transition.");
                            }
                            snVar2.d();
                            viewGroup = viewGroup2;
                            size6 = i11;
                            zContainsValue = z5;
                            viewGroup2 = viewGroup;
                            arrayList3 = arrayList7;
                            i8 = i;
                            z4 = z2;
                        } else {
                            boolean z6 = sv0Var7.a == 3;
                            if (z6) {
                                arrayList5.remove(sv0Var7);
                            }
                            View view = hxVar3.H;
                            viewGroup2.startViewTransition(view);
                            ViewGroup viewGroup3 = viewGroup2;
                            animator.addListener(new qn(viewGroup3, view, z6, sv0Var7, snVar2));
                            animator.setTarget(view);
                            animator.start();
                            if (wx.F(2)) {
                                Log.v("FragmentManager", "Animator from operation " + sv0Var7 + " has started.");
                            }
                            ((oc) snVar2.b).a(new mo(animator, sv0Var7));
                            size6 = i11;
                            zContainsValue = z5;
                            viewGroup2 = viewGroup3;
                            arrayList3 = arrayList7;
                            i8 = i;
                            z4 = true;
                        }
                    }
                }
                z2 = z4;
                i = i9;
                viewGroup = viewGroup2;
                size6 = i11;
                zContainsValue = z5;
                viewGroup2 = viewGroup;
                arrayList3 = arrayList7;
                i8 = i;
                z4 = z2;
            }
        }
        boolean z7 = zContainsValue;
        boolean z8 = z4;
        ViewGroup viewGroup4 = viewGroup2;
        int size7 = arrayList6.size();
        int i12 = 0;
        while (i12 < size7) {
            Object obj7 = arrayList6.get(i12);
            i12++;
            sn snVar3 = (sn) obj7;
            sv0 sv0Var8 = (sv0) snVar3.a;
            hx hxVar4 = sv0Var8.c;
            if (z7) {
                if (wx.F(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + hxVar4 + " as Animations cannot run alongside Transitions.");
                }
                snVar3.d();
            } else if (z8) {
                if (wx.F(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + hxVar4 + " as Animations cannot run alongside Animators.");
                }
                snVar3.d();
            } else {
                View view2 = hxVar4.H;
                bl0 bl0VarJ2 = snVar3.j(context);
                bl0VarJ2.getClass();
                Animation animation = (Animation) bl0VarJ2.d;
                animation.getClass();
                int i13 = size7;
                if (sv0Var8.a != 1) {
                    view2.startAnimation(animation);
                    snVar3.d();
                } else {
                    viewGroup4.startViewTransition(view2);
                    kx kxVar = new kx(animation, viewGroup4, view2);
                    kxVar.setAnimationListener(new rn(sv0Var8, viewGroup4, view2, snVar3));
                    view2.startAnimation(kxVar);
                    if (wx.F(2)) {
                        Log.v("FragmentManager", "Animation from operation " + sv0Var8 + " has started.");
                    }
                }
                ViewGroup viewGroup5 = viewGroup4;
                ((oc) snVar3.b).a(new vx0(view2, viewGroup5, snVar3, sv0Var8, 1));
                size7 = i13;
                viewGroup4 = viewGroup5;
            }
        }
        int size8 = arrayList5.size();
        int i14 = 0;
        while (i14 < size8) {
            Object obj8 = arrayList5.get(i14);
            i14++;
            sv0 sv0Var9 = (sv0) obj8;
            c40.a(sv0Var9.c.H, sv0Var9.a);
        }
        arrayList5.clear();
        if (wx.F(2)) {
            Log.v("FragmentManager", "Completed executing operations from " + sv0Var + " to " + sv0Var2);
        }
    }

    public final void c() {
        if (this.e) {
            return;
        }
        ViewGroup viewGroup = this.a;
        WeakHashMap weakHashMap = w41.a;
        if (!viewGroup.isAttachedToWindow()) {
            e();
            this.d = false;
            return;
        }
        synchronized (this.b) {
            try {
                if (!this.b.isEmpty()) {
                    ArrayList arrayList = new ArrayList(this.c);
                    this.c.clear();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        sv0 sv0Var = (sv0) obj;
                        if (wx.F(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + sv0Var);
                        }
                        sv0Var.a();
                        if (!sv0Var.g) {
                            this.c.add(sv0Var);
                        }
                    }
                    g();
                    ArrayList arrayList2 = new ArrayList(this.b);
                    this.b.clear();
                    this.c.addAll(arrayList2);
                    if (wx.F(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        ((sv0) obj2).d();
                    }
                    b(arrayList2, this.d);
                    this.d = false;
                    if (wx.F(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final sv0 d(hx hxVar) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sv0 sv0Var = (sv0) obj;
            hx hxVar2 = sv0Var.c;
            hxVar2.getClass();
            if (hxVar2 == hxVar && !sv0Var.f) {
                return sv0Var;
            }
        }
        return null;
    }

    public final void e() {
        String str;
        String str2;
        if (wx.F(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        ViewGroup viewGroup = this.a;
        WeakHashMap weakHashMap = w41.a;
        boolean zIsAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.b) {
            try {
                g();
                ArrayList arrayList = this.b;
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((sv0) obj).d();
                }
                ArrayList arrayList2 = new ArrayList(this.c);
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    sv0 sv0Var = (sv0) obj2;
                    if (wx.F(2)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("SpecialEffectsController: ");
                        if (zIsAttachedToWindow) {
                            str2 = "";
                        } else {
                            str2 = "Container " + this.a + " is not attached to window. ";
                        }
                        sb.append(str2);
                        sb.append("Cancelling running operation ");
                        sb.append(sv0Var);
                        Log.v("FragmentManager", sb.toString());
                    }
                    sv0Var.a();
                }
                ArrayList arrayList3 = new ArrayList(this.b);
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    sv0 sv0Var2 = (sv0) obj3;
                    if (wx.F(2)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("SpecialEffectsController: ");
                        if (zIsAttachedToWindow) {
                            str = "";
                        } else {
                            str = "Container " + this.a + " is not attached to window. ";
                        }
                        sb2.append(str);
                        sb2.append("Cancelling pending operation ");
                        sb2.append(sv0Var2);
                        Log.v("FragmentManager", sb2.toString());
                    }
                    sv0Var2.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sv0 sv0Var = (sv0) obj;
            if (sv0Var.b == 2) {
                sv0Var.c(c40.b(sv0Var.c.C().getVisibility()), 1);
            }
        }
    }
}
