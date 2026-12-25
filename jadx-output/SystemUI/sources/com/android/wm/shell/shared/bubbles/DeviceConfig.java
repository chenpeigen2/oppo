package com.android.wm.shell.shared.bubbles;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.graphics.Rect;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.window.embedding.EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DeviceConfig {
    public static final Companion Companion = new Companion(null);
    private static final int LARGE_SCREEN_MIN_EDGE_DP = 600;
    private final Insets insets;
    private final boolean isLandscape;
    private final boolean isLargeScreen;
    private final boolean isRtl;
    private final boolean isSmallTablet;
    private final Rect windowBounds;

    public DeviceConfig(boolean z, boolean z2, boolean z3, boolean z4, Rect rect, Insets insets) {
        this.isLargeScreen = z;
        this.isSmallTablet = z2;
        this.isLandscape = z3;
        this.isRtl = z4;
        this.windowBounds = rect;
        this.insets = insets;
    }

    public static /* synthetic */ DeviceConfig copy$default(DeviceConfig deviceConfig, boolean z, boolean z2, boolean z3, boolean z4, Rect rect, Insets insets, int i, Object obj) {
        if ((i & 1) != 0) {
            z = deviceConfig.isLargeScreen;
        }
        if ((i & 2) != 0) {
            z2 = deviceConfig.isSmallTablet;
        }
        if ((i & 4) != 0) {
            z3 = deviceConfig.isLandscape;
        }
        if ((i & 8) != 0) {
            z4 = deviceConfig.isRtl;
        }
        if ((i & 16) != 0) {
            rect = deviceConfig.windowBounds;
        }
        if ((i & 32) != 0) {
            insets = deviceConfig.insets;
        }
        Rect rect2 = rect;
        Insets insets2 = insets;
        return deviceConfig.copy(z, z2, z3, z4, rect2, insets2);
    }

    public static final DeviceConfig create(Context context, Rect rect, Insets insets) {
        return Companion.create(context, rect, insets);
    }

    public static final boolean isSmallTablet(Context context) {
        return Companion.isSmallTablet(context);
    }

    public final boolean component1() {
        return this.isLargeScreen;
    }

    public final boolean component2() {
        return this.isSmallTablet;
    }

    public final boolean component3() {
        return this.isLandscape;
    }

    public final boolean component4() {
        return this.isRtl;
    }

    public final Rect component5() {
        return this.windowBounds;
    }

    public final Insets component6() {
        return this.insets;
    }

    public final DeviceConfig copy(boolean z, boolean z2, boolean z3, boolean z4, Rect rect, Insets insets) {
        return new DeviceConfig(z, z2, z3, z4, rect, insets);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceConfig)) {
            return false;
        }
        DeviceConfig deviceConfig = (DeviceConfig) obj;
        return this.isLargeScreen == deviceConfig.isLargeScreen && this.isSmallTablet == deviceConfig.isSmallTablet && this.isLandscape == deviceConfig.isLandscape && this.isRtl == deviceConfig.isRtl && Intrinsics.areEqual(this.windowBounds, deviceConfig.windowBounds) && Intrinsics.areEqual(this.insets, deviceConfig.insets);
    }

    public final Insets getInsets() {
        return this.insets;
    }

    public final Rect getWindowBounds() {
        return this.windowBounds;
    }

    public int hashCode() {
        return this.insets.hashCode() + EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0.m(this.windowBounds, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isLargeScreen) * 31, 31, this.isSmallTablet), 31, this.isLandscape), 31, this.isRtl), 31);
    }

    public final boolean isLandscape() {
        return this.isLandscape;
    }

    public final boolean isLargeScreen() {
        return this.isLargeScreen;
    }

    public final boolean isRtl() {
        return this.isRtl;
    }

    public String toString() {
        boolean z = this.isLargeScreen;
        boolean z2 = this.isSmallTablet;
        boolean z3 = this.isLandscape;
        boolean z4 = this.isRtl;
        Rect rect = this.windowBounds;
        Insets insets = this.insets;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("DeviceConfig(isLargeScreen=", ", isSmallTablet=", ", isLandscape=", z, z2);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isRtl=", ", windowBounds=", sbM, z3, z4);
        sbM.append(rect);
        sbM.append(", insets=");
        sbM.append(insets);
        sbM.append(")");
        return sbM.toString();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean isLargeScreen(Configuration configuration) {
            return configuration.smallestScreenWidthDp >= 600;
        }

        public final DeviceConfig create(Context context, Rect rect, Insets insets) {
            return new DeviceConfig(isLargeScreen(context.getResources().getConfiguration()), isSmallTablet(context), rect.width() > rect.height(), ListPopupWindow$$ExternalSyntheticOutline0.m(context) == 1, rect, insets);
        }

        public final boolean isSmallTablet(Context context) {
            Configuration configuration = context.getResources().getConfiguration();
            return isLargeScreen(configuration) && Math.max(configuration.screenWidthDp, configuration.screenHeightDp) < 960;
        }

        private Companion() {
        }

        public final DeviceConfig create(Context context, WindowManager windowManager) {
            WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
            return create(context, currentWindowMetrics.getBounds(), currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.statusBars() | WindowInsets.Type.displayCutout()));
        }
    }

    public static final DeviceConfig create(Context context, WindowManager windowManager) {
        return Companion.create(context, windowManager);
    }

    public final boolean isSmallTablet() {
        return this.isSmallTablet;
    }
}
