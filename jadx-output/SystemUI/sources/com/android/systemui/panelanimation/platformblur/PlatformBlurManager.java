package com.android.systemui.panelanimation.platformblur;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class PlatformBlurManager {
    public volatile boolean supportBlurRefresh;
    private final StateFlow useMotionBlur = StateFlowKt.MutableStateFlow(Boolean.FALSE);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class PlatformBlurMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PlatformBlurMode[] $VALUES;
        public static final PlatformBlurMode AUTO;
        public static final PlatformBlurMode MOTION;
        public static final PlatformBlurMode MOTION_120;
        public static final PlatformBlurMode MOTION_20;
        public static final PlatformBlurMode MOTION_60;
        public static final PlatformBlurMode STATIC;
        private final int blurFrequency;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class AUTO extends PlatformBlurMode {
            @Override // com.android.systemui.panelanimation.platformblur.PlatformBlurManager.PlatformBlurMode
            public int getBlurFrequency(PlatformBlurManager platformBlurManager) {
                return (platformBlurManager.getSupportBlurRefresh() ? PlatformBlurMode.MOTION : PlatformBlurMode.STATIC).getBlurFrequency(platformBlurManager);
            }
        }

        static {
            AUTO auto = new AUTO("AUTO", 0, Integer.MIN_VALUE);
            AUTO = auto;
            PlatformBlurMode platformBlurMode = new PlatformBlurMode("STATIC", 1, -1);
            STATIC = platformBlurMode;
            PlatformBlurMode platformBlurMode2 = new PlatformBlurMode("MOTION_20", 2, 6);
            MOTION_20 = platformBlurMode2;
            PlatformBlurMode platformBlurMode3 = new PlatformBlurMode("MOTION", 3, 4);
            MOTION = platformBlurMode3;
            PlatformBlurMode platformBlurMode4 = new PlatformBlurMode("MOTION_60", 4, 2);
            MOTION_60 = platformBlurMode4;
            PlatformBlurMode platformBlurMode5 = new PlatformBlurMode("MOTION_120", 5, 1);
            MOTION_120 = platformBlurMode5;
            PlatformBlurMode[] platformBlurModeArr = {auto, platformBlurMode, platformBlurMode2, platformBlurMode3, platformBlurMode4, platformBlurMode5};
            $VALUES = platformBlurModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(platformBlurModeArr);
        }

        public PlatformBlurMode(String str, int i, int i2) {
            this.blurFrequency = i2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static PlatformBlurMode valueOf(String str) {
            return (PlatformBlurMode) Enum.valueOf(PlatformBlurMode.class, str);
        }

        public static PlatformBlurMode[] values() {
            return (PlatformBlurMode[]) $VALUES.clone();
        }

        public int getBlurFrequency(PlatformBlurManager platformBlurManager) {
            return this.blurFrequency;
        }
    }

    public void ensureVolumeBlurResumed(String str) {
    }

    public void forceStopMotionBlurRefresh(boolean z) {
    }

    public final boolean getSupportBlurRefresh() {
        return this.supportBlurRefresh;
    }

    public StateFlow getUseMotionBlur() {
        return this.useMotionBlur;
    }

    public void handleTimeoutPauseBlur(boolean z) {
    }

    public void setPlatformBlurMode(PlatformBlurMode platformBlurMode) {
    }

    public final void setSupportBlurRefresh(boolean z) {
        this.supportBlurRefresh = z;
    }

    public void setVolumeBlurActive(boolean z) {
    }

    public void setVolumeSideIdleBlur(boolean z) {
    }

    public void updateMotionFrequency(boolean z) {
    }

    public void updatePlatformBlurForLargeScreen(boolean z, String str) {
    }

    public void updatePlatformBlurState(String str) {
    }
}
