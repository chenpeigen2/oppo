package com.oplus.deviceplugin.sdk.ui.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.remotecallback.CallbackHandlerRegistry$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.spotlight.COUISpotLightEffect;
import com.coui.appcompat.spotlight.COUISpotLightEffectDrawable;
import com.oplus.deviceplugin.sdk.data.i;
import com.oplus.deviceplugin.sdk.entity.BatteryInfo;
import com.oplus.deviceplugin.sdk.entity.BatteryInfoKt;
import com.oplus.deviceplugin.sdk.entity.BatteryType;
import com.oplus.deviceplugin.sdk.entity.CustomConfig;
import com.oplus.deviceplugin.sdk.entity.DeviceType;
import com.oplus.deviceplugin.sdk.entity.ImageState;
import com.oplus.deviceplugin.sdk.entity.PanelDevice;
import com.oplus.deviceplugin.sdk.port.g;
import com.oplus.deviceplugin.sdk.ui.view.battery.CompositeBatteryView;
import com.oplus.deviceplugin.sdk.ui.view.drawable.h;
import com.oplus.deviceplugin.sdk.utils.FluidGlassFeature;
import com.oplus.deviceplugin.sdk.utils.PlatformUtils;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import com.oplus.deviceplugin.sdk.utils.PluginUtils;
import com.oplus.deviceplugin.sdk.utils.RemoteDeviceIconLoaderKt;
import com.oplus.deviceplugin.sdk.utils.SystemPropertiesUtils;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.systemui.plugins.drawable.PluginDrawable;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class d extends FrameLayout implements g {
    public static final /* synthetic */ int $r8$clinit = 0;
    public Context a;
    public Context b;
    public i c;
    public com.oplus.deviceplugin.sdk.ui.adapter.g d;
    public PanelDevice e;
    public ImageState f;
    public PluginDrawable g;
    public View h;
    public ImageView i;
    public TextView j;
    public LinearLayout k;
    public TextView l;
    public View m;
    public TextView n;
    public CompositeBatteryView o;
    public ImageView p;
    public boolean q;
    public boolean r;
    public CustomConfig s;
    public float t;
    public float u;
    public COUISpotLightEffectDrawable v;

    private final Drawable getDefaultImageDrawable() {
        int defaultImageDrawableId = getDefaultImageDrawableId();
        PluginLog pluginLog = PluginLog.INSTANCE;
        PanelDevice panelDevice = this.e;
        DeviceType deviceType = panelDevice != null ? panelDevice.getDeviceType() : null;
        PanelDevice panelDevice2 = this.e;
        pluginLog.d("DeviceCardView", "classic default icon source=local, deviceType=" + deviceType + ", secondaryDeviceType=" + (panelDevice2 != null ? panelDevice2.getSecondaryDeviceType() : null) + ", resId=" + defaultImageDrawableId);
        return AppCompatResources.getDrawable(this.a, defaultImageDrawableId);
    }

    private final int getDefaultImageDrawableId() {
        Object deviceType;
        Object secondaryDeviceType;
        Object secondaryDeviceType2;
        Integer secondaryDeviceType3;
        PanelDevice panelDevice = this.e;
        Object obj = "";
        if (panelDevice == null || (deviceType = panelDevice.getDeviceType()) == null) {
            deviceType = "";
        }
        if (deviceType == DeviceType.TV) {
            return R.drawable.device_card_tv;
        }
        if (deviceType == DeviceType.WATCH) {
            return R.drawable.device_card_watch;
        }
        if (deviceType == DeviceType.E_BADGE) {
            return R.drawable.device_card_e_badge;
        }
        if (deviceType == DeviceType.WRISTBAND) {
            return R.drawable.device_card_wristband;
        }
        if (deviceType == DeviceType.HEADSET) {
            return R.drawable.device_card_headset;
        }
        if (deviceType == DeviceType.LAMP) {
            return R.drawable.device_card_lamp;
        }
        if (deviceType == DeviceType.AIR_CONDITIONER) {
            return R.drawable.device_card_air_conditioner;
        }
        if (deviceType == DeviceType.SMART_AIR_CONDITIONER) {
            PanelDevice panelDevice2 = this.e;
            secondaryDeviceType3 = panelDevice2 != null ? panelDevice2.getSecondaryDeviceType() : null;
            return (secondaryDeviceType3 != null && secondaryDeviceType3.intValue() == 5001) ? R.drawable.device_card_smart_cabinet_air_conditioner : (secondaryDeviceType3 != null && secondaryDeviceType3.intValue() == 5002) ? R.drawable.device_card_smart_central_air_conditioner : R.drawable.device_card_smart_air_conditioner;
        }
        if (deviceType == DeviceType.SMART_WASH_MACHINE) {
            return R.drawable.device_card_smart_wash_machine;
        }
        if (deviceType == DeviceType.SMART_WATER_HEATER) {
            PanelDevice panelDevice3 = this.e;
            secondaryDeviceType3 = panelDevice3 != null ? panelDevice3.getSecondaryDeviceType() : null;
            return (secondaryDeviceType3 != null && secondaryDeviceType3.intValue() == 5102) ? R.drawable.device_card_smart_electric_water_heater : R.drawable.device_card_smart_water_heater;
        }
        if (deviceType == DeviceType.SMART_ELECTRIC_FAN) {
            return R.drawable.device_card_smart_electric_fan;
        }
        if (deviceType == DeviceType.COMPUTER) {
            return R.drawable.device_card_computer;
        }
        if (deviceType == DeviceType.PAD) {
            return R.drawable.device_card_pad;
        }
        if (deviceType == DeviceType.CAR) {
            return R.drawable.device_card_car;
        }
        if (deviceType == DeviceType.MACBOOK) {
            return R.drawable.device_card_macbook;
        }
        if (deviceType == DeviceType.IMAC) {
            return R.drawable.device_card_computer;
        }
        if (deviceType == DeviceType.PENCIL) {
            return R.drawable.device_card_pencil;
        }
        if (deviceType == DeviceType.PHONE) {
            return R.drawable.device_card_phone;
        }
        if (deviceType == DeviceType.IPHONE) {
            return R.drawable.device_card_iphone;
        }
        if (deviceType == DeviceType.CAMERA) {
            return R.drawable.device_card_camera;
        }
        if (deviceType == DeviceType.KEYBOARD) {
            return R.drawable.device_card_keyboard;
        }
        if (deviceType == DeviceType.BTDEVICE) {
            PanelDevice panelDevice4 = this.e;
            if (panelDevice4 != null && (secondaryDeviceType2 = panelDevice4.getSecondaryDeviceType()) != null) {
                obj = secondaryDeviceType2;
            }
            return obj.equals(2000) ? R.drawable.device_card_bt_headset : obj.equals(Integer.valueOf(FlexibleUtils.FLEXIBLE_TASK_FULL_EVENT)) ? R.drawable.device_card_bt_a2dp : obj.equals(Integer.valueOf(FlexibleUtils.FLEXIBLE_TASK_MINI_EVENT)) ? R.drawable.device_card_bt_car : obj.equals(Integer.valueOf(FlexibleUtils.FLEXIBLE_TASK_CLOSE_EVENT)) ? R.drawable.device_card_bt_handle : obj.equals(2008) ? R.drawable.device_card_bt_handle_zk : obj.equals(2009) ? R.drawable.device_card_bt_handle_zk_white : obj.equals(Integer.valueOf(FlexibleUtils.FLEXIBLE_TASK_CHANGE_EVENT)) ? R.drawable.device_card_bt_flash : R.drawable.device_card_bt_headset;
        }
        if (deviceType == DeviceType.BT_AIRPODS) {
            return R.drawable.device_card_bt_airpods;
        }
        if (deviceType == DeviceType.NAS_FEINIU) {
            return R.drawable.default_nasfeiniu;
        }
        if (deviceType != DeviceType.BT_SONY && deviceType != DeviceType.BT_EDIFIER && deviceType != DeviceType.BT_BASEUS && deviceType != DeviceType.BT_CLEER) {
            return R.drawable.device_card_place_holder;
        }
        PanelDevice panelDevice5 = this.e;
        if (panelDevice5 != null && (secondaryDeviceType = panelDevice5.getSecondaryDeviceType()) != null) {
            obj = secondaryDeviceType;
        }
        if (obj.equals(1006)) {
            return R.drawable.device_card_bt_ows;
        }
        if (obj.equals(1003)) {
            return R.drawable.device_card_bt_tws;
        }
        if (obj.equals(1001)) {
            return R.drawable.device_card_bt_neck;
        }
        obj.equals(2000);
        return R.drawable.device_card_bt_headset;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Drawable getFallbackImageDrawable() {
        PanelDevice panelDevice = this.e;
        int classicDefaultIconResId = panelDevice != null ? panelDevice.getClassicDefaultIconResId() : 0;
        Drawable drawableLoadMyDevicesDrawable = RemoteDeviceIconLoaderKt.loadMyDevicesDrawable(this.a, classicDefaultIconResId, null);
        if (drawableLoadMyDevicesDrawable == null) {
            return getDefaultImageDrawable();
        }
        PluginLog.INSTANCE.d("DeviceCardView", "classic default icon source=remote, deviceType=" + (panelDevice != null ? panelDevice.getDeviceType() : null) + ", secondaryDeviceType=" + (panelDevice != null ? panelDevice.getSecondaryDeviceType() : null) + ", resId=" + classicDefaultIconResId);
        return drawableLoadMyDevicesDrawable;
    }

    private final void setSingleBatteryIconMarginStart(int i) {
        PluginLog.INSTANCE.i("DeviceCardView", "setSingleBatteryIconMarginStart");
        try {
            View view = this.h;
            ConstraintLayout constraintLayout = view instanceof ConstraintLayout ? (ConstraintLayout) view : null;
            if (constraintLayout != null) {
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(constraintLayout);
                constraintSet.connect(R.id.composite_battery, 6, 0, 6, i);
                constraintSet.applyTo(constraintLayout);
            }
        } catch (Exception e) {
            PluginLog.INSTANCE.e("DeviceCardView", "set battery icon margin error: " + e.getMessage());
        }
    }

    @Override // com.oplus.deviceplugin.sdk.port.g
    public final void a(PanelDevice panelDevice) throws Resources.NotFoundException {
        PanelDevice panelDevice2;
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i("DeviceCardView", "dispatchResume: _imageState=" + this.f);
        setThemeSystemUIDrawable(panelDevice);
        PanelDevice panelDevice3 = this.e;
        if (panelDevice3 != null && !Intrinsics.areEqual(panelDevice3.getDeviceId(), panelDevice.getDeviceId())) {
            PanelDevice panelDevice4 = this.e;
            pluginLog.w("DeviceCardView", CallbackHandlerRegistry$$ExternalSyntheticOutline0.m(panelDevice4 != null ? panelDevice4.getMaskName() : null, " : ", panelDevice.getMaskName(), " not mismatch, force update"));
            f(panelDevice);
        } else {
            if (this.f != ImageState.FETCH_FAILED || (panelDevice2 = this.e) == null) {
                return;
            }
            c(panelDevice2);
        }
    }

    public final void a$2() {
        ViewOutlineProvider pathProvider;
        if (!FluidGlassFeature.INSTANCE.isSpotLightDisabledFeature(getContext()) || !PlatformUtils.getSpotLightEffectEnable()) {
            c();
            return;
        }
        if (this.v == null) {
            COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = new COUISpotLightEffectDrawable();
            cOUISpotLightEffectDrawable.setSpotLightType(this.b, COUISpotLightEffect.SpotLightType.TYPE_TRANSPARENT_LARGE_1);
            this.v = cOUISpotLightEffectDrawable;
        }
        View view = this.h;
        PluginDrawable pluginDrawable = null;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            if (this.g == null) {
                this.g = com.oplus.deviceplugin.sdk.ui.view.drawable.b.a(this.a, viewGroup, h.c);
            }
            PluginDrawable pluginDrawable2 = this.g;
            if (pluginDrawable2 != null) {
                pluginDrawable2.setCornerRadius(this.t, Float.valueOf(this.u));
            }
            pluginDrawable = this.g;
        }
        if (pluginDrawable != null && (pathProvider = pluginDrawable.getPathProvider()) != null) {
            this.h.setOutlineProvider(pathProvider);
            this.h.setClipToOutline(true);
        }
        this.h.setForeground(this.v);
    }

    public final void b$1() throws Resources.NotFoundException {
        int attrColor;
        PluginLog.INSTANCE.i("DeviceCardView", "enableDeviceItem");
        boolean zIsGlobalThemeApplied = PlatformUtils.isGlobalThemeApplied(this.h.getResources());
        this.r = zIsGlobalThemeApplied;
        if (zIsGlobalThemeApplied) {
            Integer systemUIColor = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_TITLE, 0.9f);
            if (systemUIColor != null) {
                this.j.setTextColor(systemUIColor.intValue());
            }
            Integer systemUIColor2 = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_TITLE, 0.54f);
            if (systemUIColor2 != null) {
                attrColor = systemUIColor2.intValue();
            }
            this.i.setAlpha(1.0f);
        }
        attrColor = PlatformUtils.getAttrColor(getContext(), R.attr.couiColorSecondNeutral);
        this.j.setTextColor(PlatformUtils.getAttrColor(getContext(), R.attr.couiColorPrimaryNeutral));
        this.l.setTextColor(attrColor);
        this.n.setTextColor(attrColor);
        this.m.setBackgroundColor(attrColor);
        this.i.setAlpha(1.0f);
    }

    public final void c(PanelDevice panelDevice) throws Resources.NotFoundException {
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i("DeviceCardView", "bindDeviceIcon");
        this.i.setColorFilter((ColorFilter) null);
        if (!panelDevice.isSingleItem()) {
            if (!panelDevice.isPackerItem()) {
                boolean zIsTestItem = panelDevice.isTestItem();
                this.i.setVisibility(0);
                if (zIsTestItem) {
                    this.i.setImageDrawable(this.b.getDrawable(Integer.parseInt(panelDevice.getIconUri())));
                    return;
                } else {
                    this.i.setImageDrawable(this.b.getDrawable(R.drawable.device_card_place_holder));
                    return;
                }
            }
            this.i.setVisibility(0);
            Drawable drawable = PlatformUtils.getDrawable(this.b, SystemPropertiesUtils.INSTANCE.isRegionDomestic() ? R.drawable.ic_more_devices : R.drawable.ic_more_devices_export);
            if (this.r) {
                Integer systemUIColor = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID, 1.0f);
                if (systemUIColor != null) {
                    this.i.setColorFilter(systemUIColor.intValue());
                }
            } else {
                this.i.setColorFilter((ColorFilter) null);
            }
            this.i.setImageDrawable(drawable);
            this.f = ImageState.SUCCESS;
            return;
        }
        if (this.f != ImageState.FETCH_FAILED) {
            this.i.setVisibility(4);
        }
        i iVar = this.c;
        a aVar = new a();
        aVar.a = this;
        VarHandle.storeStoreFence();
        iVar.getClass();
        pluginLog.d("ImageLoader", "loadImageIcon: name=" + panelDevice.getMaskName());
        if (StringsKt__StringsKt.isBlank(panelDevice.getIconUri())) {
            aVar.a(panelDevice.getDeviceId(), ImageState.INVALID_URI);
            return;
        }
        Bitmap bitmap = (Bitmap) iVar.d.get(panelDevice.getIconUri());
        if (bitmap == null) {
            BuildersKt.launch$default(iVar.c, null, null, new com.oplus.deviceplugin.sdk.data.g(panelDevice, aVar, iVar, null), 3);
        } else {
            aVar.a(bitmap, panelDevice.getDeviceId());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.v;
        if (cOUISpotLightEffectDrawable != null) {
            View view = this.h;
            float left = 0.0f;
            float top = 0.0f;
            while (view != null && !view.equals(this)) {
                left += view.getLeft() - view.getScrollX();
                top += view.getTop() - view.getScrollY();
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            Pair pair = TuplesKt.to(Float.valueOf(left), Float.valueOf(top));
            float fFloatValue = ((Number) pair.component1()).floatValue();
            float fFloatValue2 = ((Number) pair.component2()).floatValue();
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.offsetLocation(-fFloatValue, -fFloatValue2);
            cOUISpotLightEffectDrawable.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(PanelDevice panelDevice) {
        PluginLog.INSTANCE.i("DeviceCardView", "bindDeviceStatus");
        this.k.setVisibility(0);
        this.o.setVisibility(8);
        this.l.setText(panelDevice.getDeviceStatus().getMainStatus());
        String subStatus = panelDevice.getDeviceStatus().getSubStatus();
        if (subStatus == null || StringsKt__StringsKt.isBlank(subStatus)) {
            this.m.setVisibility(8);
            this.n.setVisibility(8);
        } else {
            this.m.setVisibility(0);
            TextView textView = this.n;
            textView.setVisibility(0);
            textView.setText(panelDevice.getDeviceStatus().getSubStatus());
        }
    }

    public final void f(PanelDevice panelDevice) {
        Object next;
        ImageView imageView;
        Context context;
        int i;
        int attrColor;
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i("DeviceCardView", "bindPanelDevice: panelDevice=" + panelDevice);
        PanelDevice panelDevice2 = this.e;
        boolean z = panelDevice2 != null && this.f == ImageState.SUCCESS && this.i.getVisibility() == 0 && panelDevice.isSingleItem() && Intrinsics.areEqual(panelDevice2.getDeviceId(), panelDevice.getDeviceId()) && !StringsKt__StringsKt.isBlank(panelDevice2.getIconUri()) && Intrinsics.areEqual(panelDevice2.getIconUri(), panelDevice.getIconUri());
        this.e = panelDevice;
        if (!z) {
            this.f = ImageState.NONE;
        }
        pluginLog.i("DeviceCardView", "bindDeviceName");
        this.j.setText(panelDevice.getName());
        pluginLog.i("DeviceCardView", "bindDeviceState");
        int deviceState = panelDevice.getDeviceState();
        if (deviceState == 1) {
            List<BatteryInfo> listConvertClassicBatteryInfo = BatteryInfoKt.convertClassicBatteryInfo(panelDevice.getBatteryList());
            Iterator<T> it = listConvertClassicBatteryInfo.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((BatteryInfo) next).getBatteryType() == BatteryType.SINGLE) {
                        break;
                    }
                }
            }
            BatteryInfo batteryInfo = (BatteryInfo) next;
            if (!listConvertClassicBatteryInfo.isEmpty() && (panelDevice.getDeviceType() != DeviceType.CAR || batteryInfo == null || batteryInfo.getCharge())) {
                PluginLog.INSTANCE.i("DeviceCardView", "bindDeviceBattery");
                this.k.setVisibility(8);
                this.o.setVisibility(0);
                this.o.setupBattery(listConvertClassicBatteryInfo);
                if (this.o.g) {
                    setSingleBatteryIconMarginStart(0);
                }
            } else {
                e(panelDevice);
            }
            b$1();
        } else if (deviceState == 2) {
            e(panelDevice);
            b$1();
        } else if (deviceState != 3) {
            pluginLog.w("DeviceCardView", "don't define this state:" + panelDevice.getDeviceState());
        } else {
            e(panelDevice);
            pluginLog.i("DeviceCardView", "disableDeviceItem");
            boolean zIsGlobalThemeApplied = PlatformUtils.isGlobalThemeApplied(this.h.getResources());
            this.r = zIsGlobalThemeApplied;
            if (zIsGlobalThemeApplied) {
                Integer systemUIColor = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_UNTITLE, 0.9f);
                if (systemUIColor != null) {
                    this.j.setTextColor(systemUIColor.intValue());
                }
                Integer systemUIColor2 = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_UNTITLE, 0.54f);
                if (systemUIColor2 != null) {
                    attrColor = systemUIColor2.intValue();
                }
                this.i.setAlpha(0.5f);
            } else {
                attrColor = PlatformUtils.getAttrColor(getContext(), R.attr.couiColorDisabledNeutral);
                this.j.setTextColor(attrColor);
            }
            this.l.setTextColor(attrColor);
            this.n.setTextColor(attrColor);
            this.m.setBackgroundColor(attrColor);
            this.i.setAlpha(0.5f);
        }
        if (z) {
            pluginLog.d("DeviceCardView", "skip bindDeviceIcon, same icon already shown");
        } else {
            c(panelDevice);
        }
        PluginLog pluginLog2 = PluginLog.INSTANCE;
        pluginLog2.i("DeviceCardView", "bindConnectionStatusIcon: deviceState=" + panelDevice.getDeviceState());
        boolean zIsPackerItem = panelDevice.isPackerItem();
        ImageView imageView2 = this.p;
        if (zIsPackerItem) {
            imageView2.setVisibility(8);
        } else {
            imageView2.setVisibility(0);
            int deviceState2 = panelDevice.getDeviceState();
            if (deviceState2 == 1) {
                imageView = this.p;
                context = this.b;
                i = R.drawable.ic_connection_status_connected;
            } else if (deviceState2 == 2) {
                imageView = this.p;
                context = this.b;
                i = R.drawable.ic_connection_status_discovered;
            } else if (deviceState2 != 3) {
                pluginLog2.w("DeviceCardView", "Unknown device state: " + panelDevice.getDeviceState());
                this.p.setVisibility(8);
            } else {
                imageView = this.p;
                context = this.b;
                i = R.drawable.ic_connection_status_disconnected;
            }
            imageView.setImageDrawable(PlatformUtils.getDrawable(context, i));
        }
        d$$ExternalSyntheticLambda0 d__externalsyntheticlambda0 = new d$$ExternalSyntheticLambda0();
        d__externalsyntheticlambda0.f$0 = this;
        d__externalsyntheticlambda0.f$1 = panelDevice;
        VarHandle.storeStoreFence();
        setOnClickListener(d__externalsyntheticlambda0);
        setThemeSystemUIDrawable(panelDevice);
    }

    public final View getContentView() {
        return this.h;
    }

    public final float getCornerRadius() {
        return this.t;
    }

    public final float getGradientRadius() {
        return this.u;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i("DeviceCardView", "onConfigurationChanged");
        CustomConfig customConfig = PluginUtils.getCustomConfig(getResources(), configuration);
        this.q = PlatformUtils.isBlurEnable(this.a, getResources());
        this.r = PlatformUtils.isGlobalThemeApplied(this.h.getResources());
        if (this.s.getNightMode() != customConfig.getNightMode()) {
            pluginLog.i("DeviceCardView", "onUIModeChanged");
            PanelDevice panelDevice = this.e;
            if (panelDevice != null) {
                f(panelDevice);
            }
        }
        if (this.s.isGlobalTheme != customConfig.isGlobalTheme) {
            pluginLog.i("DeviceCardView", "onGlobalThemeChanged");
            this.q = PlatformUtils.isBlurEnable(this.a, getResources());
            PanelDevice panelDevice2 = this.e;
            if (panelDevice2 != null) {
                f(panelDevice2);
            }
        }
        pluginLog.i("DeviceCardView", "onConfigurationChanged  isGlobalTheme " + this.r);
        this.s = customConfig;
    }

    public final void setBlurEnable(boolean z) {
        this.q = z;
    }

    public final void setThemeSystemUIDrawable(PanelDevice panelDevice) {
        this.r = PlatformUtils.isGlobalThemeApplied(this.h.getResources());
        this.q = PlatformUtils.isBlurEnable(this.h.getContext(), this.h.getResources());
        PluginLog pluginLog = PluginLog.INSTANCE;
        String maskName = panelDevice.getMaskName();
        pluginLog.i("DeviceCardView", KeyguardLogger$$ExternalSyntheticOutline0.m(ConstraintSet$$ExternalSyntheticOutline0.m4621m(panelDevice.getDeviceState(), "setThemeSystemUIDrawable name = ", maskName, "\ndeviceState = ", "\nisBlurEnable = "), this.q, "\nisGlobalTheme = ", this.r));
        int deviceState = panelDevice.getDeviceState();
        if (deviceState == 1 || deviceState == 2) {
            if (this.r) {
                this.h.setBackground(PlatformUtils.getSystemUIDrawable(PlatformUtils.CLASSIC_DEVICE_NOTCONNDE_CARD_BG));
                c();
                return;
            } else {
                if (!PlatformUtils.shouldForceNightResource(getContext())) {
                    this.h.setBackground(this.b.getDrawable(R.drawable.device_item_enable_bg));
                    c();
                    return;
                }
                boolean z = this.q;
                View view = this.h;
                Context context = this.b;
                if (z) {
                    view.setBackground(PlatformUtils.getDrawable(context, R.drawable.device_item_enable_bg_blur));
                    a$2();
                    return;
                } else {
                    view.setBackground(PlatformUtils.getDrawable(context, R.drawable.device_item_enable_bg));
                    c();
                    return;
                }
            }
        }
        if (deviceState != 3) {
            pluginLog.w("DeviceCardView", "don't define this state:" + panelDevice.getDeviceState());
            return;
        }
        if (this.r) {
            this.h.setBackground(PlatformUtils.getSystemUIDrawable(PlatformUtils.CLASSIC_DEVICE_CARD_BG));
            c();
        } else {
            if (!PlatformUtils.shouldForceNightResource(getContext())) {
                this.h.setBackground(this.b.getDrawable(R.drawable.device_item_disable_bg));
                c();
                return;
            }
            boolean z2 = this.q;
            View view2 = this.h;
            Context context2 = this.b;
            if (z2) {
                view2.setBackground(PlatformUtils.getDrawable(context2, R.drawable.device_item_disable_bg_blur));
                a$2();
            } else {
                view2.setBackground(PlatformUtils.getDrawable(context2, R.drawable.device_item_disable_bg));
                c();
            }
        }
    }

    public final boolean a(String str) {
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i("DeviceCardView", "canSetImage: deviceId=" + str);
        PanelDevice panelDevice = this.e;
        if (Intrinsics.areEqual(str, panelDevice != null ? panelDevice.getDeviceId() : null)) {
            return true;
        }
        pluginLog.w("DeviceCardView", str + " mismatch!");
        return false;
    }

    public final void c() {
        this.h.setForeground(null);
        this.v = null;
    }
}
