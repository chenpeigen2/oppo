package com.oplusos.systemui.common.blurability.screenshot;

import com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager;
import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class StaticBlurManager$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ StaticBlurManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                StaticBlurManager.Companion companion = StaticBlurManager.Companion;
                return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob(null).plus(StaticBlurManager.Companion.getWorkDispatcher$vendor__oplus__packages__apps__systemui__oplus_common__android_common__OplusCommon()));
            default:
                StaticBlurManager.Companion companion2 = StaticBlurManager.Companion;
                return ExecutorsKt.from(Executors.newSingleThreadExecutor());
        }
    }
}
