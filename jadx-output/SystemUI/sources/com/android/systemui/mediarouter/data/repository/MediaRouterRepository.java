package com.android.systemui.mediarouter.data.repository;

import android.media.projection.StopReason;
import com.android.systemui.statusbar.policy.CastDevice;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface MediaRouterRepository {
    StateFlow getCastDevices();

    StateFlow isOplusSystemCastTv();

    void stopCasting(CastDevice castDevice, String str, @StopReason int i);
}
