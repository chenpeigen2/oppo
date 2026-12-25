package com.android.systemui.media.controls.util;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.UserHandle;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.media.InfoMediaManager;
import com.android.settingslib.media.LocalMediaManager;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LocalMediaManagerFactory {
    private final Context context;
    private final Lazy localBluetoothManager;

    public LocalMediaManagerFactory(Context context, Lazy lazy) {
        this.context = context;
        this.localBluetoothManager = lazy;
    }

    public final LocalMediaManager create(String str, MediaSession.Token token) {
        return new LocalMediaManager(this.context, (LocalBluetoothManager) this.localBluetoothManager.get(), InfoMediaManager.createInstance(this.context, str, null, (LocalBluetoothManager) this.localBluetoothManager.get(), token), str);
    }

    public final LocalMediaManager createForAppRouting(UserHandle userHandle, String str, MediaSession.Token token) {
        return new LocalMediaManager(this.context, (LocalBluetoothManager) this.localBluetoothManager.get(), InfoMediaManager.createInstance(this.context, str, userHandle, (LocalBluetoothManager) this.localBluetoothManager.get(), token), str);
    }
}
