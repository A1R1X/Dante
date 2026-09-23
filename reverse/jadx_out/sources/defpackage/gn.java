package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class gn implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ mn f;

    public /* synthetic */ gn(mn mnVar, ArrayList arrayList, int i) {
        this.d = i;
        this.f = mnVar;
        this.e = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        int i = this.d;
        int i2 = 0;
        ArrayList arrayList = this.e;
        switch (i) {
            case 0:
                int size = arrayList.size();
                while (true) {
                    mn mnVar = this.f;
                    if (i2 >= size) {
                        arrayList.clear();
                        mnVar.m.remove(arrayList);
                        break;
                    } else {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ln lnVar = (ln) obj;
                        ep0 ep0Var = lnVar.a;
                        int i3 = lnVar.b;
                        int i4 = lnVar.c;
                        int i5 = lnVar.d;
                        int i6 = lnVar.e;
                        mnVar.getClass();
                        View view = ep0Var.a;
                        int i7 = i5 - i3;
                        int i8 = i6 - i4;
                        if (i7 != 0) {
                            view.animate().translationX(0.0f);
                        }
                        if (i8 != 0) {
                            view.animate().translationY(0.0f);
                        }
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                        mnVar.p.add(ep0Var);
                        viewPropertyAnimatorAnimate.setDuration(mnVar.e).setListener(new in(mnVar, ep0Var, i7, view, i8, viewPropertyAnimatorAnimate)).start();
                    }
                }
            case 1:
                int size2 = arrayList.size();
                while (true) {
                    mn mnVar2 = this.f;
                    if (i2 >= size2) {
                        arrayList.clear();
                        mnVar2.n.remove(arrayList);
                        break;
                    } else {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        kn knVar = (kn) obj2;
                        ArrayList arrayList2 = mnVar2.r;
                        long j = mnVar2.f;
                        ep0 ep0Var2 = knVar.a;
                        View view2 = ep0Var2 == null ? null : ep0Var2.a;
                        ep0 ep0Var3 = knVar.b;
                        View view3 = ep0Var3 != null ? ep0Var3.a : null;
                        if (view2 != null) {
                            ViewPropertyAnimator duration = view2.animate().setDuration(j);
                            arrayList2.add(knVar.a);
                            duration.translationX(knVar.e - knVar.c);
                            duration.translationY(knVar.f - knVar.d);
                            duration.alpha(0.0f).setListener(new jn(mnVar2, knVar, duration, view2, 0)).start();
                        }
                        if (view3 != null) {
                            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view3.animate();
                            arrayList2.add(knVar.b);
                            c = 0;
                            viewPropertyAnimatorAnimate2.translationX(0.0f).translationY(0.0f).setDuration(j).alpha(1.0f).setListener(new jn(mnVar2, knVar, viewPropertyAnimatorAnimate2, view3, 1)).start();
                        } else {
                            c = 0;
                        }
                    }
                }
            default:
                int size3 = arrayList.size();
                while (true) {
                    mn mnVar3 = this.f;
                    if (i2 >= size3) {
                        arrayList.clear();
                        mnVar3.l.remove(arrayList);
                        break;
                    } else {
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        ep0 ep0Var4 = (ep0) obj3;
                        mnVar3.getClass();
                        View view4 = ep0Var4.a;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate3 = view4.animate();
                        mnVar3.o.add(ep0Var4);
                        viewPropertyAnimatorAnimate3.alpha(1.0f).setDuration(mnVar3.c).setListener(new hn(mnVar3, ep0Var4, view4, viewPropertyAnimatorAnimate3)).start();
                    }
                }
        }
    }
}
