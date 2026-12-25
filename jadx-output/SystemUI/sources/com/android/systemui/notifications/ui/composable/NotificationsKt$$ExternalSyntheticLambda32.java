package com.android.systemui.notifications.ui.composable;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.ui.layout.LayoutCoordinates;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationsKt$$ExternalSyntheticLambda32 implements Function1 {
    public /* synthetic */ MutableFloatState f$0;
    public /* synthetic */ float f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((SnapshotMutableFloatStateImpl) this.f$0).setFloatValue(this.f$1 - ((int) (((LayoutCoordinates) obj).mo3828getSizeYbymL2g() & 4294967295L)));
        return Unit.INSTANCE;
    }
}
