package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class j66 implements TextWatcher {
    public final /* synthetic */ SearchView i;

    public j66(SearchView searchView) {
        this.i = searchView;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        SearchView searchView = this.i;
        Editable text = searchView.A.getText();
        searchView.j0 = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        searchView.t(!zIsEmpty);
        int i4 = 8;
        if (searchView.i0 && !searchView.b0 && zIsEmpty) {
            searchView.F.setVisibility(8);
            i4 = 0;
        }
        searchView.H.setVisibility(i4);
        searchView.p();
        searchView.s();
        charSequence.toString();
    }
}
