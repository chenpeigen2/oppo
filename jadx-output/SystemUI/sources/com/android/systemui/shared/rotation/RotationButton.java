package com.android.systemui.shared.rotation;

import android.annotation.Nullable;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface RotationButton {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface RotationButtonUpdatesCallback {
    }

    default View getCurrentView() {
        return null;
    }

    default Drawable getImageDrawable() {
        return null;
    }

    default void setDarkIntensity(float f) {
    }

    default void setOnClickListener(View.OnClickListener onClickListener) {
    }

    default void setOnHoverListener(View.OnHoverListener onHoverListener) {
    }

    default void setRotationButtonController(@Nullable RotationButtonController rotationButtonController) {
    }

    default void setUpdatesCallback(@Nullable RotationButtonUpdatesCallback rotationButtonUpdatesCallback) {
    }
}
