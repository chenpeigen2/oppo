package com.oplus.systemui.keyguard.data.quickaffordance;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.common.coroutine.ChannelExt;
import com.oplus.systemui.keyguard.data.quickaffordance.OplusSnapchatAffordanceConfig;
import com.oplus.systemui.keyguard.domain.quickaffordance.IAffordanceAppChangeCallback;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSnapchatAffordanceConfig$lockScreenState$1$callback$1 implements IAffordanceAppChangeCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ OplusSnapchatAffordanceConfig this$0;

    @Override // com.oplus.systemui.keyguard.domain.quickaffordance.IAffordanceAppChangeCallback
    public final void onPackageChange(String str, String str2, boolean z) {
        if (Intrinsics.areEqual(str, this.this$0.getKey())) {
            OplusLockIconView$$ExternalSyntheticOutline0.m5137m("isValid :", "OplusSnapchatAffordanceConfig", z);
            ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, z ? OplusSnapchatAffordanceConfig.SnapchatState.Show.INSTANCE.toLockScreenState() : OplusSnapchatAffordanceConfig.SnapchatState.Hide.INSTANCE.toLockScreenState(), "OplusSnapchatAffordanceConfig", "init snapchatChangedFlow");
        }
    }
}
