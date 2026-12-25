package com.android.systemui.broadcast;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.os.UserHandle;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ReceiverData {
    private final Executor executor;
    private final IntentFilter filter;
    private final String permission;
    private final BroadcastReceiver receiver;
    private final UserHandle user;

    public ReceiverData(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Executor executor, UserHandle userHandle, String str) {
        this.receiver = broadcastReceiver;
        this.filter = intentFilter;
        this.executor = executor;
        this.user = userHandle;
        this.permission = str;
    }

    public final BroadcastReceiver component1() {
        return this.receiver;
    }

    public final IntentFilter component2() {
        return this.filter;
    }

    public final Executor component3() {
        return this.executor;
    }

    public final UserHandle component4() {
        return this.user;
    }

    public final String component5() {
        return this.permission;
    }

    public final ReceiverData copy(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Executor executor, UserHandle userHandle, String str) {
        return new ReceiverData(broadcastReceiver, intentFilter, executor, userHandle, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReceiverData)) {
            return false;
        }
        ReceiverData receiverData = (ReceiverData) obj;
        return Intrinsics.areEqual(this.receiver, receiverData.receiver) && Intrinsics.areEqual(this.filter, receiverData.filter) && Intrinsics.areEqual(this.executor, receiverData.executor) && Intrinsics.areEqual(this.user, receiverData.user) && Intrinsics.areEqual(this.permission, receiverData.permission);
    }

    public final Executor getExecutor() {
        return this.executor;
    }

    public final IntentFilter getFilter() {
        return this.filter;
    }

    public final String getPermission() {
        return this.permission;
    }

    public final BroadcastReceiver getReceiver() {
        return this.receiver;
    }

    public final UserHandle getUser() {
        return this.user;
    }

    public final int hashCode() {
        int iHashCode = (this.user.hashCode() + ((this.executor.hashCode() + ((this.filter.hashCode() + (this.receiver.hashCode() * 31)) * 31)) * 31)) * 31;
        String str = this.permission;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        BroadcastReceiver broadcastReceiver = this.receiver;
        IntentFilter intentFilter = this.filter;
        Executor executor = this.executor;
        UserHandle userHandle = this.user;
        String str = this.permission;
        StringBuilder sb = new StringBuilder("ReceiverData(receiver=");
        sb.append(broadcastReceiver);
        sb.append(", filter=");
        sb.append(intentFilter);
        sb.append(", executor=");
        sb.append(executor);
        sb.append(", user=");
        sb.append(userHandle);
        sb.append(", permission=");
        return DebugInfo$$ExternalSyntheticOutline0.m(sb, str, ")");
    }
}
