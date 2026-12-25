package com.android.systemui.statusbar.data.repository;

import android.content.res.Configuration;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface StatusBarConfigurationController extends ConfigurationController {
    @Override // com.android.systemui.statusbar.policy.ConfigurationController, com.android.systemui.statusbar.phone.ConfigurationForwarder
    /* synthetic */ void dispatchOnMovedToDisplay(int i, Configuration configuration);

    @Override // com.android.systemui.statusbar.policy.ConfigurationController
    /* synthetic */ String getNightModeName();

    @Override // com.android.systemui.statusbar.policy.ConfigurationController, com.android.systemui.statusbar.phone.ConfigurationForwarder
    /* synthetic */ void onConfigurationChanged(Configuration configuration);
}
