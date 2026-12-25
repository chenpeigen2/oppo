package com.oplus.deviceplugin.sdk.ui.view.separatecardview;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.systemui.R;
import com.coui.appcompat.spotlight.COUISpotLightEffect;
import com.oplus.deviceplugin.sdk.entity.CustomConfig;
import com.oplus.deviceplugin.sdk.ui.view.drawable.g;
import com.oplus.deviceplugin.sdk.ui.view.drawable.h;
import com.oplus.deviceplugin.sdk.utils.GlobalManager;
import com.oplus.deviceplugin.sdk.utils.PlatformUtils;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import com.oplus.deviceplugin.sdk.utils.PluginUtils;
import com.oplus.systemui.plugins.drawable.PluginDrawable;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SquareEntranceCardView extends d {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final ImageView s;
    public final SquareEntranceCardView t;
    public final String u;
    public CustomConfig v;
    public final ConstraintLayout w;

    public SquareEntranceCardView(Context context) {
        super(context);
        this.t = this;
        this.u = "SquareEntranceCardView";
        this.v = PluginUtils.getCustomConfig(getResources(), getResources().getConfiguration());
        View.inflate(getContext(), R.layout.square_entrance_card_layout, this);
        this.s = (ImageView) findViewById(R.id.square_entrance_icon);
        this.w = (ConstraintLayout) findViewById(R.id.square_entrance_constraintLayout);
        g();
        SquareEntranceCardView$$ExternalSyntheticLambda0 squareEntranceCardView$$ExternalSyntheticLambda0 = new SquareEntranceCardView$$ExternalSyntheticLambda0();
        squareEntranceCardView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        setOnClickListener(squareEntranceCardView$$ExternalSyntheticLambda0);
        SquareEntranceCardView$$ExternalSyntheticLambda1 squareEntranceCardView$$ExternalSyntheticLambda1 = new SquareEntranceCardView$$ExternalSyntheticLambda1();
        squareEntranceCardView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        setOnLongClickListener(squareEntranceCardView$$ExternalSyntheticLambda1);
        PluginUtils.initPressFeedback(getContext(), this, 1.2f);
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
        pluginLog.i("SquareEntranceCardView", sbM.toString());
        if (this.b) {
            this.w.setBackground(d.a("status_square_card_bg_inactive"));
            a(this.w);
            i();
        } else if (this.a) {
            GlobalManager.Companion companion = GlobalManager.Companion;
            PluginDrawable pluginDrawableA = com.oplus.deviceplugin.sdk.ui.view.drawable.b.a(companion.getInstance().getSysUiContext(), this.w, h.a);
            setCornerRadiusToDrawable(pluginDrawableA);
            this.w.setBackground(pluginDrawableA);
            setBlurDrawable(pluginDrawableA);
            a(this.w, COUISpotLightEffect.SpotLightType.TYPE_TRANSPARENT_SMALL_1);
            pluginLog.i("SquareEntranceCardView", "refreshBlurUi");
            this.s.setColorFilter((ColorFilter) null);
            this.s.setImageDrawable(companion.getInstance().getPluginContext().getDrawable(R.drawable.icon_separate_default));
        } else {
            boolean z4 = this.c;
            ConstraintLayout constraintLayout = this.w;
            if (z4) {
                a(constraintLayout, R.color.light_os_high_separate_general_color, g.a, false);
                pluginLog.i("SquareEntranceCardView", "refreshBlurUi");
                this.s.setColorFilter((ColorFilter) null);
                this.s.setImageDrawable(GlobalManager.Companion.getInstance().getPluginContext().getDrawable(R.drawable.icon_separate_default));
            } else {
                a(constraintLayout);
                this.w.setOutlineProvider(getSmoothViewOutlineProvider());
                this.w.setClipToOutline(true);
                a(R.color.light_os_low_separate_unusable_color, this.w);
                i();
            }
        }
        a(this.w, 0);
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d
    public CustomConfig getCustomConfig() {
        return this.v;
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d
    public int getShapeType() {
        return 0;
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d, android.view.View
    public String getTag() {
        return this.u;
    }

    public final void i() throws Resources.NotFoundException {
        PluginLog.INSTANCE.i("SquareEntranceCardView", "refreshBlurDisableUi " + this.b);
        if (this.b) {
            Integer systemUIColor = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_UN, 1.0f);
            if (systemUIColor != null) {
                this.s.setColorFilter(systemUIColor.intValue());
            }
        } else {
            this.s.setColorFilter((ColorFilter) null);
        }
        this.s.setImageDrawable(GlobalManager.Companion.getInstance().getPluginContext().getDrawable(R.drawable.blur_disable_icon_separate_default));
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setGlobalTheme(PlatformUtils.isGlobalThemeApplied(getContext().getResources()));
        g();
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d
    public void setCustomConfig(CustomConfig customConfig) {
        this.v = customConfig;
    }

    @Override // com.oplus.deviceplugin.sdk.ui.view.separatecardview.d
    public SquareEntranceCardView getContentView() {
        return this.t;
    }

    public SquareEntranceCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.t = this;
        this.u = "SquareEntranceCardView";
        this.v = PluginUtils.getCustomConfig(getResources(), getResources().getConfiguration());
        View.inflate(getContext(), R.layout.square_entrance_card_layout, this);
        this.s = (ImageView) findViewById(R.id.square_entrance_icon);
        this.w = (ConstraintLayout) findViewById(R.id.square_entrance_constraintLayout);
        g();
        SquareEntranceCardView$$ExternalSyntheticLambda0 squareEntranceCardView$$ExternalSyntheticLambda0 = new SquareEntranceCardView$$ExternalSyntheticLambda0();
        squareEntranceCardView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        setOnClickListener(squareEntranceCardView$$ExternalSyntheticLambda0);
        SquareEntranceCardView$$ExternalSyntheticLambda1 squareEntranceCardView$$ExternalSyntheticLambda1 = new SquareEntranceCardView$$ExternalSyntheticLambda1();
        squareEntranceCardView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        setOnLongClickListener(squareEntranceCardView$$ExternalSyntheticLambda1);
        PluginUtils.initPressFeedback(getContext(), this, 1.2f);
    }

    public SquareEntranceCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.t = this;
        this.u = "SquareEntranceCardView";
        this.v = PluginUtils.getCustomConfig(getResources(), getResources().getConfiguration());
        View.inflate(getContext(), R.layout.square_entrance_card_layout, this);
        this.s = (ImageView) findViewById(R.id.square_entrance_icon);
        this.w = (ConstraintLayout) findViewById(R.id.square_entrance_constraintLayout);
        g();
        SquareEntranceCardView$$ExternalSyntheticLambda0 squareEntranceCardView$$ExternalSyntheticLambda0 = new SquareEntranceCardView$$ExternalSyntheticLambda0();
        squareEntranceCardView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        setOnClickListener(squareEntranceCardView$$ExternalSyntheticLambda0);
        SquareEntranceCardView$$ExternalSyntheticLambda1 squareEntranceCardView$$ExternalSyntheticLambda1 = new SquareEntranceCardView$$ExternalSyntheticLambda1();
        squareEntranceCardView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        setOnLongClickListener(squareEntranceCardView$$ExternalSyntheticLambda1);
        PluginUtils.initPressFeedback(getContext(), this, 1.2f);
    }
}
