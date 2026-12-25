package androidx.media3.session;

import androidx.collection.ArrayMap;
import androidx.datastore.preferences.protobuf.ExtensionSchemaLite$$ExternalSyntheticThrowCCEIfNotNull0;
import androidx.media3.common.Player;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ConnectedControllersManager {
    public ArrayMap controllerInfoMap;
    public ArrayMap controllerRecords;
    public Object lock;
    public WeakReference sessionImpl;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class ConnectedControllerRecord {
        public Player.Commands commandQueuePlayerCommands;
    }

    public ImmutableList<MediaSession$ControllerInfo> getConnectedControllers() {
        ImmutableList<MediaSession$ControllerInfo> immutableListCopyOf;
        synchronized (this.lock) {
            immutableListCopyOf = ImmutableList.copyOf(this.controllerInfoMap.values());
        }
        return immutableListCopyOf;
    }

    public final void getController(Object obj) {
        synchronized (this.lock) {
            ExtensionSchemaLite$$ExternalSyntheticThrowCCEIfNotNull0.m(this.controllerInfoMap.get(obj));
        }
    }
}
