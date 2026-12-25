package com.oplus.systemui.qs.res.data.repository;

import android.content.Context;
import android.content.Intent;
import com.android.systemui.common.coroutine.ChannelExt;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class QSThemeConfigRepository$themeChangeEvent$1$listener$1 implements IReceiverListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.oplusos.systemui.common.receiver.IReceiverListener
    public final void onReceive(Context context, Intent intent) {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, intent, "QSThemeConfigRepository", "updated state");
    }
}
