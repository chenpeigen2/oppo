package com.android.systemui.shade.ui.composable;

import androidx.compose.foundation.ScrollState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.gesture.effect.OffsetOverscrollEffect;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.scene.session.ui.composable.SaveableSession;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda9 implements Function2 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ Function4 f$10;
    public /* synthetic */ Function0 f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ SaveableSession f$2;
    public /* synthetic */ NotificationsPlaceholderViewModel f$3;
    public /* synthetic */ ScrollState f$4;
    public /* synthetic */ OffsetOverscrollEffect f$5;
    public /* synthetic */ OffsetOverscrollEffect f$6;
    public /* synthetic */ InteractionJankMonitor f$7;
    public /* synthetic */ Function2 f$8;
    public /* synthetic */ Function2 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ContentScope contentScope = this.f$0;
        Modifier modifier = this.f$1;
        SaveableSession saveableSession = this.f$2;
        NotificationsPlaceholderViewModel notificationsPlaceholderViewModel = this.f$3;
        ScrollState scrollState = this.f$4;
        OffsetOverscrollEffect offsetOverscrollEffect = this.f$5;
        OffsetOverscrollEffect offsetOverscrollEffect2 = this.f$6;
        InteractionJankMonitor interactionJankMonitor = this.f$7;
        Function2 function2 = this.f$8;
        Function2 function22 = this.f$9;
        Function4 function4 = this.f$10;
        Function0 function0 = this.f$11;
        int i = this.f$12;
        int i2 = this.f$13;
        int i3 = this.f$14;
        ((Integer) obj2).intValue();
        SingleShadeNestedScrollLayoutKt.SingleShadeNestedScrollLayout(contentScope, modifier, saveableSession, notificationsPlaceholderViewModel, scrollState, offsetOverscrollEffect, offsetOverscrollEffect2, interactionJankMonitor, function2, function22, function4, function0, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }
}
