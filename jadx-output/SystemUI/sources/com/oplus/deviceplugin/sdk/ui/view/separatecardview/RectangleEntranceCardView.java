package com.oplus.deviceplugin.sdk.ui.view.separatecardview;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.ColorFilter;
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
import com.oplus.systemui.plugins.drawable.PluginDrawable;
import java.lang.invoke.VarHandle;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class RectangleEntranceCardView extends d {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final RectangleEntranceCardView s;
    public final String t;
    public CustomConfig u;
    public final ImageView v;
    public final AppCompatTextView w;
    public final AppCompatTextView x;
    public final ConstraintLayout y;

    public RectangleEntranceCardView(Context context) throws Resources.NotFoundException {
        super(context);
        this.s = this;
        this.t = "RectangleEntranceCardView";
        this.u = PluginUtils.getCustomConfig(getResources(), getResources().getConfiguration());
        View.inflate(getContext(), R.layout.rectangle_entrance_card_layout, this);
        this.v = (ImageView) findViewById(R.id.rectangle_entrance_icon);
        this.w = (AppCompatTextView) findViewById(R.id.rectangle_entrance_title);
        this.x = (AppCompatTextView) findViewById(R.id.rectangle_entrance_title_dec);
        this.y = (ConstraintLayout) findViewById(R.id.rectangle_entrance_constraintLayout);
        PluginLog.INSTANCE.i("RectangleEntranceCardView", "init");
        g();
        RectangleEntranceCardView$$ExternalSyntheticLambda0 rectangleEntranceCardView$$ExternalSyntheticLambda0 = new RectangleEntranceCardView$$ExternalSyntheticLambda0();
        rectangleEntranceCardView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        setOnClickListener(rectangleEntranceCardView$$ExternalSyntheticLambda0);
        RectangleEntranceCardView$$ExternalSyntheticLambda1 rectangleEntranceCardView$$ExternalSyntheticLambda1 = new RectangleEntranceCardView$$ExternalSyntheticLambda1();
        rectangleEntranceCardView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        setOnLongClickListener(rectangleEntranceCardView$$ExternalSyntheticLambda1);
        PluginUtils.initPressFeedback(getContext(), this);
    }

    public static final void a(RectangleEntranceCardView rectangleEntranceCardView) {
        if (rectangleEntranceCardView.x.getVisibility() == 0 && StringsKt__StringsJVMKt.contentEquals(rectangleEntranceCardView.x.getText(), rectangleEntranceCardView.getContext().getResources().getString(R.string.click_add_device))) {
            PluginLog.INSTANCE.i("RectangleEntranceCardView", "click jump To DiscoveryPage");
            rectangleEntranceCardView.e();
        } else {
            PluginLog.INSTANCE.i("RectangleEntranceCardView", "long click jumpToHomePage");
            rectangleEntranceCardView.f();
        }
    }

    public static final void a$1(RectangleEntranceCardView rectangleEntranceCardView) throws Resources.NotFoundException {
        AppCompatTextView appCompatTextView;
        int i;
        String entranceTitleDec = rectangleEntranceCardView.getEntranceTitleDec();
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i("RectangleEntranceCardView", "entranceTitleDecString " + entranceTitleDec);
        if (entranceTitleDec.length() == 0) {
            pluginLog.w("RectangleEntranceCardView", "Entrance title length exceeds limit");
            appCompatTextView = rectangleEntranceCardView.x;
            i = 8;
        } else {
            rectangleEntranceCardView.x.setText(entranceTitleDec);
            appCompatTextView = rectangleEntranceCardView.x;
            i = 0;
        }
        appCompatTextView.setVisibility(i);
    }

    private final String getEntranceTitleDec() throws Resources.NotFoundException {
        Resources resources;
        int i;
        PanelState panelState = m.C;
        if (panelState == null || panelState == PanelState.PRIVACY) {
            resources = getContext().getResources();
            i = R.string.click_use;
        } else {
            resources = getContext().getResources();
            i = R.string.click_add_device;
        }
        String string = resources.getString(i);
        AppCompatTextView appCompatTextView = this.x;
        string.getClass();
        return FontSizeUtils.isTextLengthExceedLimit(appCompatTextView, string) ? "" : string;
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d
    public final void g() throws Resources.NotFoundException {
        h();
        setGlobalTheme(PlatformUtils.isGlobalThemeApplied(getResources()));
        setBlurEnable(PlatformUtils.isBlurEnable(getContext(), getResources()));
        setLightBlur(PlatformUtils.isLightBlurEnable(getContext(), getResources()));
        PluginLog pluginLog = PluginLog.INSTANCE;
        boolean z = this.b;
        boolean z2 = this.a;
        boolean z3 = this.c;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("refreshCard isGlobalTheme = ", " isBlurEnable = ", " isLightBlur = ", z, z2);
        sbM.append(z3);
        pluginLog.i("RectangleEntranceCardView", sbM.toString());
        AppCompatTextView appCompatTextView = this.w;
        GlobalManager.Companion companion = GlobalManager.Companion;
        appCompatTextView.setText(companion.getInstance().getPluginContext().getString(R.string.device_space));
        if (this.b) {
            this.y.setBackground(d.a("status_rectangle_card_bg_inactive"));
            a(this.y);
            i();
        } else {
            if (this.a) {
                PluginDrawable pluginDrawableA = com.oplus.deviceplugin.sdk.ui.view.drawable.b.a(companion.getInstance().getSysUiContext(), this.y, h.a);
                setCornerRadiusToDrawable(pluginDrawableA);
                this.y.setBackground(pluginDrawableA);
                setBlurDrawable(pluginDrawableA);
                a(this.y, COUISpotLightEffect.SpotLightType.TYPE_TRANSPARENT_MEDIUM_1);
            } else {
                boolean z4 = this.c;
                ConstraintLayout constraintLayout = this.y;
                if (z4) {
                    a(constraintLayout, R.color.light_os_high_separate_general_color, g.b, false);
                } else {
                    a(constraintLayout);
                    this.y.setOutlineProvider(getSmoothViewOutlineProvider());
                    this.y.setClipToOutline(true);
                    a(R.color.light_os_low_separate_unusable_color, this.y);
                    i();
                }
            }
            pluginLog.i("RectangleEntranceCardView", "refreshBlurUi");
            this.v.setColorFilter((ColorFilter) null);
            this.v.setBackground(companion.getInstance().getPluginContext().getDrawable(R.drawable.icon_separate_default));
            this.w.setTextColor(companion.getInstance().getPluginContext().getColor(R.color.separate_title_text_normal));
            this.x.setTextColor(companion.getInstance().getPluginContext().getColor(R.color.rectangle_title_text_hint));
        }
        FontSizeUtils.updateFontSize(getContext(), this.w, this.x, com.oplus.deviceplugin.sdk.ui.adapter.d.h);
        a(this.y, 2);
        boolean z5 = m.E;
        AppCompatTextView appCompatTextView2 = this.x;
        if (z5) {
            appCompatTextView2.setVisibility(8);
            return;
        }
        RectangleEntranceCardView$$ExternalSyntheticLambda2 rectangleEntranceCardView$$ExternalSyntheticLambda2 = new RectangleEntranceCardView$$ExternalSyntheticLambda2();
        rectangleEntranceCardView$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        appCompatTextView2.post(rectangleEntranceCardView$$ExternalSyntheticLambda2);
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

    public final void i() throws Resources.NotFoundException {
        PluginLog.INSTANCE.i("RectangleEntranceCardView", "refreshBlurDisableUi  isGlobalTheme " + this.b);
        if (this.b) {
            Integer systemUIColor = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_UN, 1.0f);
            if (systemUIColor != null) {
                this.v.setColorFilter(systemUIColor.intValue());
            }
            Integer systemUIColor2 = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_UNTITLE, 1.0f);
            if (systemUIColor2 != null) {
                int iIntValue = systemUIColor2.intValue();
                this.w.setTextColor(iIntValue);
                this.x.setTextColor(iIntValue);
            }
        } else {
            this.v.setColorFilter((ColorFilter) null);
            AppCompatTextView appCompatTextView = this.w;
            GlobalManager.Companion companion = GlobalManager.Companion;
            appCompatTextView.setTextColor(companion.getInstance().getPluginContext().getColor(R.color.blur_disable_separate_title_text_normal));
            this.x.setTextColor(companion.getInstance().getPluginContext().getColor(R.color.blur_disable_separate_summary_text_not_in_use));
        }
        this.v.setBackground(GlobalManager.Companion.getInstance().getPluginContext().getDrawable(R.drawable.blur_disable_icon_separate_default));
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d, android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        setGlobalTheme(PlatformUtils.isGlobalThemeApplied(getContext().getResources()));
        g();
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d
    public void setCustomConfig(CustomConfig customConfig) {
        this.u = customConfig;
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d
    public RectangleEntranceCardView getContentView() {
        return this.s;
    }

    public RectangleEntranceCardView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.s = this;
        this.t = "RectangleEntranceCardView";
        this.u = PluginUtils.getCustomConfig(getResources(), getResources().getConfiguration());
        View.inflate(getContext(), R.layout.rectangle_entrance_card_layout, this);
        this.v = (ImageView) findViewById(R.id.rectangle_entrance_icon);
        this.w = (AppCompatTextView) findViewById(R.id.rectangle_entrance_title);
        this.x = (AppCompatTextView) findViewById(R.id.rectangle_entrance_title_dec);
        this.y = (ConstraintLayout) findViewById(R.id.rectangle_entrance_constraintLayout);
        PluginLog.INSTANCE.i("RectangleEntranceCardView", "init");
        g();
        RectangleEntranceCardView$$ExternalSyntheticLambda0 rectangleEntranceCardView$$ExternalSyntheticLambda0 = new RectangleEntranceCardView$$ExternalSyntheticLambda0();
        rectangleEntranceCardView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        setOnClickListener(rectangleEntranceCardView$$ExternalSyntheticLambda0);
        RectangleEntranceCardView$$ExternalSyntheticLambda1 rectangleEntranceCardView$$ExternalSyntheticLambda1 = new RectangleEntranceCardView$$ExternalSyntheticLambda1();
        rectangleEntranceCardView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        setOnLongClickListener(rectangleEntranceCardView$$ExternalSyntheticLambda1);
        PluginUtils.initPressFeedback(getContext(), this);
    }

    public RectangleEntranceCardView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.s = this;
        this.t = "RectangleEntranceCardView";
        this.u = PluginUtils.getCustomConfig(getResources(), getResources().getConfiguration());
        View.inflate(getContext(), R.layout.rectangle_entrance_card_layout, this);
        this.v = (ImageView) findViewById(R.id.rectangle_entrance_icon);
        this.w = (AppCompatTextView) findViewById(R.id.rectangle_entrance_title);
        this.x = (AppCompatTextView) findViewById(R.id.rectangle_entrance_title_dec);
        this.y = (ConstraintLayout) findViewById(R.id.rectangle_entrance_constraintLayout);
        PluginLog.INSTANCE.i("RectangleEntranceCardView", "init");
        g();
        RectangleEntranceCardView$$ExternalSyntheticLambda0 rectangleEntranceCardView$$ExternalSyntheticLambda0 = new RectangleEntranceCardView$$ExternalSyntheticLambda0();
        rectangleEntranceCardView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        setOnClickListener(rectangleEntranceCardView$$ExternalSyntheticLambda0);
        RectangleEntranceCardView$$ExternalSyntheticLambda1 rectangleEntranceCardView$$ExternalSyntheticLambda1 = new RectangleEntranceCardView$$ExternalSyntheticLambda1();
        rectangleEntranceCardView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        setOnLongClickListener(rectangleEntranceCardView$$ExternalSyntheticLambda1);
        PluginUtils.initPressFeedback(getContext(), this);
    }
}
