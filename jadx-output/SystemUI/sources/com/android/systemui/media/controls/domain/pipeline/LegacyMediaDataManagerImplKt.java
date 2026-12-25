package com.android.systemui.media.controls.domain.pipeline;

import android.service.notification.StatusBarNotification;
import com.android.internal.logging.InstanceId;
import com.android.systemui.media.controls.shared.model.MediaData;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class LegacyMediaDataManagerImplKt {
    private static final MediaData LOADING = new MediaData(-1, false, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null, "INVALID", null, null, null, true, null, 0, null, false, null, false, 0, 0, InstanceId.fakeInstanceId(-1), -1, false, null, null, 1946042880);
    public static final String METADATA_EXTRA_KEY_TRACK_ARTWORK_COLOR = "com.spotify.music.extra.EXTRA_EXTRACTED_COLOR_DARK_HIGH_CONTRAST_BACKGROUND_BASE";
    private static final String TAG = "MediaDataManager";

    public static final MediaData getLOADING() {
        return LOADING;
    }

    public static final boolean isMediaNotification(StatusBarNotification statusBarNotification) {
        return statusBarNotification.getNotification().isMediaNotification();
    }
}
