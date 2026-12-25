package com.android.systemui.statusbar.notification.collection.render;

import androidx.compose.runtime.DisposableEffectResult;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BundleBarnKt$HeaderComposeViewContent$lambda$3$lambda$2$lambda$1$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ ExpandableNotificationRow $row$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        ExpandableNotificationRow expandableNotificationRow = this.$row$inlined;
        expandableNotificationRow.setOnBundleHeaderClickedListener(null);
        expandableNotificationRow.setBundleHeaderViewModel(null);
    }
}
