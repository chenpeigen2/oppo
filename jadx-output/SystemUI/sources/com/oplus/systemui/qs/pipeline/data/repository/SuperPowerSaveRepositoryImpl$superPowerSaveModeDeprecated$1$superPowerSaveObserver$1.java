package com.oplus.systemui.qs.pipeline.data.repository;

import com.android.systemui.common.coroutine.ChannelExt;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Unit;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SuperPowerSaveRepositoryImpl$superPowerSaveModeDeprecated$1$superPowerSaveObserver$1 implements IObserverListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        LogUtil.i$default(LogUtil.TAG_QS, "SuperPowerSaveRepositoryImpl", "onChange: selfChange= " + z + ", " + this, null, 8);
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, Unit.INSTANCE, "SuperPowerSaveRepositoryImpl", "updated state");
    }
}
