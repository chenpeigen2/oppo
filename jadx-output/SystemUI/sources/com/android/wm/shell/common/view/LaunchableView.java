package com.android.wm.shell.common.view;

import android.graphics.Rect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface LaunchableView {
    default Rect getPaddingForLaunchAnimation() {
        return new Rect();
    }

    default void onActivityLaunchAnimationEnd() {
    }

    void setShouldBlockVisibilityChanges(boolean z);
}
