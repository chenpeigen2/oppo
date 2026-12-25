package com.android.systemui.animation;

import android.view.RemoteAnimationAdapter;
import com.android.systemui.animation.ActivityTransitionAnimator;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ActivityTransitionAnimator$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ActivityTransitionAnimator.LegacyPendingIntentStarter f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ActivityTransitionAnimator.Companion companion = ActivityTransitionAnimator.Companion;
        return Integer.valueOf(this.f$0.startPendingIntent((RemoteAnimationAdapter) obj));
    }
}
