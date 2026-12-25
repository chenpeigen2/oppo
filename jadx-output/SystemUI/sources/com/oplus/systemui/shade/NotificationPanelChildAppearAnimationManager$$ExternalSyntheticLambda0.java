package com.oplus.systemui.shade;

import android.view.View;
import com.oplus.systemui.shade.NotificationPanelChildAppearAnimationManager;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationPanelChildAppearAnimationManager$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ View f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        View view = this.f$0;
        NotificationPanelChildAppearAnimationManager.Companion companion = NotificationPanelChildAppearAnimationManager.Companion;
        return new Pair(Float.valueOf(view.getTransitionAlpha()), Float.valueOf(view.getScaleX()));
    }
}
