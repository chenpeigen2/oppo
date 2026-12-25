package com.android.systemui.shade;

import android.content.res.Resources;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.android.systemui.qs.ChipVisibilityListener;
import com.android.systemui.shade.carrier.ShadeCarrierGroupController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShadeHeaderController$updateListeners$1 implements ChipVisibilityListener, ShadeCarrierGroupController.OnSingleCarrierChangedListener {
    public /* synthetic */ ShadeHeaderController this$0;

    @Override // com.android.systemui.qs.ChipVisibilityListener
    public void onChipVisibilityRefreshed(boolean z) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        ShadeHeaderController shadeHeaderController = this.this$0;
        if (shadeHeaderController.header instanceof MotionLayout) {
            ShadeHeaderController.updateAllConstraints((MotionLayout) shadeHeaderController.header, ((CombinedShadeHeadersConstraintManagerImpl) shadeHeaderController.combinedShadeHeadersConstraintManager).privacyChipVisibilityConstraints(z));
        }
    }

    @Override // com.android.systemui.shade.carrier.ShadeCarrierGroupController.OnSingleCarrierChangedListener
    public void onSingleCarrierChanged(boolean z) {
        ShadeHeaderController shadeHeaderController = this.this$0;
        shadeHeaderController.singleCarrier = z;
        shadeHeaderController.updateIgnoredSlots();
    }
}
