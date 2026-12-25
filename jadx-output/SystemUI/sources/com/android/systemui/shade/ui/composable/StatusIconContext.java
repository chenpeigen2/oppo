package com.android.systemui.shade.ui.composable;

import com.android.compose.animation.scene.ContentKey;
import com.android.systemui.statusbar.phone.StatusIconContainer;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import kotlin.jvm.functions.Function6;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface StatusIconContext {
    StatusIconContainer iconContainer(ContentKey contentKey);

    TintedIconManager iconManager(ContentKey contentKey);

    Function6 movableContent(TintedIconManager tintedIconManager);
}
