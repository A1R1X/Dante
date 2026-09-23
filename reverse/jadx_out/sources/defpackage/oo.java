package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class oo implements ko {
    public final o81 d;
    public int f;
    public int g;
    public o81 a = null;
    public boolean b = false;
    public boolean c = false;
    public int e = 1;
    public int h = 1;
    public ip i = null;
    public boolean j = false;
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public oo(o81 o81Var) {
        this.d = o81Var;
    }

    @Override // defpackage.ko
    public final void a(ko koVar) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (!((oo) obj).j) {
                return;
            }
        }
        this.c = true;
        o81 o81Var = this.a;
        if (o81Var != null) {
            o81Var.a(this);
        }
        if (this.b) {
            this.d.a(this);
            return;
        }
        int size2 = arrayList.size();
        oo ooVar = null;
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            oo ooVar2 = (oo) obj2;
            if (!(ooVar2 instanceof ip)) {
                i++;
                ooVar = ooVar2;
            }
        }
        if (ooVar != null && i == 1 && ooVar.j) {
            ip ipVar = this.i;
            if (ipVar != null) {
                if (!ipVar.j) {
                    return;
                } else {
                    this.f = this.h * ipVar.g;
                }
            }
            d(ooVar.g + this.f);
        }
        o81 o81Var2 = this.a;
        if (o81Var2 != null) {
            o81Var2.a(this);
        }
    }

    public final void b(o81 o81Var) {
        this.k.add(o81Var);
        if (this.j) {
            o81Var.a(o81Var);
        }
    }

    public final void c() {
        this.l.clear();
        this.k.clear();
        this.j = false;
        this.g = 0;
        this.c = false;
        this.b = false;
    }

    public void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ko koVar = (ko) obj;
            koVar.a(koVar);
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.d.b.h0);
        sb.append(":");
        switch (this.e) {
            case 1:
                str = "UNKNOWN";
                break;
            case 2:
                str = "HORIZONTAL_DIMENSION";
                break;
            case 3:
                str = "VERTICAL_DIMENSION";
                break;
            case 4:
                str = "LEFT";
                break;
            case 5:
                str = "RIGHT";
                break;
            case 6:
                str = "TOP";
                break;
            case 7:
                str = "BOTTOM";
                break;
            case 8:
                str = "BASELINE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append("(");
        sb.append(this.j ? Integer.valueOf(this.g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.l.size());
        sb.append(":d=");
        sb.append(this.k.size());
        sb.append(">");
        return sb.toString();
    }
}
