package com.google.android.material.search;

import android.animation.AnimatorSet;
import com.google.android.material.search.SearchViewAnimationHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SearchViewAnimationHelper$$ExternalSyntheticLambda6 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ SearchViewAnimationHelper$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                SearchViewAnimationHelper searchViewAnimationHelper = (SearchViewAnimationHelper) obj;
                AnimatorSet expandCollapseAnimatorSet = searchViewAnimationHelper.getExpandCollapseAnimatorSet(true);
                expandCollapseAnimatorSet.addListener(new SearchViewAnimationHelper.AnonymousClass1(searchViewAnimationHelper, 0));
                expandCollapseAnimatorSet.start();
                break;
            case 1:
                SearchViewAnimationHelper searchViewAnimationHelper2 = (SearchViewAnimationHelper) obj;
                searchViewAnimationHelper2.rootView.setTranslationY(r0.getHeight());
                AnimatorSet translateAnimatorSet = searchViewAnimationHelper2.getTranslateAnimatorSet(true);
                translateAnimatorSet.addListener(new SearchViewAnimationHelper.AnonymousClass1(searchViewAnimationHelper2, 2));
                translateAnimatorSet.start();
                break;
            default:
                ((SearchView) obj).requestFocusAndShowKeyboardIfNeeded();
                break;
        }
    }
}
