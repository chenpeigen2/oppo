package com.android.wm.shell.desktopmode;

import android.os.IBinder;
import com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DesktopMixedTransitionHandler$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ IBinder f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(DesktopMixedTransitionHandler.onTransitionConsumed$lambda$13(this.f$0, (DesktopMixedTransitionHandler.PendingMixedTransition) obj));
    }
}
