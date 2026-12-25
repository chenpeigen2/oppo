package com.android.systemui.notifications.ui.composable;

import com.android.compose.animation.scene.ContentKey;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StackPlaceholderContentPicker implements NotificationContentPicker {
    private final ContentZOrderSorter sorter;

    public StackPlaceholderContentPicker(ContentZOrderSorter contentZOrderSorter) {
        this.sorter = contentZOrderSorter;
    }

    @Override // com.android.systemui.notifications.ui.composable.NotificationContentPicker
    public ContentKey pickContentFrom(Set<? extends ContentKey> set) {
        return this.sorter.getHighestZ(set);
    }
}
