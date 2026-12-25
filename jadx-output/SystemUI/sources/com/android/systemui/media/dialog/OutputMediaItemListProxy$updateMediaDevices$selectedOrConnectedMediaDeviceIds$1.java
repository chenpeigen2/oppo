package com.android.systemui.media.dialog;

import com.android.settingslib.media.MediaDevice;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OutputMediaItemListProxy$updateMediaDevices$selectedOrConnectedMediaDeviceIds$1 implements Predicate {
    public static final OutputMediaItemListProxy$updateMediaDevices$selectedOrConnectedMediaDeviceIds$1 INSTANCE = new OutputMediaItemListProxy$updateMediaDevices$selectedOrConnectedMediaDeviceIds$1();

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return ((MediaDevice) obj).isSelected();
    }
}
