package com.android.systemui.notifications.ui.composable;

import androidx.compose.foundation.ScrollState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrollState;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationsKt$$ExternalSyntheticLambda10 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(((ScrollState) obj).getValue() == 0);
            case 1:
                return Boolean.valueOf(((ScrollState) obj).getMaxValue() > 0);
            case 2:
                ScrollState scrollState = (ScrollState) obj;
                return new ShadeScrollState(scrollState.getValue(), scrollState.getMaxValue(), scrollState.getValue() == 0);
            default:
                return Float.valueOf(((SnapshotMutableFloatStateImpl) ((MutableFloatState) obj)).getFloatValue());
        }
    }
}
