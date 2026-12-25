package com.android.systemui.media.dialog;

import com.android.systemui.media.dialog.MediaItem;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OutputMediaItemListProxy$removeMutingExpectedDevicesFromList$1 implements Predicate {
    public static final OutputMediaItemListProxy$removeMutingExpectedDevicesFromList$1 INSTANCE = new OutputMediaItemListProxy$removeMutingExpectedDevicesFromList$1();

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        MediaItem mediaItem = (MediaItem) obj;
        return (mediaItem instanceof MediaItem.DeviceMediaItem) && ((MediaItem.DeviceMediaItem) mediaItem).getMediaDevice().isMutingExpectedDevice();
    }
}
