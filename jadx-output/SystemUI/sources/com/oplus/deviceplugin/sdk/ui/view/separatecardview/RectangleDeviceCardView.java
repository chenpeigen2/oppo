package com.oplus.deviceplugin.sdk.ui.view.separatecardview;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import androidx.remotecallback.CallbackHandlerRegistry$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.deviceplugin.sdk.entity.CustomConfig;
import com.oplus.deviceplugin.sdk.entity.PanelDevice;
import com.oplus.deviceplugin.sdk.port.g;
import com.oplus.deviceplugin.sdk.ui.view.drawable.h;
import com.oplus.deviceplugin.sdk.ui.view.progressbar.BatteryCircularProgressLayout;
import com.oplus.deviceplugin.sdk.ui.view.progressbar.E;
import com.oplus.deviceplugin.sdk.ui.view.progressbar.TotalBatteryHorizontalProgressLayout;
import com.oplus.deviceplugin.sdk.utils.AnimatorHelper;
import com.oplus.deviceplugin.sdk.utils.FontSizeUtils;
import com.oplus.deviceplugin.sdk.utils.GlobalManager;
import com.oplus.deviceplugin.sdk.utils.PlatformUtils;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import com.oplus.deviceplugin.sdk.utils.PluginUtils;
import com.oplus.deviceplugin.sdk.utils.SystemPropertiesUtils;
import com.oplus.systemui.plugins.drawable.PluginDrawable;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class RectangleDeviceCardView extends d implements g {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final TotalBatteryHorizontalProgressLayout A;
    public PanelDevice B;
    public com.oplus.deviceplugin.sdk.ui.adapter.g C;
    public ValueAnimator D;
    public final ConstraintLayout E;
    public final RectangleDeviceCardView s;
    public final String t;
    public CustomConfig u;
    public final BatteryCircularProgressLayout v;
    public final AppCompatTextView w;
    public final LinearLayout x;
    public final ImageView y;
    public final AppCompatTextView z;

    public RectangleDeviceCardView(Context context) {
        super(context);
        this.s = this;
        this.t = "RectangleDeviceCardView";
        this.u = PluginUtils.getCustomConfig(getResources(), getResources().getConfiguration());
        View.inflate(getContext(), R.layout.rectangle_device_card_layout, this);
        this.v = (BatteryCircularProgressLayout) findViewById(R.id.rectangle_battery_circular);
        AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(R.id.rectangle_panel_title);
        this.w = appCompatTextView;
        this.x = (LinearLayout) findViewById(R.id.rectangle_device_status_layout);
        this.y = (ImageView) findViewById(R.id.rectangle_status_image);
        this.z = (AppCompatTextView) findViewById(R.id.rectangle_main_status);
        this.A = (TotalBatteryHorizontalProgressLayout) findViewById(R.id.rectangle_battery_horizontal);
        this.E = (ConstraintLayout) findViewById(R.id.rectangleCoLayout);
        if (SystemPropertiesUtils.INSTANCE.isBrandOnePlus()) {
            int iApplyDimension = (int) TypedValue.applyDimension(1, 13.0f, getResources().getDisplayMetrics());
            ViewGroup.LayoutParams layoutParams = appCompatTextView.getLayoutParams();
            if (layoutParams == null) {
                ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                throw null;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginEnd(iApplyDimension);
            appCompatTextView.setLayoutParams(marginLayoutParams);
        }
        PluginLog.INSTANCE.i("RectangleDeviceCardView", "init ");
        PluginUtils.initPressFeedback(getContext(), this);
    }

    private final void setTextColor(int i) throws Resources.NotFoundException {
        int color;
        int color2;
        Integer systemUIColor;
        int color3;
        int iIntValue;
        Context sysUiContext;
        int i2;
        PluginLog.INSTANCE.i("RectangleDeviceCardView", "setTextColor deviceState=" + i);
        if (!this.a && !this.c) {
            if (i == 2 || i == 3) {
                GlobalManager.Companion companion = GlobalManager.Companion;
                color = companion.getInstance().getSysUiContext().getColor(R.color.blur_disable_separate_title_text_not_in_use);
                sysUiContext = companion.getInstance().getSysUiContext();
                i2 = R.color.blur_disable_separate_summary_text_not_in_use;
            } else {
                GlobalManager.Companion companion2 = GlobalManager.Companion;
                color = companion2.getInstance().getSysUiContext().getColor(R.color.blur_disable_separate_title_text_in_use);
                sysUiContext = companion2.getInstance().getSysUiContext();
                i2 = R.color.blur_disable_separate_summary_text_in_use;
            }
            color2 = sysUiContext.getColor(i2);
        } else if (i == 2 || i == 3) {
            GlobalManager.Companion companion3 = GlobalManager.Companion;
            color = companion3.getInstance().getSysUiContext().getColor(R.color.separate_title_text_not_in_use);
            color2 = companion3.getInstance().getSysUiContext().getColor(R.color.separate_summary_text_not_in_use);
        } else {
            GlobalManager.Companion companion4 = GlobalManager.Companion;
            color = companion4.getInstance().getSysUiContext().getColor(R.color.separate_title_text_in_use);
            color2 = companion4.getInstance().getSysUiContext().getColor(R.color.separate_summary_text_in_use);
        }
        if (!this.b || PlatformUtils.getIsEditMode()) {
            this.w.setTextColor(color);
            this.z.setTextColor(color2);
            return;
        }
        if (i == 2 || i == 3) {
            Integer systemUIColor2 = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_UNTITLE, 0.9f);
            int iIntValue2 = systemUIColor2 != null ? systemUIColor2.intValue() : GlobalManager.Companion.getInstance().getSysUiContext().getColor(R.color.separate_title_text_not_in_use);
            systemUIColor = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_UNTITLE, 0.54f);
            if (systemUIColor != null) {
                iIntValue = iIntValue2;
            } else {
                color3 = GlobalManager.Companion.getInstance().getSysUiContext().getColor(R.color.separate_summary_text_not_in_use);
                iIntValue = iIntValue2;
            }
        } else {
            Integer systemUIColor3 = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_TITLE, 0.9f);
            iIntValue = systemUIColor3 != null ? systemUIColor3.intValue() : GlobalManager.Companion.getInstance().getSysUiContext().getColor(R.color.separate_title_text_in_use);
            systemUIColor = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_TITLE, 0.54f);
            color3 = systemUIColor != null ? systemUIColor.intValue() : GlobalManager.Companion.getInstance().getSysUiContext().getColor(R.color.separate_summary_text_in_use);
        }
        this.w.setTextColor(iIntValue);
        this.z.setTextColor(color3);
    }

    @Override // com.oplus.deviceplugin.sdk.port.g
    public final void a(PanelDevice panelDevice) {
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i("RectangleDeviceCardView", "dispatchResume");
        PanelDevice panelDevice2 = this.B;
        if (panelDevice2 == null || Intrinsics.areEqual(panelDevice2.getDeviceId(), panelDevice.getDeviceId())) {
            return;
        }
        PanelDevice panelDevice3 = this.B;
        pluginLog.i("RectangleDeviceCardView", CallbackHandlerRegistry$$ExternalSyntheticOutline0.m(panelDevice3 != null ? panelDevice3.getMaskName() : null, " : ", panelDevice.getMaskName(), " mismatch, force update"));
        e(panelDevice);
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d
    public final void a$2() {
        if (getBlurDrawable() == null) {
            h hVar = h.b;
            PanelDevice panelDevice = this.B;
            if (panelDevice != null && panelDevice.getDeviceState() != 1) {
                hVar = h.a;
            }
            PluginDrawable pluginDrawableA = com.oplus.deviceplugin.sdk.ui.view.drawable.b.a(GlobalManager.Companion.getInstance().getSysUiContext(), this, hVar);
            pluginDrawableA.setCornerRadius(PluginUtils.getSeparateSmoothCorner(getResources(), getShapeType()).getRadius(), Float.valueOf(PluginUtils.getSeparateSmoothCorner(getResources(), getShapeType()).getWeight()));
            setBlurDrawable(pluginDrawableA);
        }
    }

    public final void b(String str) {
        PluginLog.INSTANCE.i("RectangleDeviceCardView", "bindMainStatus: " + str);
        this.z.setVisibility(0);
        this.z.setText(str);
    }

    public final void d(PanelDevice panelDevice) throws Resources.NotFoundException {
        String mainStatus;
        ImageView imageView;
        int i;
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i("RectangleDeviceCardView", "bindDeviceStatus");
        j();
        TotalBatteryHorizontalProgressLayout totalBatteryHorizontalProgressLayout = this.A;
        E e = totalBatteryHorizontalProgressLayout.a;
        if (e != null) {
            e.b();
        }
        E e2 = totalBatteryHorizontalProgressLayout.b;
        if (e2 != null) {
            e2.b();
        }
        pluginLog.i("RectangleDeviceCardView", "buildMainStatusString");
        String subStatus = panelDevice.getDeviceStatus().getSubStatus();
        if (subStatus == null || StringsKt__StringsKt.isBlank(subStatus)) {
            mainStatus = panelDevice.getDeviceStatus().getMainStatus();
        } else {
            mainStatus = getResources().getString(R.string.status_split_sign, panelDevice.getDeviceStatus().getMainStatus(), panelDevice.getDeviceStatus().getSubStatus());
            mainStatus.getClass();
        }
        Integer eventMessageType = panelDevice.getDeviceStatus().getEventMessageType();
        if (eventMessageType != null && eventMessageType.intValue() == 1) {
            this.y.setImageDrawable(getContext().getDrawable(R.drawable.icon_warning));
            imageView = this.y;
            i = 0;
        } else {
            imageView = this.y;
            i = 8;
        }
        imageView.setVisibility(i);
        b(mainStatus);
    }

    public final void e(PanelDevice panelDevice) {
        PluginLog.INSTANCE.i("RectangleDeviceCardView", "bindPanelDevice: panelDevice=" + panelDevice);
        this.B = panelDevice;
        FontSizeUtils.updateFontSize(getContext(), this.w, this.z, com.oplus.deviceplugin.sdk.ui.adapter.d.h);
        RectangleDeviceCardView$$ExternalSyntheticLambda0 rectangleDeviceCardView$$ExternalSyntheticLambda0 = new RectangleDeviceCardView$$ExternalSyntheticLambda0();
        rectangleDeviceCardView$$ExternalSyntheticLambda0.f$0 = this;
        rectangleDeviceCardView$$ExternalSyntheticLambda0.f$1 = panelDevice;
        VarHandle.storeStoreFence();
        setOnClickListener(rectangleDeviceCardView$$ExternalSyntheticLambda0);
        RectangleDeviceCardView$$ExternalSyntheticLambda1 rectangleDeviceCardView$$ExternalSyntheticLambda1 = new RectangleDeviceCardView$$ExternalSyntheticLambda1();
        rectangleDeviceCardView$$ExternalSyntheticLambda1.f$0 = this;
        rectangleDeviceCardView$$ExternalSyntheticLambda1.f$1 = panelDevice;
        VarHandle.storeStoreFence();
        setOnLongClickListener(rectangleDeviceCardView$$ExternalSyntheticLambda1);
        g();
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x041c  */
    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g() {
        /*
            Method dump skipped, instructions count: 1114
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.deviceplugin.sdk.ui.view.separatecardview.RectangleDeviceCardView.g():void");
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d
    public CustomConfig getCustomConfig() {
        return this.u;
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d
    public int getShapeType() {
        return 1;
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d, android.view.View
    public String getTag() {
        return this.t;
    }

    public final void j() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.D;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.D) != null) {
            valueAnimator.cancel();
        }
        if (this.x.getVisibility() == 0) {
            PluginLog.INSTANCE.i("RectangleDeviceCardView", "showSubStatusLayout: statusLayout is Visible, return");
            return;
        }
        ValueAnimator subTitleShowAnimator = AnimatorHelper.INSTANCE.getSubTitleShowAnimator(new e(this), new f(this));
        subTitleShowAnimator.start();
        this.D = subTitleShowAnimator;
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        PluginLog.INSTANCE.i("RectangleDeviceCardView", "onConfigurationChanged");
        PanelDevice panelDevice = this.B;
        if (panelDevice != null) {
            e(panelDevice);
        }
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d
    public void setCustomConfig(CustomConfig customConfig) {
        this.u = customConfig;
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d
    public RectangleDeviceCardView getContentView() {
        return this.s;
    }

    public RectangleDeviceCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.s = this;
        this.t = "RectangleDeviceCardView";
        this.u = PluginUtils.getCustomConfig(getResources(), getResources().getConfiguration());
        View.inflate(getContext(), R.layout.rectangle_device_card_layout, this);
        this.v = (BatteryCircularProgressLayout) findViewById(R.id.rectangle_battery_circular);
        AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(R.id.rectangle_panel_title);
        this.w = appCompatTextView;
        this.x = (LinearLayout) findViewById(R.id.rectangle_device_status_layout);
        this.y = (ImageView) findViewById(R.id.rectangle_status_image);
        this.z = (AppCompatTextView) findViewById(R.id.rectangle_main_status);
        this.A = (TotalBatteryHorizontalProgressLayout) findViewById(R.id.rectangle_battery_horizontal);
        this.E = (ConstraintLayout) findViewById(R.id.rectangleCoLayout);
        if (SystemPropertiesUtils.INSTANCE.isBrandOnePlus()) {
            int iApplyDimension = (int) TypedValue.applyDimension(1, 13.0f, getResources().getDisplayMetrics());
            ViewGroup.LayoutParams layoutParams = appCompatTextView.getLayoutParams();
            if (layoutParams == null) {
                ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                throw null;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginEnd(iApplyDimension);
            appCompatTextView.setLayoutParams(marginLayoutParams);
        }
        PluginLog.INSTANCE.i("RectangleDeviceCardView", "init ");
        PluginUtils.initPressFeedback(getContext(), this);
    }

    public RectangleDeviceCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.s = this;
        this.t = "RectangleDeviceCardView";
        this.u = PluginUtils.getCustomConfig(getResources(), getResources().getConfiguration());
        View.inflate(getContext(), R.layout.rectangle_device_card_layout, this);
        this.v = (BatteryCircularProgressLayout) findViewById(R.id.rectangle_battery_circular);
        AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(R.id.rectangle_panel_title);
        this.w = appCompatTextView;
        this.x = (LinearLayout) findViewById(R.id.rectangle_device_status_layout);
        this.y = (ImageView) findViewById(R.id.rectangle_status_image);
        this.z = (AppCompatTextView) findViewById(R.id.rectangle_main_status);
        this.A = (TotalBatteryHorizontalProgressLayout) findViewById(R.id.rectangle_battery_horizontal);
        this.E = (ConstraintLayout) findViewById(R.id.rectangleCoLayout);
        if (SystemPropertiesUtils.INSTANCE.isBrandOnePlus()) {
            int iApplyDimension = (int) TypedValue.applyDimension(1, 13.0f, getResources().getDisplayMetrics());
            ViewGroup.LayoutParams layoutParams = appCompatTextView.getLayoutParams();
            if (layoutParams == null) {
                ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                throw null;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginEnd(iApplyDimension);
            appCompatTextView.setLayoutParams(marginLayoutParams);
        }
        PluginLog.INSTANCE.i("RectangleDeviceCardView", "init ");
        PluginUtils.initPressFeedback(getContext(), this);
    }
}
