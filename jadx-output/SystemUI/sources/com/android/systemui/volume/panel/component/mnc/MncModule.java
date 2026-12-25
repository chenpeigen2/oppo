package com.android.systemui.volume.panel.component.mnc;

import com.android.systemui.volume.panel.component.button.ui.composable.ToggleButtonComponent;
import com.android.systemui.volume.panel.component.mnc.ui.viewmodel.MncViewModel;
import com.android.systemui.volume.panel.shared.model.VolumePanelUiComponent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface MncModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final VolumePanelUiComponent provideVolumePanelUiComponent(MncViewModel mncViewModel) {
            return new ToggleButtonComponent(mncViewModel.getButtonViewModel(), new MncModule$Companion$provideVolumePanelUiComponent$1(1, mncViewModel, MncViewModel.class, "setIsMncEnabled", "setIsMncEnabled(Z)V", 0));
        }
    }
}
