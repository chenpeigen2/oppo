package com.android.systemui.qs.composefragment;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.qs.composefragment.ui.NotificationScrimClipParams;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.systemui.util.kotlin.WithPrev;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FrameLayoutTouchPassthrough extends FrameLayout {

    @Deprecated
    public static final String COL_CLIP_ENABLED = "enabled";
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String PREFIX_PARAMS = "params";
    private final MutableStateFlow _clipData;
    private final CoroutineDispatcher backgroundDispatcher;
    private final CanScrollQs canScrollQs;
    private final Path currentClippingPath;
    public boolean dirtyClipData;
    public float downX;
    public float downY;
    private final Function0 emitMotionEventForFalsing;
    private final Function2 isInBottomReservedArea;
    private final Configuration lastConfig;
    private final TableLogBuffer logBuffer;
    public boolean preventingIntercept;
    public boolean qsVisible;
    public final int touchSlop;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.composefragment.FrameLayoutTouchPassthrough$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.composefragment.FrameLayoutTouchPassthrough$1$1, reason: invalid class name and collision with other inner class name */
        final class C03331 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ FrameLayoutTouchPassthrough this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.qs.composefragment.FrameLayoutTouchPassthrough$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C03341 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ FrameLayoutTouchPassthrough this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.qs.composefragment.FrameLayoutTouchPassthrough$1$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C03351 implements FlowCollector {
                    public /* synthetic */ FrameLayoutTouchPassthrough this$0;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        WithPrev withPrev = (WithPrev) obj;
                        Pair pair = (Pair) withPrev.previousValue;
                        Pair pair2 = (Pair) withPrev.newValue;
                        FrameLayoutTouchPassthrough frameLayoutTouchPassthrough = this.this$0;
                        frameLayoutTouchPassthrough.logBuffer.logDiffs("params", (Diffable) pair.getSecond(), (Diffable) pair2.getSecond());
                        if (((Boolean) pair.getFirst()).booleanValue() != ((Boolean) pair2.getFirst()).booleanValue()) {
                            frameLayoutTouchPassthrough.logBuffer.logChange("", FrameLayoutTouchPassthrough.COL_CLIP_ENABLED, ((Boolean) pair2.getFirst()).booleanValue(), false);
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03341(FrameLayoutTouchPassthrough frameLayoutTouchPassthrough, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = frameLayoutTouchPassthrough;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C03341(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C03341) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowPairwise = FlowKt.pairwise(this.this$0._clipData, TuplesKt.to(Boxing.boxBoolean(false), new NotificationScrimClipParams()));
                        FrameLayoutTouchPassthrough frameLayoutTouchPassthrough = this.this$0;
                        C03351 c03351 = new C03351();
                        c03351.this$0 = frameLayoutTouchPassthrough;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowPairwise.collect(c03351, this) == coroutine_suspended) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03331(FrameLayoutTouchPassthrough frameLayoutTouchPassthrough, Continuation continuation) {
                super(2, continuation);
                this.this$0 = frameLayoutTouchPassthrough;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C03331 c03331 = new C03331(this.this$0, continuation);
                c03331.L$0 = obj;
                return c03331;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03331) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                CoroutineTracingKt.launchTraced$default(coroutineScope, "FrameLayoutTouchPassthrough.logs", this.this$0.backgroundDispatcher, null, new C03341(this.this$0, null), 4);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = FrameLayoutTouchPassthrough.this.new AnonymousClass1((Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.STARTED;
                C03331 c03331 = new C03331(FrameLayoutTouchPassthrough.this, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c03331, this) == coroutine_suspended) {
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
    public final class Companion {
    }

    public FrameLayoutTouchPassthrough(Context context, CanScrollQs canScrollQs, Function0 function0, TableLogBuffer tableLogBuffer, CoroutineDispatcher coroutineDispatcher, Function2 function2) {
        super(context);
        this.canScrollQs = canScrollQs;
        this.emitMotionEventForFalsing = function0;
        this.logBuffer = tableLogBuffer;
        this.backgroundDispatcher = coroutineDispatcher;
        this.isInBottomReservedArea = function2;
        this.lastConfig = new Configuration(context.getResources().getConfiguration());
        RepeatWhenAttachedKt.repeatWhenAttached$default(this, null, new AnonymousClass1(null), 3);
        this.currentClippingPath = new Path();
        this._clipData = StateFlowKt.MutableStateFlow(TuplesKt.to(Boolean.FALSE, new NotificationScrimClipParams()));
        this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    private final boolean getClipEnabled() {
        return getClipData().getFirst().booleanValue();
    }

    private final NotificationScrimClipParams getClipParams() {
        return getClipData().getSecond();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchConfigurationChanged(Configuration configuration) {
        if (this.lastConfig.updateFrom(configuration) != 0) {
            super.dispatchConfigurationChanged(configuration);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.dirtyClipData) {
            this.dirtyClipData = false;
            this.currentClippingPath.rewind();
            Pair<Boolean, NotificationScrimClipParams> clipData = getClipData();
            boolean zBooleanValue = ((Boolean) clipData.component1()).booleanValue();
            NotificationScrimClipParams notificationScrimClipParams = (NotificationScrimClipParams) clipData.component2();
            if (zBooleanValue) {
                this.currentClippingPath.addRoundRect(-notificationScrimClipParams.getLeftInset(), notificationScrimClipParams.getTop(), notificationScrimClipParams.getRightInset() + getWidth(), notificationScrimClipParams.getBottom(), notificationScrimClipParams.getRadius(), notificationScrimClipParams.getRadius(), Path.Direction.CW);
            }
        }
        if (!this.currentClippingPath.isEmpty()) {
            canvas.translate(0.0f, -getTranslationY());
            canvas.clipOutPath(this.currentClippingPath);
            canvas.translate(0.0f, getTranslationY());
        }
        if (this.qsVisible) {
            super.dispatchDraw(canvas);
        }
    }

    public final Pair<Boolean, NotificationScrimClipParams> getClipData() {
        return (Pair) this._clipData.getValue();
    }

    public final float getDownX() {
        return this.downX;
    }

    public final float getDownY() {
        return this.downY;
    }

    public final boolean getPreventingIntercept() {
        return this.preventingIntercept;
    }

    public final boolean getQsVisible() {
        return this.qsVisible;
    }

    public final int getTouchSlop() {
        return this.touchSlop;
    }

    public boolean isTransformedTouchPointInView(float f, float f2, View view, PointF pointF) {
        if ((!getClipEnabled() || getTranslationY() + f2 <= getClipParams().getTop()) && !((Boolean) this.isInBottomReservedArea.invoke(Float.valueOf(f), Float.valueOf(f2))).booleanValue()) {
            return super.isTransformedTouchPointInView(f, f2, view, pointF);
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.preventingIntercept = false;
            if (((QSFragmentCompose$onCreateView$canScrollQs$1) this.canScrollQs).forward()) {
                this.preventingIntercept = true;
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            }
            this.downY = motionEvent.getY();
            this.downX = motionEvent.getX();
        } else if (actionMasked == 2) {
            float y = motionEvent.getY();
            float x = motionEvent.getX();
            float f = y - this.downY;
            float f2 = x - this.downX;
            boolean z = f < ((float) (-this.touchSlop)) && !((QSFragmentCompose$onCreateView$canScrollQs$1) this.canScrollQs).forward();
            boolean z2 = Math.abs(f2) < Math.abs(f);
            if (z && z2) {
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0048  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r4) {
        /*
            r3 = this;
            int r0 = r4.getActionMasked()
            r1 = 1
            if (r0 == 0) goto L14
            if (r0 == r1) goto La
            goto L4e
        La:
            boolean r0 = r3.preventingIntercept
            if (r0 == 0) goto L4e
            kotlin.jvm.functions.Function0 r0 = r3.emitMotionEventForFalsing
            r0.invoke()
            goto L4e
        L14:
            r0 = 0
            r3.preventingIntercept = r0
            com.android.systemui.qs.composefragment.CanScrollQs r2 = r3.canScrollQs
            com.android.systemui.qs.composefragment.QSFragmentCompose$onCreateView$canScrollQs$1 r2 = (com.android.systemui.qs.composefragment.QSFragmentCompose$onCreateView$canScrollQs$1) r2
            boolean r2 = r2.forward()
            if (r2 == 0) goto L2d
            r3.preventingIntercept = r1
            android.view.ViewParent r0 = r3.getParent()
            if (r0 == 0) goto L4e
            r0.requestDisallowInterceptTouchEvent(r1)
            goto L4e
        L2d:
            com.android.systemui.qs.composefragment.CanScrollQs r1 = r3.canScrollQs
            com.android.systemui.qs.composefragment.QSFragmentCompose$onCreateView$canScrollQs$1 r1 = (com.android.systemui.qs.composefragment.QSFragmentCompose$onCreateView$canScrollQs$1) r1
            com.android.systemui.qs.composefragment.QSFragmentCompose r1 = r1.this$0
            androidx.compose.foundation.ScrollState r2 = com.android.systemui.qs.composefragment.QSFragmentCompose.access$getScrollState$p(r1)
            boolean r2 = r2.getCanScrollBackward()
            if (r2 == 0) goto L48
            com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel r2 = r1.viewModel
            if (r2 != 0) goto L42
            r2 = 0
        L42:
            boolean r2 = r2.isQsFullyExpanded()
            if (r2 != 0) goto L4e
        L48:
            boolean r1 = r1.isCustomizing()
            if (r1 == 0) goto L53
        L4e:
            boolean r3 = super.onTouchEvent(r4)
            return r3
        L53:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.composefragment.FrameLayoutTouchPassthrough.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setClipData(Pair<Boolean, NotificationScrimClipParams> pair) {
        if (Intrinsics.areEqual(this._clipData.getValue(), pair)) {
            return;
        }
        this._clipData.setValue(pair);
        this.dirtyClipData = true;
        invalidate();
    }

    public final void setDownX(float f) {
        this.downX = f;
    }

    public final void setDownY(float f) {
        this.downY = f;
    }

    public final void setPreventingIntercept(boolean z) {
        this.preventingIntercept = z;
    }

    public final void setQsVisible(boolean z) {
        if (z != this.qsVisible) {
            this.qsVisible = z;
            invalidate();
        }
    }
}
