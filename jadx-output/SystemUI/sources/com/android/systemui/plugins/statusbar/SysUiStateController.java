package com.android.systemui.plugins.statusbar;

import android.view.View;
import com.android.systemui.plugins.annotations.DependsOn;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProvidesInterface(version = 1)
@DependsOn(target = ISysUiStateListener.class)
/* loaded from: classes3.dex */
public interface SysUiStateController {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int VERSION = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int VERSION = 1;

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @ProvidesInterface(version = 1)
    /* loaded from: classes.dex */
    public interface ISysUiStateListener {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class DefaultImpls {
            @Deprecated
            public static void onBrickModeChanged(ISysUiStateListener iSysUiStateListener, boolean z) {
                ISysUiStateListener.super.onBrickModeChanged(z);
            }

            @Deprecated
            public static void onChildrenModeChanged(ISysUiStateListener iSysUiStateListener, boolean z) {
                ISysUiStateListener.super.onChildrenModeChanged(z);
            }

            @Deprecated
            public static void onDeepBrickModeChanged(ISysUiStateListener iSysUiStateListener, boolean z) {
                ISysUiStateListener.super.onDeepBrickModeChanged(z);
            }

            @Deprecated
            public static void onExpandFractionNoAnimAfter(ISysUiStateListener iSysUiStateListener) {
                ISysUiStateListener.super.onExpandFractionNoAnimAfter();
            }

            @Deprecated
            public static void onExpandFractionNoAnimBefore(ISysUiStateListener iSysUiStateListener) {
                ISysUiStateListener.super.onExpandFractionNoAnimBefore();
            }

            @Deprecated
            public static void onFullscreenStateChanged(ISysUiStateListener iSysUiStateListener, boolean z) {
                ISysUiStateListener.super.onFullscreenStateChanged(z);
            }

            @Deprecated
            public static void onGameModeChanged(ISysUiStateListener iSysUiStateListener, boolean z) {
                ISysUiStateListener.super.onGameModeChanged(z);
            }

            @Deprecated
            public static void onLightBrickModeChanged(ISysUiStateListener iSysUiStateListener, boolean z) {
                ISysUiStateListener.super.onLightBrickModeChanged(z);
            }

            @Deprecated
            public static void onOneHandedModeChanged(ISysUiStateListener iSysUiStateListener, boolean z) {
                ISysUiStateListener.super.onOneHandedModeChanged(z);
            }

            @Deprecated
            public static void onPanelExpandFractionChange(ISysUiStateListener iSysUiStateListener, float f, int i) {
                ISysUiStateListener.super.onPanelExpandFractionChange(f, i);
            }

            @Deprecated
            public static void onPanelExpandedChanged(ISysUiStateListener iSysUiStateListener, boolean z, View view) {
                ISysUiStateListener.super.onPanelExpandedChanged(z, view);
            }

            @Deprecated
            public static void onQSExpandedChanged(ISysUiStateListener iSysUiStateListener, boolean z) {
                ISysUiStateListener.super.onQSExpandedChanged(z);
            }

            @Deprecated
            public static void onSimpleModeChanged(ISysUiStateListener iSysUiStateListener, boolean z) {
                ISysUiStateListener.super.onSimpleModeChanged(z);
            }

            @Deprecated
            public static void onStatusBarStateChanged(ISysUiStateListener iSysUiStateListener, int i) {
                ISysUiStateListener.super.onStatusBarStateChanged(i);
            }

            @Deprecated
            public static void onSuperPowerModeChanged(ISysUiStateListener iSysUiStateListener, boolean z) {
                ISysUiStateListener.super.onSuperPowerModeChanged(z);
            }
        }

        static /* synthetic */ void onPanelExpandedChanged$default(ISysUiStateListener iSysUiStateListener, boolean z, View view, int i, Object obj) {
            if (obj != null) {
                Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: onPanelExpandedChanged");
                return;
            }
            if ((i & 2) != 0) {
                view = null;
            }
            iSysUiStateListener.onPanelExpandedChanged(z, view);
        }

        default void onBrickModeChanged(boolean z) {
        }

        default void onChildrenModeChanged(boolean z) {
        }

        default void onDeepBrickModeChanged(boolean z) {
        }

        default void onExpandFractionNoAnimAfter() {
        }

        default void onExpandFractionNoAnimBefore() {
        }

        default void onFullscreenStateChanged(boolean z) {
        }

        default void onGameModeChanged(boolean z) {
        }

        default void onLightBrickModeChanged(boolean z) {
        }

        default void onOneHandedModeChanged(boolean z) {
        }

        default void onPanelExpandFractionChange(float f, int i) {
        }

        default void onPanelExpandedChanged(boolean z, View view) {
        }

        default void onQSExpandedChanged(boolean z) {
        }

        default void onSimpleModeChanged(boolean z) {
        }

        default void onStatusBarStateChanged(int i) {
        }

        default void onSuperPowerModeChanged(boolean z) {
        }
    }

    void addListener(ISysUiStateListener iSysUiStateListener);

    boolean getQsExpanded();

    int getStatusBarState();

    boolean isBrickMode();

    boolean isChildrenMode();

    boolean isDeepBrickMode();

    boolean isFullscreen();

    boolean isGameMode();

    boolean isLightBrickMode();

    boolean isOneHandedMode();

    boolean isSimpleMode();

    boolean isSuperPowerMode();

    void removeListener(ISysUiStateListener iSysUiStateListener);

    void setBrickMode(boolean z);

    void setChildrenMode(boolean z);

    void setDeepBrickMode(boolean z);

    void setFullscreen(boolean z);

    void setGameMode(boolean z);

    void setLightBrickMode(boolean z);

    void setOneHandedMode(boolean z);

    void setQsExpanded(boolean z);

    void setSimpleMode(boolean z);

    void setSuperPowerMode(boolean z);
}
