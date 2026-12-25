package com.google.android.material.search;

import com.google.android.material.internal.ViewUtils;
import com.google.android.material.search.SearchView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SearchView$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ SearchView$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                SearchView searchView = (SearchView) obj;
                if (!searchView.currentTransitionState.equals(SearchView.TransitionState.SHOWN) && !searchView.currentTransitionState.equals(SearchView.TransitionState.SHOWING)) {
                    searchView.searchViewAnimationHelper.show();
                    break;
                }
                break;
            case 1:
                SearchView searchView2 = (SearchView) obj;
                if (searchView2.editText.requestFocus()) {
                    searchView2.editText.sendAccessibilityEvent(8);
                }
                ViewUtils.showKeyboard(searchView2.editText, searchView2.useWindowInsetsController);
                break;
            case 2:
                SearchView searchView3 = (SearchView) obj;
                searchView3.editText.clearFocus();
                ViewUtils.hideKeyboard(searchView3.editText, searchView3.useWindowInsetsController);
                break;
            default:
                ((SearchViewAnimationHelper) obj).hide();
                break;
        }
    }
}
