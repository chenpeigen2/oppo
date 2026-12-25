package com.oplus.deviceplugin.sdk.ui.view.separatecardview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.remotecallback.CallbackHandlerRegistry$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.spotlight.COUISpotLightEffect;
import com.oplus.deviceplugin.sdk.entity.CustomConfig;
import com.oplus.deviceplugin.sdk.entity.PanelDevice;
import com.oplus.deviceplugin.sdk.port.g;
import com.oplus.deviceplugin.sdk.ui.view.drawable.h;
import com.oplus.deviceplugin.sdk.ui.view.progressbar.BatteryCircularProgressLayout;
import com.oplus.deviceplugin.sdk.utils.GlobalManager;
import com.oplus.deviceplugin.sdk.utils.PlatformUtils;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import com.oplus.deviceplugin.sdk.utils.PluginUtils;
import com.oplus.systemui.plugins.drawable.PluginDrawable;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SquareDeviceCardView extends d implements g {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final SquareDeviceCardView s;
    public final String t;
    public CustomConfig u;
    public final BatteryCircularProgressLayout v;
    public PanelDevice w;
    public com.oplus.deviceplugin.sdk.ui.adapter.g x;
    public final ConstraintLayout y;

    public SquareDeviceCardView(Context context) {
        super(context);
        this.s = this;
        this.t = "SquareDeviceCardView";
        this.u = PluginUtils.getCustomConfig(getResources(), getResources().getConfiguration());
        View.inflate(getContext(), R.layout.square_device_card_layout, this);
        this.v = (BatteryCircularProgressLayout) findViewById(R.id.square_battery_circular);
        this.y = (ConstraintLayout) findViewById(R.id.square_device_constraintlayout);
        PluginUtils.initPressFeedback(getContext(), this, 1.2f);
    }

    @Override // com.oplus.deviceplugin.sdk.port.g
    public final void a(PanelDevice panelDevice) {
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.d("SquareDeviceCardView", "dispatchResume");
        PanelDevice panelDevice2 = this.w;
        if (panelDevice2 == null || Intrinsics.areEqual(panelDevice2.getDeviceId(), panelDevice.getDeviceId())) {
            return;
        }
        PanelDevice panelDevice3 = this.w;
        pluginLog.d("SquareDeviceCardView", CallbackHandlerRegistry$$ExternalSyntheticOutline0.m(panelDevice3 != null ? panelDevice3.getMaskName() : null, " : ", panelDevice.getMaskName(), " mismatch, force update"));
        d(panelDevice);
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d
    public final void a$2() {
        if (getBlurDrawable() == null) {
            h hVar = h.b;
            PanelDevice panelDevice = this.w;
            if (panelDevice != null && panelDevice.getDeviceState() != 1) {
                hVar = h.a;
            }
            PluginDrawable pluginDrawableA = com.oplus.deviceplugin.sdk.ui.view.drawable.b.a(GlobalManager.Companion.getInstance().getSysUiContext(), this, hVar);
            pluginDrawableA.setCornerRadius(PluginUtils.getSeparateSmoothCorner(getResources(), getShapeType()).getRadius(), Float.valueOf(PluginUtils.getSeparateSmoothCorner(getResources(), getShapeType()).getWeight()));
            setBlurDrawable(pluginDrawableA);
        }
    }

    public final void d(PanelDevice panelDevice) {
        PluginLog.INSTANCE.d("SquareDeviceCardView", "bindPanelDevice: panelDevice=" + panelDevice);
        this.w = panelDevice;
        SquareDeviceCardView$$ExternalSyntheticLambda0 squareDeviceCardView$$ExternalSyntheticLambda0 = new SquareDeviceCardView$$ExternalSyntheticLambda0();
        squareDeviceCardView$$ExternalSyntheticLambda0.f$0 = this;
        squareDeviceCardView$$ExternalSyntheticLambda0.f$1 = panelDevice;
        VarHandle.storeStoreFence();
        setOnClickListener(squareDeviceCardView$$ExternalSyntheticLambda0);
        SquareDeviceCardView$$ExternalSyntheticLambda1 squareDeviceCardView$$ExternalSyntheticLambda1 = new SquareDeviceCardView$$ExternalSyntheticLambda1();
        squareDeviceCardView$$ExternalSyntheticLambda1.f$0 = this;
        squareDeviceCardView$$ExternalSyntheticLambda1.f$1 = panelDevice;
        VarHandle.storeStoreFence();
        setOnLongClickListener(squareDeviceCardView$$ExternalSyntheticLambda1);
        setContentDescription(panelDevice.getName());
        g();
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d
    public final void g() {
        h();
        setGlobalTheme(PlatformUtils.isGlobalThemeApplied(getResources()));
        setBlurEnable(PlatformUtils.isBlurEnable(getContext(), getResources()));
        setLightBlur(PlatformUtils.isLightBlurEnable(getContext(), getResources()));
        PluginLog pluginLog = PluginLog.INSTANCE;
        boolean z = this.b;
        boolean z2 = this.a;
        boolean z3 = this.c;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("refreshCard isGlobalTheme = ", " isBlurEnable = ", " isLightBlur ", z, z2);
        sbM.append(z3);
        pluginLog.d("SquareDeviceCardView", sbM.toString());
        PanelDevice panelDevice = this.w;
        if (panelDevice != null) {
            pluginLog.d("SquareDeviceCardView", "bindDeviceState");
            int deviceState = panelDevice.getDeviceState();
            if (deviceState == 1) {
                pluginLog.d("SquareDeviceCardView", "setUsableDeviceItemBgAndFontColor");
                if (this.b) {
                    this.y.setBackground(d.a("status_square_card_bg_active"));
                    a(this.y);
                } else if (this.a) {
                    PluginDrawable pluginDrawableA = com.oplus.deviceplugin.sdk.ui.view.drawable.b.a(GlobalManager.Companion.getInstance().getSysUiContext(), this.y, h.b);
                    setCornerRadiusToDrawable(pluginDrawableA);
                    this.y.setBackground(pluginDrawableA);
                    setBlurDrawable(pluginDrawableA);
                    a(this.y, COUISpotLightEffect.SpotLightType.TYPE_TRANSPARENT_SMALL_1);
                } else {
                    boolean z4 = this.c;
                    ConstraintLayout constraintLayout = this.y;
                    if (z4) {
                        a(constraintLayout, R.color.light_os_high_separate_usable_color, com.oplus.deviceplugin.sdk.ui.view.drawable.g.a, true);
                    } else {
                        a(constraintLayout);
                        this.y.setOutlineProvider(getSmoothViewOutlineProvider());
                        this.y.setClipToOutline(true);
                        a(R.color.light_os_low_separate_usable_color, this.y);
                    }
                }
            } else if (deviceState == 2) {
                pluginLog.d("SquareDeviceCardView", "setDiscoveredDeviceItemBgAndFontColor");
                if (this.b) {
                    this.y.setBackground(d.a("status_square_card_bg_inactive"));
                    a(this.y);
                } else if (this.a) {
                    PluginDrawable pluginDrawableA2 = com.oplus.deviceplugin.sdk.ui.view.drawable.b.a(GlobalManager.Companion.getInstance().getSysUiContext(), this.y, h.a);
                    setCornerRadiusToDrawable(pluginDrawableA2);
                    this.y.setBackground(pluginDrawableA2);
                    setBlurDrawable(pluginDrawableA2);
                    a(this.y, COUISpotLightEffect.SpotLightType.TYPE_TRANSPARENT_SMALL_1);
                } else {
                    boolean z5 = this.c;
                    ConstraintLayout constraintLayout2 = this.y;
                    if (z5) {
                        a(constraintLayout2, R.color.light_os_high_separate_general_color, com.oplus.deviceplugin.sdk.ui.view.drawable.g.a, false);
                    } else {
                        a(constraintLayout2);
                        this.y.setOutlineProvider(getSmoothViewOutlineProvider());
                        this.y.setClipToOutline(true);
                        a(R.color.light_os_low_separate_discovered_color, this.y);
                    }
                }
            } else if (deviceState != 3) {
                pluginLog.w("SquareDeviceCardView", "don't define this state:" + panelDevice.getDeviceState());
            } else {
                pluginLog.d("SquareDeviceCardView", "setUnusableDeviceItemBgAndFontColor");
                if (this.b) {
                    this.y.setBackground(d.a("status_square_card_bg_inactive"));
                    a(this.y);
                } else if (this.a) {
                    PluginDrawable pluginDrawableA3 = com.oplus.deviceplugin.sdk.ui.view.drawable.b.a(GlobalManager.Companion.getInstance().getSysUiContext(), this.y, h.a);
                    setCornerRadiusToDrawable(pluginDrawableA3);
                    this.y.setBackground(pluginDrawableA3);
                    setBlurDrawable(pluginDrawableA3);
                    a(this.y, COUISpotLightEffect.SpotLightType.TYPE_TRANSPARENT_SMALL_1);
                } else {
                    boolean z6 = this.c;
                    ConstraintLayout constraintLayout3 = this.y;
                    if (z6) {
                        a(constraintLayout3, R.color.light_os_high_separate_general_color, com.oplus.deviceplugin.sdk.ui.view.drawable.g.a, false);
                    } else {
                        a(constraintLayout3);
                        this.y.setOutlineProvider(getSmoothViewOutlineProvider());
                        this.y.setClipToOutline(true);
                        a(R.color.light_os_low_separate_unusable_color, this.y);
                    }
                }
            }
            pluginLog.d("SquareDeviceCardView", "bindDeviceIcon panelDevice" + panelDevice);
            BatteryCircularProgressLayout batteryCircularProgressLayout = this.v;
            SquareDeviceCardView$$ExternalSyntheticLambda2 squareDeviceCardView$$ExternalSyntheticLambda2 = new SquareDeviceCardView$$ExternalSyntheticLambda2();
            squareDeviceCardView$$ExternalSyntheticLambda2.f$0 = panelDevice;
            squareDeviceCardView$$ExternalSyntheticLambda2.f$1 = this;
            VarHandle.storeStoreFence();
            batteryCircularProgressLayout.post(squareDeviceCardView$$ExternalSyntheticLambda2);
        }
        a(this.y, 0);
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d
    public CustomConfig getCustomConfig() {
        return this.u;
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d
    public int getShapeType() {
        return 0;
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d, android.view.View
    public String getTag() {
        return this.t;
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d
    public void setCustomConfig(CustomConfig customConfig) {
        this.u = customConfig;
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d
    public SquareDeviceCardView getContentView() {
        return this.s;
    }

    public SquareDeviceCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.s = this;
        this.t = "SquareDeviceCardView";
        this.u = PluginUtils.getCustomConfig(getResources(), getResources().getConfiguration());
        View.inflate(getContext(), R.layout.square_device_card_layout, this);
        this.v = (BatteryCircularProgressLayout) findViewById(R.id.square_battery_circular);
        this.y = (ConstraintLayout) findViewById(R.id.square_device_constraintlayout);
        PluginUtils.initPressFeedback(getContext(), this, 1.2f);
    }

    public SquareDeviceCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.s = this;
        this.t = "SquareDeviceCardView";
        this.u = PluginUtils.getCustomConfig(getResources(), getResources().getConfiguration());
        View.inflate(getContext(), R.layout.square_device_card_layout, this);
        this.v = (BatteryCircularProgressLayout) findViewById(R.id.square_battery_circular);
        this.y = (ConstraintLayout) findViewById(R.id.square_device_constraintlayout);
        PluginUtils.initPressFeedback(getContext(), this, 1.2f);
    }
}
