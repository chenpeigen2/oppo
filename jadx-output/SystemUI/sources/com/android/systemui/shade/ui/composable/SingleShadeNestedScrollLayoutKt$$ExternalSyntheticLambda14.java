package com.android.systemui.shade.ui.composable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda14 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ MutableIntState f$1;
    public /* synthetic */ MutableIntState f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z = false;
        switch (this.$r8$classId) {
            case 0:
                NotificationsPlaceholderViewModel notificationsPlaceholderViewModel = (NotificationsPlaceholderViewModel) this.f$0;
                if (((SnapshotMutableIntStateImpl) this.f$1).getIntValue() < ((SnapshotMutableIntStateImpl) this.f$2).getIntValue() && !notificationsPlaceholderViewModel.isCurrentGestureExpandingNotification()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                MutableIntState mutableIntState = this.f$1;
                MutableIntState mutableIntState2 = this.f$2;
                Animatable animatable = (Animatable) this.f$0;
                if (((SnapshotMutableIntStateImpl) mutableIntState).getIntValue() < ((SnapshotMutableIntStateImpl) mutableIntState2).getIntValue() && ((Number) animatable.getValue()).floatValue() < 0.0f) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
