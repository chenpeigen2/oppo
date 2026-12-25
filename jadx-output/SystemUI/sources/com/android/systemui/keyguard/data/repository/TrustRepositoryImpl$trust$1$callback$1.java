package com.android.systemui.keyguard.data.repository;

import android.app.trust.TrustManager;
import com.android.keyguard.TrustGrantFlags;
import com.android.keyguard.logging.TrustRepositoryLogger;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.keyguard.shared.model.ActiveUnlockModel;
import com.android.systemui.keyguard.shared.model.TrustManagedModel;
import com.android.systemui.keyguard.shared.model.TrustModel;
import java.util.List;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class TrustRepositoryImpl$trust$1$callback$1 implements TrustManager.TrustListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ TrustRepositoryImpl this$0;

    public final void onEnabledTrustAgentsChanged(int i) {
    }

    public final void onIsActiveUnlockRunningChanged(boolean z, int i) {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, new ActiveUnlockModel(z, i), TrustRepositoryLogger.TAG, "onActiveUnlockRunningChanged");
    }

    public final void onTrustChanged(boolean z, boolean z2, int i, int i2, List list) {
        this.this$0.logger.onTrustChanged(z, z2, i, i2, list);
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, new TrustModel(z, i, new TrustGrantFlags(i2)), TrustRepositoryLogger.TAG, "onTrustChanged");
    }

    public final void onTrustError(CharSequence charSequence) {
    }

    public final void onTrustManagedChanged(boolean z, int i) {
        this.this$0.logger.onTrustManagedChanged(z, i);
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, new TrustManagedModel(i, z), TrustRepositoryLogger.TAG, "onTrustManagedChanged");
    }
}
