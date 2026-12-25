package com.oplus.systemui.statusbar.icon.ui.viewmodel;

import android.graphics.Rect;
import com.android.systemui.plugins.DarkIconDispatcher;
import java.util.Collection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusNotificationIconAreaViewModel$badgeViewColors$1$1 implements NotificationBadgeViewColorLookup {
    public /* synthetic */ Collection $areas;
    public /* synthetic */ int $tint;

    @Override // com.oplus.systemui.statusbar.icon.ui.viewmodel.NotificationBadgeViewColorLookup
    public final int iconColors(Rect rect) {
        return DarkIconDispatcher.isInAreas((Collection<Rect>) this.$areas, rect) ? this.$tint : DarkIconDispatcher.DEFAULT_ICON_TINT;
    }
}
