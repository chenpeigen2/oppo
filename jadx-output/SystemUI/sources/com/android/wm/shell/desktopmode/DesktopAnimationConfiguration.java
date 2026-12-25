package com.android.wm.shell.desktopmode;

import android.content.Context;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.shared.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes7.dex */
public final class DesktopAnimationConfiguration {
    private final int toDesktopAnimationDurationMs;

    public DesktopAnimationConfiguration(Context context) {
        this.toDesktopAnimationDurationMs = context.getResources().getInteger(R.integer.to_desktop_animation_duration_ms);
    }

    public final int getToDesktopAnimationDurationMs() {
        return this.toDesktopAnimationDurationMs;
    }
}
