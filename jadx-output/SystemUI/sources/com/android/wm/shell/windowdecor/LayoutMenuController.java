package com.android.wm.shell.windowdecor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface LayoutMenuController {
    void closeLayoutMenu();

    void createLayoutMenu();

    boolean isLayoutMenuActive();

    void onLayoutButtonHoverEnter();

    void onLayoutButtonHoverExit();

    void onLayoutButtonHoverStateChanged();

    void setHeaderMaximizeButtonHovered(boolean z);
}
