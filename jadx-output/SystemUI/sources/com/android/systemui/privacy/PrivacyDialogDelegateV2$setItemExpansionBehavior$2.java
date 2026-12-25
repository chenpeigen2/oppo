package com.android.systemui.privacy;

import android.view.View;
import android.widget.ImageView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PrivacyDialogDelegateV2$setItemExpansionBehavior$2 implements View.OnClickListener {
    public /* synthetic */ ImageView $expandToggle;
    public /* synthetic */ View $expandedLayout;
    public /* synthetic */ PrivacyDialogDelegateV2 this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int visibility = this.$expandedLayout.getVisibility();
        PrivacyDialogDelegateV2 privacyDialogDelegateV2 = this.this$0;
        if (visibility == 0) {
            AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_COLLAPSE;
            view.getClass();
            privacyDialogDelegateV2.updateExpansion(accessibilityActionCompat, view, this.$expandedLayout, this.$expandToggle);
        } else {
            AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat2 = AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_EXPAND;
            view.getClass();
            privacyDialogDelegateV2.updateExpansion(accessibilityActionCompat2, view, this.$expandedLayout, this.$expandToggle);
        }
    }
}
