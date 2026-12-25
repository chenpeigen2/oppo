package com.android.systemui.dreams.data.repository;

import android.R;
import android.content.res.Resources;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DreamSettingsRepositoryImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DreamSettingsRepositoryImpl f$0;

    public /* synthetic */ DreamSettingsRepositoryImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Resources.NotFoundException {
        boolean z;
        int i = this.$r8$classId;
        DreamSettingsRepositoryImpl dreamSettingsRepositoryImpl = this.f$0;
        switch (i) {
            case 0:
                z = dreamSettingsRepositoryImpl.resources.getBoolean(R.bool.config_enableLockScreenRotation);
                break;
            case 1:
                z = dreamSettingsRepositoryImpl.resources.getBoolean(R.bool.config_enableIdleScreenBrightnessMode);
                break;
            case 2:
                z = dreamSettingsRepositoryImpl.resources.getBoolean(R.bool.config_enableGnssTimeUpdateService);
                break;
            default:
                z = dreamSettingsRepositoryImpl.resources.getBoolean(R.bool.config_enableHapticTextHandle);
                break;
        }
        return Boolean.valueOf(z);
    }
}
