package com.android.wm.shell.compatui.letterbox;

import com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEvent;
import com.android.wm.shell.dagger.WMSingleton;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes4.dex */
public final class LetterboxControllerStrategy {
    private volatile LetterboxMode currentMode = LetterboxMode.SINGLE_SURFACE;
    private final LetterboxConfiguration letterboxConfiguration;
    private volatile boolean supportsInputSurface;
    private volatile boolean supportsShellRoundedCorners;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LetterboxMode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ LetterboxMode[] $VALUES;
        public static final LetterboxMode SINGLE_SURFACE = new LetterboxMode("SINGLE_SURFACE", 0);
        public static final LetterboxMode MULTIPLE_SURFACES = new LetterboxMode("MULTIPLE_SURFACES", 1);

        private static final /* synthetic */ LetterboxMode[] $values() {
            return new LetterboxMode[]{SINGLE_SURFACE, MULTIPLE_SURFACES};
        }

        static {
            LetterboxMode[] letterboxModeArr$values = $values();
            $VALUES = letterboxModeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(letterboxModeArr$values);
        }

        private LetterboxMode(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static LetterboxMode valueOf(String str) {
            return (LetterboxMode) Enum.valueOf(LetterboxMode.class, str);
        }

        public static LetterboxMode[] values() {
            return (LetterboxMode[]) $VALUES.clone();
        }
    }

    public LetterboxControllerStrategy(LetterboxConfiguration letterboxConfiguration) {
        this.letterboxConfiguration = letterboxConfiguration;
    }

    public final void configureLetterboxMode(LetterboxLifecycleEvent letterboxLifecycleEvent) {
        this.currentMode = letterboxLifecycleEvent.isBubble() ? LetterboxMode.SINGLE_SURFACE : letterboxLifecycleEvent.isTranslucent() ? LetterboxMode.MULTIPLE_SURFACES : this.letterboxConfiguration.isLetterboxActivityCornersRounded() ? LetterboxMode.SINGLE_SURFACE : LetterboxMode.SINGLE_SURFACE;
        this.supportsInputSurface = letterboxLifecycleEvent.getSupportsInput();
        this.supportsShellRoundedCorners = letterboxLifecycleEvent.isTranslucent() && !letterboxLifecycleEvent.getMainWindowHasRoundedCorners() && this.letterboxConfiguration.isLetterboxActivityCornersRounded();
    }

    public final LetterboxMode getLetterboxImplementationMode() {
        return this.currentMode;
    }

    public final boolean shouldSupportInputSurface() {
        return this.supportsInputSurface;
    }

    public final boolean shouldSupportShellRoundedCorners() {
        return this.supportsShellRoundedCorners;
    }
}
