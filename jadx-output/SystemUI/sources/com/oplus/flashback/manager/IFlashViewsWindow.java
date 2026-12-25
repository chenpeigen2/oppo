package com.oplus.flashback.manager;

import com.oplus.flashback.model.data.ViewState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IFlashViewsWindow {
    void destroy(ViewState viewState, String str);

    int getViewsState(ViewState viewState);

    void hideViews(ViewState viewState, String str);

    boolean requestFocus(ViewState viewState, String str);

    void showViews(ViewState viewState, String str);
}
