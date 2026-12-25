package com.android.systemui.window.ui;

import android.view.Choreographer;
import com.android.systemui.scene.ui.view.WindowRootView;
import com.android.systemui.statusbar.BlurUtils;
import com.android.systemui.window.logging.BlurLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BlurChoreographerModule {
    public static final BlurChoreographerModule INSTANCE = new BlurChoreographerModule();

    public final BlurChoreographer providesBlurChoreographer(WindowRootView windowRootView, BlurUtils blurUtils, Choreographer choreographer, BlurLogger blurLogger) {
        return choreographer != null ? new DefaultBlurChoreographer(windowRootView, "windowBlur", blurUtils, choreographer, blurLogger) : new NoopBlurChoreographer();
    }
}
