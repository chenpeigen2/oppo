package com.oplus.deviceplugin.sdk.ui.view.battery;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.deviceplugin.sdk.R$styleable;
import com.oplus.deviceplugin.sdk.entity.BatteryInfo;
import com.oplus.deviceplugin.sdk.utils.PlatformUtils;
import com.oplus.deviceplugin.sdk.utils.PluginLog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SingleBatteryView extends ConstraintLayout {
    public final ProgressBar a;
    public final ImageView b;
    public final TextView c;

    public SingleBatteryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View.inflate(getContext(), R.layout.battery_single_layout, this);
        this.a = (ProgressBar) findViewById(R.id.progress);
        this.c = (TextView) findViewById(R.id.progress_text);
        this.b = (ImageView) findViewById(R.id.charging);
        context.obtainStyledAttributes(attributeSet, R$styleable.SingleBatteryView).recycle();
    }

    public static Drawable a(Drawable drawable, boolean z) {
        Integer systemUIColor;
        if (drawable == null) {
            return null;
        }
        if (!z || (systemUIColor = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID, 1.0f)) == null) {
            drawable.setColorFilter(null);
            return drawable;
        }
        drawable.setColorFilter(systemUIColor.intValue(), PorterDuff.Mode.SRC_IN);
        return drawable;
    }

    public final void setBattery(BatteryInfo batteryInfo) throws Resources.NotFoundException {
        if (batteryInfo == null || batteryInfo.getValue() == 0) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        boolean zIsGlobalThemeApplied = PlatformUtils.isGlobalThemeApplied(getResources());
        PluginLog pluginLog = PluginLog.INSTANCE;
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("refreshProgressBar charge=", batteryInfo.getValue(), " value=", " isGlobalTheme=", batteryInfo.getCharge());
        sbM.append(zIsGlobalThemeApplied);
        pluginLog.d("SingleBatteryView", sbM.toString());
        ProgressBar progressBar = this.a;
        Drawable drawable = PlatformUtils.getDrawable(getContext(), R.drawable.single_stat_battery);
        progressBar.setForeground(a(drawable != null ? drawable.mutate() : null, zIsGlobalThemeApplied));
        this.a.setProgress(batteryInfo.getValue());
        int i = batteryInfo.getCharge() ? R.drawable.single_battery_progress_bar_bg_charging : batteryInfo.getValue() <= 20 ? R.drawable.single_battery_progress_bar_bg_warming : R.drawable.single_battery_progress_bar_bg;
        ProgressBar progressBar2 = this.a;
        Drawable drawable2 = PlatformUtils.getDrawable(getContext(), i);
        progressBar2.setProgressDrawable(a(drawable2 != null ? drawable2.mutate() : null, zIsGlobalThemeApplied));
        boolean charge = batteryInfo.getCharge();
        ImageView imageView = this.b;
        if (charge) {
            imageView.setColorFilter((ColorFilter) null);
            ImageView imageView2 = this.b;
            Drawable drawable3 = PlatformUtils.getDrawable(getContext(), R.drawable.battery_charge_bolt);
            imageView2.setImageDrawable(a(drawable3 != null ? drawable3.mutate() : null, zIsGlobalThemeApplied));
            this.b.setVisibility(0);
        } else {
            imageView.setVisibility(8);
            this.b.setColorFilter((ColorFilter) null);
        }
        this.c.setText(String.valueOf(batteryInfo.getValue()));
        if (!zIsGlobalThemeApplied) {
            this.c.setTextColor(PlatformUtils.getAttrColor(getContext(), R.attr.couiColorSecondNeutral));
            return;
        }
        Integer systemUIColor = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_TITLE, 1.0f);
        if (systemUIColor != null) {
            this.c.setTextColor(systemUIColor.intValue());
        }
    }

    public SingleBatteryView(Context context) {
        super(context);
        View.inflate(getContext(), R.layout.battery_single_layout, this);
        this.a = (ProgressBar) findViewById(R.id.progress);
        this.c = (TextView) findViewById(R.id.progress_text);
        this.b = (ImageView) findViewById(R.id.charging);
    }
}
