package com.oplus.deviceplugin.sdk.ui.view.battery;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.deviceplugin.sdk.R$styleable;
import com.oplus.deviceplugin.sdk.entity.BatteryInfo;
import com.oplus.deviceplugin.sdk.utils.PlatformUtils;
import com.oplus.deviceplugin.sdk.utils.PluginLog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SingleHeadSetBatteryView extends ConstraintLayout {
    public final ProgressBar a;
    public final ImageView b;
    public final ImageView c;
    public final TextView d;
    public boolean e;
    public Integer f;

    public SingleHeadSetBatteryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = PlatformUtils.isGlobalThemeApplied(getContext().getResources());
        this.f = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID, 1.0f);
        View.inflate(getContext(), R.layout.single_battery_headset_layout, this);
        this.a = (ProgressBar) findViewById(R.id.progress);
        this.d = (TextView) findViewById(R.id.progress_text);
        this.b = (ImageView) findViewById(R.id.charging);
        this.c = (ImageView) findViewById(R.id.icon);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SingleBatteryView);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        typedArrayObtainStyledAttributes.recycle();
        setTypeIcon(drawable);
    }

    private final void setCharging(BatteryInfo batteryInfo) {
        this.b.setVisibility(batteryInfo.getCharge() ? 0 : 8);
    }

    private final void setTypeIcon(Drawable drawable) {
        ImageView imageView = this.c;
        if (drawable == null) {
            imageView.setVisibility(8);
        } else {
            imageView.setImageDrawable(drawable);
            this.c.setVisibility(0);
        }
    }

    public final void a(BatteryInfo batteryInfo, int i) throws Resources.NotFoundException {
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i("SingleHeadSetBatteryView", "setBattery");
        this.e = PlatformUtils.isGlobalThemeApplied(getContext().getResources());
        if (batteryInfo == null || batteryInfo.getValue() == 0) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        setCharging(batteryInfo);
        pluginLog.i("SingleHeadSetBatteryView", PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("refreshProgressBar isDarkTheme ", "  isGlobalTheme ", (getContext().getResources().getConfiguration().uiMode & 48) == 32, this.e));
        TextView textView = this.d;
        textView.setText(String.valueOf(batteryInfo.getValue()));
        textView.setTextColor(PlatformUtils.getAttrColor(textView.getContext(), R.attr.couiColorSecondNeutral));
        this.a.setVisibility(8);
        if (this.e) {
            Integer systemUIColor = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_TITLE, 1.0f);
            if (systemUIColor != null) {
                this.d.setTextColor(systemUIColor.intValue());
            }
            Integer num = this.f;
            if (num != null) {
                this.b.setColorFilter(num.intValue(), PorterDuff.Mode.SRC_IN);
            }
        }
        if ((getResources().getConfiguration().uiMode & 48) == 32) {
            this.b.setColorFilter((ColorFilter) null);
        }
        if (batteryInfo.getCharge()) {
            this.b.setVisibility(0);
            this.b.setImageResource(R.drawable.icon_charging);
        } else {
            int value = batteryInfo.getValue();
            ImageView imageView = this.b;
            if (value <= 20) {
                imageView.setVisibility(0);
                this.b.setImageDrawable(PlatformUtils.getDrawable(getContext(), R.drawable.state_low_power));
            } else {
                imageView.setVisibility(8);
            }
        }
        if (i == 0 || this.c.getVisibility() != 0) {
            return;
        }
        if (this.e) {
            Integer num2 = this.f;
            if (num2 != null) {
                this.c.setColorFilter(num2.intValue(), PorterDuff.Mode.SRC_IN);
            }
        } else {
            this.c.setColorFilter((ColorFilter) null);
        }
        this.c.setImageDrawable(PlatformUtils.getDrawable(getContext(), i));
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        PluginLog.INSTANCE.i("SingleHeadSetBatteryView", "onConfigurationChanged  " + (configuration != null && (configuration.uiMode & 48) == 32));
        this.e = PlatformUtils.isGlobalThemeApplied(getContext().getResources());
        Integer systemUIColor = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID, 1.0f);
        this.f = systemUIColor;
        if (this.e) {
            if (systemUIColor != null) {
                this.c.setColorFilter(systemUIColor.intValue(), PorterDuff.Mode.SRC_IN);
            }
            Integer systemUIColor2 = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_TITLE, 1.0f);
            if (systemUIColor2 != null) {
                this.d.setTextColor(systemUIColor2.intValue());
            }
            Integer num = this.f;
            if (num != null) {
                this.b.setColorFilter(num.intValue(), PorterDuff.Mode.SRC_IN);
            }
        }
        if ((getResources().getConfiguration().uiMode & 48) == 32) {
            this.c.setColorFilter((ColorFilter) null);
            this.b.setColorFilter((ColorFilter) null);
            this.d.setTextColor(PlatformUtils.getAttrColor(getContext(), R.attr.couiColorSecondNeutral));
        }
    }

    public SingleHeadSetBatteryView(Context context) {
        super(context);
        this.e = PlatformUtils.isGlobalThemeApplied(getContext().getResources());
        this.f = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID, 1.0f);
        View.inflate(getContext(), R.layout.single_battery_headset_layout, this);
        this.a = (ProgressBar) findViewById(R.id.progress);
        this.d = (TextView) findViewById(R.id.progress_text);
        this.b = (ImageView) findViewById(R.id.charging);
        this.c = (ImageView) findViewById(R.id.icon);
    }
}
