package com.android.systemui.screencapture.record.camera.shared.model;

import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModelKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CameraState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CameraState[] $VALUES;
    public static final CameraState Started;
    public static final CameraState Starting;
    public static final CameraState Unavailable;

    static {
        CameraState cameraState = new CameraState("Starting", 0);
        Starting = cameraState;
        CameraState cameraState2 = new CameraState("Started", 1);
        Started = cameraState2;
        CameraState cameraState3 = new CameraState("Stopping", 2);
        CameraState cameraState4 = new CameraState("Stopped", 3);
        CameraState cameraState5 = new CameraState(WifiNetworkModelKt.TYPE_UNAVAILABLE, 4);
        Unavailable = cameraState5;
        CameraState[] cameraStateArr = {cameraState, cameraState2, cameraState3, cameraState4, cameraState5};
        $VALUES = cameraStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cameraStateArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static CameraState valueOf(String str) {
        return (CameraState) Enum.valueOf(CameraState.class, str);
    }

    public static CameraState[] values() {
        return (CameraState[]) $VALUES.clone();
    }
}
