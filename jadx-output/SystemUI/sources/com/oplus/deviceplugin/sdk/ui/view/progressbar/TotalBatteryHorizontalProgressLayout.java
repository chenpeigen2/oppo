package com.oplus.deviceplugin.sdk.ui.view.progressbar;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.oplus.deviceplugin.sdk.utils.DisplayUtils;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TotalBatteryHorizontalProgressLayout extends LinearLayout {
    public final E a;
    public final E b;

    public TotalBatteryHorizontalProgressLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        E e = new E(context);
        this.a = e;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginEnd(DisplayUtils.lockDpi(2.0f, context));
        addView(e, layoutParams);
        E e2 = new E(context);
        this.b = e2;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMarginStart(DisplayUtils.lockDpi(2.0f, context));
        addView(e2, layoutParams2);
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i("TotalBatteryHorizontalProgressLayout", "Layouts initialized");
        pluginLog.i("TotalBatteryHorizontalProgressLayout", "init");
    }

    public TotalBatteryHorizontalProgressLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public TotalBatteryHorizontalProgressLayout(Context context) {
        this(context, null, 0, 6, null);
    }

    public /* synthetic */ TotalBatteryHorizontalProgressLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
