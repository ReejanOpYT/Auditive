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
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xx6 extends MenuInflater {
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

    public xx6(Context context) {
        super(context);
        this.c = context;
        Object[] objArr = {context};
        this.a = objArr;
        this.b = objArr;
    }

    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    public final void b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i;
        ColorStateList colorStateList;
        int resourceId;
        wx6 wx6Var = new wx6(this, menu);
        int eventType = xmlPullParser.getEventType();
        do {
            i = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                    break;
                } else {
                    cr4.h("Expecting menu, got ".concat(name));
                    return;
                }
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == 1) {
                cr4.h("Unexpected end of document");
                return;
            }
            Menu menu2 = wx6Var.a;
            if (eventType == i) {
                if (!z2) {
                    String name2 = xmlPullParser.getName();
                    boolean zEquals = name2.equals("group");
                    Context context = this.c;
                    if (zEquals) {
                        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, po5.p);
                        wx6Var.b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                        wx6Var.c = typedArrayObtainStyledAttributes.getInt(3, 0);
                        wx6Var.d = typedArrayObtainStyledAttributes.getInt(4, 0);
                        wx6Var.e = typedArrayObtainStyledAttributes.getInt(5, 0);
                        wx6Var.f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                        wx6Var.g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                    } else if (name2.equals("item")) {
                        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, po5.q);
                        wx6Var.i = typedArrayObtainStyledAttributes2.getResourceId(2, 0);
                        wx6Var.j = (typedArrayObtainStyledAttributes2.getInt(5, wx6Var.c) & (-65536)) | (typedArrayObtainStyledAttributes2.getInt(6, wx6Var.d) & 65535);
                        wx6Var.k = typedArrayObtainStyledAttributes2.getText(7);
                        wx6Var.l = typedArrayObtainStyledAttributes2.getText(8);
                        wx6Var.m = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
                        String string = typedArrayObtainStyledAttributes2.getString(9);
                        wx6Var.n = string == null ? (char) 0 : string.charAt(0);
                        wx6Var.o = typedArrayObtainStyledAttributes2.getInt(16, 4096);
                        String string2 = typedArrayObtainStyledAttributes2.getString(10);
                        wx6Var.p = string2 == null ? (char) 0 : string2.charAt(0);
                        wx6Var.q = typedArrayObtainStyledAttributes2.getInt(20, 4096);
                        if (typedArrayObtainStyledAttributes2.hasValue(11)) {
                            wx6Var.r = typedArrayObtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                        } else {
                            wx6Var.r = wx6Var.e;
                        }
                        wx6Var.s = typedArrayObtainStyledAttributes2.getBoolean(3, false);
                        wx6Var.t = typedArrayObtainStyledAttributes2.getBoolean(4, wx6Var.f);
                        wx6Var.u = typedArrayObtainStyledAttributes2.getBoolean(1, wx6Var.g);
                        wx6Var.v = typedArrayObtainStyledAttributes2.getInt(21, -1);
                        wx6Var.y = typedArrayObtainStyledAttributes2.getString(12);
                        wx6Var.w = typedArrayObtainStyledAttributes2.getResourceId(13, 0);
                        wx6Var.x = typedArrayObtainStyledAttributes2.getString(15);
                        String string3 = typedArrayObtainStyledAttributes2.getString(14);
                        boolean z3 = string3 != null;
                        if (z3 && wx6Var.w == 0 && wx6Var.x == null) {
                            wx6Var.z = (z94) wx6Var.a(string3, f, this.b);
                        } else {
                            if (z3) {
                                Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                            }
                            wx6Var.z = null;
                        }
                        wx6Var.A = typedArrayObtainStyledAttributes2.getText(17);
                        wx6Var.B = typedArrayObtainStyledAttributes2.getText(22);
                        if (typedArrayObtainStyledAttributes2.hasValue(19)) {
                            wx6Var.D = qp1.b(typedArrayObtainStyledAttributes2.getInt(19, -1), wx6Var.D);
                        } else {
                            wx6Var.D = null;
                        }
                        if (typedArrayObtainStyledAttributes2.hasValue(18)) {
                            if (!typedArrayObtainStyledAttributes2.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = oe.A(context, resourceId)) == null) {
                                colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(18);
                            }
                            wx6Var.C = colorStateList;
                        } else {
                            wx6Var.C = null;
                        }
                        typedArrayObtainStyledAttributes2.recycle();
                        wx6Var.h = false;
                        xmlPullParser = xmlPullParser;
                    } else if (name2.equals("menu")) {
                        wx6Var.h = true;
                        SubMenu subMenuAddSubMenu = menu2.addSubMenu(wx6Var.b, wx6Var.i, wx6Var.j, wx6Var.k);
                        wx6Var.b(subMenuAddSubMenu.getItem());
                        xmlPullParser = xmlPullParser;
                        b(xmlPullParser, attributeSet, subMenuAddSubMenu);
                    } else {
                        xmlPullParser = xmlPullParser;
                        str = name2;
                        z2 = true;
                    }
                }
                z = z;
            } else if (eventType != 3) {
                z = z;
            } else {
                String name3 = xmlPullParser.getName();
                if (z2 && name3.equals(str)) {
                    xmlPullParser = xmlPullParser;
                    z2 = false;
                    str = null;
                } else {
                    if (name3.equals("group")) {
                        wx6Var.b = 0;
                        wx6Var.c = 0;
                        wx6Var.d = 0;
                        wx6Var.e = 0;
                        wx6Var.f = true;
                        wx6Var.g = true;
                    } else if (name3.equals("item")) {
                        if (!wx6Var.h) {
                            z94 z94Var = wx6Var.z;
                            if (z94Var == null || !z94Var.a.hasSubMenu()) {
                                wx6Var.h = true;
                                wx6Var.b(menu2.add(wx6Var.b, wx6Var.i, wx6Var.j, wx6Var.k));
                            } else {
                                wx6Var.h = true;
                                wx6Var.b(menu2.addSubMenu(wx6Var.b, wx6Var.i, wx6Var.j, wx6Var.k).getItem());
                            }
                        }
                    } else if (name3.equals("menu")) {
                        z = true;
                    }
                    z = z;
                }
            }
            eventType = xmlPullParser.next();
            i = 2;
            z = z;
            z2 = z2;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof t94)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.c.getResources().getLayout(i);
                    b(layout, Xml.asAttributeSet(layout), menu);
                    layout.close();
                } catch (IOException e2) {
                    throw new InflateException("Error inflating menu XML", e2);
                }
            } catch (XmlPullParserException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
