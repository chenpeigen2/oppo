package com.android.systemui.statusbar.systemstatusicons.heaset.ui.viewmodel;

import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.statusbar.pipeline.audio.domain.interactor.WiredAudioDevice;
import com.android.systemui.statusbar.pipeline.audio.domain.interactor.WiredAudioDeviceInteractor;
import com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class HeadsetIconViewModel extends HydratedActivatable implements SystemStatusIconViewModel.Default {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final String slotName;
    private final ReadOnlyProperty wiredAudioDevice$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        HeadsetIconViewModel create(Context context);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(HeadsetIconViewModel.class, "wiredAudioDevice", "getWiredAudioDevice()Lcom/android/systemui/statusbar/pipeline/audio/domain/interactor/WiredAudioDevice;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public HeadsetIconViewModel(Context context, WiredAudioDeviceInteractor wiredAudioDeviceInteractor) {
        super(3, null, false);
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects com.android.systemui.status_bar_system_status_icons_in_compose to be enabled.");
        this.slotName = context.getString(17042146);
        this.wiredAudioDevice$delegate = hydratedStateOf(wiredAudioDeviceInteractor.getWiredAudioDevice(), (Flow) null).provideDelegate(this, $$delegatedProperties[0]);
    }

    private final WiredAudioDevice getWiredAudioDevice() {
        return (WiredAudioDevice) this.wiredAudioDevice$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.Default
    public Icon getIcon() {
        WiredAudioDevice wiredAudioDevice = getWiredAudioDevice();
        if (wiredAudioDevice != null) {
            return wiredAudioDevice.getHasMic() ? new Icon.Resource(R.drawable.ic_headset_mic, new ContentDescription.Resource(R.string.accessibility_status_bar_headphones)) : new Icon.Resource(R.drawable.ic_headset, new ContentDescription.Resource(R.string.accessibility_status_bar_headset));
        }
        return null;
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.Default, com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
    public String getSlotName() {
        return this.slotName;
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.Default, com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
    public boolean getVisible() {
        return getWiredAudioDevice() != null;
    }
}
