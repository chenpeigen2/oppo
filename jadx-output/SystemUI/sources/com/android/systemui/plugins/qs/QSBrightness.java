package com.android.systemui.plugins.qs;

import com.android.systemui.plugins.annotations.ProvidesInterface;
import com.android.systemui.plugins.qs.QSSpecialModeUpdateMonitor;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProvidesInterface(version = 1)
/* loaded from: classes2.dex */
public interface QSBrightness {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int VERSION = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int VERSION = 1;

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
        @Deprecated
        public static void doDestroy(QSBrightness qSBrightness) {
            QSBrightness.super.doDestroy();
        }

        @Deprecated
        public static void doInit(QSBrightness qSBrightness) {
            QSBrightness.super.doInit();
        }

        @Deprecated
        public static void setListening(QSBrightness qSBrightness, boolean z) {
            QSBrightness.super.setListening(z);
        }

        @Deprecated
        public static void setShowMirrorListener(QSBrightness qSBrightness, ShowMirrorListener showMirrorListener) {
            QSBrightness.super.setShowMirrorListener(showMirrorListener);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface ShowMirrorListener {
        void onShowMirror(int i, boolean z, Function0 function0);
    }

    void checkRestrictionAndSetEnabled();

    default void doDestroy() {
    }

    default void doInit() {
    }

    void onQsPanelAttached();

    void onQsPanelDetached();

    void refreshEnableState();

    void registerBrightnessObserver();

    void registerCallbacks();

    void setIsEditable(boolean z);

    default void setListening(boolean z) {
    }

    default void setShowMirrorListener(ShowMirrorListener showMirrorListener) {
    }

    void unregisterBrightnessObserver();

    void unregisterCallbacks();

    void updateColor(QSSpecialModeUpdateMonitor.ColorType colorType);

    void updateSliderColor(boolean z);
}
