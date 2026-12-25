package com.oplus.systemui.notification.mediapanel.aon;

import java.util.function.BiConsumer;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodMediaAonNewController$delayDetectForCapsule$1 implements BiConsumer {
    public static final AodMediaAonNewController$delayDetectForCapsule$1 INSTANCE = new AodMediaAonNewController$delayDetectForCapsule$1();

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        Job.Key key = Job.Key;
        ((Job) obj2).cancel(null);
    }
}
