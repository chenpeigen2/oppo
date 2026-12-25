package com.android.systemui.notifications.ui.composable;

import androidx.compose.foundation.ScrollState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.gesture.effect.OffsetOverscrollEffect;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesParentViewModel;
import com.android.systemui.scene.session.ui.composable.SaveableSession;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationsKt$$ExternalSyntheticLambda16 implements Function2 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ ScrollState f$10;
    public /* synthetic */ OffsetOverscrollEffect f$11;
    public /* synthetic */ OffsetOverscrollEffect f$12;
    public /* synthetic */ Modifier f$13;
    public /* synthetic */ Function3 f$14;
    public /* synthetic */ boolean f$15;
    public /* synthetic */ boolean f$16;
    public /* synthetic */ boolean f$17;
    public /* synthetic */ boolean f$18;
    public /* synthetic */ boolean f$19;
    public /* synthetic */ SaveableSession f$2;
    public /* synthetic */ boolean f$20;
    public /* synthetic */ Function0 f$21;
    public /* synthetic */ Function1 f$22;
    public /* synthetic */ Function0 f$23;
    public /* synthetic */ int f$24;
    public /* synthetic */ int f$25;
    public /* synthetic */ int f$26;
    public /* synthetic */ int f$27;
    public /* synthetic */ NotificationScrollView f$3;
    public /* synthetic */ NotificationsPlaceholderViewModel f$4;
    public /* synthetic */ NotificationRulesParentViewModel f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ float f$8;
    public /* synthetic */ Function0 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ContentScope contentScope = this.f$0;
        String str = this.f$1;
        SaveableSession saveableSession = this.f$2;
        NotificationScrollView notificationScrollView = this.f$3;
        NotificationsPlaceholderViewModel notificationsPlaceholderViewModel = this.f$4;
        NotificationRulesParentViewModel notificationRulesParentViewModel = this.f$5;
        boolean z = this.f$6;
        boolean z2 = this.f$7;
        float f = this.f$8;
        Function0 function0 = this.f$9;
        ScrollState scrollState = this.f$10;
        OffsetOverscrollEffect offsetOverscrollEffect = this.f$11;
        OffsetOverscrollEffect offsetOverscrollEffect2 = this.f$12;
        Modifier modifier = this.f$13;
        Function3 function3 = this.f$14;
        boolean z3 = this.f$15;
        boolean z4 = this.f$16;
        boolean z5 = this.f$17;
        boolean z6 = this.f$18;
        boolean z7 = this.f$19;
        boolean z8 = this.f$20;
        Function0 function02 = this.f$21;
        Function1 function1 = this.f$22;
        Function0 function03 = this.f$23;
        int i = this.f$24;
        int i2 = this.f$25;
        int i3 = this.f$26;
        int i4 = this.f$27;
        ((Integer) obj2).intValue();
        NotificationsKt.m6153NestedScrollingNotificationPanelyGmQMAM(contentScope, str, saveableSession, notificationScrollView, notificationsPlaceholderViewModel, notificationRulesParentViewModel, z, z2, f, function0, scrollState, offsetOverscrollEffect, offsetOverscrollEffect2, modifier, function3, z3, z4, z5, z6, z7, z8, function02, function1, function03, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }
}
