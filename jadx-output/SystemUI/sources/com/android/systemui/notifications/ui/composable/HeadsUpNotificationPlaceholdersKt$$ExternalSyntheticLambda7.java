package com.android.systemui.notifications.ui.composable;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.IntOffset;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HeadsUpNotificationPlaceholdersKt$$ExternalSyntheticLambda7 implements Function1 {
    public /* synthetic */ Alignment.Horizontal f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ HeadsUpSnoozeDragController f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ NotificationScrollView f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Alignment.Horizontal horizontal = this.f$0;
        int i = this.f$1;
        HeadsUpSnoozeDragController headsUpSnoozeDragController = this.f$2;
        float f = this.f$3;
        NotificationScrollView notificationScrollView = this.f$4;
        if (!Intrinsics.areEqual(horizontal, Alignment.Companion.getEnd())) {
            i = 0;
        }
        return IntOffset.m4547boximpl((MathKt.roundToInt(headsUpSnoozeDragController.calculateHeadsUpPlaceholderYOffset(f, notificationScrollView.getTopHeadsUpHeight())) & 4294967295L) | (i << 32));
    }
}
