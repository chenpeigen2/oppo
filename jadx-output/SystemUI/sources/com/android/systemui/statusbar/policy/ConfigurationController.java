package com.android.systemui.statusbar.policy;

import android.content.res.Configuration;
import com.android.systemui.statusbar.phone.ConfigurationForwarder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ConfigurationController extends CallbackController, ConfigurationForwarder {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface ConfigurationListener {
        default void onConfigChanged(Configuration configuration) {
        }

        default void onDensityOrFontScaleChanged() {
        }

        default void onFontChanged(Configuration configuration) {
        }

        default void onFontWeightChanged() {
        }

        default void onLayoutDirectionChanged(boolean z) {
        }

        default void onLocaleListChanged() {
        }

        default void onMaxBoundsChanged() {
        }

        default void onMovedToDisplay(int i, Configuration configuration) {
        }

        default void onOrientationChanged(int i) {
        }

        default void onOverlayChanged() {
        }

        default void onSmallestScreenWidthChanged() {
        }

        default void onThemeChanged() {
        }

        default void onUiModeChanged() {
        }
    }

    /* synthetic */ void dispatchOnMovedToDisplay(int i, Configuration configuration);

    String getNightModeName();

    boolean isLayoutRtl();

    void notifyThemeChanged();

    /* synthetic */ void onConfigurationChanged(Configuration configuration);
}
