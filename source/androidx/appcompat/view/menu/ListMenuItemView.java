package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.auditive.app.R;
import defpackage.dm0;
import defpackage.po5;
import defpackage.t94;
import defpackage.ua4;
import defpackage.vo7;
import defpackage.y94;
import java.util.WeakHashMap;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements ua4, AbsListView.SelectionBoundsAdjuster {
    public LayoutInflater A;
    public boolean B;
    public y94 i;
    public ImageView m;
    public RadioButton n;
    public TextView o;
    public CheckBox p;
    public TextView q;
    public ImageView r;
    public ImageView s;
    public LinearLayout t;
    public final Drawable u;
    public final int v;
    public final Context w;
    public boolean x;
    public final Drawable y;
    public final boolean z;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        dm0 dm0VarI0 = dm0.i0(getContext(), attributeSet, po5.r, R.attr.listMenuViewStyle);
        this.u = dm0VarI0.O(5);
        TypedArray typedArray = (TypedArray) dm0VarI0.n;
        this.v = typedArray.getResourceId(1, -1);
        this.x = typedArray.getBoolean(7, false);
        this.w = context;
        this.y = dm0VarI0.O(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.z = typedArrayObtainStyledAttributes.hasValue(0);
        dm0VarI0.m0();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        LayoutInflater layoutInflater = this.A;
        if (layoutInflater != null) {
            return layoutInflater;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        this.A = layoutInflaterFrom;
        return layoutInflaterFrom;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.r;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:25:0x0053  */
    @Override // defpackage.ua4
    public final void a(y94 y94Var) {
        boolean z;
        int i;
        String string;
        this.i = y94Var;
        boolean zIsVisible = y94Var.isVisible();
        t94 t94Var = y94Var.n;
        setVisibility(zIsVisible ? 0 : 8);
        setTitle(y94Var.e);
        setCheckable(y94Var.isCheckable());
        if (t94Var.o()) {
            if ((t94Var.n() ? y94Var.j : y94Var.h) != 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        t94Var.n();
        if (z) {
            y94 y94Var2 = this.i;
            t94 t94Var2 = y94Var2.n;
            if (t94Var2.o()) {
                i = (t94Var2.n() ? y94Var2.j : y94Var2.h) == 0 ? 8 : 0;
            }
        }
        if (i == 0) {
            TextView textView = this.q;
            y94 y94Var3 = this.i;
            t94 t94Var3 = y94Var3.n;
            Context context = t94Var3.a;
            char c = t94Var3.n() ? y94Var3.j : y94Var3.h;
            if (c == 0) {
                string = VideoStream.RESOLUTION_UNKNOWN;
            } else {
                Resources resources = context.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(context).hasPermanentMenuKey()) {
                    sb.append(resources.getString(R.string.abc_prepend_shortcut_label));
                }
                int i2 = t94Var3.n() ? y94Var3.k : y94Var3.i;
                y94.c(sb, i2, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label));
                y94.c(sb, i2, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label));
                y94.c(sb, i2, 2, resources.getString(R.string.abc_menu_alt_shortcut_label));
                y94.c(sb, i2, 1, resources.getString(R.string.abc_menu_shift_shortcut_label));
                y94.c(sb, i2, 4, resources.getString(R.string.abc_menu_sym_shortcut_label));
                y94.c(sb, i2, 8, resources.getString(R.string.abc_menu_function_shortcut_label));
                if (c == '\b') {
                    sb.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                } else if (c == '\n') {
                    sb.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                } else if (c != ' ') {
                    sb.append(c);
                } else {
                    sb.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                }
                string = sb.toString();
            }
            textView.setText(string);
        }
        if (this.q.getVisibility() != i) {
            this.q.setVisibility(i);
        }
        setIcon(y94Var.getIcon());
        setEnabled(y94Var.isEnabled());
        setSubMenuArrowVisible(y94Var.hasSubMenu());
        setContentDescription(y94Var.q);
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.s;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.s.getLayoutParams();
        rect.top = this.s.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    @Override // defpackage.ua4
    public y94 getItemData() {
        return this.i;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        WeakHashMap weakHashMap = vo7.a;
        setBackground(this.u);
        TextView textView = (TextView) findViewById(R.id.title);
        this.o = textView;
        int i = this.v;
        if (i != -1) {
            textView.setTextAppearance(this.w, i);
        }
        this.q = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.r = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.y);
        }
        this.s = (ImageView) findViewById(R.id.group_divider);
        this.t = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.m != null && this.x) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.m.getLayoutParams();
            int i3 = layoutParams.height;
            if (i3 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i3;
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        CompoundButton compoundButton2;
        CompoundButton compoundButton3;
        if (!z && this.n == null && this.p == null) {
            return;
        }
        if ((this.i.x & 4) != 0) {
            if (this.n == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.n = radioButton;
                LinearLayout linearLayout = this.t;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.n;
            compoundButton2 = this.p;
            compoundButton3 = compoundButton2;
        } else {
            if (this.p == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.p = checkBox;
                LinearLayout linearLayout2 = this.t;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.p;
            compoundButton2 = this.n;
            compoundButton3 = compoundButton;
        }
        if (!z) {
            if (compoundButton3 != null) {
                compoundButton3.setVisibility(8);
            }
            RadioButton radioButton2 = this.n;
            if (radioButton2 != null) {
                radioButton2.setVisibility(8);
                return;
            }
            return;
        }
        compoundButton.setChecked(this.i.isChecked());
        if (compoundButton.getVisibility() != 0) {
            compoundButton.setVisibility(0);
        }
        if (compoundButton2 == null || compoundButton2.getVisibility() == 8) {
            return;
        }
        compoundButton2.setVisibility(8);
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if ((this.i.x & 4) != 0) {
            if (this.n == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.n = radioButton;
                LinearLayout linearLayout = this.t;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.n;
        } else {
            if (this.p == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.p = checkBox;
                LinearLayout linearLayout2 = this.t;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.p;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.B = z;
        this.x = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.s;
        if (imageView != null) {
            imageView.setVisibility((this.z || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        t94 t94Var = this.i.n;
        boolean z = this.B;
        if (z || this.x) {
            ImageView imageView = this.m;
            if (imageView == null && drawable == null && !this.x) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.m = imageView2;
                LinearLayout linearLayout = this.t;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.x) {
                this.m.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.m;
            if (!z) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.m.getVisibility() != 0) {
                this.m.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        TextView textView = this.o;
        if (charSequence == null) {
            if (textView.getVisibility() != 8) {
                this.o.setVisibility(8);
            }
        } else {
            textView.setText(charSequence);
            if (this.o.getVisibility() != 0) {
                this.o.setVisibility(0);
            }
        }
    }
}
