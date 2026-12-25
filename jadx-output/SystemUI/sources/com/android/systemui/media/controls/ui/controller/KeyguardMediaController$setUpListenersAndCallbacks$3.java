package com.android.systemui.media.controls.ui.controller;

import android.content.res.Configuration;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardMediaController$setUpListenersAndCallbacks$3 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ KeyguardMediaController this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        this.this$0.updateResources$7();
    }
}
