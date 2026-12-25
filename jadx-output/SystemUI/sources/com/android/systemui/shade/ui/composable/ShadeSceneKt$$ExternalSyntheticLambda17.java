package com.android.systemui.shade.ui.composable;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.gesture.effect.OffsetOverscrollEffect;
import com.android.systemui.notifications.ui.composable.NotificationsKt;
import com.android.systemui.scene.session.ui.composable.SaveableSession;
import com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeSceneKt$$ExternalSyntheticLambda17 implements Function4 {
    public /* synthetic */ ShadeSceneContentViewModel f$1;
    public /* synthetic */ ScrollState f$10;
    public /* synthetic */ OffsetOverscrollEffect f$11;
    public /* synthetic */ OffsetOverscrollEffect f$12;
    public /* synthetic */ Function0 f$13;
    public /* synthetic */ float f$2;
    public /* synthetic */ ContentScope f$3;
    public /* synthetic */ SaveableSession f$4;
    public /* synthetic */ NotificationScrollView f$5;
    public /* synthetic */ NotificationsPlaceholderViewModel f$6;
    public /* synthetic */ float f$8;
    public /* synthetic */ Function0 f$9;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        ContentScope contentScope;
        ShadeSceneContentViewModel shadeSceneContentViewModel = this.f$1;
        float f = this.f$2;
        ContentScope contentScope2 = this.f$3;
        SaveableSession saveableSession = this.f$4;
        NotificationScrollView notificationScrollView = this.f$5;
        NotificationsPlaceholderViewModel notificationsPlaceholderViewModel = this.f$6;
        float f2 = this.f$8;
        Function0 function0 = this.f$9;
        ScrollState scrollState = this.f$10;
        OffsetOverscrollEffect offsetOverscrollEffect = this.f$11;
        OffsetOverscrollEffect offsetOverscrollEffect2 = this.f$12;
        Function0 function02 = this.f$13;
        Function1 function1 = (Function1) obj;
        Function0 function03 = (Function0) obj2;
        Composer composer = (Composer) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        if ((iIntValue & 6) == 0) {
            i = iIntValue | (composer.changedInstance(function1) ? 4 : 2);
        } else {
            i = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i |= composer.changedInstance(function03) ? 32 : 16;
        }
        int i2 = i;
        if (composer.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                contentScope = contentScope2;
                ComposerKt.traceEventStart(-284513543, i2, -1, "com.android.systemui.shade.ui.composable.SingleShade.<anonymous>.<anonymous> (ShadeScene.kt:437)");
            } else {
                contentScope = contentScope2;
            }
            NotificationsKt.m6153NestedScrollingNotificationPanelyGmQMAM(contentScope, "ShadeScene.Single", saveableSession, notificationScrollView, notificationsPlaceholderViewModel, null, true, shadeSceneContentViewModel.isTransparencyEnabled(), f2, function0, scrollState, offsetOverscrollEffect, offsetOverscrollEffect2, PaddingKt.m466paddingVpY3zN4$default(Modifier.Companion, f, 0.0f, 2, null), null, true, true, false, false, false, false, function02, function1, function03, composer, 1572864, 1769472, (i2 << 6) & 8064, 991232);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
