package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class z81 extends WindowInsetsAnimation$Callback {
    public final fk a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public z81(fk fkVar) {
        super(0);
        this.d = new HashMap();
        this.a = fkVar;
    }

    public final c91 a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap map = this.d;
        c91 c91Var = (c91) map.get(windowInsetsAnimation);
        if (c91Var == null) {
            c91Var = new c91(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                c91Var.a = new a91(windowInsetsAnimation);
            }
            map.put(windowInsetsAnimation, c91Var);
        }
        return c91Var;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        a(windowInsetsAnimation);
        ((View) this.a.h).setTranslationY(0.0f);
        this.d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        a(windowInsetsAnimation);
        fk fkVar = this.a;
        View view = (View) fkVar.h;
        int[] iArr = (int[]) fkVar.i;
        view.getLocationOnScreen(iArr);
        fkVar.f = iArr[1];
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.c = arrayList2;
            this.b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimationN = r0.n(list.get(size));
            c91 c91VarA = a(windowInsetsAnimationN);
            c91VarA.a.d(windowInsetsAnimationN.getFraction());
            this.c.add(c91VarA);
        }
        q91 q91VarG = q91.g(null, windowInsets);
        this.a.a(q91VarG, this.b);
        return q91VarG.f();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        a(windowInsetsAnimation);
        t30 t30VarC = t30.c(bounds.getLowerBound());
        t30 t30VarC2 = t30.c(bounds.getUpperBound());
        fk fkVar = this.a;
        View view = (View) fkVar.h;
        int[] iArr = (int[]) fkVar.i;
        view.getLocationOnScreen(iArr);
        int i = fkVar.f - iArr[1];
        fkVar.g = i;
        view.setTranslationY(i);
        r0.r();
        return r0.l(t30VarC.d(), t30VarC2.d());
    }
}
