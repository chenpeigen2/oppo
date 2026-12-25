package com.android.systemui.statusbar.pipeline.battery.data.repository;

import com.android.systemui.statusbar.policy.BatteryController;
import kotlin.Result;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BatteryRepositoryImpl$fetchEstimate$2$callback$1 implements BatteryController.EstimateFetchCompletion {
    public /* synthetic */ CancellableContinuationImpl $continuation;

    @Override // com.android.systemui.statusbar.policy.BatteryController.EstimateFetchCompletion
    public final void onBatteryRemainingEstimateRetrieved(String str) {
        this.$continuation.resumeWith(Result.m10817constructorimpl(str));
    }
}
