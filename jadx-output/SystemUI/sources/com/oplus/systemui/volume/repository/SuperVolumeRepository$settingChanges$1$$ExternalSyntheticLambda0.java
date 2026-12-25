package com.oplus.systemui.volume.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SuperVolumeRepository$settingChanges$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SuperVolumeRepository f$0;
    public /* synthetic */ SuperVolumeRepository$settingChanges$1$observer$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SuperVolumeRepository superVolumeRepository = this.f$0;
        superVolumeRepository.context.getContentResolver().unregisterContentObserver(this.f$1);
        return Unit.INSTANCE;
    }
}
