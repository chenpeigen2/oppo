package com.android.systemui.controls.ui;

import android.view.ViewGroup;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.controller.StructureInfo;
import com.android.systemui.controls.ui.SelectedItem;
import java.util.Iterator;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ControlsUiControllerImpl$onSeedingComplete$1 implements Consumer {
    public /* synthetic */ ControlsUiControllerImpl this$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Object next;
        if (((Boolean) obj).booleanValue()) {
            ControlsUiControllerImpl controlsUiControllerImpl = this.this$0;
            Iterator<T> it = ((ControlsController) controlsUiControllerImpl.getControlsController().get()).getFavorites().iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int size = ((StructureInfo) next).getControls().size();
                    do {
                        Object next2 = it.next();
                        int size2 = ((StructureInfo) next2).getControls().size();
                        if (size < size2) {
                            next = next2;
                            size = size2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            StructureInfo structureInfo = (StructureInfo) next;
            controlsUiControllerImpl.selectedItem = structureInfo != null ? new SelectedItem.StructureItem(structureInfo) : SelectedItem.Companion.getEMPTY_SELECTION();
            ControlsUiControllerImpl controlsUiControllerImpl2 = this.this$0;
            controlsUiControllerImpl2.updatePreferences(controlsUiControllerImpl2.selectedItem);
        }
        ControlsUiControllerImpl controlsUiControllerImpl3 = this.this$0;
        ViewGroup viewGroup = controlsUiControllerImpl3.parent;
        ControlsUiControllerImpl.reload$default(controlsUiControllerImpl3, viewGroup != null ? viewGroup : null);
    }
}
