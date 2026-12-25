package com.android.systemui.actioncorner.data.repository;

import com.android.systemui.actioncorner.data.model.ActionCornerState;
import com.android.systemui.actioncorner.data.repository.ActionCornerRepositoryImpl;
import kotlin.jvm.functions.Function1;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ActionCornerRepositoryImpl$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long duration;
        if (((ActionCornerState) obj) instanceof ActionCornerState.ActiveActionCorner) {
            duration = ActionCornerRepositoryImpl.DEBOUNCE_DELAY;
        } else {
            ActionCornerRepositoryImpl.Companion companion = ActionCornerRepositoryImpl.Companion;
            Duration.Companion companion2 = Duration.Companion;
            duration = DurationKt.toDuration(0, DurationUnit.MILLISECONDS);
        }
        return Duration.m11079boximpl(duration);
    }
}
