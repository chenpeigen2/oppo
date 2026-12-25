package com.android.wm.shell.bubbles;

import android.view.View;
import com.android.launcher3.icons.BitmapInfo;
import com.android.wm.shell.bubbles.bar.BubbleBarExpandedView;
import com.android.wm.shell.bubbles.model.BubbleIcon;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface BubbleViewProvider {
    BitmapInfo getAppBadge();

    BubbleBarExpandedView getBubbleBarExpandedView();

    BubbleIcon getBubbleIcon();

    int getDotColor();

    BubbleExpandedView getExpandedView();

    View getIconView();

    String getKey();

    BitmapInfo getRawAppBadge();

    int getTaskId();

    void setTaskViewVisibility(boolean z);

    boolean showDot();
}
