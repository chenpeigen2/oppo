package com.oplus.pantanal.seedling.unlock;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.util.Logger;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class UserUnlockManager$userUnlockReceiver$1 extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.INSTANCE.i("UserUnlockManager", KeyguardLogger$$ExternalSyntheticOutline0.m("onReceive observers count:", UserUnlockManager.INSTANCE.getObservers().size(), ",action:", intent.getAction()));
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new UserUnlockManager$userUnlockReceiver$1$onReceive$1(context, null), 3);
    }
}
