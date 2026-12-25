package com.android.systemui.keyguard.data.repository;

import android.app.WallpaperColors;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Bundle;
import android.os.IBinder;
import android.view.ContextThemeWrapper;
import android.view.Display;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockAxisStyle;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockSettings;
import com.android.wm.shell.desktopmode.DesktopWallpaperActivity;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardPreviewRepository {
    private final KeyguardClockRepository clockRepository;
    private final Display display;
    public final int displayId;
    private final DisplayManager displayManager;
    private final IBinder hostToken;
    private final ClockSettings overrideClockSettings;
    private final Context previewContext;
    private final Bundle request;
    private final MutableStateFlow requestedClockSize;
    public final boolean shouldHideClock;
    public final boolean shouldHighlightSelectedAffordance;
    public final int targetHeight;
    public final int targetWidth;
    private final WallpaperColors wallpaperColors;

    public static Unit $r8$lambda$MfvMFPWZ9fzqIEgsoL5NMn18hts(KeyguardPreviewRepository keyguardPreviewRepository, ClockAxisStyle clockAxisStyle) {
        Bundle bundle = keyguardPreviewRepository.request.getBundle("clock_style");
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                str.getClass();
                clockAxisStyle.put(str, bundle.getFloat(str));
            }
        }
        return Unit.INSTANCE;
    }

    public KeyguardPreviewRepository(Context context, KeyguardClockRepository keyguardClockRepository, DisplayManager displayManager, Bundle bundle) {
        this.clockRepository = keyguardClockRepository;
        this.displayManager = displayManager;
        this.request = bundle;
        this.hostToken = bundle.getBinder("host_token");
        this.targetWidth = bundle.getInt("width");
        this.targetHeight = bundle.getInt("height");
        this.shouldHighlightSelectedAffordance = bundle.getBoolean("highlight_quick_affordances", false);
        int i = bundle.getInt(DesktopWallpaperActivity.WALLPAPER_TOUCH_EXTRA_DISPLAY_ID, 0);
        this.displayId = i;
        Display display = displayManager.getDisplay(i);
        this.display = display;
        this.previewContext = display != null ? new ContextThemeWrapper(context.createDisplayContext(display), context.getTheme()) : context;
        this.shouldHideClock = bundle.getBoolean("hide_clock", false);
        this.wallpaperColors = (WallpaperColors) bundle.getParcelable("wallpaper_colors");
        ClockSettings clockSettings = null;
        this.requestedClockSize = StateFlowKt.MutableStateFlow(null);
        String string = bundle.getString("clock_id");
        if (string != null) {
            KeyguardPreviewRepository$$ExternalSyntheticLambda0 keyguardPreviewRepository$$ExternalSyntheticLambda0 = new KeyguardPreviewRepository$$ExternalSyntheticLambda0();
            keyguardPreviewRepository$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            clockSettings = new ClockSettings(string, null, new ClockAxisStyle(keyguardPreviewRepository$$ExternalSyntheticLambda0), 2, null);
        }
        this.overrideClockSettings = clockSettings;
    }

    public final Display getDisplay() {
        return this.display;
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final IBinder getHostToken() {
        return this.hostToken;
    }

    public final ClockSettings getOverrideClockSettings() {
        return this.overrideClockSettings;
    }

    public final Context getPreviewContext() {
        return this.previewContext;
    }

    public final Bundle getRequest() {
        return this.request;
    }

    public final MutableStateFlow getRequestedClockSize() {
        return this.requestedClockSize;
    }

    public final boolean getShouldHideClock() {
        return this.shouldHideClock;
    }

    public final boolean getShouldHighlightSelectedAffordance() {
        return this.shouldHighlightSelectedAffordance;
    }

    public final int getTargetHeight() {
        return this.targetHeight;
    }

    public final int getTargetWidth() {
        return this.targetWidth;
    }

    public final WallpaperColors getWallpaperColors() {
        return this.wallpaperColors;
    }
}
