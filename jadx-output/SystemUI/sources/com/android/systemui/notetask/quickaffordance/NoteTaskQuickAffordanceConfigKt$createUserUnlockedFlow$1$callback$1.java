package com.android.systemui.notetask.quickaffordance;

import android.os.UserManager;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NoteTaskQuickAffordanceConfigKt$createUserUnlockedFlow$1$callback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ UserManager $this_createUserUnlockedFlow;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserUnlocked() {
        ChannelsKt.trySendBlocking(this.$$this$callbackFlow, Boolean.valueOf(this.$this_createUserUnlockedFlow.isUserUnlocked()));
    }
}
