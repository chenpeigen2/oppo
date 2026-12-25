package com.android.systemui.common.ui;

import android.content.ComponentCallbacks;
import android.content.res.Configuration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WindowContextConfigurationControllerImpl$componentCallback$1 implements ComponentCallbacks {
    public /* synthetic */ WindowContextConfigurationControllerImpl this$0;

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.this$0.configurationForwarder.onConfigurationChanged(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }
}
