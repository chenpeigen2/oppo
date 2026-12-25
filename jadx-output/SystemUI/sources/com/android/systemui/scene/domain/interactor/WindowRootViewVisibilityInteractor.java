package com.android.systemui.scene.domain.interactor;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import com.android.systemui.keyguard.shared.model.StatusBarState;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.scene.data.repository.WindowRootViewVisibilityRepository;
import com.android.systemui.scene.data.repository.WindowRootViewVisibilityRepository$$ExternalSyntheticLambda0;
import com.android.systemui.scene.data.repository.WindowRootViewVisibilityRepository$$ExternalSyntheticLambda1;
import com.android.systemui.statusbar.NotificationPresenter;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.init.NotificationsController;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter;
import com.android.systemui.util.kotlin.WithPrev;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WindowRootViewVisibilityInteractor implements CoreStartable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "WindowRootViewVisibilityInteractor";
    private final ActiveNotificationsInteractor activeNotificationsInteractor;
    private final HeadsUpManager headsUpManager;
    private final StateFlow isLockscreenOrNotiOrQSVisibleAndInteractive;
    private final StateFlow isLockscreenOrShadeVisible;
    private final StateFlow isLockscreenOrShadeVisibleAndInteractive;
    private final StateFlow isQSVisible;
    private final KeyguardRepository keyguardRepository;
    private NotificationPresenter notificationPresenter;
    private NotificationsController notificationsController;
    private final CoroutineScope scope;
    private final TableLogBuffer tableLogBuffer;
    private final WindowRootViewVisibilityRepository windowRootViewVisibilityRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class VisibleInteractiveData {
        public final boolean isAwake;
        public final boolean isLockscreenOrShadeVisible;
        public final boolean isQSVisible;

        public VisibleInteractiveData(boolean z, boolean z2, boolean z3) {
            this.isLockscreenOrShadeVisible = z;
            this.isQSVisible = z2;
            this.isAwake = z3;
        }

        public final VisibleInteractiveData copy(boolean z, boolean z2, boolean z3) {
            return new VisibleInteractiveData(z, z2, z3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VisibleInteractiveData)) {
                return false;
            }
            VisibleInteractiveData visibleInteractiveData = (VisibleInteractiveData) obj;
            return this.isLockscreenOrShadeVisible == visibleInteractiveData.isLockscreenOrShadeVisible && this.isQSVisible == visibleInteractiveData.isQSVisible && this.isAwake == visibleInteractiveData.isAwake;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isAwake) + ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isLockscreenOrShadeVisible) * 31, 31, this.isQSVisible);
        }

        public final boolean isInteractive() {
            return (this.isLockscreenOrShadeVisible || this.isQSVisible) && this.isAwake;
        }

        public final boolean isSame(VisibleInteractiveData visibleInteractiveData) {
            return isInteractive() == visibleInteractiveData.isInteractive() && this.isLockscreenOrShadeVisible == visibleInteractiveData.isLockscreenOrShadeVisible && this.isQSVisible == visibleInteractiveData.isQSVisible && this.isAwake == visibleInteractiveData.isAwake;
        }

        public String toString() {
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", TextFieldImplKt$$ExternalSyntheticOutline0.m("VisibleInteractiveData(isLockscreenOrShadeVisible=", ", isQSVisible=", ", isAwake=", this.isLockscreenOrShadeVisible, this.isQSVisible), this.isAwake);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.domain.interactor.WindowRootViewVisibilityInteractor$isLockscreenOrNotiOrQSVisibleAndInteractive$1, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function4 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(4, (Continuation) obj4);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            anonymousClass1.Z$2 = zBooleanValue3;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return new VisibleInteractiveData(z, z2, z3);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.domain.interactor.WindowRootViewVisibilityInteractor$isLockscreenOrNotiOrQSVisibleAndInteractive$2, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = WindowRootViewVisibilityInteractor.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((WithPrev) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WithPrev withPrev = (WithPrev) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            VisibleInteractiveData visibleInteractiveData = (VisibleInteractiveData) withPrev.previousValue;
            VisibleInteractiveData visibleInteractiveData2 = (VisibleInteractiveData) withPrev.newValue;
            if (!visibleInteractiveData2.isSame(visibleInteractiveData)) {
                WindowRootViewVisibilityInteractor.access$logVisibleInteractiveData(WindowRootViewVisibilityInteractor.this, visibleInteractiveData, visibleInteractiveData2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.domain.interactor.WindowRootViewVisibilityInteractor$isLockscreenOrShadeVisibleAndInteractive$1, reason: invalid class name and case insensitive filesystem */
    final class C15371 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            C15371 c15371 = new C15371(3, (Continuation) obj3);
            c15371.Z$0 = zBooleanValue;
            c15371.Z$1 = zBooleanValue2;
            return c15371.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && z2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.domain.interactor.WindowRootViewVisibilityInteractor$start$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C15381 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.scene.domain.interactor.WindowRootViewVisibilityInteractor$start$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes2.dex */
        public final class C03941 implements FlowCollector {
            public /* synthetic */ WindowRootViewVisibilityInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                WindowRootViewVisibilityInteractor windowRootViewVisibilityInteractor = this.this$0;
                if (zBooleanValue) {
                    WindowRootViewVisibilityRepository windowRootViewVisibilityRepository = windowRootViewVisibilityInteractor.windowRootViewVisibilityRepository;
                    StatusBarState statusBarState = (StatusBarState) windowRootViewVisibilityInteractor.keyguardRepository.getStatusBarState().getValue();
                    boolean z = !windowRootViewVisibilityInteractor.isNotifPresenterFullyCollapsed() && (statusBarState == StatusBarState.SHADE || statusBarState == StatusBarState.SHADE_LOCKED);
                    int notificationLoad = windowRootViewVisibilityInteractor.getNotificationLoad();
                    windowRootViewVisibilityRepository.getClass();
                    WindowRootViewVisibilityRepository$$ExternalSyntheticLambda0 windowRootViewVisibilityRepository$$ExternalSyntheticLambda0 = new WindowRootViewVisibilityRepository$$ExternalSyntheticLambda0();
                    windowRootViewVisibilityRepository$$ExternalSyntheticLambda0.f$0 = windowRootViewVisibilityRepository;
                    windowRootViewVisibilityRepository$$ExternalSyntheticLambda0.f$1 = z;
                    windowRootViewVisibilityRepository$$ExternalSyntheticLambda0.f$2 = notificationLoad;
                    VarHandle.storeStoreFence();
                    windowRootViewVisibilityRepository.executeServiceCallOnUiBg(windowRootViewVisibilityRepository$$ExternalSyntheticLambda0);
                } else {
                    WindowRootViewVisibilityRepository windowRootViewVisibilityRepository2 = windowRootViewVisibilityInteractor.windowRootViewVisibilityRepository;
                    windowRootViewVisibilityRepository2.getClass();
                    WindowRootViewVisibilityRepository$$ExternalSyntheticLambda1 windowRootViewVisibilityRepository$$ExternalSyntheticLambda1 = new WindowRootViewVisibilityRepository$$ExternalSyntheticLambda1();
                    windowRootViewVisibilityRepository$$ExternalSyntheticLambda1.f$0 = windowRootViewVisibilityRepository2;
                    VarHandle.storeStoreFence();
                    windowRootViewVisibilityRepository2.executeServiceCallOnUiBg(windowRootViewVisibilityRepository$$ExternalSyntheticLambda1);
                }
                return Unit.INSTANCE;
            }
        }

        public C15381(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WindowRootViewVisibilityInteractor.this.new C15381(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15381) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlowIsLockscreenOrNotiOrQSVisibleAndInteractive = WindowRootViewVisibilityInteractor.this.isLockscreenOrNotiOrQSVisibleAndInteractive();
                WindowRootViewVisibilityInteractor windowRootViewVisibilityInteractor = WindowRootViewVisibilityInteractor.this;
                C03941 c03941 = new C03941();
                c03941.this$0 = windowRootViewVisibilityInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsLockscreenOrNotiOrQSVisibleAndInteractive.collect(c03941, this) == coroutine_suspended) {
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

    public WindowRootViewVisibilityInteractor(CoroutineScope coroutineScope, WindowRootViewVisibilityRepository windowRootViewVisibilityRepository, KeyguardRepository keyguardRepository, HeadsUpManager headsUpManager, PowerInteractor powerInteractor, ActiveNotificationsInteractor activeNotificationsInteractor, Provider provider, TableLogBuffer tableLogBuffer) {
        this.scope = coroutineScope;
        this.windowRootViewVisibilityRepository = windowRootViewVisibilityRepository;
        this.keyguardRepository = keyguardRepository;
        this.headsUpManager = headsUpManager;
        this.activeNotificationsInteractor = activeNotificationsInteractor;
        this.tableLogBuffer = tableLogBuffer;
        StateFlow stateFlowIsLockscreenOrShadeVisible = windowRootViewVisibilityRepository.isLockscreenOrShadeVisible();
        this.isLockscreenOrShadeVisible = stateFlowIsLockscreenOrShadeVisible;
        StateFlow stateFlowIsQSVisible = windowRootViewVisibilityRepository.isQSVisible();
        this.isQSVisible = stateFlowIsQSVisible;
        Flow flowCombine = FlowKt.combine(stateFlowIsLockscreenOrShadeVisible, powerInteractor.isAwake(), new C15371(3, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted eagerly = companion.getEagerly();
        Boolean bool = Boolean.FALSE;
        this.isLockscreenOrShadeVisibleAndInteractive = FlowKt.stateIn(flowCombine, coroutineScope, eagerly, bool);
        Flow flowOnEach = FlowKt.onEach(com.android.systemui.util.kotlin.FlowKt.pairwise(FlowKt.combine(stateFlowIsLockscreenOrShadeVisible, stateFlowIsQSVisible, powerInteractor.isAwake(), new AnonymousClass1(4, null)), new VisibleInteractiveData(false, false, false)), new AnonymousClass2(null));
        WindowRootViewVisibilityInteractor$special$$inlined$map$1 windowRootViewVisibilityInteractor$special$$inlined$map$1 = new WindowRootViewVisibilityInteractor$special$$inlined$map$1();
        windowRootViewVisibilityInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowOnEach;
        VarHandle.storeStoreFence();
        this.isLockscreenOrNotiOrQSVisibleAndInteractive = FlowKt.stateIn(windowRootViewVisibilityInteractor$special$$inlined$map$1, coroutineScope, companion.getEagerly(), bool);
    }

    public static final void access$logVisibleInteractiveData(WindowRootViewVisibilityInteractor windowRootViewVisibilityInteractor, VisibleInteractiveData visibleInteractiveData, VisibleInteractiveData visibleInteractiveData2) {
        windowRootViewVisibilityInteractor.tableLogBuffer.logChange("", TAG, " new: " + visibleInteractiveData2 + ", old: " + visibleInteractiveData);
    }

    private final int getActiveNotificationsCount() {
        return this.activeNotificationsInteractor.getAllNotificationsCountValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getNotificationLoad() {
        if (this.headsUpManager.hasPinnedHeadsUp() && isNotifPresenterFullyCollapsed()) {
            return 1;
        }
        return getActiveNotificationsCount();
    }

    public final StateFlow isLockscreenOrNotiOrQSVisibleAndInteractive() {
        return this.isLockscreenOrNotiOrQSVisibleAndInteractive;
    }

    public final StateFlow isLockscreenOrShadeVisible() {
        return this.isLockscreenOrShadeVisible;
    }

    public final StateFlow isLockscreenOrShadeVisibleAndInteractive() {
        return this.isLockscreenOrShadeVisibleAndInteractive;
    }

    public final boolean isNotifPresenterFullyCollapsed() {
        NotificationPresenter notificationPresenter = this.notificationPresenter;
        if (notificationPresenter != null) {
            return ((StatusBarNotificationPresenter) notificationPresenter).mPanelExpansionInteractor.isFullyCollapsed();
        }
        return true;
    }

    public final StateFlow isQSVisible() {
        return this.isQSVisible;
    }

    public final void setIsLockscreenOrShadeVisible(boolean z) {
        this.windowRootViewVisibilityRepository.setIsLockscreenOrShadeVisible(z);
    }

    public final void setIsQSVisible(boolean z) {
        this.windowRootViewVisibilityRepository.setIsQSVisible(z);
    }

    public final void setUp(NotificationPresenter notificationPresenter, NotificationsController notificationsController) {
        this.notificationPresenter = notificationPresenter;
        this.notificationsController = notificationsController;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new C15381(null), 7);
    }
}
