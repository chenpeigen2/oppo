package com.android.systemui.statusbar.events;

import android.view.View;
import kotlin.sequences.Sequence;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface PrivacyDotViewController {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ShowingListener {
        void onPrivacyDotHidden(View view);

        void onPrivacyDotShown(View view);
    }

    ViewState getCurrentViewState();

    ShowingListener getShowingListener();

    Sequence getViews();

    void hideDotView(View view, boolean z);

    void initialize(View view, View view2, View view3, View view4);

    void setCornerSizes(ViewState viewState);

    void setCurrentViewState(ViewState viewState);

    void setNewRotation(int i);

    void setShowingListener(ShowingListener showingListener);

    void showDotView(View view, boolean z);

    void updateDotView(ViewState viewState);
}
