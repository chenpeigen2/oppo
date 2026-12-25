package com.android.systemui.inputmethod.data.repository;

import android.content.Intent;
import com.android.systemui.inputmethod.shared.model.ImeSwitcherMenuModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ImeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$notifyImeAndSubtypeChanged$1 implements Runnable {
    public /* synthetic */ String $selectedImeId;
    public /* synthetic */ Intent $selectedImeSettingsIntent;
    public /* synthetic */ int $selectedSubtypeIndex;
    public /* synthetic */ int $userId;
    public /* synthetic */ ImeSwitcherMenuRepositoryImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ImeSwitcherMenuModel imeSwitcherMenuModel = (ImeSwitcherMenuModel) this.this$0.models.get(this.$userId);
        if (imeSwitcherMenuModel != null) {
            this.this$0.updateModel(this.$userId, imeSwitcherMenuModel.copy(imeSwitcherMenuModel.items, this.$selectedImeId, this.$selectedSubtypeIndex, this.$selectedImeSettingsIntent, imeSwitcherMenuModel.isScreenLocked, imeSwitcherMenuModel.entryPoint, imeSwitcherMenuModel.displayId));
        }
    }
}
