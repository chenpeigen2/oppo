package com.oplus.systemui.notification.mediapanel.aon;

import com.oplusos.systemui.common.concurrency.OplusUiOffloadThread;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.ExecutorsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class AodMediaAonNewController$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ExecutorsKt.from((ExecutorService) OplusUiOffloadThread.Companion.getInstance().getDefaultThreadExecutor());
            default:
                return Unit.INSTANCE;
        }
    }
}
