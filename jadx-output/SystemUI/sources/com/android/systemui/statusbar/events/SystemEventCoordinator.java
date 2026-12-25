package com.android.systemui.statusbar.events;

import android.content.Context;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.R;
import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.privacy.PrivacyChipBuilder;
import com.android.systemui.privacy.PrivacyItemController;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.policy.ShouldShowForDisplay;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SystemEventCoordinator {
    private final SystemEventCoordinator$batteryStateListener$1 batteryStateListener;
    private Job connectedDisplayCollectionJob;
    private final Context context;
    private final String defaultCameraPackageName;
    private final LogBuffer logBuffer;
    private final CoroutineContext mainCoroutineContext;
    private final Flow onDisplayConnectedFlow;
    private final PrivacyItemController privacyController;
    private final SystemEventCoordinator$privacyStateListener$1 privacyStateListener;
    public SystemStatusAnimationScheduler scheduler;
    private final CoroutineScope scope;
    private final ShadeInteractor shadeInteractor;
    private final ShouldShowForDisplay shouldShowForDisplay;
    private final StatusBarStateController stateController;
    private final SystemClock systemClock;
    private final String tag;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.events.SystemEventCoordinator$notifyPluggedIn$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $batteryLevel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, Continuation continuation) {
            super(2, continuation);
            this.$batteryLevel = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SystemEventCoordinator.this.new AnonymousClass1(this.$batteryLevel, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            SystemStatusAnimationScheduler systemStatusAnimationScheduler = SystemEventCoordinator.this.scheduler;
            (systemStatusAnimationScheduler != null ? systemStatusAnimationScheduler : null).onStatusEvent(new BatteryEvent(this.$batteryLevel));
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.events.SystemEventCoordinator$notifyPrivacyItemsChanged$2, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ PrivacyEvent $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(PrivacyEvent privacyEvent, Continuation continuation) {
            super(2, continuation);
            this.$event = privacyEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SystemEventCoordinator.this.new AnonymousClass2(this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            SystemStatusAnimationScheduler systemStatusAnimationScheduler = SystemEventCoordinator.this.scheduler;
            (systemStatusAnimationScheduler != null ? systemStatusAnimationScheduler : null).onStatusEvent(this.$event);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.events.SystemEventCoordinator$notifyPrivacyItemsEmpty$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    final class C16321 extends SuspendLambda implements Function2 {
        int label;

        public C16321(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SystemEventCoordinator.this.new C16321(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16321) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            SystemStatusAnimationScheduler systemStatusAnimationScheduler = SystemEventCoordinator.this.scheduler;
            ((SystemStatusAnimationSchedulerImpl) (systemStatusAnimationScheduler != null ? systemStatusAnimationScheduler : null)).removePersistentDot();
            return Unit.INSTANCE;
        }
    }

    public SystemEventCoordinator(SystemClock systemClock, ShadeInteractor shadeInteractor, StatusBarStateController statusBarStateController, PrivacyItemController privacyItemController, Context context, CoroutineScope coroutineScope, ConnectedDisplayInteractor connectedDisplayInteractor, LogBuffer logBuffer, CoroutineContext coroutineContext, ShouldShowForDisplay shouldShowForDisplay) {
        this.systemClock = systemClock;
        this.shadeInteractor = shadeInteractor;
        this.stateController = statusBarStateController;
        this.privacyController = privacyItemController;
        this.context = context;
        this.scope = coroutineScope;
        this.logBuffer = logBuffer;
        this.mainCoroutineContext = coroutineContext;
        this.shouldShowForDisplay = shouldShowForDisplay;
        this.tag = ActionsConstraints$$ExternalSyntheticOutline0.m(context.getDisplayId(), "SystemEventCoordinator(displayId=", ")");
        this.onDisplayConnectedFlow = connectedDisplayInteractor.getConnectedDisplayAddition();
        this.defaultCameraPackageName = context.getResources().getString(R.string.config_cameraGesturePackage);
        SystemEventCoordinator$batteryStateListener$1 systemEventCoordinator$batteryStateListener$1 = new SystemEventCoordinator$batteryStateListener$1();
        systemEventCoordinator$batteryStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.batteryStateListener = systemEventCoordinator$batteryStateListener$1;
        SystemEventCoordinator$privacyStateListener$1 systemEventCoordinator$privacyStateListener$1 = new SystemEventCoordinator$privacyStateListener$1();
        systemEventCoordinator$privacyStateListener$1.this$0 = this;
        systemEventCoordinator$privacyStateListener$1.currentPrivacyItems = CollectionsKt__CollectionsKt.emptyList();
        systemEventCoordinator$privacyStateListener$1.previousPrivacyItems = CollectionsKt__CollectionsKt.emptyList();
        ((SystemClockImpl) systemClock).getClass();
        systemEventCoordinator$privacyStateListener$1.timeLastEmpty = android.os.SystemClock.elapsedRealtime();
        systemEventCoordinator$privacyStateListener$1.appLastLocationUseTime = new LinkedHashMap();
        VarHandle.storeStoreFence();
        this.privacyStateListener = systemEventCoordinator$privacyStateListener$1;
    }

    public final void attachScheduler(SystemStatusAnimationScheduler systemStatusAnimationScheduler) {
        this.scheduler = systemStatusAnimationScheduler;
    }

    @VisibleForTesting
    public final PrivacyItemController.Callback getPrivacyStateListener() {
        return this.privacyStateListener;
    }

    public final void notifyPluggedIn(int i) {
        BuildersKt.launch$default(this.scope, this.mainCoroutineContext, null, new AnonymousClass1(i, null), 2);
    }

    public final void notifyPrivacyItemsChanged(boolean z) {
        PrivacyEvent privacyEvent = new PrivacyEvent(z);
        privacyEvent.setPrivacyItems(this.privacyStateListener.getCurrentPrivacyItems());
        privacyEvent.setContentDescription(this.context.getString(R.string.ongoing_privacy_chip_content_multiple_apps, new PrivacyChipBuilder(this.context, privacyEvent.getPrivacyItems()).joinTypes()));
        BuildersKt.launch$default(this.scope, this.mainCoroutineContext, null, new AnonymousClass2(privacyEvent, null), 2);
    }

    public final void notifyPrivacyItemsEmpty() {
        BuildersKt.launch$default(this.scope, this.mainCoroutineContext, null, new C16321(null), 2);
    }

    public final void startObserving() {
        if (this.shouldShowForDisplay.getShowPrivacy()) {
            this.privacyController.addCallback(this.privacyStateListener);
            ConnectedDisplayEvent connectedDisplayEvent = new ConnectedDisplayEvent();
            connectedDisplayEvent.setContentDescription(this.context.getString(R.string.connected_display_icon_desc));
            this.connectedDisplayCollectionJob = BuildersKt.launch$default(this.scope, this.mainCoroutineContext, null, new SystemEventCoordinator$startConnectedDisplayCollection$1(this, connectedDisplayEvent, null), 2);
        }
    }

    public final void stopObserving() {
        if (this.shouldShowForDisplay.getShowPrivacy()) {
            this.privacyController.removeCallback(this.privacyStateListener);
            Job job = this.connectedDisplayCollectionJob;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
        }
    }
}
