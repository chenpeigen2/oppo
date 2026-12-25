package com.android.systemui.statusbar.policy;

import com.android.systemui.Dumpable;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface CastController extends CallbackController, Dumpable {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
        void onCastDevicesChanged();
    }

    List<CastDevice> getCastDevices();

    default boolean getIsOplusSystemTvCast() {
        return false;
    }

    void setCurrentUserId(int i);

    void setDiscovering(boolean z);
}
