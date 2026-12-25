package com.android.systemui.notetask.quickaffordance;

import android.app.role.OnRoleHoldersChangedListener;
import android.os.UserHandle;
import kotlin.Unit;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$callback$1 implements OnRoleHoldersChangedListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    public final void onRoleHoldersChanged(String str, UserHandle userHandle) {
        if (str.hashCode() == 723656309 && str.equals("android.app.role.NOTES")) {
            ChannelsKt.trySendBlocking(this.$$this$callbackFlow, Unit.INSTANCE);
        }
    }
}
