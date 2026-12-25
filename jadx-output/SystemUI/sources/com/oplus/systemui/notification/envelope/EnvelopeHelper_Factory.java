package com.oplus.systemui.notification.envelope;

import android.content.Context;
import com.android.systemui.broadcast.BroadcastDispatcher;
import dagger.Lazy;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class EnvelopeHelper_Factory implements Factory {
    public static EnvelopeHelper newInstance(Context context, BroadcastDispatcher broadcastDispatcher, Lazy lazy) {
        return new EnvelopeHelper(context, broadcastDispatcher, lazy);
    }
}
