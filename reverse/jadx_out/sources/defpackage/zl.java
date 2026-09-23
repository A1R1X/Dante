package defpackage;

import java.security.Permission;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class zl extends Permission {
    public final HashSet d;

    public zl(String str) {
        super(str);
        HashSet hashSet = new HashSet();
        this.d = hashSet;
        hashSet.add(str);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zl) && this.d.equals(((zl) obj).d);
    }

    @Override // java.security.Permission
    public final String getActions() {
        return this.d.toString();
    }

    public final int hashCode() {
        return this.d.hashCode();
    }

    @Override // java.security.Permission
    public final boolean implies(Permission permission) {
        if (!(permission instanceof zl)) {
            return false;
        }
        zl zlVar = (zl) permission;
        return getName().equals(zlVar.getName()) || this.d.containsAll(zlVar.d);
    }
}
