package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class yl {
    public static final yl d;
    public static final /* synthetic */ yl[] e;

    /* JADX INFO: Fake field, exist only in values array */
    yl EF0;

    static {
        yl ylVar = new yl("AGREEMENT", 0);
        yl ylVar2 = new yl("ENCRYPTION", 1);
        yl ylVar3 = new yl("DECRYPTION", 2);
        yl ylVar4 = new yl("KEYGEN", 3);
        yl ylVar5 = new yl("SIGNING", 4);
        yl ylVar6 = new yl("VERIFYING", 5);
        yl ylVar7 = new yl("AUTHENTICATION", 6);
        yl ylVar8 = new yl("VERIFICATION", 7);
        yl ylVar9 = new yl("PRF", 8);
        yl ylVar10 = new yl("ANY", 9);
        d = ylVar10;
        e = new yl[]{ylVar, ylVar2, ylVar3, ylVar4, ylVar5, ylVar6, ylVar7, ylVar8, ylVar9, ylVar10};
    }

    public static yl valueOf(String str) {
        return (yl) Enum.valueOf(yl.class, str);
    }

    public static yl[] values() {
        return (yl[]) e.clone();
    }
}
