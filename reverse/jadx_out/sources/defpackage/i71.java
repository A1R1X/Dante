package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.widget.Toast;
import com.kiberportal.lite.WarpConfigsActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class i71 implements ry {
    public final /* synthetic */ int d;
    public final /* synthetic */ WarpConfigsActivity e;
    public final /* synthetic */ u61 f;

    public /* synthetic */ i71(WarpConfigsActivity warpConfigsActivity, u61 u61Var, int i) {
        this.d = i;
        this.e = warpConfigsActivity;
        this.f = u61Var;
    }

    @Override // defpackage.ry
    public final Object b() {
        Integer numValueOf;
        int i;
        int i2 = 3;
        int i3 = 1;
        switch (this.d) {
            case 0:
                WarpConfigsActivity warpConfigsActivity = this.e;
                u61 u61Var = this.f;
                List list = WarpConfigsActivity.c0;
                StringBuilder sb = new StringBuilder("раз в ");
                int i4 = u61Var.e;
                numValueOf = i4 > 0 ? Integer.valueOf(i4) : null;
                List listC0 = jg.c0(new ug0("Обновить сейчас", new i71(warpConfigsActivity, u61Var, i3)), new ug0("Интервал обновления: ".concat(gg0.g(sb, numValueOf != null ? numValueOf.intValue() : 12, " ч")), new i71(warpConfigsActivity, u61Var, 2)), new ug0("Скопировать адрес", new i71(warpConfigsActivity, u61Var, i2)), new ug0("Удалить подписку", new h71(warpConfigsActivity, u61Var)));
                ir irVar = new ir(warpConfigsActivity);
                w2 w2Var = (w2) irVar.e;
                w2Var.e = warpConfigsActivity.u(u61Var);
                ArrayList arrayList = new ArrayList(kg.h0(listC0, 10));
                Iterator it = listC0.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((ug0) it.next()).d);
                }
                CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new String[0]);
                j71 j71Var = new j71(listC0, 1);
                w2Var.n = charSequenceArr;
                w2Var.p = j71Var;
                w2Var.i = "Закрыть";
                irVar.j();
                break;
            case 1:
                WarpConfigsActivity warpConfigsActivity2 = this.e;
                u61 u61Var2 = this.f;
                List list2 = WarpConfigsActivity.c0;
                warpConfigsActivity2.C(u61Var2.a);
                break;
            case 2:
                WarpConfigsActivity warpConfigsActivity3 = this.e;
                u61 u61Var3 = this.f;
                List list3 = WarpConfigsActivity.c0;
                List listC02 = jg.c0(new ug0(3, "Раз в 3 ч"), new ug0(6, "Раз в 6 ч"), new ug0(12, "Раз в 12 ч (по умолчанию)"), new ug0(24, "Раз в сутки"), new ug0(168, "Раз в неделю"));
                Iterator it2 = listC02.iterator();
                int iIntValue = 0;
                while (true) {
                    i = -1;
                    if (!it2.hasNext()) {
                        iIntValue = -1;
                    } else if (((Number) ((ug0) it2.next()).d).intValue() != 12) {
                        iIntValue++;
                    }
                }
                Iterator it3 = listC02.iterator();
                int i5 = 0;
                while (true) {
                    if (it3.hasNext()) {
                        if (((Number) ((ug0) it3.next()).d).intValue() == u61Var3.e) {
                            i = i5;
                        } else {
                            i5++;
                        }
                    }
                }
                numValueOf = i >= 0 ? Integer.valueOf(i) : null;
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                }
                ir irVar2 = new ir(warpConfigsActivity3);
                w2 w2Var2 = (w2) irVar2.e;
                w2Var2.d = "Интервал обновления подписки";
                ArrayList arrayList2 = new ArrayList(kg.h0(listC02, 10));
                Iterator it4 = listC02.iterator();
                while (it4.hasNext()) {
                    arrayList2.add((String) ((ug0) it4.next()).e);
                }
                CharSequence[] charSequenceArr2 = (CharSequence[]) arrayList2.toArray(new String[0]);
                bt0 bt0Var = new bt0(listC02, warpConfigsActivity3, u61Var3, 1);
                w2Var2.n = charSequenceArr2;
                w2Var2.p = bt0Var;
                w2Var2.s = iIntValue;
                w2Var2.r = true;
                w2Var2.i = "Отмена";
                irVar2.j();
                break;
            default:
                WarpConfigsActivity warpConfigsActivity4 = this.e;
                u61 u61Var4 = this.f;
                List list4 = WarpConfigsActivity.c0;
                ClipboardManager clipboardManager = (ClipboardManager) warpConfigsActivity4.getSystemService(ClipboardManager.class);
                if (clipboardManager != null) {
                    clipboardManager.setPrimaryClip(ClipData.newPlainText("nova-subscription", u61Var4.a));
                }
                Toast.makeText(warpConfigsActivity4, "Адрес подписки скопирован", 0).show();
                break;
        }
        return r21.a;
    }
}
