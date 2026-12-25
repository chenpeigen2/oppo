package com.android.systemui.navigationbar.views.buttons;

import android.annotation.Nullable;
import android.graphics.drawable.Drawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ButtonInterface {
    void abortCurrentGesture();

    default void animateLongPress(boolean z, long j, boolean z2) {
    }

    void setDarkIntensity(float f);

    void setDelayTouchFeedback(boolean z);

    void setImageDrawable(@Nullable Drawable drawable);

    void setVertical(boolean z);
}
