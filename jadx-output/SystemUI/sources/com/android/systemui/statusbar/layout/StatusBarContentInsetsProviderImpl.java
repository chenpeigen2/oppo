package com.android.systemui.statusbar.layout;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Trace;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.LruCache;
import android.view.Display;
import android.view.DisplayCutout;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.window.embedding.EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0;
import com.android.app.tracing.TraceUtilsKt;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.BottomMarginCommand;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.StatusBarInsetsCommand;
import com.android.systemui.SysUICutoutInformation;
import com.android.systemui.SysUICutoutProvider;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationController;
import com.android.systemui.statusbar.phone.ConfigurationControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.leak.RotationUtils;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StatusBarContentInsetsProviderImpl implements StatusBarContentInsetsProvider, ConfigurationController.ConfigurationListener, Dumpable, SystemUIDisplaySubcomponent.LifecycleListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final String commandName;
    private final CommandRegistry commandRegistry;
    private final StatusBarConfigurationController configurationController;
    private final Context context;
    public final int displayId;
    private final DumpManager dumpManager;
    private final String dumpableName;
    private final Lazy isPrivacyDotEnabled$delegate;
    private final Map<Integer, Integer> marginBottomOverrides;
    private final String nameSuffix;
    private final SysUICutoutProvider sysUICutoutProvider;
    private final LruCache<CacheKey, Rect> insetsCache = new LruCache<>(16);
    private final CopyOnWriteArraySet<StatusBarContentInsetsChangedListener> listeners = new CopyOnWriteArraySet<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CacheKey {
        private final DisplayCutout displayCutout;
        private final Rect displaySize;
        public final int rotation;

        public CacheKey(int i, Rect rect, DisplayCutout displayCutout) {
            this.rotation = i;
            this.displaySize = rect;
            this.displayCutout = displayCutout;
        }

        public final Rect component2() {
            return this.displaySize;
        }

        public final DisplayCutout component3() {
            return this.displayCutout;
        }

        public final CacheKey copy(int i, Rect rect, DisplayCutout displayCutout) {
            return new CacheKey(i, rect, displayCutout);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CacheKey)) {
                return false;
            }
            CacheKey cacheKey = (CacheKey) obj;
            return this.rotation == cacheKey.rotation && Intrinsics.areEqual(this.displaySize, cacheKey.displaySize) && Intrinsics.areEqual(this.displayCutout, cacheKey.displayCutout);
        }

        public final DisplayCutout getDisplayCutout() {
            return this.displayCutout;
        }

        public final Rect getDisplaySize() {
            return this.displaySize;
        }

        public final int getRotation() {
            return this.rotation;
        }

        public final int hashCode() {
            int iM = EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0.m(this.displaySize, Integer.hashCode(this.rotation) * 31, 31);
            DisplayCutout displayCutout = this.displayCutout;
            return iM + (displayCutout == null ? 0 : displayCutout.hashCode());
        }

        public String toString() {
            return "CacheKey(rotation=" + this.rotation + ", displaySize=" + this.displaySize + ", displayCutout=" + this.displayCutout + ")";
        }
    }

    public StatusBarContentInsetsProviderImpl(Context context, StatusBarConfigurationController statusBarConfigurationController, DumpManager dumpManager, CommandRegistry commandRegistry, SysUICutoutProvider sysUICutoutProvider, int i) {
        this.context = context;
        this.configurationController = statusBarConfigurationController;
        this.dumpManager = dumpManager;
        this.commandRegistry = commandRegistry;
        this.sysUICutoutProvider = sysUICutoutProvider;
        this.displayId = i;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        StatusBarContentInsetsProviderImpl$$ExternalSyntheticLambda0 statusBarContentInsetsProviderImpl$$ExternalSyntheticLambda0 = new StatusBarContentInsetsProviderImpl$$ExternalSyntheticLambda0(0);
        statusBarContentInsetsProviderImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.isPrivacyDotEnabled$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) statusBarContentInsetsProviderImpl$$ExternalSyntheticLambda0);
        String strValueOf = i == 0 ? "" : String.valueOf(i);
        this.nameSuffix = strValueOf;
        this.dumpableName = FileProvider$$ExternalSyntheticOutline0.m("StatusBarInsetsProvider", strValueOf);
        this.commandName = FileProvider$$ExternalSyntheticOutline0.m(StatusBarInsetsCommand.NAME, strValueOf);
        this.marginBottomOverrides = new LinkedHashMap();
    }

    public static final void access$executeCommand(StatusBarContentInsetsProviderImpl statusBarContentInsetsProviderImpl, StatusBarInsetsCommand statusBarInsetsCommand, PrintWriter printWriter) {
        BottomMarginCommand bottomMargin = statusBarInsetsCommand.getBottomMargin();
        if (bottomMargin != null) {
            Integer rotationValue = bottomMargin.getRotationValue();
            if (rotationValue == null) {
                printWriter.println("Rotation should be one of " + BottomMarginCommand.Companion.getROTATION_DEGREES_OPTIONS());
                return;
            }
            Float marginBottomDp = bottomMargin.getMarginBottomDp();
            if (marginBottomDp == null) {
                printWriter.println("Margin bottom not set.");
                return;
            }
            float fFloatValue = marginBottomDp.floatValue();
            statusBarContentInsetsProviderImpl.insetsCache.evictAll();
            statusBarContentInsetsProviderImpl.marginBottomOverrides.put(rotationValue, Integer.valueOf((int) (fFloatValue * statusBarContentInsetsProviderImpl.context.getResources().getDisplayMetrics().density)));
            statusBarContentInsetsProviderImpl.notifyInsetsChanged();
        }
    }

    public final boolean currentRotationHasCornerCutout() {
        Display display = this.context.getDisplay();
        if (display == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            return false;
        }
        DisplayCutout cutout = display.getCutout();
        if (cutout == null) {
            return false;
        }
        Rect boundingRectTop = cutout.getBoundingRectTop();
        Point point = new Point();
        Display display2 = this.context.getDisplay();
        if (display2 != null) {
            display2.getRealSize(point);
            return boundingRectTop.left <= 0 || boundingRectTop.right >= point.x;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
        return false;
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        for (Map.Entry<CacheKey, Rect> entry : this.insetsCache.snapshot().entrySet()) {
            printWriter.println(entry.getKey() + " -> " + entry.getValue());
        }
        printWriter.println(this.insetsCache);
        printWriter.println("Bottom margin overrides: " + this.marginBottomOverrides);
    }

    public final Rect getAndSetCalculatedAreaForRotation(int i, SysUICutoutInformation sysUICutoutInformation, Resources resources, CacheKey cacheKey) throws Resources.NotFoundException {
        int iMax;
        int iMax2;
        int i2;
        int dimensionPixelSize;
        int exactRotation = RotationUtils.getExactRotation(this.context);
        int dimensionPixelSize2 = this.displayId == 0 ? resources.getDimensionPixelSize(R.dimen.rounded_corner_content_padding) : resources.getDimensionPixelSize(R.dimen.status_bar_padding_without_rounded_corners);
        int dimensionPixelSize3 = ((Boolean) this.isPrivacyDotEnabled$delegate.getValue()).booleanValue() ? resources.getDimensionPixelSize(R.dimen.ongoing_appops_dot_min_padding) : 0;
        int dimensionPixelSize4 = ((Boolean) this.isPrivacyDotEnabled$delegate.getValue()).booleanValue() ? resources.getDimensionPixelSize(R.dimen.ongoing_appops_dot_diameter) : 0;
        if (((ConfigurationControllerImpl) this.configurationController).isLayoutRtl()) {
            iMax2 = dimensionPixelSize2;
            iMax = Math.max(dimensionPixelSize3, dimensionPixelSize2);
        } else {
            iMax = dimensionPixelSize2;
            iMax2 = Math.max(dimensionPixelSize3, dimensionPixelSize2);
        }
        Integer num = this.marginBottomOverrides.get(Integer.valueOf(i));
        if (num != null) {
            dimensionPixelSize = num.intValue();
        } else {
            if (i == 0) {
                i2 = R.dimen.status_bar_bottom_aligned_margin_rotation_0;
            } else if (i == 1) {
                i2 = R.dimen.status_bar_bottom_aligned_margin_rotation_90;
            } else if (i == 2) {
                i2 = R.dimen.status_bar_bottom_aligned_margin_rotation_180;
            } else {
                if (i != 3) {
                    Path$$ExternalSyntheticBUOutline0.m$1(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Unknown rotation: "));
                    return null;
                }
                i2 = R.dimen.status_bar_bottom_aligned_margin_rotation_270;
            }
            dimensionPixelSize = resources.getDimensionPixelSize(i2);
        }
        Rect rectCalculateInsetsForRotationWithRotatedResources = StatusBarContentInsetsProviderKt.calculateInsetsForRotationWithRotatedResources(exactRotation, i, sysUICutoutInformation, this.context.getResources().getConfiguration().windowConfiguration.getMaxBounds(), SystemBarUtils.getStatusBarHeightForRotation(this.context, i), iMax, iMax2, ((ConfigurationControllerImpl) this.configurationController).isLayoutRtl(), dimensionPixelSize4, dimensionPixelSize, resources.getDimensionPixelSize(R.dimen.status_bar_icon_size_sp));
        this.insetsCache.put(cacheKey, rectCalculateInsetsForRotationWithRotatedResources);
        return rectCalculateInsetsForRotationWithRotatedResources;
    }

    @Override // com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider
    public Rect getBoundingRectForPrivacyChipForRotation(int i, DisplayCutout displayCutout) {
        Rect statusBarContentAreaForRotation = this.insetsCache.get(getCacheKey(i, displayCutout));
        if (statusBarContentAreaForRotation == null) {
            statusBarContentAreaForRotation = getStatusBarContentAreaForRotation(i);
        }
        Resources resourcesForRotation = RotationUtils.getResourcesForRotation(i, this.context);
        return StatusBarContentInsetsProviderKt.getPrivacyChipBoundingRectForInsets(statusBarContentAreaForRotation, resourcesForRotation.getDimensionPixelSize(R.dimen.ongoing_appops_dot_diameter), resourcesForRotation.getDimensionPixelSize(R.dimen.ongoing_appops_chip_max_width), ((ConfigurationControllerImpl) this.configurationController).isLayoutRtl());
    }

    public final CacheKey getCacheKey(int i, DisplayCutout displayCutout) {
        return new CacheKey(i, new Rect(this.context.getResources().getConfiguration().windowConfiguration.getMaxBounds()), displayCutout);
    }

    public final CommandRegistry getCommandRegistry() {
        return this.commandRegistry;
    }

    public final StatusBarConfigurationController getConfigurationController() {
        return this.configurationController;
    }

    public final Context getContext() {
        return this.context;
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final DumpManager getDumpManager() {
        return this.dumpManager;
    }

    @Override // com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider
    public Rect getStatusBarContentAreaForCurrentRotation() {
        return getStatusBarContentAreaForRotation(RotationUtils.getExactRotation(this.context));
    }

    @Override // com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider
    public Rect getStatusBarContentAreaForRotation(int i) {
        SysUICutoutInformation sysUICutoutInformationCutoutInfoForCurrentDisplayAndRotation = this.sysUICutoutProvider.cutoutInfoForCurrentDisplayAndRotation();
        CacheKey cacheKey = getCacheKey(i, sysUICutoutInformationCutoutInfoForCurrentDisplayAndRotation != null ? sysUICutoutInformationCutoutInfoForCurrentDisplayAndRotation.getCutout() : null);
        Rect rect = this.insetsCache.get(cacheKey);
        return rect == null ? getAndSetCalculatedAreaForRotation(i, sysUICutoutInformationCutoutInfoForCurrentDisplayAndRotation, RotationUtils.getResourcesForRotation(i, this.context), cacheKey) : rect;
    }

    @Override // com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider
    public Insets getStatusBarContentInsetsForCurrentRotation() {
        return getStatusBarContentInsetsForRotation(RotationUtils.getExactRotation(this.context));
    }

    @Override // com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider
    public Insets getStatusBarContentInsetsForRotation(int i) {
        String str = Trace.isTagEnabled(4096L) ? "StatusBarContentInsetsProvider.getStatusBarContentInsetsForRotation" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            SysUICutoutInformation sysUICutoutInformationCutoutInfoForCurrentDisplayAndRotation = this.sysUICutoutProvider.cutoutInfoForCurrentDisplayAndRotation();
            CacheKey cacheKey = getCacheKey(i, sysUICutoutInformationCutoutInfoForCurrentDisplayAndRotation != null ? sysUICutoutInformationCutoutInfoForCurrentDisplayAndRotation.getCutout() : null);
            Rect maxBounds = this.context.getResources().getConfiguration().windowConfiguration.getMaxBounds();
            Point point = new Point(maxBounds.width(), maxBounds.height());
            int exactRotation = RotationUtils.getExactRotation(this.context);
            if (exactRotation != 0 && exactRotation != 2) {
                int i2 = point.y;
                point.y = point.x;
                point.x = i2;
            }
            int i3 = (i == 0 || i == 2) ? point.x : point.y;
            Rect andSetCalculatedAreaForRotation = this.insetsCache.get(cacheKey);
            if (andSetCalculatedAreaForRotation == null) {
                andSetCalculatedAreaForRotation = getAndSetCalculatedAreaForRotation(i, sysUICutoutInformationCutoutInfoForCurrentDisplayAndRotation, RotationUtils.getResourcesForRotation(i, this.context), cacheKey);
            }
            Insets insetsOf = Insets.of(andSetCalculatedAreaForRotation.left, andSetCalculatedAreaForRotation.top, i3 - andSetCalculatedAreaForRotation.right, 0);
            if (z) {
                Trace.traceEnd(4096L);
            }
            return insetsOf;
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    @Override // com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider
    public int getStatusBarPaddingTop(Integer num) {
        Resources resources;
        if (num == null || (resources = RotationUtils.getResourcesForRotation(num.intValue(), this.context)) == null) {
            resources = this.context.getResources();
        }
        return resources.getDimensionPixelSize(R.dimen.status_bar_padding_top);
    }

    public final SysUICutoutProvider getSysUICutoutProvider() {
        return this.sysUICutoutProvider;
    }

    public final void notifyInsetsChanged() {
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((StatusBarContentInsetsChangedListener) it.next()).onStatusBarContentInsetsChanged();
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() {
        this.insetsCache.evictAll();
        notifyInsetsChanged();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onMaxBoundsChanged() {
        notifyInsetsChanged();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        this.insetsCache.evictAll();
        notifyInsetsChanged();
    }

    @Override // com.android.systemui.display.dagger.SystemUIDisplaySubcomponent.LifecycleListener
    public final void start() {
        ConfigurationControllerImpl configurationControllerImpl = (ConfigurationControllerImpl) this.configurationController;
        configurationControllerImpl.getClass();
        configurationControllerImpl.addCallback((ConfigurationController.ConfigurationListener) this);
        this.dumpManager.registerNormalDumpable(this.dumpableName, this);
        CommandRegistry commandRegistry = this.commandRegistry;
        String str = this.commandName;
        StatusBarContentInsetsProviderImpl$$ExternalSyntheticLambda0 statusBarContentInsetsProviderImpl$$ExternalSyntheticLambda0 = new StatusBarContentInsetsProviderImpl$$ExternalSyntheticLambda0(1);
        statusBarContentInsetsProviderImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry.registerCommand(str, statusBarContentInsetsProviderImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.display.dagger.SystemUIDisplaySubcomponent.LifecycleListener
    public final void stop() {
        ((ConfigurationControllerImpl) this.configurationController).removeCallback((Object) this);
        this.dumpManager.unregisterDumpable(this.dumpableName);
        this.commandRegistry.unregisterCommand(this.commandName);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void addCallback(StatusBarContentInsetsChangedListener statusBarContentInsetsChangedListener) {
        this.listeners.add(statusBarContentInsetsChangedListener);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void removeCallback(StatusBarContentInsetsChangedListener statusBarContentInsetsChangedListener) {
        this.listeners.remove(statusBarContentInsetsChangedListener);
    }
}
