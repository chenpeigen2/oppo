package com.android.systemui.statusbar.pipeline.icons.shared;

import com.android.systemui.statusbar.pipeline.icons.shared.model.BindableIcon;
import com.android.systemui.statusbar.pipeline.mobile.ui.StackedMobileBindableIcon;
import com.android.systemui.statusbar.pipeline.satellite.ui.DeviceBasedSatelliteBindableIcon;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BindableIconsRegistryImpl implements BindableIconsRegistry {
    private final List<BindableIcon> bindableIcons;

    public BindableIconsRegistryImpl(DeviceBasedSatelliteBindableIcon deviceBasedSatelliteBindableIcon, StackedMobileBindableIcon stackedMobileBindableIcon) {
        this.bindableIcons = CollectionsKt__CollectionsKt.listOf((Object[]) new BindableIcon[]{deviceBasedSatelliteBindableIcon, stackedMobileBindableIcon});
    }

    @Override // com.android.systemui.statusbar.pipeline.icons.shared.BindableIconsRegistry
    public List<BindableIcon> getBindableIcons() {
        return this.bindableIcons;
    }
}
