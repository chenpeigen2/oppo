package com.oplus.keyguard.covermanager;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.oplusos.systemui.common.util.LogUtil;
import java.text.NumberFormat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusCoverBatteryMeterView extends LinearLayout implements BatteryController.BatteryStateChangeCallback {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusCoverBatteryMeterView";
    private BatteryController batteryController;
    private TextView batteryPercentText;
    private ImageView chargeIcon;
    public boolean charging;
    public int level;
    private ProgressBar progressBar;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusCoverBatteryMeterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        BatteryController batteryController = (BatteryController) DependencyEx.sDependency.getDependency(BatteryController.class);
        this.batteryController = batteryController;
        if (batteryController != null) {
            ((BatteryControllerImpl) batteryController).addCallback(this);
        }
    }

    @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
    public final void onBatteryLevelChanged(int i, boolean z, boolean z2) {
        boolean z3 = this.level == i && this.charging == z2;
        this.level = Math.min(Math.max(i, 0), 100);
        this.charging = z2;
        if (z3) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusCoverBatteryMeterView-->onBatteryLevelChanged nothing change return");
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("OplusCoverBatteryMeterView-->", "SystemUi--Keyguard", KeyguardLogger$$ExternalSyntheticOutline0.m("onBatteryLevelChanged change, level:", i, ", charging:", ", pluggedIn:", z2), z);
        }
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            progressBar.setProgress(i);
        }
        try {
            TextView textView = this.batteryPercentText;
            if (textView != null) {
                textView.setText(NumberFormat.getIntegerInstance().format(i) + "%");
            }
        } catch (NumberFormatException unused) {
            LogUtil.w$default("Keyguard", TAG, "NumberFormatException", null, 8);
        }
        ImageView imageView = this.chargeIcon;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        BatteryController batteryController = this.batteryController;
        if (batteryController != null) {
            ((BatteryControllerImpl) batteryController).removeCallback(this);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.progressBar = (ProgressBar) findViewById(R.id.stat_battery_view);
        this.batteryPercentText = (TextView) findViewById(R.id.battery_text);
        this.chargeIcon = (ImageView) findViewById(R.id.charge_icon);
    }
}
