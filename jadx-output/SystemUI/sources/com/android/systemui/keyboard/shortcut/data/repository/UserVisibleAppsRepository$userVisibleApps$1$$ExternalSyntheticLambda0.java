package com.android.systemui.keyboard.shortcut.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class UserVisibleAppsRepository$userVisibleApps$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ UserVisibleAppsRepository f$0;
    public /* synthetic */ UserVisibleAppsRepository$userVisibleApps$1$userChangeCallback$1 f$1;
    public /* synthetic */ UserVisibleAppsRepository$userVisibleApps$1$packageChangeCallback$1 f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        UserVisibleAppsRepository userVisibleAppsRepository = this.f$0;
        UserVisibleAppsRepository$userVisibleApps$1$userChangeCallback$1 userVisibleAppsRepository$userVisibleApps$1$userChangeCallback$1 = this.f$1;
        UserVisibleAppsRepository$userVisibleApps$1$packageChangeCallback$1 userVisibleAppsRepository$userVisibleApps$1$packageChangeCallback$1 = this.f$2;
        userVisibleAppsRepository.userTracker.removeCallback(userVisibleAppsRepository$userVisibleApps$1$userChangeCallback$1);
        userVisibleAppsRepository.launcherApps.unregisterCallback(userVisibleAppsRepository$userVisibleApps$1$packageChangeCallback$1);
        return Unit.INSTANCE;
    }
}
