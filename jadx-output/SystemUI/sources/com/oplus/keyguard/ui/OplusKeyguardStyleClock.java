package com.oplus.keyguard.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.oplus.keyguard.compat.content.CompatContext;
import com.oplus.keyguard.plugin.BaseUIPlugin;
import com.oplus.keyguard.plugin.ClockPlugin;
import com.oplus.keyguard.plugin.KeyguardPlugin;
import com.oplus.keyguard.plugin.WidgetPlugin;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusKeyguardStyleClock extends FrameLayout {
    private final KeyguardPlugin keyguardPlugin;

    public /* synthetic */ OplusKeyguardStyleClock(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    public final BaseUIPlugin getBaseUIPlugin() {
        return this.keyguardPlugin.getBaseUIPlugin();
    }

    public final ClockPlugin getClockPlugin() {
        return this.keyguardPlugin.getClockPlugin();
    }

    public final KeyguardPlugin getKeyguardPlugin() {
        return this.keyguardPlugin;
    }

    public final WidgetPlugin getWidgetPlugin() {
        return this.keyguardPlugin.getWidgetPlugin();
    }

    public final void setUp(int i) {
        this.keyguardPlugin.setUp(CompatContext.getUserId(getContext()), i);
    }

    public final void transFrom(OplusKeyguardStyleClock oplusKeyguardStyleClock, int i, boolean z, boolean z2) {
        if (oplusKeyguardStyleClock != null) {
            this.keyguardPlugin.transFrom(oplusKeyguardStyleClock.keyguardPlugin, i, z, z2);
        }
    }

    public OplusKeyguardStyleClock(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public OplusKeyguardStyleClock(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public OplusKeyguardStyleClock(Context context) {
        this(context, null, 0, 14, 0);
    }

    public OplusKeyguardStyleClock(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.keyguardPlugin = new KeyguardPlugin(this);
    }
}
