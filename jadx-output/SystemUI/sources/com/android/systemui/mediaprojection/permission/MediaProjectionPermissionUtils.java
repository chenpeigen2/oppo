package com.android.systemui.mediaprojection.permission;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.media.projection.MediaProjectionConfig;
import android.view.Display;
import com.android.systemui.R;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaProjectionPermissionUtils {
    public static final MediaProjectionPermissionUtils INSTANCE = new MediaProjectionPermissionUtils();
    private static final int[] RECORDABLE_DISPLAY_TYPES = {4, 2, 1, 3};

    public final List<Display> filterProjectableConnectedDisplays(Iterable<Display> iterable) {
        FeatureOption.INSTANCE.getClass();
        boolean z = FeatureOption.isFoldDevice() && FeatureOption.isFoldRemapDisabled();
        ArrayList arrayList = new ArrayList();
        for (Display display : iterable) {
            Display display2 = display;
            if (display2.getDisplayId() != 0 && ArraysKt___ArraysKt.contains(RECORDABLE_DISPLAY_TYPES, display2.getType()) && (!z || display2.getType() != 1)) {
                arrayList.add(display);
            }
        }
        return arrayList;
    }

    public final List<Display> getConnectedDisplays(DisplayManager displayManager) {
        return displayManager == null ? CollectionsKt__CollectionsKt.emptyList() : filterProjectableConnectedDisplays(ArraysKt___ArraysKt.asIterable(displayManager.getDisplays()));
    }

    public final String getSingleAppDisabledText(Context context, String str, MediaProjectionConfig mediaProjectionConfig, boolean z) {
        if (z || mediaProjectionConfig == null || mediaProjectionConfig.isSourceEnabled(8)) {
            return null;
        }
        return context.getString(R.string.media_projection_entry_app_permission_dialog_single_app_disabled, str);
    }
}
