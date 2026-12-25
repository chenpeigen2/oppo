package com.android.systemui.shade.domain.interactor;

import android.content.ComponentCallbacks;
import android.content.res.Configuration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ShadeDisplaysInteractorImpl$listenForWindowContextConfigChanges$1 implements ComponentCallbacks {
    public /* synthetic */ ShadeDisplaysInteractorImpl this$0;

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        ShadeDisplaysInteractorImpl.access$syncContextResourcesIfStale(this.this$0, configuration);
        this.this$0.configForwarder.onConfigurationChanged(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }
}
