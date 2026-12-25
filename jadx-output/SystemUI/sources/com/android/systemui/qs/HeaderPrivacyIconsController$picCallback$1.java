package com.android.systemui.qs;

import com.android.systemui.privacy.PrivacyItemController;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class HeaderPrivacyIconsController$picCallback$1 implements PrivacyItemController.Callback {
    public /* synthetic */ HeaderPrivacyIconsController this$0;

    @Override // com.android.systemui.privacy.PrivacyConfig.Callback
    public final void onFlagLocationChanged(boolean z) {
        HeaderPrivacyIconsController headerPrivacyIconsController = this.this$0;
        if (headerPrivacyIconsController.locationIndicatorsEnabled != z) {
            headerPrivacyIconsController.locationIndicatorsEnabled = z;
            headerPrivacyIconsController.updatePrivacyIconSlots();
            headerPrivacyIconsController.setChipVisibility(!headerPrivacyIconsController.privacyChip.getPrivacyList().isEmpty());
        }
    }

    @Override // com.android.systemui.privacy.PrivacyConfig.Callback
    public final void onFlagMicCameraChanged(boolean z) {
        HeaderPrivacyIconsController headerPrivacyIconsController = this.this$0;
        if (headerPrivacyIconsController.micCameraIndicatorsEnabled != z) {
            headerPrivacyIconsController.micCameraIndicatorsEnabled = z;
            headerPrivacyIconsController.updatePrivacyIconSlots();
            headerPrivacyIconsController.setChipVisibility(!headerPrivacyIconsController.privacyChip.getPrivacyList().isEmpty());
        }
    }

    @Override // com.android.systemui.privacy.PrivacyItemController.Callback
    public final void onPrivacyItemsChanged(List list) {
        HeaderPrivacyIconsController headerPrivacyIconsController = this.this$0;
        headerPrivacyIconsController.privacyChip.setPrivacyList(list);
        headerPrivacyIconsController.setChipVisibility(!list.isEmpty());
    }
}
