package com.android.systemui.media.remedia.data.repository;

import com.android.systemui.statusbar.notification.collection.provider.OnReorderingAllowedListener;
import kotlin.Unit;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaRepositoryImpl$visualStabilityListenerFlow$1$listener$1 implements OnReorderingAllowedListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    @Override // com.android.systemui.statusbar.notification.collection.provider.OnReorderingAllowedListener
    public final void onReorderingAllowed() {
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(Unit.INSTANCE);
    }
}
