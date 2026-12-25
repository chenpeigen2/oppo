package com.android.systemui.lowlight.data.repository;

import android.R;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class LowLightSettingsRepositoryImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LowLightSettingsRepositoryImpl f$0;

    public /* synthetic */ LowLightSettingsRepositoryImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        LowLightSettingsRepositoryImpl lowLightSettingsRepositoryImpl = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(lowLightSettingsRepositoryImpl.resources.getBoolean(R.bool.config_single_volume));
            case 1:
                return Integer.valueOf(lowLightSettingsRepositoryImpl.resources.getInteger(R.integer.config_notificationsBatteryLowBehavior));
            default:
                return Boolean.valueOf(lowLightSettingsRepositoryImpl.resources.getBoolean(com.android.systemui.R.bool.config_allowLowLightBehaviorWhenLocked));
        }
    }
}
