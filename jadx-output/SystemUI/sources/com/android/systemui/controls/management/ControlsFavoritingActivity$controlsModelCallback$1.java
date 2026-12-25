package com.android.systemui.controls.management;

import android.view.View;
import android.widget.Button;
import androidx.viewpager2.widget.ViewPager2;
import com.android.systemui.controls.management.ControlsModel;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsFavoritingActivity$controlsModelCallback$1 implements ControlsModel.ControlsModelCallback {
    public /* synthetic */ ControlsFavoritingActivity this$0;

    @Override // com.android.systemui.controls.management.ControlsModel.ControlsModelCallback
    public final void onChange() {
        ControlsFavoritingActivity controlsFavoritingActivity = this.this$0;
        List list = controlsFavoritingActivity.listOfStructures;
        ViewPager2 viewPager2 = controlsFavoritingActivity.structurePager;
        if (viewPager2 == null) {
            viewPager2 = null;
        }
        StructureContainer structureContainer = (StructureContainer) list.get(viewPager2.getCurrentItem());
        Button button = controlsFavoritingActivity.rearrangeButton;
        (button != null ? button : null).setEnabled(!structureContainer.getModel().getFavorites().isEmpty());
    }

    @Override // com.android.systemui.controls.management.ControlsModel.ControlsModelCallback
    public final void onFirstChange() {
        View view = this.this$0.doneButton;
        if (view == null) {
            view = null;
        }
        view.setEnabled(true);
    }
}
