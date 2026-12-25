package com.android.systemui.notetask.shortcut;

import android.app.Activity;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WindowingModeFetcherImpl implements WindowingModeFetcher {
    @Override // com.android.systemui.notetask.shortcut.WindowingModeFetcher
    public int getWindowingMode(Activity activity) {
        return activity.getResources().getConfiguration().windowConfiguration.getWindowingMode();
    }

    @Override // com.android.systemui.notetask.shortcut.WindowingModeFetcher
    public boolean isInMultiWindowMode(Activity activity) {
        return activity.isInMultiWindowMode();
    }
}
