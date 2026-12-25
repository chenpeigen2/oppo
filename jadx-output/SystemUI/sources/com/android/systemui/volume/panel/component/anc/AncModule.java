package com.android.systemui.volume.panel.component.anc;

import com.android.systemui.volume.panel.component.anc.ui.viewmodel.AncSettingViewModel;
import com.android.systemui.volume.panel.component.devicesetting.ui.composable.DeviceSettingComponent;
import com.android.systemui.volume.panel.shared.model.VolumePanelUiComponent;
import com.oplus.channel.client.data.Action;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface AncModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final VolumePanelUiComponent provideVolumePanelUiComponent(AncSettingViewModel.Factory factory, DeviceSettingComponent.Factory factory2) {
            return factory2.create(new AncModule$Companion$provideVolumePanelUiComponent$1(0, factory, AncSettingViewModel.Factory.class, Action.LIFE_CIRCLE_VALUE_CREATE, "create()Lcom/android/systemui/volume/panel/component/anc/ui/viewmodel/AncSettingViewModel;", 0));
        }
    }
}
