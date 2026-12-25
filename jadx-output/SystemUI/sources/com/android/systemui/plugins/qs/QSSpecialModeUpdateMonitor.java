package com.android.systemui.plugins.qs;

import android.content.Context;
import android.content.res.Configuration;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProvidesInterface(version = 1)
/* loaded from: classes3.dex */
public interface QSSpecialModeUpdateMonitor {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int VERSION = 1;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ColorType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ColorType[] $VALUES;
        public static final ColorType UI_MODE = new ColorType("UI_MODE", 0);
        public static final ColorType COLOR_STATE = new ColorType("COLOR_STATE", 1);

        private static final /* synthetic */ ColorType[] $values() {
            return new ColorType[]{UI_MODE, COLOR_STATE};
        }

        static {
            ColorType[] colorTypeArr$values = $values();
            $VALUES = colorTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(colorTypeArr$values);
        }

        private ColorType(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static ColorType valueOf(String str) {
            return (ColorType) Enum.valueOf(ColorType.class, str);
        }

        public static ColorType[] values() {
            return (ColorType[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int VERSION = 1;

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public interface IQSSpecialModeChangeListener {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class DefaultImpls {
            @Deprecated
            public static void onConfigChanged(IQSSpecialModeChangeListener iQSSpecialModeChangeListener, Configuration configuration) {
                IQSSpecialModeChangeListener.super.onConfigChanged(configuration);
            }

            @Deprecated
            public static void onDensityOrFontScaleChanged(IQSSpecialModeChangeListener iQSSpecialModeChangeListener) {
                IQSSpecialModeChangeListener.super.onDensityOrFontScaleChanged();
            }

            @Deprecated
            public static void onDisplayRotationChanged(IQSSpecialModeChangeListener iQSSpecialModeChangeListener, int i) {
                IQSSpecialModeChangeListener.super.onDisplayRotationChanged(i);
            }

            @Deprecated
            public static void onFontChanged(IQSSpecialModeChangeListener iQSSpecialModeChangeListener, boolean z) {
                IQSSpecialModeChangeListener.super.onFontChanged(z);
            }

            @Deprecated
            public static void onGestureModeChange(IQSSpecialModeChangeListener iQSSpecialModeChangeListener) {
                IQSSpecialModeChangeListener.super.onGestureModeChange();
            }

            @Deprecated
            public static void onKeyguardShowingChanged(IQSSpecialModeChangeListener iQSSpecialModeChangeListener) {
                IQSSpecialModeChangeListener.super.onKeyguardShowingChanged();
            }

            @Deprecated
            public static void onLayoutDirectionChanged(IQSSpecialModeChangeListener iQSSpecialModeChangeListener, boolean z) {
                IQSSpecialModeChangeListener.super.onLayoutDirectionChanged(z);
            }

            @Deprecated
            public static void onLocaleListChanged(IQSSpecialModeChangeListener iQSSpecialModeChangeListener) {
                IQSSpecialModeChangeListener.super.onLocaleListChanged();
            }

            @Deprecated
            public static void onOverlayChanged(IQSSpecialModeChangeListener iQSSpecialModeChangeListener) {
                IQSSpecialModeChangeListener.super.onOverlayChanged();
            }

            @Deprecated
            public static void onQSColorStateChanged(IQSSpecialModeChangeListener iQSSpecialModeChangeListener) {
                IQSSpecialModeChangeListener.super.onQSColorStateChanged();
            }

            @Deprecated
            public static void onSuperPowerSaveModeChanged(IQSSpecialModeChangeListener iQSSpecialModeChangeListener) {
                IQSSpecialModeChangeListener.super.onSuperPowerSaveModeChanged();
            }

            @Deprecated
            public static void onUiModeChanged(IQSSpecialModeChangeListener iQSSpecialModeChangeListener) {
                IQSSpecialModeChangeListener.super.onUiModeChanged();
            }

            @Deprecated
            public static void onUserChanged(IQSSpecialModeChangeListener iQSSpecialModeChangeListener, int i, Context context) {
                IQSSpecialModeChangeListener.super.onUserChanged(i, context);
            }
        }

        default void onConfigChanged(Configuration configuration) {
        }

        default void onDensityOrFontScaleChanged() {
        }

        default void onDisplayRotationChanged(int i) {
        }

        default void onFontChanged(boolean z) {
        }

        default void onGestureModeChange() {
        }

        default void onKeyguardShowingChanged() {
        }

        default void onLayoutDirectionChanged(boolean z) {
        }

        default void onLocaleListChanged() {
        }

        default void onOverlayChanged() {
        }

        default void onQSColorStateChanged() {
        }

        default void onSuperPowerSaveModeChanged() {
        }

        default void onUiModeChanged() {
        }

        default void onUserChanged(int i, Context context) {
        }
    }

    void addListener(IQSSpecialModeChangeListener iQSSpecialModeChangeListener);

    void destroy();

    int getActiveColor();

    Context getUserContext();

    Context getWindowContext();

    boolean isApplyDynamicFontVariationConfig();

    boolean isApplyFlipFontConfig();

    boolean isGestureNavigation();

    boolean isKeyguardShowing();

    boolean isSideGestureBarHide();

    boolean isSuperPowerSaveMode();

    boolean isTaskbarVisible();

    void removeListener(IQSSpecialModeChangeListener iQSSpecialModeChangeListener);
}
