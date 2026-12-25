package androidx.media3.common.util;

import android.os.Handler;
import android.os.Message;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ListenerSet$$ExternalSyntheticLambda0 implements Handler.Callback {
    public /* synthetic */ ListenerSet f$0;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        ListenerSet listenerSet = this.f$0;
        listenerSet.iterationFinishedEvent.getClass();
        Iterator it = listenerSet.listeners.iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
        return true;
    }
}
