package com.android.systemui.charging;

import android.content.Context;
import android.graphics.Rect;
import android.os.SystemProperties;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import androidx.core.graphics.ColorUtils;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.Utils;
import com.android.systemui.R;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.Flags;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.surfaceeffects.core.ripple.RippleShader;
import com.android.systemui.surfaceeffects.view.ripple.RippleView;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.heytap.accessory.constant.AFConstants;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WiredChargingRippleController {
    private final BatteryController batteryController;
    private final ConfigurationController configurationController;
    private final Context context;
    public int debounceLevel;
    private Long lastTriggerTime;
    public float normalizedPortPosX;
    public float normalizedPortPosY;
    public boolean pluggedIn;
    public final boolean rippleEnabled;
    private RippleView rippleView;
    private final SystemClock systemClock;
    private final UiEventLogger uiEventLogger;
    private final WindowManager.LayoutParams windowLayoutParams;
    private final WindowManager windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class ChargingRippleCommand implements Command {
        public /* synthetic */ WiredChargingRippleController this$0;

        @Override // com.android.systemui.statusbar.commandline.Command
        public void execute(PrintWriter printWriter, List<String> list) {
            this.this$0.startRipple();
        }

        @Override // com.android.systemui.statusbar.commandline.Command
        public void help(PrintWriter printWriter) {
            printWriter.println("Usage: adb shell cmd statusbar charging-ripple");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class WiredChargingRippleEvent implements UiEventLogger.UiEventEnum {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ WiredChargingRippleEvent[] $VALUES;
        public static final WiredChargingRippleEvent CHARGING_RIPPLE_PLAYED;
        private final int _id = 829;

        static {
            WiredChargingRippleEvent wiredChargingRippleEvent = new WiredChargingRippleEvent();
            CHARGING_RIPPLE_PLAYED = wiredChargingRippleEvent;
            WiredChargingRippleEvent[] wiredChargingRippleEventArr = {wiredChargingRippleEvent};
            $VALUES = wiredChargingRippleEventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(wiredChargingRippleEventArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static WiredChargingRippleEvent valueOf(String str) {
            return (WiredChargingRippleEvent) Enum.valueOf(WiredChargingRippleEvent.class, str);
        }

        public static WiredChargingRippleEvent[] values() {
            return (WiredChargingRippleEvent[]) $VALUES.clone();
        }

        public int getId() {
            return this._id;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.charging.WiredChargingRippleController$startRipple$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements View.OnAttachStateChangeListener {
        public /* synthetic */ WiredChargingRippleController this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            WiredChargingRippleController.access$layoutRipple(this.this$0);
            RippleView rippleView = this.this$0.getRippleView();
            WiredChargingRippleController wiredChargingRippleController = this.this$0;
            WiredChargingRippleController$startRipple$1$onViewAttachedToWindow$1 wiredChargingRippleController$startRipple$1$onViewAttachedToWindow$1 = new WiredChargingRippleController$startRipple$1$onViewAttachedToWindow$1();
            wiredChargingRippleController$startRipple$1$onViewAttachedToWindow$1.this$0 = wiredChargingRippleController;
            VarHandle.storeStoreFence();
            rippleView.startRipple(wiredChargingRippleController$startRipple$1$onViewAttachedToWindow$1);
            this.this$0.getRippleView().removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }

    public WiredChargingRippleController(CommandRegistry commandRegistry, BatteryController batteryController, ConfigurationController configurationController, FeatureFlags featureFlags, Context context, WindowManager windowManager, SystemClock systemClock, UiEventLogger uiEventLogger) {
        this.batteryController = batteryController;
        this.configurationController = configurationController;
        this.context = context;
        this.windowManager = windowManager;
        this.systemClock = systemClock;
        this.uiEventLogger = uiEventLogger;
        this.rippleEnabled = featureFlags.isEnabled(Flags.INSTANCE.getCHARGING_RIPPLE()) && !SystemProperties.getBoolean("persist.debug.suppress-charging-ripple", false);
        this.normalizedPortPosX = context.getResources().getFloat(R.dimen.physical_charger_port_location_normalized_x);
        this.normalizedPortPosY = context.getResources().getFloat(R.dimen.physical_charger_port_location_normalized_y);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.format = -3;
        layoutParams.type = 2009;
        layoutParams.setFitInsetsTypes(0);
        layoutParams.setTitle("Wired Charging Animation");
        layoutParams.flags = 24;
        layoutParams.setTrustedOverlay();
        this.windowLayoutParams = layoutParams;
        RippleView rippleView = new RippleView(context, null);
        rippleView.setupShader(RippleShader.RippleShape.CIRCLE);
        this.rippleView = rippleView;
        this.pluggedIn = ((BatteryControllerImpl) batteryController).mPluggedIn;
        WiredChargingRippleController$$ExternalSyntheticLambda0 wiredChargingRippleController$$ExternalSyntheticLambda0 = new WiredChargingRippleController$$ExternalSyntheticLambda0();
        wiredChargingRippleController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry.registerCommand("charging-ripple", wiredChargingRippleController$$ExternalSyntheticLambda0);
        updateRippleColor();
    }

    public static final void access$layoutRipple(WiredChargingRippleController wiredChargingRippleController) {
        Rect bounds = wiredChargingRippleController.windowManager.getCurrentWindowMetrics().getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        float fMax = Integer.max(iWidth, iHeight) * 2.0f;
        wiredChargingRippleController.rippleView.getRippleShader().getRippleSize().setMaxSize(fMax, fMax);
        Display display = wiredChargingRippleController.context.getDisplay();
        Integer numValueOf = display != null ? Integer.valueOf(display.getRotation()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            wiredChargingRippleController.rippleView.setCenter(iWidth * wiredChargingRippleController.normalizedPortPosX, iHeight * wiredChargingRippleController.normalizedPortPosY);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            wiredChargingRippleController.rippleView.setCenter(iWidth * wiredChargingRippleController.normalizedPortPosY, (1.0f - wiredChargingRippleController.normalizedPortPosX) * iHeight);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 2) {
            wiredChargingRippleController.rippleView.setCenter((1.0f - wiredChargingRippleController.normalizedPortPosX) * iWidth, (1.0f - wiredChargingRippleController.normalizedPortPosY) * iHeight);
        } else if (numValueOf != null && numValueOf.intValue() == 3) {
            wiredChargingRippleController.rippleView.setCenter((1.0f - wiredChargingRippleController.normalizedPortPosY) * iWidth, iHeight * wiredChargingRippleController.normalizedPortPosX);
        }
    }

    @VisibleForTesting
    public static /* synthetic */ void getRippleView$annotations() {
    }

    public final RippleView getRippleView() {
        return this.rippleView;
    }

    public final void registerCallbacks() {
        WiredChargingRippleController$registerCallbacks$batteryStateChangeCallback$1 wiredChargingRippleController$registerCallbacks$batteryStateChangeCallback$1 = new WiredChargingRippleController$registerCallbacks$batteryStateChangeCallback$1();
        wiredChargingRippleController$registerCallbacks$batteryStateChangeCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        ((BatteryControllerImpl) this.batteryController).addCallback(wiredChargingRippleController$registerCallbacks$batteryStateChangeCallback$1);
        WiredChargingRippleController$registerCallbacks$configurationChangedListener$1 wiredChargingRippleController$registerCallbacks$configurationChangedListener$1 = new WiredChargingRippleController$registerCallbacks$configurationChangedListener$1();
        wiredChargingRippleController$registerCallbacks$configurationChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationController.addCallback(wiredChargingRippleController$registerCallbacks$configurationChangedListener$1);
    }

    public final void setRippleView(RippleView rippleView) {
        this.rippleView = rippleView;
    }

    public final void startRipple() {
        if (this.rippleView.rippleInProgress() || this.rippleView.getParent() != null) {
            return;
        }
        this.windowLayoutParams.packageName = this.context.getOpPackageName();
        RippleView rippleView = this.rippleView;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        rippleView.addOnAttachStateChangeListener(anonymousClass1);
        this.windowManager.addView(this.rippleView, this.windowLayoutParams);
        this.uiEventLogger.log(WiredChargingRippleEvent.CHARGING_RIPPLE_PLAYED);
    }

    public final void startRippleWithDebounce$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        ((SystemClockImpl) this.systemClock).getClass();
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        if (this.lastTriggerTime == null || jElapsedRealtime - r2.longValue() > Math.pow(2.0d, this.debounceLevel) * 2000.0d) {
            startRipple();
            this.debounceLevel = 0;
        } else {
            this.debounceLevel = Math.min(3, this.debounceLevel + 1);
        }
        this.lastTriggerTime = Long.valueOf(jElapsedRealtime);
    }

    public final void updateRippleColor() {
        RippleView rippleView = this.rippleView;
        int defaultColor = Utils.getColorAttr(android.R.attr.colorAccent, this.context).getDefaultColor();
        int i = RippleView.$r8$clinit;
        rippleView.getRippleShader().setColor(ColorUtils.setAlphaComponent(defaultColor, AFConstants.ACTION_DEVICE_DETACHED));
    }
}
