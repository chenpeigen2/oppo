package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import androidx.compose.foundation.lazy.LazyListState;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutTargetsListKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LazyListState f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean canScrollBackward;
        int i = this.$r8$classId;
        LazyListState lazyListState = this.f$0;
        switch (i) {
            case 0:
                canScrollBackward = lazyListState.getCanScrollBackward();
                break;
            default:
                canScrollBackward = lazyListState.getCanScrollForward();
                break;
        }
        return Boolean.valueOf(canScrollBackward);
    }
}
