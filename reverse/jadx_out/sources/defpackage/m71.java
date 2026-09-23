package defpackage;

import android.content.DialogInterface;
import android.widget.Toast;
import com.kiberportal.lite.WarpConfigsActivity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class m71 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int d;
    public final /* synthetic */ WarpConfigsActivity e;

    public /* synthetic */ m71(WarpConfigsActivity warpConfigsActivity, int i) {
        this.d = i;
        this.e = warpConfigsActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws IOException {
        int size;
        switch (this.d) {
            case 0:
                WarpConfigsActivity warpConfigsActivity = this.e;
                tf tfVar = warpConfigsActivity.B;
                if (tfVar == null) {
                    a40.H("clientData");
                    throw null;
                }
                synchronized (tf.E) {
                    try {
                        List listD1 = tfVar.D1(null);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listD1) {
                            if (((m81) obj).o) {
                                arrayList.add(obj);
                            }
                        }
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        int size2 = arrayList.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            Object obj2 = arrayList.get(i2);
                            i2++;
                            linkedHashSet.add(((m81) obj2).a);
                        }
                        if (!linkedHashSet.isEmpty()) {
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj3 : listD1) {
                                if (!linkedHashSet.contains(((m81) obj3).a)) {
                                    arrayList2.add(obj3);
                                }
                            }
                            tfVar.F4(arrayList2);
                        }
                        int size3 = tfVar.y1().size();
                        if (size3 > 0) {
                            tfVar.O5("", au.d);
                            tfVar.b.edit().remove("vless_profile_links").remove("vless_config_link").commit();
                        }
                        size = linkedHashSet.size() + size3;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                warpConfigsActivity.X();
                Toast.makeText(warpConfigsActivity, "Удалено записей: " + size, 1).show();
                return;
            case 1:
                WarpConfigsActivity warpConfigsActivity2 = this.e;
                tf tfVar2 = warpConfigsActivity2.B;
                if (tfVar2 == null) {
                    a40.H("clientData");
                    throw null;
                }
                tf.K5(tfVar2.x, "");
                tf tfVar3 = warpConfigsActivity2.B;
                if (tfVar3 == null) {
                    a40.H("clientData");
                    throw null;
                }
                tfVar3.O5("", au.d);
                tfVar3.b.edit().remove("vless_profile_links").remove("vless_config_link").commit();
                wa.y(warpConfigsActivity2);
                warpConfigsActivity2.X();
                Toast.makeText(warpConfigsActivity2, "Подписка и её профили удалены", 1).show();
                return;
            default:
                WarpConfigsActivity warpConfigsActivity3 = this.e;
                tf tfVar4 = warpConfigsActivity3.B;
                if (tfVar4 == null) {
                    a40.H("clientData");
                    throw null;
                }
                tf.K5(tfVar4.x, "");
                wa.y(warpConfigsActivity3);
                warpConfigsActivity3.X();
                Toast.makeText(warpConfigsActivity3, "Подписка удалена, профили остались", 1).show();
                return;
        }
    }
}
