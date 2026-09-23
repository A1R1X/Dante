package defpackage;

import java.math.BigInteger;

/* loaded from: classes.dex */
public final class mm {
    public final BigInteger a;
    public final BigInteger b;
    public final BigInteger c;
    public final nm d;

    public mm(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, nm nmVar) {
        this.a = bigInteger3;
        this.c = bigInteger;
        this.b = bigInteger2;
        this.d = nmVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mm)) {
            return false;
        }
        mm mmVar = (mm) obj;
        return mmVar.c.equals(this.c) && mmVar.b.equals(this.b) && mmVar.a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ (this.c.hashCode() ^ this.b.hashCode());
    }
}
