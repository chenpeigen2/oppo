package androidx.media3.session;

import android.os.Bundle;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableSet;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SessionCommands {
    public static final SessionCommands EMPTY;
    public static final String FIELD_SESSION_COMMANDS;
    public ImmutableSet commands;

    static {
        HashSet hashSet = new HashSet();
        SessionCommands sessionCommands = new SessionCommands();
        sessionCommands.commands = ImmutableSet.copyOf((Collection) hashSet);
        VarHandle.storeStoreFence();
        EMPTY = sessionCommands;
        String str = Util.DEVICE_DEBUG_INFO;
        FIELD_SESSION_COMMANDS = Integer.toString(0, 36);
    }

    public static SessionCommands fromBundle(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(FIELD_SESSION_COMMANDS);
        if (parcelableArrayList == null) {
            Log.w("SessionCommands", "Missing commands. Creating an empty SessionCommands");
            return EMPTY;
        }
        HashSet hashSet = new HashSet();
        for (int i = 0; i < parcelableArrayList.size(); i++) {
            hashSet.add(SessionCommand.fromBundle((Bundle) parcelableArrayList.get(i)));
        }
        SessionCommands sessionCommands = new SessionCommands();
        sessionCommands.commands = ImmutableSet.copyOf((Collection) hashSet);
        VarHandle.storeStoreFence();
        return sessionCommands;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SessionCommands) {
            return this.commands.equals(((SessionCommands) obj).commands);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.commands);
    }
}
