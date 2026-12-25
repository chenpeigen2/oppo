package com.android.wm.shell.shared.desktopmode;

import android.app.TaskInfo;
import android.content.Context;
import com.android.internal.annotations.VisibleForTesting;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface DesktopConfig {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @VisibleForTesting
        public final DesktopConfig fromContext(Context context) {
            return new DesktopConfigImpl(context);
        }
    }

    void dump(PrintWriter printWriter, String str);

    int getDesktopDensityOverride();

    int getMaxDeskLimit();

    int getMaxTaskLimit();

    int getWindowDecorPreWarmSize();

    int getWindowDecorScvhPoolSize();

    boolean isVeiledResizeEnabled();

    boolean shouldSetBackground(TaskInfo taskInfo);

    boolean useAppToWebBuildTimeGenericLinks();

    boolean useDesktopOverrideDensity();

    boolean useRoundedCorners();

    boolean useWindowShadow(boolean z);
}
