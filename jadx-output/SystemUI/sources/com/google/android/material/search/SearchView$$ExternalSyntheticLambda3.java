package com.google.android.material.search;

import android.view.View;
import com.google.android.material.search.SearchView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SearchView$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SearchView f$0;

    public /* synthetic */ SearchView$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        SearchView searchView = this.f$0;
        switch (i) {
            case 0:
                int i2 = SearchView.$r8$clinit;
                if (!searchView.currentTransitionState.equals(SearchView.TransitionState.SHOWN) && !searchView.currentTransitionState.equals(SearchView.TransitionState.SHOWING)) {
                    searchView.searchViewAnimationHelper.show();
                    break;
                }
                break;
            case 1:
                searchView.editText.setText("");
                searchView.requestFocusAndShowKeyboardIfNeeded();
                break;
            default:
                int i3 = SearchView.$r8$clinit;
                searchView.hide();
                break;
        }
    }
}
