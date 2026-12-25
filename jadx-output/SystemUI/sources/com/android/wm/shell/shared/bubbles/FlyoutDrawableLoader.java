package com.android.wm.shell.shared.bubbles;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FlyoutDrawableLoader {
    public static final FlyoutDrawableLoader INSTANCE = new FlyoutDrawableLoader();
    private static final String TAG = "FlyoutDrawableLoader";

    private FlyoutDrawableLoader() {
    }

    public static final Drawable loadFlyoutDrawable(Icon icon, Context context) {
        if (icon == null) {
            return null;
        }
        try {
            if (icon.getType() == 4 || icon.getType() == 6) {
                context.grantUriPermission(context.getPackageName(), icon.getUri(), 1);
            }
            return icon.loadDrawable(context);
        } catch (Exception e) {
            MotionLayout$$ExternalSyntheticOutline0.m("loadFlyoutDrawable failed: ", e.getMessage(), TAG);
            return null;
        }
    }
}
