package com.android.systemui.notifications.ui.composable;

import androidx.compose.foundation.ScrollState;
import com.android.compose.gesture.effect.OffsetOverscrollEffect;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationsKt$$ExternalSyntheticLambda6 implements Function0 {
    public /* synthetic */ ScrollState f$0;
    public /* synthetic */ OffsetOverscrollEffect f$1;
    public /* synthetic */ OffsetOverscrollEffect f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Boolean.valueOf(this.f$0.isScrollInProgress() || this.f$1.isInProgress() || this.f$2.isInProgress());
    }
}
