package com.android.systemui.privacy;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityViewCommand;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PrivacyDialogDelegateV2$updateExpansion$expandCollapseAccessibilityListener$1 implements AccessibilityViewCommand {
    public static final PrivacyDialogDelegateV2$updateExpansion$expandCollapseAccessibilityListener$1 INSTANCE = new PrivacyDialogDelegateV2$updateExpansion$expandCollapseAccessibilityListener$1();

    @Override // androidx.core.view.accessibility.AccessibilityViewCommand
    public final boolean perform(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
        return view.callOnClick();
    }
}
