package com.android.systemui.statusbar;

import android.view.animation.Interpolator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationShelf$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ NotificationShelf f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NotificationShelf notificationShelf = this.f$0;
        Interpolator interpolator = NotificationShelf.ICON_ALPHA_INTERPOLATOR;
        notificationShelf.getClass();
        notificationShelf.mNotGoneIndex = ((Integer) obj).intValue();
        return Unit.INSTANCE;
    }
}
