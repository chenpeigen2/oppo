package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import android.annotation.SuppressLint;
import android.util.IndentingPrintWriter;
import androidx.compose.ui.Alignment;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.Scale;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.notifications.ui.NotificationPlaceholderStateStorage;
import com.android.systemui.notifications.ui.YSpace;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.shade.shared.model.ShadeMode;
import com.android.systemui.statusbar.domain.interactor.RemoteInputInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.HeadsUpNotificationInteractor;
import com.android.systemui.statusbar.notification.stack.domain.interactor.NotificationStackAppearanceInteractor;
import com.android.systemui.statusbar.notification.stack.shared.model.AccessibilityScrollEvent;
import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrimBounds;
import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrollState;
import com.android.systemui.util.kotlin.ActivatableFlowDumper;
import com.android.systemui.util.kotlin.ActivatableFlowDumperImpl;
import com.android.systemui.wallpapers.domain.interactor.WallpaperFocalAreaInteractor;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class NotificationsPlaceholderViewModel extends HydratedActivatable implements ActivatableFlowDumper {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(NotificationsPlaceholderViewModel.class, "notificationsShadeContentKey", "getNotificationsShadeContentKey()Lcom/android/compose/animation/scene/ContentKey;", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, NotificationsPlaceholderViewModel.class, "horizontalAlignment", "getHorizontalAlignment()Landroidx/compose/ui/Alignment$Horizontal;", 0), new PropertyReference1Impl(NotificationsPlaceholderViewModel.class, "isCurrentGestureExpandingNotification", "isCurrentGestureExpandingNotification()Z", 0)};
    public final /* synthetic */ ActivatableFlowDumperImpl $$delegate_0;
    private final ContentKey contentKey;
    private final Flow expandFraction;
    private final HeadsUpNotificationInteractor headsUpNotificationInteractor;
    private final ReadOnlyProperty horizontalAlignment$delegate;
    private final NotificationStackAppearanceInteractor interactor;
    private final ReadOnlyProperty isCurrentGestureExpandingNotification$delegate;
    private final Flow isHeadsUpOrAnimatingAway;
    private final Flow isRemoteInputActive;
    private final ReadOnlyProperty notificationsShadeContentKey$delegate;
    private final NotificationPlaceholderStateStorage placeholderStateStorage;
    private final Flow remoteInputRowBottomBound;
    private final SceneInteractor sceneInteractor;
    private final Flow shadeScrimRounding;
    private final Flow shadeToQsFraction;

    @SuppressLint({"FlowExposedFromViewModel"})
    private final Flow syntheticScroll;
    private final WallpaperFocalAreaInteractor wallpaperFocalAreaInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        NotificationsPlaceholderViewModel create(ContentKey contentKey);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ NotificationsPlaceholderViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(NotificationsPlaceholderViewModel notificationsPlaceholderViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = notificationsPlaceholderViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    NotificationsPlaceholderViewModel notificationsPlaceholderViewModel = this.this$0;
                    this.label = 1;
                    if (notificationsPlaceholderViewModel.activateFlowDumper(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Regex$$ExternalSyntheticBUOutline0.m$1();
                return null;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C04962 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ NotificationsPlaceholderViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel$onActivated$2$2$2, reason: invalid class name and collision with other inner class name */
            public final class C04972 implements FlowCollector {
                public /* synthetic */ NotificationsPlaceholderViewModel this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    this.this$0.headsUpNotificationInteractor.onTransitionIdle();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04962(NotificationsPlaceholderViewModel notificationsPlaceholderViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = notificationsPlaceholderViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04962(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04962) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow transitionStateFlow = this.this$0.sceneInteractor.getTransitionStateFlow();
                    NotificationsPlaceholderViewModel notificationsPlaceholderViewModel = this.this$0;
                    C04972 c04972 = new C04972();
                    c04972.this$0 = notificationsPlaceholderViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    NotificationsPlaceholderViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1$2 notificationsPlaceholderViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1$2 = new NotificationsPlaceholderViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1$2();
                    notificationsPlaceholderViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = c04972;
                    VarHandle.storeStoreFence();
                    Object objCollect = transitionStateFlow.collect(notificationsPlaceholderViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1$2, this);
                    if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objCollect = Unit.INSTANCE;
                    }
                    if (objCollect == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = NotificationsPlaceholderViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(NotificationsPlaceholderViewModel.this, null), 7);
            return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C04962(NotificationsPlaceholderViewModel.this, null), 7);
        }
    }

    public NotificationsPlaceholderViewModel(ContentKey contentKey, NotificationPlaceholderStateStorage notificationPlaceholderStateStorage, NotificationStackAppearanceInteractor notificationStackAppearanceInteractor, SceneInteractor sceneInteractor, ShadeInteractor shadeInteractor, ShadeModeInteractor shadeModeInteractor, HeadsUpNotificationInteractor headsUpNotificationInteractor, RemoteInputInteractor remoteInputInteractor, DumpManager dumpManager, WallpaperFocalAreaInteractor wallpaperFocalAreaInteractor) {
        super(3, null, false);
        this.$$delegate_0 = new ActivatableFlowDumperImpl(dumpManager, "NotificationsPlaceholderViewModel");
        this.contentKey = contentKey;
        this.placeholderStateStorage = notificationPlaceholderStateStorage;
        this.interactor = notificationStackAppearanceInteractor;
        this.sceneInteractor = sceneInteractor;
        this.headsUpNotificationInteractor = headsUpNotificationInteractor;
        this.wallpaperFocalAreaInteractor = wallpaperFocalAreaInteractor;
        StateFlow shadeMode = shadeModeInteractor.getShadeMode();
        NotificationsPlaceholderViewModel$special$$inlined$map$1 notificationsPlaceholderViewModel$special$$inlined$map$1 = new NotificationsPlaceholderViewModel$special$$inlined$map$1();
        notificationsPlaceholderViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = shadeMode;
        notificationsPlaceholderViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf((Flow) notificationsPlaceholderViewModel$special$$inlined$map$1, (NotificationsPlaceholderViewModel$special$$inlined$map$1) (((ShadeMode) shadeModeInteractor.getShadeMode().getValue()) instanceof ShadeMode.Dual ? Overlays.NotificationsShade : Scenes.Shade));
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.notificationsShadeContentKey$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        this.horizontalAlignment$delegate = hydratedStateOf(shadeModeInteractor.getNotificationStackHorizontalAlignment()).provideDelegate(this, kPropertyArr[1]);
        this.isCurrentGestureExpandingNotification$delegate = hydratedStateOf(notificationStackAppearanceInteractor.isCurrentGestureExpandingNotif(), (Flow) Boolean.FALSE).provideDelegate(this, kPropertyArr[2]);
        this.isHeadsUpOrAnimatingAway = headsUpNotificationInteractor.isHeadsUpOrAnimatingAway();
        this.shadeScrimRounding = dumpWhileCollecting(notificationStackAppearanceInteractor.getShadeScrimRounding(), "shadeScrimRounding");
        this.expandFraction = dumpValue(shadeInteractor.getAnyExpansion(), "expandFraction");
        this.shadeToQsFraction = dumpValue(shadeInteractor.getQsExpansion(), "shadeToQsFraction");
        this.syntheticScroll = dumpWhileCollecting(notificationStackAppearanceInteractor.getSyntheticScroll(), "syntheticScroll");
        this.isRemoteInputActive = remoteInputInteractor.isRemoteInputActive();
        this.remoteInputRowBottomBound = remoteInputInteractor.getRemoteInputRowBottomBound();
    }

    public static /* synthetic */ void getSyntheticScroll$annotations() {
    }

    @Override // com.android.systemui.util.kotlin.ActivatableFlowDumper
    public Object activateFlowDumper(Continuation continuation) {
        return this.$$delegate_0.activateFlowDumper(continuation);
    }

    @Override // com.android.systemui.util.kotlin.FlowDumper, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        this.$$delegate_0.dump(printWriter, strArr);
    }

    @Override // com.android.systemui.util.kotlin.ActivatableFlowDumper, com.android.systemui.util.kotlin.FlowDumper
    public void dumpFlows(IndentingPrintWriter indentingPrintWriter) {
        this.$$delegate_0.dumpFlows(indentingPrintWriter);
    }

    @Override // com.android.systemui.util.kotlin.ActivatableFlowDumper, com.android.systemui.util.kotlin.FlowDumper
    public <T, F extends SharedFlow> F dumpReplayCache(F f, String str) {
        return (F) this.$$delegate_0.dumpReplayCache(f, str);
    }

    @Override // com.android.systemui.util.kotlin.ActivatableFlowDumper, com.android.systemui.util.kotlin.FlowDumper
    public <T, F extends StateFlow> F dumpValue(F f, String str) {
        return (F) this.$$delegate_0.dumpValue(f, str);
    }

    @Override // com.android.systemui.util.kotlin.ActivatableFlowDumper, com.android.systemui.util.kotlin.FlowDumper
    public <T> Flow dumpWhileCollecting(Flow flow, String str) {
        return this.$$delegate_0.dumpWhileCollecting(flow, str);
    }

    public final Flow getExpandFraction() {
        return this.expandFraction;
    }

    public final Alignment.Horizontal getHorizontalAlignment() {
        return (Alignment.Horizontal) this.horizontalAlignment$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final ContentKey getNotificationsShadeContentKey() {
        return (ContentKey) this.notificationsShadeContentKey$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final Flow getRemoteInputRowBottomBound() {
        return this.remoteInputRowBottomBound;
    }

    public final Flow getShadeScrimRounding() {
        return this.shadeScrimRounding;
    }

    public final Flow getShadeToQsFraction() {
        return this.shadeToQsFraction;
    }

    public final Flow getSyntheticScroll() {
        return this.syntheticScroll;
    }

    public final boolean isCurrentGestureExpandingNotification() {
        return ((Boolean) this.isCurrentGestureExpandingNotification$delegate.getValue(this, $$delegatedProperties[2])).booleanValue();
    }

    public final Flow isHeadsUpOrAnimatingAway() {
        return this.isHeadsUpOrAnimatingAway;
    }

    public final Flow isRemoteInputActive() {
        return this.isRemoteInputActive;
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void onConstrainedAvailableSpaceChanged(int i) {
        this.interactor.setConstrainedAvailableSpace(i);
    }

    public final void onLockScreenStackBottomChanged(float f) {
        this.wallpaperFocalAreaInteractor.setNotificationStackAbsoluteBottom(f);
    }

    public final void onScrimBoundsChanged(ShadeScrimBounds shadeScrimBounds) {
        this.interactor.setNotificationShadeScrimBounds(shadeScrimBounds);
    }

    public final void resetHeadsUpBounds() {
        this.placeholderStateStorage.resetHunBounds(this.contentKey);
    }

    public final void resetStackAlpha() {
        this.placeholderStateStorage.resetStackAlpha(this.contentKey);
    }

    public final void resetStackBounds() {
        this.placeholderStateStorage.resetStackBounds(this.contentKey);
    }

    public final void resetStackScale() {
        this.placeholderStateStorage.resetStackScale(this.contentKey);
    }

    public final void resetStackScrollTop() {
        this.placeholderStateStorage.resetStackScrollTop(this.contentKey);
    }

    public final void setAccessibilityScrollEventConsumer(Consumer<AccessibilityScrollEvent> consumer) {
        this.interactor.setAccessibilityScrollEventConsumer(consumer);
    }

    public final void setAlphaForBrightnessMirror(float f) {
        this.interactor.setAlphaForBrightnessMirror(f);
    }

    public final void setHeadsUpAnimatingAway(boolean z) {
        this.headsUpNotificationInteractor.setHeadsUpAnimatingAway(z);
    }

    public final void setHeadsUpBounds(YSpace ySpace) {
        this.placeholderStateStorage.setHunBounds(this.contentKey, ySpace);
    }

    public final void setScrollState(ShadeScrollState shadeScrollState) {
        this.interactor.setScrollState(shadeScrollState);
    }

    public final void setStackAlpha(Float f) {
        this.placeholderStateStorage.setStackAlpha(this.contentKey, f);
    }

    public final void setStackBounds(YSpace ySpace) {
        this.placeholderStateStorage.setStackBounds(this.contentKey, ySpace);
    }

    public final void setStackScale(Scale scale) {
        this.placeholderStateStorage.setStackScale(this.contentKey, scale);
    }

    public final void setStackScrollTop(float f) {
        this.placeholderStateStorage.setStackScrollTop(this.contentKey, f);
    }

    public final void snoozeHun() {
        this.headsUpNotificationInteractor.snooze();
    }
}
