package com.oplusos.systemui.common.blurability.screenshot;

import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusScreenshotHelper$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob(null).plus(StaticBlurManager.Companion.getWorkDispatcher$vendor__oplus__packages__apps__systemui__oplus_common__android_common__OplusCommon()));
    }
}
