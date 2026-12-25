package com.oplus.deviceplugin.sdk.ui.view.separatecardview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.systemui.R;
import com.coui.appcompat.spotlight.COUISpotLightEffect;
import com.oplus.deviceplugin.sdk.entity.CustomConfig;
import com.oplus.deviceplugin.sdk.entity.PanelState;
import com.oplus.deviceplugin.sdk.ui.panel.m;
import com.oplus.deviceplugin.sdk.ui.view.drawable.g;
import com.oplus.deviceplugin.sdk.ui.view.drawable.h;
import com.oplus.deviceplugin.sdk.utils.FontSizeUtils;
import com.oplus.deviceplugin.sdk.utils.GlobalManager;
import com.oplus.deviceplugin.sdk.utils.PlatformUtils;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import com.oplus.deviceplugin.sdk.utils.PluginUtils;
import com.oplus.deviceplugin.sdk.utils.SystemPropertiesUtils;
import com.oplus.systemui.plugins.drawable.PluginDrawable;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NoDeviceEntranceCardView extends d {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final ImageView A;
    public final ConstraintLayout B;
    public boolean C;
    public final NoDeviceEntranceCardView s;
    public final String t;
    public CustomConfig u;
    public final ImageView v;
    public final AppCompatTextView w;
    public final AppCompatTextView x;
    public final ImageView y;
    public final ImageView z;

    public NoDeviceEntranceCardView(Context context) {
        Context context2;
        int i;
        super(context);
        this.s = this;
        this.t = "NoDeviceEntranceCardView";
        this.u = PluginUtils.getCustomConfig(getResources(), getResources().getConfiguration());
        if (SystemPropertiesUtils.INSTANCE.isRegionDomestic()) {
            context2 = getContext();
            i = R.layout.no_device_card_layout;
        } else {
            context2 = getContext();
            i = R.layout.no_device_card_layout_export;
        }
        View.inflate(context2, i, this);
        this.v = (ImageView) findViewById(R.id.no_device_space_icon);
        this.w = (AppCompatTextView) findViewById(R.id.no_entrance_title);
        this.x = (AppCompatTextView) findViewById(R.id.no_entrance_title_dec);
        this.y = (ImageView) findViewById(R.id.no_device_first_icon);
        this.z = (ImageView) findViewById(R.id.no_device_second_icon);
        this.A = (ImageView) findViewById(R.id.no_device_third_icon);
        this.B = (ConstraintLayout) findViewById(R.id.no_device_constraintLayout);
        g();
        NoDeviceEntranceCardView$$ExternalSyntheticLambda0 noDeviceEntranceCardView$$ExternalSyntheticLambda0 = new NoDeviceEntranceCardView$$ExternalSyntheticLambda0();
        noDeviceEntranceCardView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        setOnClickListener(noDeviceEntranceCardView$$ExternalSyntheticLambda0);
        NoDeviceEntranceCardView$$ExternalSyntheticLambda1 noDeviceEntranceCardView$$ExternalSyntheticLambda1 = new NoDeviceEntranceCardView$$ExternalSyntheticLambda1();
        noDeviceEntranceCardView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        setOnLongClickListener(noDeviceEntranceCardView$$ExternalSyntheticLambda1);
        PluginUtils.initPressFeedback(getContext(), this, 1.05f);
    }

    public static final void a(NoDeviceEntranceCardView noDeviceEntranceCardView) {
        if (noDeviceEntranceCardView.x.getVisibility() == 0 && StringsKt__StringsJVMKt.contentEquals(noDeviceEntranceCardView.x.getText(), noDeviceEntranceCardView.getContext().getResources().getString(R.string.click_add_device))) {
            PluginLog.INSTANCE.i("NoDeviceEntranceCardView", "click jumpToDiscoveryPage");
            noDeviceEntranceCardView.e();
        } else {
            PluginLog.INSTANCE.i("NoDeviceEntranceCardView", "click jumpToHomePage");
            noDeviceEntranceCardView.f();
        }
    }

    /* JADX WARN: Type inference failed for: r2v9, types: [T, java.lang.String] */
    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d
    public final void g() {
        Resources resources;
        int i;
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
        pluginLog.i("NoDeviceEntranceCardView", sbM.toString());
        AppCompatTextView appCompatTextView = this.w;
        GlobalManager.Companion companion = GlobalManager.Companion;
        appCompatTextView.setText(companion.getInstance().getPluginContext().getString(R.string.device_space));
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        PanelState panelState = m.C;
        if (panelState == null || panelState == PanelState.PRIVACY) {
            resources = getContext().getResources();
            i = R.string.click_use;
        } else {
            resources = getContext().getResources();
            i = R.string.click_add_device;
        }
        ref$ObjectRef.element = resources.getString(i);
        FontSizeUtils.updateFontSize(getContext(), this.w, this.x, com.oplus.deviceplugin.sdk.ui.adapter.d.h);
        if (!this.b) {
            if (this.a) {
                PluginDrawable pluginDrawableA = com.oplus.deviceplugin.sdk.ui.view.drawable.b.a(companion.getInstance().getSysUiContext(), this.B, h.a);
                setCornerRadiusToDrawable(pluginDrawableA);
                this.B.setBackground(pluginDrawableA);
                this.B.getBackground();
                setBlurDrawable(pluginDrawableA);
                if (PlatformUtils.isEditModeGlobalThemeApplied(getResources())) {
                    this.C = PlatformUtils.getIsEditMode();
                }
                a(this.B, COUISpotLightEffect.SpotLightType.TYPE_TRANSPARENT_MEDIUM_1);
            } else {
                boolean z4 = this.c;
                ConstraintLayout constraintLayout = this.B;
                if (z4) {
                    a(constraintLayout, R.color.light_os_high_separate_general_color, g.b, false);
                    this.C = false;
                } else {
                    a(constraintLayout);
                    this.B.setOutlineProvider(getSmoothViewOutlineProvider());
                    this.B.setClipToOutline(true);
                    a(R.color.light_os_low_separate_unusable_color, this.B);
                    this.C = false;
                }
            }
            j();
            this.B.getBackground();
            a(this.B, 0);
            AppCompatTextView appCompatTextView2 = this.x;
            NoDeviceEntranceCardView$$ExternalSyntheticLambda2 noDeviceEntranceCardView$$ExternalSyntheticLambda2 = new NoDeviceEntranceCardView$$ExternalSyntheticLambda2();
            noDeviceEntranceCardView$$ExternalSyntheticLambda2.f$0 = this;
            noDeviceEntranceCardView$$ExternalSyntheticLambda2.f$1 = ref$ObjectRef;
            VarHandle.storeStoreFence();
            appCompatTextView2.post(noDeviceEntranceCardView$$ExternalSyntheticLambda2);
        }
        Drawable drawableA = d.a("status_nodevice_card_bg_inactive");
        if (this.C) {
            this.C = false;
        }
        this.B.setBackground(drawableA);
        a(this.B);
        i();
        this.B.getBackground();
        a(this.B, 0);
        AppCompatTextView appCompatTextView22 = this.x;
        NoDeviceEntranceCardView$$ExternalSyntheticLambda2 noDeviceEntranceCardView$$ExternalSyntheticLambda22 = new NoDeviceEntranceCardView$$ExternalSyntheticLambda2();
        noDeviceEntranceCardView$$ExternalSyntheticLambda22.f$0 = this;
        noDeviceEntranceCardView$$ExternalSyntheticLambda22.f$1 = ref$ObjectRef;
        VarHandle.storeStoreFence();
        appCompatTextView22.post(noDeviceEntranceCardView$$ExternalSyntheticLambda22);
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d
    public CustomConfig getCustomConfig() {
        return this.u;
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d
    public int getShapeType() {
        return 3;
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d, android.view.View
    public String getTag() {
        return this.t;
    }

    public final void i() throws Resources.NotFoundException {
        PluginLog.INSTANCE.i("NoDeviceEntranceCardView", "refreshBlurDisableUi");
        if (this.b) {
            Integer systemUIColor = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_UN, 1.0f);
            if (systemUIColor != null) {
                int iIntValue = systemUIColor.intValue();
                ImageView imageView = this.v;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                imageView.setColorFilter(iIntValue, mode);
                this.y.setColorFilter(iIntValue, mode);
                this.z.setColorFilter(iIntValue, mode);
                this.A.setColorFilter(iIntValue, mode);
            }
            Integer systemUIColor2 = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_UNTITLE, 1.0f);
            if (systemUIColor2 != null) {
                int iIntValue2 = systemUIColor2.intValue();
                this.w.setTextColor(iIntValue2);
                this.x.setTextColor(iIntValue2);
            }
        } else {
            this.v.setColorFilter((ColorFilter) null);
            this.y.setColorFilter((ColorFilter) null);
            this.z.setColorFilter((ColorFilter) null);
            this.A.setColorFilter((ColorFilter) null);
            AppCompatTextView appCompatTextView = this.w;
            GlobalManager.Companion companion = GlobalManager.Companion;
            appCompatTextView.setTextColor(companion.getInstance().getPluginContext().getColor(R.color.blur_disable_separate_title_text_normal));
            this.x.setTextColor(companion.getInstance().getPluginContext().getColor(R.color.blur_disable_separate_summary_text_not_in_use));
        }
        ImageView imageView2 = this.v;
        GlobalManager.Companion companion2 = GlobalManager.Companion;
        imageView2.setBackground(companion2.getInstance().getPluginContext().getDrawable(R.drawable.blur_disable_icon_separate_default));
        ImageView imageView3 = this.y;
        Context pluginContext = companion2.getInstance().getPluginContext();
        SystemPropertiesUtils systemPropertiesUtils = SystemPropertiesUtils.INSTANCE;
        imageView3.setBackground(pluginContext.getDrawable(systemPropertiesUtils.isRegionDomestic() ? R.drawable.blur_disable_icon_separate_default_ear : R.drawable.fix_no_device_headset_solid));
        this.z.setBackground(companion2.getInstance().getPluginContext().getDrawable(systemPropertiesUtils.isRegionDomestic() ? R.drawable.blur_disable_icon_separate_default_pad : R.drawable.fix_no_device_pad_solid));
        this.A.setBackground(companion2.getInstance().getPluginContext().getDrawable(systemPropertiesUtils.isRegionDomestic() ? R.drawable.blur_disable_icon_separate_default_watch : R.drawable.fix_no_device_notebook_solid));
    }

    public final void j() {
        PluginLog.INSTANCE.i("NoDeviceEntranceCardView", "refreshBlurUi");
        this.v.setColorFilter((ColorFilter) null);
        this.y.setColorFilter((ColorFilter) null);
        this.z.setColorFilter((ColorFilter) null);
        this.A.setColorFilter((ColorFilter) null);
        ImageView imageView = this.v;
        GlobalManager.Companion companion = GlobalManager.Companion;
        imageView.setBackground(companion.getInstance().getPluginContext().getDrawable(R.drawable.icon_separate_default));
        ImageView imageView2 = this.y;
        Context pluginContext = companion.getInstance().getPluginContext();
        SystemPropertiesUtils systemPropertiesUtils = SystemPropertiesUtils.INSTANCE;
        imageView2.setBackground(pluginContext.getDrawable(systemPropertiesUtils.isRegionDomestic() ? R.drawable.icon_separate_default_ear : R.drawable.fix_no_device_headset));
        this.z.setBackground(companion.getInstance().getPluginContext().getDrawable(systemPropertiesUtils.isRegionDomestic() ? R.drawable.icon_separate_default_pad : R.drawable.fix_no_device_pad));
        this.A.setBackground(companion.getInstance().getPluginContext().getDrawable(systemPropertiesUtils.isRegionDomestic() ? R.drawable.icon_separate_default_watch : R.drawable.fix_no_device_notebook));
        this.w.setTextColor(companion.getInstance().getPluginContext().getColor(R.color.separate_title_text_not_in_use));
        this.x.setTextColor(companion.getInstance().getPluginContext().getColor(R.color.separate_summary_text_not_in_use));
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d
    public void setCustomConfig(CustomConfig customConfig) {
        this.u = customConfig;
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d
    public NoDeviceEntranceCardView getContentView() {
        return this.s;
    }

    public NoDeviceEntranceCardView(Context context, AttributeSet attributeSet) {
        Context context2;
        int i;
        super(context, attributeSet);
        this.s = this;
        this.t = "NoDeviceEntranceCardView";
        this.u = PluginUtils.getCustomConfig(getResources(), getResources().getConfiguration());
        if (SystemPropertiesUtils.INSTANCE.isRegionDomestic()) {
            context2 = getContext();
            i = R.layout.no_device_card_layout;
        } else {
            context2 = getContext();
            i = R.layout.no_device_card_layout_export;
        }
        View.inflate(context2, i, this);
        this.v = (ImageView) findViewById(R.id.no_device_space_icon);
        this.w = (AppCompatTextView) findViewById(R.id.no_entrance_title);
        this.x = (AppCompatTextView) findViewById(R.id.no_entrance_title_dec);
        this.y = (ImageView) findViewById(R.id.no_device_first_icon);
        this.z = (ImageView) findViewById(R.id.no_device_second_icon);
        this.A = (ImageView) findViewById(R.id.no_device_third_icon);
        this.B = (ConstraintLayout) findViewById(R.id.no_device_constraintLayout);
        g();
        NoDeviceEntranceCardView$$ExternalSyntheticLambda0 noDeviceEntranceCardView$$ExternalSyntheticLambda0 = new NoDeviceEntranceCardView$$ExternalSyntheticLambda0();
        noDeviceEntranceCardView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        setOnClickListener(noDeviceEntranceCardView$$ExternalSyntheticLambda0);
        NoDeviceEntranceCardView$$ExternalSyntheticLambda1 noDeviceEntranceCardView$$ExternalSyntheticLambda1 = new NoDeviceEntranceCardView$$ExternalSyntheticLambda1();
        noDeviceEntranceCardView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        setOnLongClickListener(noDeviceEntranceCardView$$ExternalSyntheticLambda1);
        PluginUtils.initPressFeedback(getContext(), this, 1.05f);
    }

    public NoDeviceEntranceCardView(Context context, AttributeSet attributeSet, int i) {
        Context context2;
        int i2;
        super(context, attributeSet, i);
        this.s = this;
        this.t = "NoDeviceEntranceCardView";
        this.u = PluginUtils.getCustomConfig(getResources(), getResources().getConfiguration());
        if (SystemPropertiesUtils.INSTANCE.isRegionDomestic()) {
            context2 = getContext();
            i2 = R.layout.no_device_card_layout;
        } else {
            context2 = getContext();
            i2 = R.layout.no_device_card_layout_export;
        }
        View.inflate(context2, i2, this);
        this.v = (ImageView) findViewById(R.id.no_device_space_icon);
        this.w = (AppCompatTextView) findViewById(R.id.no_entrance_title);
        this.x = (AppCompatTextView) findViewById(R.id.no_entrance_title_dec);
        this.y = (ImageView) findViewById(R.id.no_device_first_icon);
        this.z = (ImageView) findViewById(R.id.no_device_second_icon);
        this.A = (ImageView) findViewById(R.id.no_device_third_icon);
        this.B = (ConstraintLayout) findViewById(R.id.no_device_constraintLayout);
        g();
        NoDeviceEntranceCardView$$ExternalSyntheticLambda0 noDeviceEntranceCardView$$ExternalSyntheticLambda0 = new NoDeviceEntranceCardView$$ExternalSyntheticLambda0();
        noDeviceEntranceCardView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        setOnClickListener(noDeviceEntranceCardView$$ExternalSyntheticLambda0);
        NoDeviceEntranceCardView$$ExternalSyntheticLambda1 noDeviceEntranceCardView$$ExternalSyntheticLambda1 = new NoDeviceEntranceCardView$$ExternalSyntheticLambda1();
        noDeviceEntranceCardView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        setOnLongClickListener(noDeviceEntranceCardView$$ExternalSyntheticLambda1);
        PluginUtils.initPressFeedback(getContext(), this, 1.05f);
    }
}
