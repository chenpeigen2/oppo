package com.android.systemui.haptics.slider;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SliderStateTracker extends SliderTracker {
    private final SeekableSliderTrackerConfig config;
    public float latestProgress;
    private Job timerJob;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.haptics.slider.SliderStateTracker$launchTimer$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = SliderStateTracker.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long waitTimeMillis = SliderStateTracker.this.config.getWaitTimeMillis();
                this.L$0 = coroutineScope;
                this.label = 1;
                if (DelayKt.delay(waitTimeMillis, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            if (CoroutineScopeKt.isActive(coroutineScope) && SliderStateTracker.this.getCurrentState() == SliderState.WAIT) {
                SliderStateTracker.this.setState(SliderState.DRAG_HANDLE_ACQUIRED_BY_TOUCH);
                SliderStateTracker sliderStateTracker = SliderStateTracker.this;
                sliderStateTracker.executeOnState(sliderStateTracker.getCurrentState());
            }
            return Unit.INSTANCE;
        }
    }

    public SliderStateTracker(SliderStateListener sliderStateListener, SliderEventProducer sliderEventProducer, CoroutineScope coroutineScope, SeekableSliderTrackerConfig seekableSliderTrackerConfig) {
        super(coroutineScope, sliderStateListener, sliderEventProducer);
        this.config = seekableSliderTrackerConfig;
    }

    public final boolean bookendReached(float f) {
        return f >= this.config.getUpperBookendThreshold() || f <= this.config.getLowerBookendThreshold();
    }

    public final void executeOnBookend() {
        if (this.latestProgress >= this.config.getUpperBookendThreshold()) {
            ((SliderHapticFeedbackProvider) getSliderListener()).onUpperBookend();
        } else {
            ((SliderHapticFeedbackProvider) getSliderListener()).onLowerBookend();
        }
    }

    @Override // com.android.systemui.haptics.slider.SliderTracker
    public void executeOnState(SliderState sliderState) {
        switch (sliderState.ordinal()) {
            case 2:
                getSliderListener().getClass();
                break;
            case 3:
                ((SliderHapticFeedbackProvider) getSliderListener()).dragTextureLastProgress = -1.0f;
                resetState();
                break;
            case 4:
                ((SliderHapticFeedbackProvider) getSliderListener()).onProgress(this.latestProgress);
                break;
            case 5:
                executeOnBookend();
                break;
            case 6:
                getSliderListener().getClass();
                break;
            case 8:
                getSliderListener().getClass();
                break;
            case 9:
                ((SliderHapticFeedbackProvider) getSliderListener()).onProgress(this.latestProgress);
                break;
            case 10:
                executeOnBookend();
                resetState();
                break;
        }
    }

    @Override // com.android.systemui.haptics.slider.SliderTracker
    public Object iterateState(SliderEvent sliderEvent, Continuation continuation) {
        SliderState sliderState;
        SliderState sliderState2;
        switch (getCurrentState().ordinal()) {
            case 0:
                SliderEventType type = sliderEvent.getType();
                float currentProgress = sliderEvent.getCurrentProgress();
                if (type != SliderEventType.STARTED_TRACKING_TOUCH) {
                    if (type == SliderEventType.STARTED_TRACKING_PROGRAM || type == SliderEventType.PROGRESS_CHANGE_BY_PROGRAM) {
                        setState(bookendReached(currentProgress) ? SliderState.ARROW_HANDLE_REACHED_BOOKEND : SliderState.ARROW_HANDLE_MOVED_ONCE);
                        break;
                    }
                } else {
                    this.timerJob = launchTimer();
                    setState(SliderState.WAIT);
                    break;
                }
                break;
            case 1:
                SliderEventType type2 = sliderEvent.getType();
                float currentProgress2 = sliderEvent.getCurrentProgress();
                SliderState currentState = getCurrentState();
                SliderState sliderState3 = SliderState.WAIT;
                if (currentState == sliderState3) {
                    boolean z = Math.abs(currentProgress2 - this.latestProgress) > this.config.getJumpThreshold() - 1.0E-5f;
                    if (type2 == SliderEventType.PROGRESS_CHANGE_BY_USER) {
                        if (bookendReached(currentProgress2)) {
                            setState(SliderState.JUMP_BOOKEND_SELECTED);
                        } else if (z) {
                            setState(SliderState.JUMP_TRACK_LOCATION_SELECTED);
                        } else {
                            setState(SliderState.DRAG_HANDLE_ACQUIRED_BY_TOUCH);
                        }
                    } else if (type2 == SliderEventType.STOPPED_TRACKING_TOUCH) {
                        setState(SliderState.IDLE);
                    }
                    if (getCurrentState() != sliderState3) {
                        Job job = this.timerJob;
                        if (job != null) {
                            Job.Key key = Job.Key;
                            job.cancel(null);
                        }
                        this.timerJob = null;
                        break;
                    }
                }
                break;
            case 2:
                SliderEventType type3 = sliderEvent.getType();
                if (type3 != SliderEventType.STOPPED_TRACKING_TOUCH) {
                    if (type3 == SliderEventType.PROGRESS_CHANGE_BY_USER) {
                        setState(SliderState.DRAG_HANDLE_DRAGGING);
                        break;
                    }
                } else {
                    setState(SliderState.DRAG_HANDLE_RELEASED_FROM_TOUCH);
                    break;
                }
                break;
            case 3:
                setState(SliderState.IDLE);
                break;
            case 4:
                SliderEventType type4 = sliderEvent.getType();
                float currentProgress3 = sliderEvent.getCurrentProgress();
                if (type4 != SliderEventType.STOPPED_TRACKING_TOUCH) {
                    if (type4 == SliderEventType.PROGRESS_CHANGE_BY_USER && bookendReached(currentProgress3)) {
                        setState(SliderState.DRAG_HANDLE_REACHED_BOOKEND);
                        break;
                    }
                } else {
                    setState(SliderState.DRAG_HANDLE_RELEASED_FROM_TOUCH);
                    break;
                }
                break;
            case 5:
                SliderEventType type5 = sliderEvent.getType();
                float currentProgress4 = sliderEvent.getCurrentProgress();
                if (type5 != SliderEventType.PROGRESS_CHANGE_BY_USER) {
                    if (type5 == SliderEventType.STOPPED_TRACKING_TOUCH) {
                        setState(SliderState.DRAG_HANDLE_RELEASED_FROM_TOUCH);
                        break;
                    }
                } else if (!bookendReached(currentProgress4)) {
                    setState(SliderState.DRAG_HANDLE_DRAGGING);
                    break;
                }
                break;
            case 6:
                int iOrdinal = sliderEvent.getType().ordinal();
                if (iOrdinal == 3) {
                    setState(SliderState.DRAG_HANDLE_DRAGGING);
                    break;
                } else if (iOrdinal == 5) {
                    setState(SliderState.DRAG_HANDLE_RELEASED_FROM_TOUCH);
                    break;
                }
                break;
            case 7:
                int iOrdinal2 = sliderEvent.getType().ordinal();
                if (iOrdinal2 == 3) {
                    setState(SliderState.DRAG_HANDLE_DRAGGING);
                    break;
                } else if (iOrdinal2 == 5) {
                    setState(SliderState.DRAG_HANDLE_RELEASED_FROM_TOUCH);
                    break;
                }
                break;
            case 8:
                int iOrdinal3 = sliderEvent.getType().ordinal();
                if (iOrdinal3 != 1) {
                    sliderState = iOrdinal3 != 4 ? iOrdinal3 != 6 ? SliderState.ARROW_HANDLE_MOVED_ONCE : SliderState.IDLE : SliderState.ARROW_HANDLE_MOVES_CONTINUOUSLY;
                } else {
                    this.timerJob = launchTimer();
                    sliderState = SliderState.WAIT;
                }
                setState(sliderState);
                break;
            case 9:
                SliderEventType type6 = sliderEvent.getType();
                boolean zBookendReached = bookendReached(sliderEvent.getCurrentProgress());
                int iOrdinal4 = type6.ordinal();
                if (iOrdinal4 != 1) {
                    sliderState2 = iOrdinal4 != 4 ? iOrdinal4 != 6 ? SliderState.ARROW_HANDLE_MOVES_CONTINUOUSLY : SliderState.IDLE : zBookendReached ? SliderState.ARROW_HANDLE_REACHED_BOOKEND : SliderState.ARROW_HANDLE_MOVES_CONTINUOUSLY;
                } else {
                    this.timerJob = launchTimer();
                    sliderState2 = SliderState.WAIT;
                }
                setState(sliderState2);
                break;
            case 10:
                setState(SliderState.IDLE);
                break;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
        }
        this.latestProgress = sliderEvent.getCurrentProgress();
        return Unit.INSTANCE;
    }

    public final Job launchTimer() {
        return CoroutineTracingKt.launchTraced$default(getScope(), null, null, null, new AnonymousClass1(null), 7);
    }

    @Override // com.android.systemui.haptics.slider.SliderTracker
    public final void resetState() {
        Job job = this.timerJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.timerJob = null;
        super.resetState();
    }

    public final void setState(SliderState sliderState) {
        setCurrentState(sliderState);
    }
}
