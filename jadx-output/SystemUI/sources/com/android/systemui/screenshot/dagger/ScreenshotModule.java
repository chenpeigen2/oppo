package com.android.systemui.screenshot.dagger;

import android.content.Context;
import com.android.internal.util.ScreenshotHelper;
import com.android.systemui.screenshot.InteractiveScreenshotHandler;
import com.android.systemui.screenshot.ScreenshotController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class ScreenshotModule {
    public static ScreenshotHelper provideScreenshotHelper(Context context) {
        return new ScreenshotHelper(context);
    }

    public static InteractiveScreenshotHandler.Factory providesScreenshotController(ScreenshotController.Factory factory) {
        return factory;
    }
}
