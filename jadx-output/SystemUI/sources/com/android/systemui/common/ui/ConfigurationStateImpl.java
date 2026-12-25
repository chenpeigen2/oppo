package com.android.systemui.common.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.ConfigurationControllerExtKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ConfigurationStateImpl implements ConfigurationState {
    private final ConfigurationController configurationController;
    private final Context context;
    public final LayoutInflater layoutInflater;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        ConfigurationStateImpl create(Context context, ConfigurationController configurationController);
    }

    public ConfigurationStateImpl(ConfigurationController configurationController, Context context) {
        this.configurationController = configurationController;
        this.context = context;
        this.layoutInflater = LayoutInflater.from(context);
    }

    @Override // com.android.systemui.common.ui.ConfigurationState
    public Flow getColorAttr(int i, int i2) {
        Flow flowOnStart = FlowKt.onStart(ConfigurationControllerExtKt.getOnThemeChanged(this.configurationController), new ConfigurationStateImpl$getColorAttr$$inlined$emitOnStart$1(2, null));
        ConfigurationStateImpl$getColorAttr$$inlined$map$1 configurationStateImpl$getColorAttr$$inlined$map$1 = new ConfigurationStateImpl$getColorAttr$$inlined$map$1();
        configurationStateImpl$getColorAttr$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        configurationStateImpl$getColorAttr$$inlined$map$1.this$0 = this;
        configurationStateImpl$getColorAttr$$inlined$map$1.$id$inlined = i;
        configurationStateImpl$getColorAttr$$inlined$map$1.$defaultValue$inlined = i2;
        VarHandle.storeStoreFence();
        return configurationStateImpl$getColorAttr$$inlined$map$1;
    }

    @Override // com.android.systemui.common.ui.ConfigurationState
    public Flow getDimensionPixelOffset(int i) {
        Flow flowOnStart = FlowKt.onStart(ConfigurationControllerExtKt.getOnDensityOrFontScaleChanged(this.configurationController), new ConfigurationStateImpl$getDimensionPixelOffset$$inlined$emitOnStart$1(2, null));
        ConfigurationStateImpl$getDimensionPixelSize$$inlined$map$1 configurationStateImpl$getDimensionPixelSize$$inlined$map$1 = new ConfigurationStateImpl$getDimensionPixelSize$$inlined$map$1(1);
        configurationStateImpl$getDimensionPixelSize$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        configurationStateImpl$getDimensionPixelSize$$inlined$map$1.this$0 = this;
        configurationStateImpl$getDimensionPixelSize$$inlined$map$1.$id$inlined = i;
        VarHandle.storeStoreFence();
        return configurationStateImpl$getDimensionPixelSize$$inlined$map$1;
    }

    @Override // com.android.systemui.common.ui.ConfigurationState
    public Flow getDimensionPixelSize(int i) {
        Flow flowOnStart = FlowKt.onStart(ConfigurationControllerExtKt.getOnDensityOrFontScaleChanged(this.configurationController), new ConfigurationStateImpl$getDimensionPixelSize$$inlined$emitOnStart$1(2, null));
        ConfigurationStateImpl$getDimensionPixelSize$$inlined$map$1 configurationStateImpl$getDimensionPixelSize$$inlined$map$1 = new ConfigurationStateImpl$getDimensionPixelSize$$inlined$map$1(0);
        configurationStateImpl$getDimensionPixelSize$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        configurationStateImpl$getDimensionPixelSize$$inlined$map$1.this$0 = this;
        configurationStateImpl$getDimensionPixelSize$$inlined$map$1.$id$inlined = i;
        VarHandle.storeStoreFence();
        return configurationStateImpl$getDimensionPixelSize$$inlined$map$1;
    }

    @Override // com.android.systemui.common.ui.ConfigurationState
    public <T extends View> Flow inflateLayout(int i, ViewGroup viewGroup, boolean z) {
        Flow flowOnStart = FlowKt.onStart(FlowKt.merge(ConfigurationControllerExtKt.getOnThemeChanged(this.configurationController), ConfigurationControllerExtKt.getOnDensityOrFontScaleChanged(this.configurationController)), new ConfigurationStateImpl$inflateLayout$$inlined$emitOnStart$1(2, null));
        ConfigurationStateImpl$inflateLayout$$inlined$map$1 configurationStateImpl$inflateLayout$$inlined$map$1 = new ConfigurationStateImpl$inflateLayout$$inlined$map$1(0);
        configurationStateImpl$inflateLayout$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        configurationStateImpl$inflateLayout$$inlined$map$1.this$0 = this;
        configurationStateImpl$inflateLayout$$inlined$map$1.$id$inlined = i;
        configurationStateImpl$inflateLayout$$inlined$map$1.$root$inlined = viewGroup;
        configurationStateImpl$inflateLayout$$inlined$map$1.$attachToRoot$inlined = z;
        VarHandle.storeStoreFence();
        return configurationStateImpl$inflateLayout$$inlined$map$1;
    }

    @Override // com.android.systemui.common.ui.ConfigurationState
    public <T extends View> Flow inflateLayoutForEmptyShadeView(int i, ViewGroup viewGroup, boolean z) {
        Flow flowOnStart = FlowKt.onStart(FlowKt.merge(ConfigurationControllerExtKt.getOnThemeChanged(this.configurationController), ConfigurationControllerExtKt.getOnDensityOrFontScaleChanged(this.configurationController), ConfigurationControllerExtKt.getOnFontChanged(this.configurationController)), new ConfigurationStateImpl$inflateLayoutForEmptyShadeView$$inlined$emitOnStart$1(2, null));
        ConfigurationStateImpl$inflateLayout$$inlined$map$1 configurationStateImpl$inflateLayout$$inlined$map$1 = new ConfigurationStateImpl$inflateLayout$$inlined$map$1(1);
        configurationStateImpl$inflateLayout$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        configurationStateImpl$inflateLayout$$inlined$map$1.this$0 = this;
        configurationStateImpl$inflateLayout$$inlined$map$1.$id$inlined = i;
        configurationStateImpl$inflateLayout$$inlined$map$1.$root$inlined = viewGroup;
        configurationStateImpl$inflateLayout$$inlined$map$1.$attachToRoot$inlined = z;
        VarHandle.storeStoreFence();
        return configurationStateImpl$inflateLayout$$inlined$map$1;
    }
}
