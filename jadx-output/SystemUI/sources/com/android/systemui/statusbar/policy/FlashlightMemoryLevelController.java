package com.android.systemui.statusbar.policy;

import android.content.SharedPreferences;
import android.util.Log;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserFileManager;
import com.android.systemui.settings.UserTracker;
import com.oplusos.systemui.common.flashlight.OplusFlashLightLevelHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FlashlightMemoryLevelController {
    public static final Companion Companion = new Companion();
    private static final String PREF_MEMORY_FLASHLIGHT_HORIZONTAL = "key_memory_flashlight_horizontal";
    private static final String PREF_MEMORY_FLASHLIGHT_LEVEL = "key_memory_flashlight_level";
    private static final String PREF_MEMORY_FLASHLIGHT_LEVEL_FILE_NAME = "memory_flashlight_level";
    private static final String PREF_MEMORY_FLASHLIGHT_VERTICAL = "key_memory_flashlight_vertical";
    private static final String TAG = "FlashlightMemoryLevelController";
    private final UserFileManager mUserFileManager;
    private final UserTracker mUserTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public FlashlightMemoryLevelController(UserTracker userTracker, UserFileManager userFileManager) {
        this.mUserTracker = userTracker;
        this.mUserFileManager = userFileManager;
    }

    private final SharedPreferences getSharedPreferencesForUser() {
        return this.mUserFileManager.getSharedPreferences(PREF_MEMORY_FLASHLIGHT_LEVEL_FILE_NAME, 0, this.mUserTracker.getUserId());
    }

    public final void addUserChangedCallback(Executor executor, UserTracker.Callback callback) {
        this.mUserTracker.addCallback(callback, executor);
    }

    public final int queryMemoryFlashlightLevel() {
        int i = getSharedPreferencesForUser().getInt(PREF_MEMORY_FLASHLIGHT_LEVEL, OplusFlashLightLevelHelper.getDefaultLightLevel());
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "queryMemoryFlashlightLevel memoryLevel=", "FlashlightMemoryLevelController-->", "SystemUi--QuickSettings");
        }
        return i;
    }

    public final Pair<Float, Float> queryMemoryFlashlightSwipeProgress() {
        SharedPreferences sharedPreferencesForUser = getSharedPreferencesForUser();
        float fCoerceIn = RangesKt___RangesKt.coerceIn(sharedPreferencesForUser.getFloat(PREF_MEMORY_FLASHLIGHT_HORIZONTAL, 1.0f), 0.0f, 1.0f);
        float fCoerceIn2 = RangesKt___RangesKt.coerceIn(sharedPreferencesForUser.getFloat(PREF_MEMORY_FLASHLIGHT_VERTICAL, 0.5f), 0.0f, 1.0f);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("queryMemoryFlashlightSwipeProgress horizontal=", fCoerceIn, " vertical=", fCoerceIn2, "FlashlightMemoryLevelController-->"));
        }
        return TuplesKt.to(Float.valueOf(fCoerceIn), Float.valueOf(fCoerceIn2));
    }

    public final void saveMemoryFlashlightLevel(int i) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "saveMemoryFlashlightLevel level=", "FlashlightMemoryLevelController-->", "SystemUi--QuickSettings");
        }
        SharedPreferences.Editor editorEdit = getSharedPreferencesForUser().edit();
        editorEdit.putInt(PREF_MEMORY_FLASHLIGHT_LEVEL, i);
        editorEdit.apply();
    }

    public final void saveMemoryFlashlightSwipeProgress(float f, float f2) {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        float fCoerceIn2 = RangesKt___RangesKt.coerceIn(f2, 0.0f, 1.0f);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("saveMemoryFlashlightSwipeProgress horizontal=", fCoerceIn, " vertical=", fCoerceIn2, "FlashlightMemoryLevelController-->"));
        }
        SharedPreferences.Editor editorEdit = getSharedPreferencesForUser().edit();
        editorEdit.putFloat(PREF_MEMORY_FLASHLIGHT_HORIZONTAL, fCoerceIn);
        editorEdit.putFloat(PREF_MEMORY_FLASHLIGHT_VERTICAL, fCoerceIn2);
        editorEdit.apply();
    }
}
