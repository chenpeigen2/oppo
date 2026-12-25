package com.android.systemui.screencapture.common.data.repository;

import com.android.systemui.shared.system.TaskStackChangeListeners;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenCaptureRecentTaskRepositoryImpl$recentTasks$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TaskStackChangeListeners f$0;
    public /* synthetic */ ScreenCaptureRecentTaskRepositoryImpl$recentTasks$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.unregisterTaskStackListener(this.f$1);
        return Unit.INSTANCE;
    }
}
