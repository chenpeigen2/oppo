package com.android.systemui.statusbar.notification.icon.ui.viewmodel;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.notification.icon.domain.interactor.AlwaysOnDisplayNotificationIconsInteractor;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationIconContainerAlwaysOnDisplayViewModel {
    private final Flow areContainerChangesAnimated;
    private final Flow areIconAnimationsEnabled;
    private final Flow icons;
    public final int maxIcons;
    private final Flow tintAlpha;

    public NotificationIconContainerAlwaysOnDisplayViewModel(CoroutineContext coroutineContext, AlwaysOnDisplayNotificationIconsInteractor alwaysOnDisplayNotificationIconsInteractor, KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, Resources resources, ShadeInteractor shadeInteractor) {
        this.maxIcons = resources.getInteger(R.integer.max_notif_icons_on_aod);
        this.areContainerChangesAnimated = FlowKt.distinctUntilChanged(FlowKt.conflate(FlowKt.flowOn(FlowKt.combine(shadeInteractor.isShadeTouchable(), keyguardInteractor.isKeyguardVisible(), new NotificationIconContainerAlwaysOnDisplayViewModel$areContainerChangesAnimated$1(3, null)), coroutineContext)));
        this.tintAlpha = FlowKt.distinctUntilChanged(FlowKt.conflate(FlowKt.flowOn(FlowKt.combine(FlowKt.onStart(keyguardTransitionInteractor.transitionValue(KeyguardState.AOD), new NotificationIconContainerAlwaysOnDisplayViewModel$tintAlpha$1(2, null)), FlowKt.onStart(keyguardTransitionInteractor.transitionValue(KeyguardState.DOZING), new NotificationIconContainerAlwaysOnDisplayViewModel$tintAlpha$2(2, null)), new NotificationIconContainerAlwaysOnDisplayViewModel$tintAlpha$3(3, null)), coroutineContext)));
        this.areIconAnimationsEnabled = FlowKt.distinctUntilChanged(FlowKt.conflate(FlowKt.flowOn(FlowKt.onStart(keyguardTransitionInteractor.isFinishedInStateWhere(new NotificationIconContainerAlwaysOnDisplayViewModel$$ExternalSyntheticLambda0()), new NotificationIconContainerAlwaysOnDisplayViewModel$areIconAnimationsEnabled$2(2, null)), coroutineContext)));
        Flow aodNotifs = alwaysOnDisplayNotificationIconsInteractor.getAodNotifs();
        NotificationIconContainerAlwaysOnDisplayViewModel$special$$inlined$map$1 notificationIconContainerAlwaysOnDisplayViewModel$special$$inlined$map$1 = new NotificationIconContainerAlwaysOnDisplayViewModel$special$$inlined$map$1();
        notificationIconContainerAlwaysOnDisplayViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = aodNotifs;
        notificationIconContainerAlwaysOnDisplayViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.icons = FlowKt.distinctUntilChanged(FlowKt.conflate(FlowKt.flowOn(notificationIconContainerAlwaysOnDisplayViewModel$special$$inlined$map$1, coroutineContext)));
    }

    public final Flow getAreContainerChangesAnimated() {
        return this.areContainerChangesAnimated;
    }

    public final Flow getAreIconAnimationsEnabled() {
        return this.areIconAnimationsEnabled;
    }

    public final Flow getIcons() {
        return this.icons;
    }

    public final Flow getTintAlpha() {
        return this.tintAlpha;
    }
}
