package com.android.systemui.shade.data.repository;

import com.android.systemui.privacy.PrivacyConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PrivacyChipRepositoryImpl$privacyItems$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PrivacyChipRepositoryImpl f$0;
    public /* synthetic */ PrivacyConfig.Callback f$1;

    public /* synthetic */ PrivacyChipRepositoryImpl$privacyItems$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                PrivacyChipRepositoryImpl privacyChipRepositoryImpl = this.f$0;
                privacyChipRepositoryImpl.privacyItemController.removeCallback((PrivacyChipRepositoryImpl$privacyItems$1$callback$1) this.f$1);
                break;
            case 1:
                PrivacyChipRepositoryImpl privacyChipRepositoryImpl2 = this.f$0;
                privacyChipRepositoryImpl2.privacyConfig.removeCallback((PrivacyChipRepositoryImpl$isLocationIndicationEnabled$1$callback$1) this.f$1);
                break;
            default:
                PrivacyChipRepositoryImpl privacyChipRepositoryImpl3 = this.f$0;
                privacyChipRepositoryImpl3.privacyConfig.removeCallback((PrivacyChipRepositoryImpl$isMicCameraIndicationEnabled$1$callback$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
