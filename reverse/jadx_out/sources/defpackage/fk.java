package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import android.view.View;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class fk implements ek, gk {
    public final /* synthetic */ int d;
    public Object e;
    public int f;
    public int g;
    public Object h;
    public Cloneable i;

    public fk(fk fkVar) {
        this.d = 1;
        ClipData clipData = (ClipData) fkVar.e;
        clipData.getClass();
        this.e = clipData;
        int i = fkVar.f;
        if (i < 0) {
            Locale locale = Locale.US;
            s7.h("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (i > 5) {
            Locale locale2 = Locale.US;
            s7.h("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.f = i;
        int i2 = fkVar.g;
        if ((i2 & 1) == i2) {
            this.g = i2;
            this.h = (Uri) fkVar.h;
            this.i = (Bundle) fkVar.i;
            return;
        }
        throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i2) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
    }

    public void a(q91 q91Var, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if ((((c91) it.next()).a.c() & 8) != 0) {
                ((View) this.h).setTranslationY(r3.c(this.g, 0, r3.a.b()));
                return;
            }
        }
    }

    @Override // defpackage.gk
    public ClipData b() {
        return (ClipData) this.e;
    }

    @Override // defpackage.ek
    public hk build() {
        return new hk(new fk(this));
    }

    @Override // defpackage.gk
    public int h() {
        return this.g;
    }

    @Override // defpackage.gk
    public ContentInfo i() {
        return null;
    }

    @Override // defpackage.ek
    public void m(Uri uri) {
        this.h = uri;
    }

    @Override // defpackage.gk
    public int n() {
        return this.f;
    }

    @Override // defpackage.ek
    public void q(int i) {
        this.g = i;
    }

    @Override // defpackage.ek
    public void setExtras(Bundle bundle) {
        this.i = bundle;
    }

    public String toString() {
        String str;
        switch (this.d) {
            case 1:
                Uri uri = (Uri) this.h;
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(((ClipData) this.e).getDescription());
                sb.append(", source=");
                int i = this.f;
                sb.append(i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? String.valueOf(i) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP");
                sb.append(", flags=");
                int i2 = this.g;
                sb.append((i2 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i2));
                if (uri == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str);
                return gg0.i(sb, ((Bundle) this.i) != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [int[], java.lang.Cloneable] */
    public fk(View view) {
        this.d = 2;
        this.i = new int[2];
        this.h = view;
    }

    public /* synthetic */ fk() {
        this.d = 0;
    }
}
