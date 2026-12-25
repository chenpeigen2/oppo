package com.android.systemui.common.coroutine;

import android.util.Log;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.SendChannel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ChannelExt {
    public static final ChannelExt INSTANCE = new ChannelExt();

    public final <T> void trySendWithFailureLogging(SendChannel sendChannel, T t, String str, String str2) {
        Object objMo11133trySendJP2dKIU = sendChannel.mo11133trySendJP2dKIU(t);
        if (objMo11133trySendJP2dKIU instanceof ChannelResult.Failed) {
            Log.e(str, "Failed to send " + str2 + " - downstream canceled or failed.", ChannelResult.m11140exceptionOrNullimpl(objMo11133trySendJP2dKIU));
        }
    }
}
