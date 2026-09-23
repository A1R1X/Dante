package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class fx0 extends MenuInflater {
    public static final Class[] e;
    public static final Class[] f;
    public final Object[] a;
    public final Object[] b;
    public final Context c;
    public Object d;

    static {
        Class[] clsArr = {Context.class};
        e = clsArr;
        f = clsArr;
    }

    public fx0(Context context) {
        super(context);
        this.c = context;
        Object[] objArr = {context};
        this.a = objArr;
        this.b = objArr;
    }

    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    public final void b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        int i;
        XmlPullParser xmlPullParser2;
        ColorStateList colorStateList;
        int resourceId;
        ex0 ex0Var = new ex0(this, menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            i = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    s7.z("Expecting menu, got ".concat(name));
                    return;
                }
                eventType = xmlPullParser.next();
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == 1) {
                s7.z("Unexpected end of document");
                return;
            }
            Menu menu2 = ex0Var.a;
            if (eventType != i) {
                if (eventType != 3) {
                    xmlPullParser2 = xmlPullParser;
                    z = z;
                } else {
                    String name2 = xmlPullParser.getName();
                    if (z2 && name2.equals(str)) {
                        xmlPullParser2 = xmlPullParser;
                        z2 = false;
                        str = null;
                    } else {
                        if (name2.equals("group")) {
                            ex0Var.b = 0;
                            ex0Var.c = 0;
                            ex0Var.d = 0;
                            ex0Var.e = 0;
                            ex0Var.f = true;
                            ex0Var.g = true;
                        } else if (name2.equals("item")) {
                            if (!ex0Var.h) {
                                yb0 yb0Var = ex0Var.z;
                                if (yb0Var == null || !yb0Var.b.hasSubMenu()) {
                                    ex0Var.h = true;
                                    ex0Var.b(menu2.add(ex0Var.b, ex0Var.i, ex0Var.j, ex0Var.k));
                                } else {
                                    ex0Var.h = true;
                                    ex0Var.b(menu2.addSubMenu(ex0Var.b, ex0Var.i, ex0Var.j, ex0Var.k).getItem());
                                }
                            }
                        } else if (name2.equals("menu")) {
                            xmlPullParser2 = xmlPullParser;
                            z = true;
                        }
                        xmlPullParser2 = xmlPullParser;
                        z = z;
                    }
                }
                eventType = xmlPullParser2.next();
                i = 2;
                z = z;
                z2 = z2;
            } else {
                if (!z2) {
                    String name3 = xmlPullParser.getName();
                    boolean zEquals = name3.equals("group");
                    Context context = this.c;
                    if (zEquals) {
                        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ln0.p);
                        ex0Var.b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                        ex0Var.c = typedArrayObtainStyledAttributes.getInt(3, 0);
                        ex0Var.d = typedArrayObtainStyledAttributes.getInt(4, 0);
                        ex0Var.e = typedArrayObtainStyledAttributes.getInt(5, 0);
                        ex0Var.f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                        ex0Var.g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                    } else {
                        if (name3.equals("item")) {
                            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, ln0.q);
                            ex0Var.i = typedArrayObtainStyledAttributes2.getResourceId(2, 0);
                            ex0Var.j = (typedArrayObtainStyledAttributes2.getInt(5, ex0Var.c) & (-65536)) | (typedArrayObtainStyledAttributes2.getInt(6, ex0Var.d) & 65535);
                            ex0Var.k = typedArrayObtainStyledAttributes2.getText(7);
                            ex0Var.l = typedArrayObtainStyledAttributes2.getText(8);
                            ex0Var.m = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
                            String string = typedArrayObtainStyledAttributes2.getString(9);
                            ex0Var.n = string == null ? (char) 0 : string.charAt(0);
                            ex0Var.o = typedArrayObtainStyledAttributes2.getInt(16, 4096);
                            String string2 = typedArrayObtainStyledAttributes2.getString(10);
                            ex0Var.p = string2 == null ? (char) 0 : string2.charAt(0);
                            ex0Var.q = typedArrayObtainStyledAttributes2.getInt(20, 4096);
                            if (typedArrayObtainStyledAttributes2.hasValue(11)) {
                                ex0Var.r = typedArrayObtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                            } else {
                                ex0Var.r = ex0Var.e;
                            }
                            ex0Var.s = typedArrayObtainStyledAttributes2.getBoolean(3, false);
                            ex0Var.t = typedArrayObtainStyledAttributes2.getBoolean(4, ex0Var.f);
                            ex0Var.u = typedArrayObtainStyledAttributes2.getBoolean(1, ex0Var.g);
                            ex0Var.v = typedArrayObtainStyledAttributes2.getInt(21, -1);
                            ex0Var.y = typedArrayObtainStyledAttributes2.getString(12);
                            ex0Var.w = typedArrayObtainStyledAttributes2.getResourceId(13, 0);
                            ex0Var.x = typedArrayObtainStyledAttributes2.getString(15);
                            String string3 = typedArrayObtainStyledAttributes2.getString(14);
                            boolean z3 = string3 != null;
                            if (z3 && ex0Var.w == 0 && ex0Var.x == null) {
                                ex0Var.z = (yb0) ex0Var.a(string3, f, this.b);
                            } else {
                                if (z3) {
                                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                                }
                                ex0Var.z = null;
                            }
                            ex0Var.A = typedArrayObtainStyledAttributes2.getText(17);
                            ex0Var.B = typedArrayObtainStyledAttributes2.getText(22);
                            if (typedArrayObtainStyledAttributes2.hasValue(19)) {
                                ex0Var.D = yr.c(typedArrayObtainStyledAttributes2.getInt(19, -1), ex0Var.D);
                            } else {
                                ex0Var.D = null;
                            }
                            if (typedArrayObtainStyledAttributes2.hasValue(18)) {
                                if (!typedArrayObtainStyledAttributes2.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = ym.r(context, resourceId)) == null) {
                                    colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(18);
                                }
                                ex0Var.C = colorStateList;
                            } else {
                                ex0Var.C = null;
                            }
                            typedArrayObtainStyledAttributes2.recycle();
                            ex0Var.h = false;
                            xmlPullParser2 = xmlPullParser;
                        } else if (name3.equals("menu")) {
                            ex0Var.h = true;
                            SubMenu subMenuAddSubMenu = menu2.addSubMenu(ex0Var.b, ex0Var.i, ex0Var.j, ex0Var.k);
                            ex0Var.b(subMenuAddSubMenu.getItem());
                            xmlPullParser2 = xmlPullParser;
                            b(xmlPullParser2, attributeSet, subMenuAddSubMenu);
                        } else {
                            xmlPullParser2 = xmlPullParser;
                            str = name3;
                            z2 = true;
                        }
                        eventType = xmlPullParser2.next();
                        i = 2;
                        z = z;
                        z2 = z2;
                    }
                }
                xmlPullParser2 = xmlPullParser;
                z = z;
            }
            eventType = xmlPullParser2.next();
            i = 2;
            z = z;
            z2 = z2;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof tb0)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z = false;
        try {
            try {
                layout = this.c.getResources().getLayout(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof tb0) {
                    tb0 tb0Var = (tb0) menu;
                    if (!tb0Var.p) {
                        tb0Var.w();
                        z = true;
                    }
                }
                b(layout, attributeSetAsAttributeSet, menu);
                if (z) {
                    ((tb0) menu).v();
                }
                layout.close();
            } catch (IOException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            } catch (XmlPullParserException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (z) {
                ((tb0) menu).v();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
