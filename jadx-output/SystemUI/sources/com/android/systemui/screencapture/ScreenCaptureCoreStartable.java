package com.android.systemui.screencapture;

import android.content.Context;
import android.os.UserHandle;
import com.android.systemui.CoreStartable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.screencapture.common.ScreenCaptureComponent;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureComponentInteractor;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureTargetDisplayInteractor;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureTracingInteractor;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureUiInteractor;
import com.android.systemui.screencapture.record.domain.interactor.ScreenCaptureRecordFeaturesInteractor;
import com.android.systemui.screencapture.ui.PostRecordingShelf;
import com.android.systemui.screencapture.ui.ScreenCaptureOverlayUi;
import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor;
import com.android.systemui.screenrecord.shared.model.ScreenRecording;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenCaptureCoreStartable implements CoreStartable {
    private final ActivityStarter activityStarter;
    private final CoroutineScope appScope;
    private final BroadcastDispatcher broadcastDispatcher;
    private final Context context;
    private final PostRecordingShelf.Factory postRecordingShelfFactory;
    private final ScreenCaptureComponentInteractor screenCaptureComponentInteractor;
    private final ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor;
    private final ScreenCaptureTargetDisplayInteractor screenCaptureTargetDisplayInteractor;
    private final ScreenCaptureTracingInteractor screenCaptureTracingInteractor;
    private final ScreenCaptureUiInteractor screenCaptureUiInteractor;
    private final ScreenCaptureUiReceiver screenCaptureUiReceiver;
    private final ScreenRecordingServiceInteractor screenRecordingServiceInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.ScreenCaptureCoreStartable$start$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ScreenCaptureCoreStartable.this.new AnonymousClass1(continuation);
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
                ScreenCaptureComponentInteractor screenCaptureComponentInteractor = ScreenCaptureCoreStartable.this.screenCaptureComponentInteractor;
                this.label = 1;
                if (screenCaptureComponentInteractor.initialize(this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.ScreenCaptureCoreStartable$start$3, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ ScreenCaptureComponent $this_start;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(ScreenCaptureComponent screenCaptureComponent, Continuation continuation) {
            super(2, continuation);
            this.$this_start = screenCaptureComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$this_start, continuation);
            anonymousClass3.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass3) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (z) {
                    ScreenCaptureOverlayUi screenCaptureOverlayUiScreenRecordOverlayUi = this.$this_start.screenRecordOverlayUi();
                    this.Z$0 = z;
                    this.label = 1;
                    if (screenCaptureOverlayUiScreenRecordOverlayUi.show(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    public ScreenCaptureCoreStartable(CoroutineScope coroutineScope, Context context, ScreenCaptureComponentInteractor screenCaptureComponentInteractor, ScreenCaptureUiInteractor screenCaptureUiInteractor, ScreenCaptureTargetDisplayInteractor screenCaptureTargetDisplayInteractor, ScreenRecordingServiceInteractor screenRecordingServiceInteractor, PostRecordingShelf.Factory factory, ActivityStarter activityStarter, ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor, ScreenCaptureTracingInteractor screenCaptureTracingInteractor, BroadcastDispatcher broadcastDispatcher, ScreenCaptureUiReceiver screenCaptureUiReceiver) {
        this.appScope = coroutineScope;
        this.context = context;
        this.screenCaptureComponentInteractor = screenCaptureComponentInteractor;
        this.screenCaptureUiInteractor = screenCaptureUiInteractor;
        this.screenCaptureTargetDisplayInteractor = screenCaptureTargetDisplayInteractor;
        this.screenRecordingServiceInteractor = screenRecordingServiceInteractor;
        this.postRecordingShelfFactory = factory;
        this.activityStarter = activityStarter;
        this.screenCaptureRecordFeaturesInteractor = screenCaptureRecordFeaturesInteractor;
        this.screenCaptureTracingInteractor = screenCaptureTracingInteractor;
        this.broadcastDispatcher = broadcastDispatcher;
        this.screenCaptureUiReceiver = screenCaptureUiReceiver;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        BuildersKt.launch$default(this.appScope, null, null, new AnonymousClass1(null), 3);
        for (ScreenCaptureType screenCaptureType : ScreenCaptureType.getEntries()) {
            FlowKt.launchIn(FlowKt.transformLatest(FlowKt.distinctUntilChanged(FlowKt.combine(FlowKt.onEach(this.screenCaptureUiInteractor.uiState(screenCaptureType), new ScreenCaptureCoreStartable$observeUiState$uiStateFlow$1(this, null)), FlowKt.onEach(this.screenCaptureComponentInteractor.screenCaptureComponent(screenCaptureType), new ScreenCaptureCoreStartable$observeUiState$componentFlow$1(this, null)), new ScreenCaptureCoreStartable$observeUiState$1(3, null))), new ScreenCaptureCoreStartable$observeUiState$$inlined$flatMapLatest$1(null, this, screenCaptureType)), this.appScope);
        }
        if (this.screenCaptureRecordFeaturesInteractor.isSmallScreenRecordingEnabled()) {
            FlowKt.launchIn(FlowKt.onEach(FlowKt.filterIsInstance(this.screenRecordingServiceInteractor.getScreenRecordings(), Reflection.getOrCreateKotlinClass(ScreenRecording.Saving.class)), new ScreenCaptureCoreStartable$setupSmallScreenPostRecordings$1(this, null)), this.appScope);
        }
        if (this.screenCaptureRecordFeaturesInteractor.isLargeScreenScreencaptureEnabled()) {
            Flow screenRecordings = this.screenRecordingServiceInteractor.getScreenRecordings();
            ScreenCaptureCoreStartable$setupLargeScreenPostRecordings$$inlined$filterIsInstance$1 screenCaptureCoreStartable$setupLargeScreenPostRecordings$$inlined$filterIsInstance$1 = new ScreenCaptureCoreStartable$setupLargeScreenPostRecordings$$inlined$filterIsInstance$1();
            screenCaptureCoreStartable$setupLargeScreenPostRecordings$$inlined$filterIsInstance$1.$this_unsafeTransform$inlined = screenRecordings;
            VarHandle.storeStoreFence();
            FlowKt.launchIn(FlowKt.onEach(screenCaptureCoreStartable$setupLargeScreenPostRecordings$$inlined$filterIsInstance$1, new ScreenCaptureCoreStartable$setupLargeScreenPostRecordings$1(this, null)), this.appScope);
        }
        BroadcastDispatcher.registerReceiver$default(this.broadcastDispatcher, this.screenCaptureUiReceiver, ScreenCaptureUiReceiver.Companion.intentFilter(), null, UserHandle.ALL, 0, 52);
    }
}
