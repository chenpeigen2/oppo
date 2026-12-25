package com.android.systemui.qs.pipeline.domain.autoaddable;

import android.content.Context;
import com.android.systemui.settings.UserTracker;
import java.util.List;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1$callback$1 implements UserTracker.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ int $userId;
    public /* synthetic */ WorkTileAutoAddable this$0;

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
        super.onBeforeUserSwitching(i, runnable);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onProfilesChanged(List list) {
        WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1.invokeSuspend$maybeSend(this.$$this$conflatedCallbackFlow, this.this$0, this.$userId, list);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onUserChanged(int i, Context context) {
        super.onUserChanged(i, context);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
        super.onUserChanging(i, context);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
        super.onUserChanging(i, context, runnable);
    }
}
