package com.android.systemui.controls.ui;

import android.content.ComponentName;
import android.os.UserHandle;
import android.view.ViewGroup;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.panels.SelectedComponentRepository;
import com.android.systemui.controls.panels.SelectedComponentRepositoryImpl;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsUiControllerImpl$showAppRemovalDialog$1 implements Consumer {
    public /* synthetic */ ComponentName $componentName;
    public /* synthetic */ ControlsUiControllerImpl this$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (((Boolean) obj).booleanValue() && ((ControlsController) this.this$0.getControlsController().get()).removeFavorites(this.$componentName)) {
            SelectedComponentRepository.SelectedComponent selectedComponent = this.this$0.selectedComponentRepository.getSelectedComponent(UserHandle.CURRENT);
            if (Intrinsics.areEqual(selectedComponent != null ? selectedComponent.getComponentName() : null, this.$componentName)) {
                ((SelectedComponentRepositoryImpl) this.this$0.selectedComponentRepository).removeSelectedComponent();
            }
            ControlsUiControllerImpl controlsUiControllerImpl = this.this$0;
            if (Intrinsics.areEqual(controlsUiControllerImpl.getPreferredSelectedItem(((ControlsController) controlsUiControllerImpl.getControlsController().get()).getFavorites()), SelectedItem.Companion.getEMPTY_SELECTION())) {
                this.this$0.selectedComponentRepository.setShouldAddDefaultComponent(false);
            }
            ControlsUiControllerImpl controlsUiControllerImpl2 = this.this$0;
            ViewGroup viewGroup = controlsUiControllerImpl2.parent;
            ControlsUiControllerImpl.reload$default(controlsUiControllerImpl2, viewGroup != null ? viewGroup : null);
        }
    }
}
