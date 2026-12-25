package com.android.systemui.notifications.ui.composable;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.unit.IntSize;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationsKt$$ExternalSyntheticLambda27 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$2;

    public /* synthetic */ NotificationsKt$$ExternalSyntheticLambda27(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                NotificationsPlaceholderViewModel notificationsPlaceholderViewModel = (NotificationsPlaceholderViewModel) this.f$0;
                MutableState mutableState = (MutableState) this.f$2;
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) obj;
                notificationsPlaceholderViewModel.setStackBounds(NotificationsKt.rawBoundsInWindow(layoutCoordinates));
                mutableState.setValue(layoutCoordinates);
                break;
            default:
                Function1 function1 = (Function1) this.f$0;
                Function0 function0 = (Function0) this.f$2;
                function1.invoke(Integer.valueOf(((Number) function0.invoke()).intValue() + ((int) (((IntSize) obj).packedValue & 4294967295L))));
                break;
        }
        return Unit.INSTANCE;
    }
}
