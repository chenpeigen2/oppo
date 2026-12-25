package com.coui.appcompat.searchview;

import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SearchBarBackgroundView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ SearchBarBackgroundView f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AppCompatEditText appCompatEditText = this.f$0.mSearchEditText;
        if (appCompatEditText != null) {
            appCompatEditText.setText((CharSequence) null);
        }
    }
}
