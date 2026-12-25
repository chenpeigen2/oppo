package com.android.systemui.statusbar.notification.row;

import android.graphics.Rect;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusExpandableViewProxy {
    String getProxyName();

    View getProxyView();

    boolean isForCapsuleShowing();

    default void onStackViewRemoved() {
    }

    default void setAlpha(float f) {
    }

    default void setCapsuleProgress(float f) {
    }

    default void setClipRect(Rect rect) {
    }

    default void setImmersiveProgress(float f) {
    }

    default void setTopRadius(float f) {
    }

    default void setTranslationY(float f) {
    }
}
