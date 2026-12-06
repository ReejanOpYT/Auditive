package defpackage;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gt1 implements TextWatcher {
    public final EditText i;
    public ft1 m;
    public boolean n = true;

    public gt1(EditText editText) {
        this.i = editText;
    }

    public static void a(EditText editText, int i) {
        int length;
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            os1 os1VarA = os1.a();
            if (editableText == null) {
                length = 0;
            } else {
                os1VarA.getClass();
                length = editableText.length();
            }
            os1VarA.g(0, length, 0, editableText);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) throws Throwable {
        EditText editText = this.i;
        if (!editText.isInEditMode() && this.n && os1.d() && i2 <= i3 && (charSequence instanceof Spannable)) {
            int iC = os1.a().c();
            if (iC != 0) {
                if (iC == 1) {
                    os1.a().g(i, i3 + i, 0, (Spannable) charSequence);
                    return;
                } else if (iC != 3) {
                    return;
                }
            }
            os1 os1VarA = os1.a();
            ft1 ft1Var = this.m;
            if (ft1Var == null) {
                ft1Var = new ft1(editText);
                this.m = ft1Var;
            }
            os1VarA.h(ft1Var);
        }
    }
}
