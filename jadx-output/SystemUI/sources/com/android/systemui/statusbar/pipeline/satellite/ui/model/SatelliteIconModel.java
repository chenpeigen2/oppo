package com.android.systemui.statusbar.pipeline.satellite.ui.model;

import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.statusbar.pipeline.satellite.shared.model.SatelliteConnectionState;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SatelliteIconModel {
    public static final SatelliteIconModel INSTANCE = new SatelliteIconModel();

    public final Icon.Resource fromConnectionState(SatelliteConnectionState satelliteConnectionState, int i) {
        int iOrdinal = satelliteConnectionState.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return new Icon.Resource(R.drawable.ic_satellite_not_connected, new ContentDescription.Resource(R.string.accessibility_status_bar_satellite_available));
        }
        if (iOrdinal == 3) {
            return fromSignalStrength(i);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public final Icon.Resource fromSignalStrength(int i) {
        if (i == 0) {
            return new Icon.Resource(R.drawable.ic_satellite_connected_0, new ContentDescription.Resource(R.string.accessibility_status_bar_satellite_no_connection));
        }
        if (i == 1 || i == 2) {
            return new Icon.Resource(R.drawable.ic_satellite_connected_1, new ContentDescription.Resource(R.string.accessibility_status_bar_satellite_poor_connection));
        }
        if (i == 3 || i == 4) {
            return new Icon.Resource(R.drawable.ic_satellite_connected_2, new ContentDescription.Resource(R.string.accessibility_status_bar_satellite_good_connection));
        }
        return null;
    }
}
