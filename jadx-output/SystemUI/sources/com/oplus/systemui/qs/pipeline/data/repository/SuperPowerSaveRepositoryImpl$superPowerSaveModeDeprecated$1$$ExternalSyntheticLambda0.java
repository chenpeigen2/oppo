package com.oplus.systemui.qs.pipeline.data.repository;

import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SuperPowerSaveRepositoryImpl$superPowerSaveModeDeprecated$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SuperPowerSaveRepositoryImpl$superPowerSaveModeDeprecated$1$superPowerSaveObserver$1 f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SuperPowerSaveRepositoryImpl$superPowerSaveModeDeprecated$1$superPowerSaveObserver$1 superPowerSaveRepositoryImpl$superPowerSaveModeDeprecated$1$superPowerSaveObserver$1 = this.f$0;
        LogUtil.i$default(LogUtil.TAG_QS, "SuperPowerSaveRepositoryImpl", "removeListener:  " + superPowerSaveRepositoryImpl$superPowerSaveModeDeprecated$1$superPowerSaveObserver$1, null, 8);
        SuperPowerSaveSettingsObserver.Companion.getInstance().removeListener(superPowerSaveRepositoryImpl$superPowerSaveModeDeprecated$1$superPowerSaveObserver$1);
        return Unit.INSTANCE;
    }
}
