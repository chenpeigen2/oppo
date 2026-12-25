package com.android.systemui.statusbar.notification.emptyshade.ui.viewmodel;

import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.policy.domain.model.ActiveZenModes;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class EmptyShadeViewModel$onClick$2$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        EmptyShadeViewModel$onClick$2$1 emptyShadeViewModel$onClick$2$1 = new EmptyShadeViewModel$onClick$2$1(3, (Continuation) obj3);
        emptyShadeViewModel$onClick$2$1.L$0 = (ActiveZenModes) obj;
        emptyShadeViewModel$onClick$2$1.Z$0 = zBooleanValue;
        return emptyShadeViewModel$onClick$2$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ActiveZenModes activeZenModes = (ActiveZenModes) this.L$0;
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return activeZenModes.getMain() != null ? activeZenModes.getCount() == 1 ? NotificationActivityStarter.SettingsIntent.Companion.forModeSettings(activeZenModes.getMain().getId(), null) : NotificationActivityStarter.SettingsIntent.Companion.forModesSettings(null) : z ? NotificationActivityStarter.SettingsIntent.Companion.forNotificationHistory(null) : NotificationActivityStarter.SettingsIntent.Companion.forNotificationSettings(null);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
