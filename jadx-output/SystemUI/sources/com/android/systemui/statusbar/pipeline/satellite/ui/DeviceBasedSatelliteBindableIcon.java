package com.android.systemui.statusbar.pipeline.satellite.ui;

import android.content.Context;
import com.android.systemui.statusbar.pipeline.icons.shared.model.BindableIcon;
import com.android.systemui.statusbar.pipeline.icons.shared.model.ModernStatusBarViewCreator;
import com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel.DeviceBasedSatelliteViewModel;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DeviceBasedSatelliteBindableIcon implements BindableIcon {
    private final ModernStatusBarViewCreator initializer;
    public final boolean shouldBindIcon;
    private final String slot;

    public DeviceBasedSatelliteBindableIcon(Context context, DeviceBasedSatelliteViewModel deviceBasedSatelliteViewModel) {
        this.slot = context.getString(17042156);
        DeviceBasedSatelliteBindableIcon$initializer$1 deviceBasedSatelliteBindableIcon$initializer$1 = new DeviceBasedSatelliteBindableIcon$initializer$1();
        deviceBasedSatelliteBindableIcon$initializer$1.this$0 = this;
        deviceBasedSatelliteBindableIcon$initializer$1.$viewModel = deviceBasedSatelliteViewModel;
        VarHandle.storeStoreFence();
        this.initializer = deviceBasedSatelliteBindableIcon$initializer$1;
        this.shouldBindIcon = true;
    }

    @Override // com.android.systemui.statusbar.pipeline.icons.shared.model.BindableIcon
    public ModernStatusBarViewCreator getInitializer() {
        return this.initializer;
    }

    @Override // com.android.systemui.statusbar.pipeline.icons.shared.model.BindableIcon
    public boolean getShouldBindIcon() {
        return this.shouldBindIcon;
    }

    @Override // com.android.systemui.statusbar.pipeline.icons.shared.model.BindableIcon
    public String getSlot() {
        return this.slot;
    }
}
