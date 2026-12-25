package com.oplus.systemui.volume.repository;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MultiMediaRepository$prepareMediaConfigs$2 implements Runnable {
    public /* synthetic */ List $activeConfigs;
    public /* synthetic */ Function0 $onComplete;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MultiMediaRepository this$0;

    public /* synthetic */ MultiMediaRepository$prepareMediaConfigs$2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.$r8$classId) {
            case 0:
                MultiMediaRepository.access$syncMultiMediaUiWithActivePlaybackConfigs(this.this$0, this.$activeConfigs, (MultiMediaRepository$$ExternalSyntheticLambda0) this.$onComplete, false);
                break;
            default:
                MultiMediaRepository.access$syncMultiMediaUiWithActivePlaybackConfigs(this.this$0, this.$activeConfigs, this.$onComplete, true);
                break;
        }
    }
}
