package com.android.systemui.keyguard.ui.viewmodel;

import android.content.Context;
import android.content.res.Resources;
import androidx.constraintlayout.helper.widget.Layer;
import com.android.keyguard.ClockEventController;
import com.android.systemui.R;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.customization.clocks.R$dimen;
import com.android.systemui.keyguard.domain.interactor.KeyguardClockInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockConfig;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceConfig;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockPreviewConfig;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerAlwaysOnDisplayViewModel;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import com.android.systemui.statusbar.ui.SystemBarUtilsProxy;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardClockViewModel {
    private static final String CALLIGRAPHY_CLOCK_ID = "DIGITAL_CLOCK_CALLIGRAPHY";
    public static final Companion Companion = new Companion();
    private static final List<Pair<Float, Integer>> DEFAULT_BREAKING_PAIRS;
    private static final String METRO_CLOCK_ID = "DIGITAL_CLOCK_METRO";
    private static final String NUMBER_OVERLAP_CLOCK_ID = "DIGITAL_CLOCK_NUMBEROVERLAP";
    private static final List<Pair<Float, Integer>> OVERSIZED_CLOCK_BREAKING_PAIRS;
    public static final String TAG = "KeyguardClockViewModel";
    private final CoroutineScope applicationScope;
    private final CoroutineScope backgroundScope;
    private Layer burnInLayer;
    private final ClockEventController clockEventController;
    private final StateFlow clockShouldBeCentered;
    private final StateFlow clockSize;
    private final Context context;
    private final StateFlow currentClock;
    private final StateFlow currentClockLayout;
    private final StateFlow hasAodIcons;
    private final StateFlow hasCustomPositionUpdatedAnimation;
    private final StateFlow hasCustomWeatherDataDisplay;
    private final StateFlow isLargeClockVisible;
    private final LogBuffer largeClockLogBuffer;
    private final Flow largeClockTextSize;
    private final Resources resources;
    private final ShadeModeInteractor shadeModeInteractor;
    private final StateFlow shouldDateWeatherBeBelowLargeClock;
    private final StateFlow shouldDateWeatherBeBelowSmallClock;
    private final LogBuffer smallClockLogBuffer;
    private final Flow smallClockTopMargin;
    private final SystemBarUtilsProxy systemBarUtils;
    private final ZenModeInteractor zenModeInteractor;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class ClockLayout {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ClockLayout[] $VALUES;
        public static final ClockLayout LARGE_CLOCK;
        public static final ClockLayout SMALL_CLOCK;
        public static final ClockLayout SPLIT_SHADE_LARGE_CLOCK;
        public static final ClockLayout SPLIT_SHADE_SMALL_CLOCK;
        public static final ClockLayout SPLIT_SHADE_WEATHER_LARGE_CLOCK;
        public static final ClockLayout WEATHER_LARGE_CLOCK;

        static {
            ClockLayout clockLayout = new ClockLayout("LARGE_CLOCK", 0);
            LARGE_CLOCK = clockLayout;
            ClockLayout clockLayout2 = new ClockLayout("SMALL_CLOCK", 1);
            SMALL_CLOCK = clockLayout2;
            ClockLayout clockLayout3 = new ClockLayout("SPLIT_SHADE_LARGE_CLOCK", 2);
            SPLIT_SHADE_LARGE_CLOCK = clockLayout3;
            ClockLayout clockLayout4 = new ClockLayout("SPLIT_SHADE_SMALL_CLOCK", 3);
            SPLIT_SHADE_SMALL_CLOCK = clockLayout4;
            ClockLayout clockLayout5 = new ClockLayout("WEATHER_LARGE_CLOCK", 4);
            WEATHER_LARGE_CLOCK = clockLayout5;
            ClockLayout clockLayout6 = new ClockLayout("SPLIT_SHADE_WEATHER_LARGE_CLOCK", 5);
            SPLIT_SHADE_WEATHER_LARGE_CLOCK = clockLayout6;
            ClockLayout[] clockLayoutArr = {clockLayout, clockLayout2, clockLayout3, clockLayout4, clockLayout5, clockLayout6};
            $VALUES = clockLayoutArr;
            $ENTRIES = EnumEntriesKt.enumEntries(clockLayoutArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static ClockLayout valueOf(String str) {
            return (ClockLayout) Enum.valueOf(ClockLayout.class, str);
        }

        public static ClockLayout[] values() {
            return (ClockLayout[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    static {
        Float fValueOf = Float.valueOf(0.85f);
        Pair pair = TuplesKt.to(fValueOf, 320);
        Float fValueOf2 = Float.valueOf(1.0f);
        Pair pair2 = TuplesKt.to(fValueOf2, 346);
        Float fValueOf3 = Float.valueOf(1.15f);
        DEFAULT_BREAKING_PAIRS = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{pair, pair2, TuplesKt.to(fValueOf3, 346), TuplesKt.to(Float.valueOf(1.5f), 411)});
        OVERSIZED_CLOCK_BREAKING_PAIRS = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(fValueOf, 376), TuplesKt.to(fValueOf2, 376), TuplesKt.to(fValueOf3, 411), TuplesKt.to(Float.valueOf(1.3f), 411)});
    }

    public KeyguardClockViewModel(Context context, KeyguardClockInteractor keyguardClockInteractor, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel, ShadeModeInteractor shadeModeInteractor, SystemBarUtilsProxy systemBarUtilsProxy, ZenModeInteractor zenModeInteractor, ConfigurationInteractor configurationInteractor, Resources resources, LogBuffer logBuffer, LogBuffer logBuffer2) {
        ClockFaceController largeClock;
        ClockFaceConfig config;
        this.context = context;
        this.applicationScope = coroutineScope;
        this.backgroundScope = coroutineScope2;
        this.shadeModeInteractor = shadeModeInteractor;
        this.systemBarUtils = systemBarUtilsProxy;
        this.zenModeInteractor = zenModeInteractor;
        this.resources = resources;
        this.smallClockLogBuffer = logBuffer;
        this.largeClockLogBuffer = logBuffer2;
        StateFlow clockSize = keyguardClockInteractor.getClockSize();
        this.clockSize = clockSize;
        boolean hasCustomWeatherDataDisplay = false;
        hasCustomWeatherDataDisplay = false;
        hasCustomWeatherDataDisplay = false;
        KeyguardClockViewModel$special$$inlined$map$1 keyguardClockViewModel$special$$inlined$map$1 = new KeyguardClockViewModel$special$$inlined$map$1(hasCustomWeatherDataDisplay ? 1 : 0);
        keyguardClockViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = clockSize;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted eagerly = companion.getEagerly();
        Boolean bool = Boolean.TRUE;
        StateFlow stateFlowStateIn = FlowKt.stateIn(keyguardClockViewModel$special$$inlined$map$1, coroutineScope, eagerly, bool);
        this.isLargeClockVisible = stateFlowStateIn;
        this.clockEventController = keyguardClockInteractor.getClockEventController();
        StateFlow currentClock = keyguardClockInteractor.getCurrentClock();
        this.currentClock = currentClock;
        Flow flowCombine = FlowKt.combine(stateFlowStateIn, currentClock, new KeyguardClockViewModel$hasCustomWeatherDataDisplay$1(3, null));
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        ClockController clockController = (ClockController) currentClock.getValue();
        if (clockController != null && (largeClock = clockController.getLargeClock()) != null && (config = largeClock.getConfig()) != null) {
            hasCustomWeatherDataDisplay = config.getHasCustomWeatherDataDisplay();
        }
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(flowCombine, coroutineScope, sharingStartedWhileSubscribed$default, Boolean.valueOf(hasCustomWeatherDataDisplay));
        this.hasCustomWeatherDataDisplay = stateFlowStateIn2;
        StateFlow stateFlowStateIn3 = FlowKt.stateIn(keyguardClockInteractor.getClockShouldBeCentered(), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.clockShouldBeCentered = stateFlowStateIn3;
        Flow icons = notificationIconContainerAlwaysOnDisplayViewModel.getIcons();
        KeyguardClockViewModel$special$$inlined$map$1 keyguardClockViewModel$special$$inlined$map$12 = new KeyguardClockViewModel$special$$inlined$map$1(1);
        keyguardClockViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = icons;
        VarHandle.storeStoreFence();
        SharingStarted sharingStartedWhileSubscribed$default2 = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        Boolean bool2 = Boolean.FALSE;
        this.hasAodIcons = FlowKt.stateIn(keyguardClockViewModel$special$$inlined$map$12, coroutineScope, sharingStartedWhileSubscribed$default2, bool2);
        this.currentClockLayout = FlowKt.stateIn(FlowKt.combine(stateFlowStateIn, stateFlowStateIn3, shadeModeInteractor.isFullWidthShade(), currentClock, new KeyguardClockViewModel$currentClockLayout$1(5, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ClockLayout.SMALL_CLOCK);
        this.hasCustomPositionUpdatedAnimation = FlowKt.stateIn(FlowKt.combine(currentClock, stateFlowStateIn, new KeyguardClockViewModel$hasCustomPositionUpdatedAnimation$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool2);
        this.smallClockTopMargin = FlowKt.combine(configurationInteractor.getOnAnyConfigurationChange(), shadeModeInteractor.isFullWidthShade(), new KeyguardClockViewModel$smallClockTopMargin$1(this, null));
        this.largeClockTextSize = configurationInteractor.dimensionPixelSize(R$dimen.large_clock_text_size);
        this.shouldDateWeatherBeBelowLargeClock = FlowKt.stateIn(FlowKt.combine(shadeModeInteractor.isFullWidthShade(), configurationInteractor.getConfigurationValues(), keyguardClockInteractor.getCurrentClock(), new KeyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1(this, null)), coroutineScope2, companion.getEagerly(), bool2);
        this.shouldDateWeatherBeBelowSmallClock = FlowKt.stateIn(FlowKt.combine(stateFlowStateIn2, shadeModeInteractor.isFullWidthShade(), configurationInteractor.getConfigurationValues(), keyguardClockInteractor.getCurrentClock(), zenModeInteractor.getHasNextAlarm(), new KeyguardClockViewModel$shouldDateWeatherBeBelowSmallClock$1(keyguardClockInteractor, this, null)), coroutineScope2, companion.getEagerly(), bool);
    }

    public static final boolean access$isFontAndDisplaySizeBreaking(KeyguardClockViewModel keyguardClockViewModel, ClockController clockController, int i, float f, boolean z) {
        int iHashCode;
        ClockConfig config;
        keyguardClockViewModel.getClass();
        String id = (clockController == null || (config = clockController.getConfig()) == null) ? null : config.getId();
        List<Pair<Float, Integer>> list = (id == null || ((iHashCode = id.hashCode()) == -569211546 ? !id.equals(NUMBER_OVERLAP_CLOCK_ID) : !(iHashCode == -266752770 ? id.equals(CALLIGRAPHY_CLOCK_ID) : iHashCode == 1951692193 && id.equals(METRO_CLOCK_ID)))) ? DEFAULT_BREAKING_PAIRS : OVERSIZED_CLOCK_BREAKING_PAIRS;
        if (!z) {
            i /= 2;
        }
        List<Pair<Float, Integer>> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            float fFloatValue = ((Number) pair.component1()).floatValue();
            int iIntValue = ((Number) pair.component2()).intValue();
            if (f >= fFloatValue && i <= iIntValue) {
                return true;
            }
        }
        return false;
    }

    public final Layer getBurnInLayer() {
        return this.burnInLayer;
    }

    public final ClockEventController getClockEventController() {
        return this.clockEventController;
    }

    public final StateFlow getClockShouldBeCentered() {
        return this.clockShouldBeCentered;
    }

    public final StateFlow getClockSize() {
        return this.clockSize;
    }

    public final StateFlow getCurrentClock() {
        return this.currentClock;
    }

    public final StateFlow getCurrentClockLayout() {
        return this.currentClockLayout;
    }

    public final StateFlow getHasAodIcons() {
        return this.hasAodIcons;
    }

    public final StateFlow getHasCustomPositionUpdatedAnimation() {
        return this.hasCustomPositionUpdatedAnimation;
    }

    public final StateFlow getHasCustomWeatherDataDisplay() {
        return this.hasCustomWeatherDataDisplay;
    }

    public final Flow getLargeClockTextSize() {
        return this.largeClockTextSize;
    }

    public final int getLargeClockTopMargin() {
        return this.resources.getDimensionPixelSize(R$dimen.keyguard_smartspace_top_offset) + (this.systemBarUtils.getStatusBarHeight(null) / 2);
    }

    public final StateFlow getShouldDateWeatherBeBelowLargeClock() {
        return this.shouldDateWeatherBeBelowLargeClock;
    }

    public final StateFlow getShouldDateWeatherBeBelowSmallClock() {
        return this.shouldDateWeatherBeBelowSmallClock;
    }

    public final int getSmallClockTopMargin() {
        return ClockPreviewConfig.getSmallClockTopPadding$default(new ClockPreviewConfig(((Boolean) this.shadeModeInteractor.isFullWidthShade().getValue()).booleanValue(), false, this.systemBarUtils.getStatusBarHeaderHeightKeyguard(null), this.context.getResources().getDimensionPixelSize(R.dimen.keyguard_split_shade_top_margin), this.context.getResources().getDimensionPixelSize(R.dimen.keyguard_clock_top_margin), this.context.getResources().getDimensionPixelSize(R$dimen.status_view_margin_horizontal), null, null, 192, null), 0, 1, null);
    }

    public final StateFlow isLargeClockVisible() {
        return this.isLargeClockVisible;
    }

    public final void setBurnInLayer(Layer layer) {
        this.burnInLayer = layer;
    }

    /* renamed from: getSmallClockTopMargin, reason: collision with other method in class */
    public final Flow m6045getSmallClockTopMargin() {
        return this.smallClockTopMargin;
    }
}
