package com.android.systemui.inputmethod.data.repository;

import android.content.Intent;
import com.android.internal.inputmethod.ImeSwitcherMenuItemSafeList;
import com.android.systemui.inputmethod.shared.model.ImeSwitcherMenuModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ImeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$show$1 implements Runnable {
    public /* synthetic */ int $displayId;
    public /* synthetic */ int $entryPoint;
    public /* synthetic */ boolean $isScreenLocked;
    public /* synthetic */ ImeSwitcherMenuItemSafeList $items;
    public /* synthetic */ String $selectedImeId;
    public /* synthetic */ Intent $selectedImeSettingsIntent;
    public /* synthetic */ int $selectedSubtypeIndex;
    public /* synthetic */ int $userId;
    public /* synthetic */ ImeSwitcherMenuRepositoryImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.updateModel(this.$userId, new ImeSwitcherMenuModel(ImeSwitcherMenuItemSafeList.extractFrom(this.$items), this.$selectedImeId, this.$selectedSubtypeIndex, this.$selectedImeSettingsIntent, this.$isScreenLocked, this.$entryPoint, this.$displayId));
    }
}
