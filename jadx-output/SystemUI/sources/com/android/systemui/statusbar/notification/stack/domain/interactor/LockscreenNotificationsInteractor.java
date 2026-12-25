package com.android.systemui.statusbar.notification.stack.domain.interactor;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LockscreenNotificationsInteractor {
    public static final Companion Companion = new Companion();
    private static final Set<SceneKey> keyguardScenes = SetsKt__SetsKt.setOf((Object[]) new SceneKey[]{Scenes.Lockscreen, Scenes.Communal, Scenes.Dream});
    private final Flow isStackConstrained;
    private final NotificationStackAppearanceInteractor notificationStackAppearanceInteractor;
    private final SceneInteractor sceneInteractor;
    private final SharedNotificationContainerInteractor sharedNotificationContainerInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Set<SceneKey> getKeyguardScenes() {
            return LockscreenNotificationsInteractor.keyguardScenes;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.domain.interactor.LockscreenNotificationsInteractor$getLockscreenDisplayConfig$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function5 {
        final /* synthetic */ Function2 $calculateMaxNotifications;
        /* synthetic */ int I$0;
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function2 function2, Continuation continuation) {
            super(5, continuation);
            this.$calculateMaxNotifications = function2;
        }

        @Override // kotlin.jvm.functions.Function5
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            int iIntValue = ((Number) obj2).intValue();
            boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
            ((Number) obj4).longValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$calculateMaxNotifications, (Continuation) obj5);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.I$0 = iIntValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            int i = this.I$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return z ? new LockscreenDisplayConfig(true, ((Number) this.$calculateMaxNotifications.invoke(Boxing.boxInt(i), Boxing.boxBoolean(z2))).intValue()) : new LockscreenDisplayConfig(false, -1);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public LockscreenNotificationsInteractor(SceneInteractor sceneInteractor, SharedNotificationContainerInteractor sharedNotificationContainerInteractor, NotificationStackAppearanceInteractor notificationStackAppearanceInteractor) {
        this.sceneInteractor = sceneInteractor;
        this.sharedNotificationContainerInteractor = sharedNotificationContainerInteractor;
        this.notificationStackAppearanceInteractor = notificationStackAppearanceInteractor;
        this.isStackConstrained = FlowKt.transformLatest(sceneInteractor.getTransitionStateFlow(), new LockscreenNotificationsInteractor$special$$inlined$flatMapLatest$1(3, null));
    }

    public final Flow getLockscreenDisplayConfig(Function2 function2) {
        return FlowKt.distinctUntilChanged(FlowKt.combine(this.isStackConstrained, this.notificationStackAppearanceInteractor.getConstrainedAvailableSpace(), this.sharedNotificationContainerInteractor.getUseExtraShelfSpace(), this.sharedNotificationContainerInteractor.getNotificationStackChanged(), new AnonymousClass1(function2, null)));
    }

    public final Flow isStackConstrained() {
        return this.isStackConstrained;
    }
}
