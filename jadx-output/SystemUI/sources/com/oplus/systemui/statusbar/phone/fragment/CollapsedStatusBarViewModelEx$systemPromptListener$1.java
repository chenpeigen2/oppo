package com.oplus.systemui.statusbar.phone.fragment;

import android.graphics.Rect;
import com.oplus.systemui.statusbar.controller.SystemPromptController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CollapsedStatusBarViewModelEx$systemPromptListener$1 implements SystemPromptController.IconVisibleChange {
    public /* synthetic */ CollapsedStatusBarViewModelEx this$0;

    @Override // com.oplus.systemui.statusbar.controller.SystemPromptController.IconVisibleChange
    public /* bridge */ /* synthetic */ Rect getIconRect() {
        return super.getIconRect();
    }

    @Override // com.oplus.systemui.statusbar.controller.SystemPromptController.IconVisibleChange
    public final void updateIcon(int i, boolean z, int i2, String str) {
        this.this$0.setHasPrompt(z);
    }
}
