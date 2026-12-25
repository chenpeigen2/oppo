package androidx.media3.session;

import android.os.Bundle;
import androidx.media3.common.util.Util;
import com.google.common.base.Preconditions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ConnectionRequest {
    public static final String FIELD_CONNECTION_HINTS;
    public static final String FIELD_CONTROLLER_INTERFACE_VERSION;
    public static final String FIELD_LIBRARY_VERSION;
    public static final String FIELD_MAX_COMMANDS_FOR_MEDIA_ITEM;
    public static final String FIELD_PACKAGE_NAME;
    public static final String FIELD_PID;
    public final Bundle connectionHints;
    public final int controllerInterfaceVersion;
    public final int libraryVersion;
    public final int maxCommandsForMediaItems;
    public final String packageName;
    public final int pid;

    static {
        String str = Util.DEVICE_DEBUG_INFO;
        FIELD_LIBRARY_VERSION = Integer.toString(0, 36);
        FIELD_PACKAGE_NAME = Integer.toString(1, 36);
        FIELD_PID = Integer.toString(2, 36);
        FIELD_CONNECTION_HINTS = Integer.toString(3, 36);
        FIELD_CONTROLLER_INTERFACE_VERSION = Integer.toString(4, 36);
        FIELD_MAX_COMMANDS_FOR_MEDIA_ITEM = Integer.toString(5, 36);
    }

    public ConnectionRequest(int i, int i2, Bundle bundle, String str) {
        Bundle bundle2 = new Bundle(bundle);
        this.libraryVersion = 1009003300;
        this.controllerInterfaceVersion = 8;
        this.packageName = str;
        this.pid = i;
        this.connectionHints = bundle2;
        this.maxCommandsForMediaItems = i2;
    }

    public static void fromBundle(Bundle bundle) {
        bundle.getInt(FIELD_LIBRARY_VERSION, 0);
        bundle.getInt(FIELD_CONTROLLER_INTERFACE_VERSION, 0);
        bundle.getString(FIELD_PACKAGE_NAME).getClass();
        String str = FIELD_PID;
        Preconditions.checkArgument(bundle.containsKey(str));
        bundle.getInt(str);
        Bundle bundle2 = bundle.getBundle(FIELD_CONNECTION_HINTS);
        bundle.getInt(FIELD_MAX_COMMANDS_FOR_MEDIA_ITEM, 0);
        if (bundle2 == null) {
            Bundle bundle3 = Bundle.EMPTY;
        }
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(FIELD_LIBRARY_VERSION, this.libraryVersion);
        bundle.putString(FIELD_PACKAGE_NAME, this.packageName);
        bundle.putInt(FIELD_PID, this.pid);
        bundle.putBundle(FIELD_CONNECTION_HINTS, this.connectionHints);
        bundle.putInt(FIELD_CONTROLLER_INTERFACE_VERSION, this.controllerInterfaceVersion);
        bundle.putInt(FIELD_MAX_COMMANDS_FOR_MEDIA_ITEM, this.maxCommandsForMediaItems);
        return bundle;
    }
}
