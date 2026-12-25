package io.grpc.internal;

import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import io.grpc.ConnectivityState;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ConnectivityStateManager {
    public ArrayList listeners;
    public volatile ConnectivityState state;

    public ConnectivityState getState() {
        ConnectivityState connectivityState = this.state;
        if (connectivityState != null) {
            return connectivityState;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Channel state API is not implemented");
        return null;
    }

    public final void gotoState(ConnectivityState connectivityState) {
        if (this.state == connectivityState || this.state == ConnectivityState.SHUTDOWN) {
            return;
        }
        this.state = connectivityState;
        if (this.listeners.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.listeners;
        this.listeners = new ArrayList();
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
    }
}
