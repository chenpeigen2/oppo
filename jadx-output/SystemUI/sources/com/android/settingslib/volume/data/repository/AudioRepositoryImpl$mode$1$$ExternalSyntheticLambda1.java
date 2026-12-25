package com.android.settingslib.volume.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AudioRepositoryImpl$mode$1$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AudioRepositoryImpl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ AudioRepositoryImpl$mode$1$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                AudioRepositoryImpl audioRepositoryImpl = this.f$0;
                audioRepositoryImpl.audioManager.removeOnModeChangedListener((AudioRepositoryImpl$mode$1$$ExternalSyntheticLambda0) this.f$1);
                break;
            case 1:
                AudioRepositoryImpl audioRepositoryImpl2 = this.f$0;
                audioRepositoryImpl2.audioManager.removeOnCommunicationDeviceChangedListener((AudioRepositoryImpl$communicationDevice$1$$ExternalSyntheticLambda0) this.f$1);
                break;
            default:
                AudioRepositoryImpl audioRepositoryImpl3 = this.f$0;
                audioRepositoryImpl3.contentResolver.unregisterContentObserver((AudioRepositoryImpl$volumeSettingChanges$1$observer$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
