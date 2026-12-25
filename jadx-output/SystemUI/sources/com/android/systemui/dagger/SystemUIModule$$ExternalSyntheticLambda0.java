package com.android.systemui.dagger;

import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.settings.SettingsProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class SystemUIModule$$ExternalSyntheticLambda0 implements SettingsProxy.CurrentUserIdProvider {
    public /* synthetic */ UserTracker f$0;

    @Override // com.android.systemui.util.settings.SettingsProxy.CurrentUserIdProvider
    public final int getUserId() {
        return this.f$0.getUserId();
    }
}
