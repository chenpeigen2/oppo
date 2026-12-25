package com.android.systemui.motioncues;

import android.content.Context;
import android.view.WindowManager;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class MotionCuesModule {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final MotionCuesUi provideMotionCuesUi(Context context, WindowManager windowManager, ConfigurationController configurationController) {
            return new MotionCuesUi(context, windowManager, configurationController);
        }
    }

    public static final MotionCuesUi provideMotionCuesUi(Context context, WindowManager windowManager, ConfigurationController configurationController) {
        return Companion.provideMotionCuesUi(context, windowManager, configurationController);
    }
}
