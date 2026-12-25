package com.oplus.systemui.volume.manager;

import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.shade.PanelType;
import com.android.systemui.shade.ShadeExpansionStateManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VolumeManager {
    public static final Companion Companion = new Companion();
    public static final String INTERCEPT_VOLUME_GAME_ASSISTANT_TAG = "INTERCEPT_VOLUME_GAME_ASSISTANT";
    public static final String INTERCEPT_VOLUME_OUTPUT_TAG = "INTERCEPT_VOLUME_OUTPUT";
    public static final String INTERCEPT_VOLUME_QS_TAG = "INTERCEPT_VOLUME_QS";
    private static final String TAG = "VolumeManager";
    private final WeakHashMap<String, CallBack> callbacks = new WeakHashMap<>();
    private final ShadeExpansionStateManager mExpansionMgr;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface CallBack {
        boolean isAllowedVolumeShow();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public VolumeManager(ShadeExpansionStateManager shadeExpansionStateManager) {
        this.mExpansionMgr = shadeExpansionStateManager;
    }

    public final void addCallBack(String str, CallBack callBack) {
        this.callbacks.put(str, callBack);
    }

    public final boolean isShowVolumeSeekbar(boolean z) {
        boolean z2 = true;
        for (Map.Entry<String, CallBack> entry : this.callbacks.entrySet()) {
            String key = entry.getKey();
            CallBack value = entry.getValue();
            if (!Intrinsics.areEqual(key, INTERCEPT_VOLUME_QS_TAG) || value.isAllowedVolumeShow() || this.mExpansionMgr.isClosed(PanelType.SHADE_PANEL)) {
                if (!Intrinsics.areEqual(key, INTERCEPT_VOLUME_OUTPUT_TAG) || value.isAllowedVolumeShow()) {
                    if (Intrinsics.areEqual(key, INTERCEPT_VOLUME_GAME_ASSISTANT_TAG) && !z && !value.isAllowedVolumeShow()) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("not allow volume show by tag： ", key, "VolumeManager-->", "SystemUi--Volume");
                        }
                    }
                } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                    MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("not allow volume show by tag： ", key, "VolumeManager-->", "SystemUi--Volume");
                }
            } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("not allow volume show by tag： ", key, "VolumeManager-->", "SystemUi--Volume");
            }
            z2 = false;
        }
        return z2;
    }

    public final void removeCallBack(String str) {
        this.callbacks.remove(str);
    }
}
