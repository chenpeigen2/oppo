package kotlinx.coroutines.channels;

import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.material.ripple.Ripple_androidKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.tooling.ComposeStackTraceBuilder$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicLong;
import kotlinx.atomicfu.AtomicRef;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.JobSupport$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.internal.ConcurrentLinkedListKt;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.SegmentOrClosed;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.selects.SelectClause1;
import kotlinx.coroutines.selects.SelectClause1Impl;
import kotlinx.coroutines.selects.SelectClause2;
import kotlinx.coroutines.selects.SelectClause2Impl;
import kotlinx.coroutines.selects.SelectImplementation;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.selects.TrySelectDetailedResult;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class BufferedChannel implements Channel {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final AtomicRef _closeCause;
    private final AtomicLong bufferEnd;
    private final AtomicRef bufferEndSegment;
    public final int capacity;
    private final AtomicRef closeHandler;
    private final AtomicLong completedExpandBuffersAndPauseFlag;
    public final Function1 onUndeliveredElement;
    private final Function3 onUndeliveredElementReceiveCancellationConstructor;
    private final AtomicRef receiveSegment;
    private final AtomicLong receivers;
    private final AtomicRef sendSegment;
    private final AtomicLong sendersAndCloseStatus;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BufferedChannelIterator implements ChannelIterator, Waiter {
        private CancellableContinuationImpl continuation;
        private Object receiveResult = BufferedChannelKt.NO_RECEIVE_RESULT;

        public BufferedChannelIterator() {
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        public Object hasNext(Continuation continuation) {
            ChannelSegment channelSegment;
            Boolean boolBoxBoolean;
            ChannelSegment channelSegment2;
            boolean z = true;
            if (this.receiveResult == BufferedChannelKt.NO_RECEIVE_RESULT || this.receiveResult == BufferedChannelKt.getCHANNEL_CLOSED()) {
                BufferedChannel bufferedChannel = BufferedChannel.this;
                ChannelSegment channelSegment3 = (ChannelSegment) bufferedChannel.receiveSegment.getValue();
                while (true) {
                    if (bufferedChannel.isClosedForReceive()) {
                        this.receiveResult = BufferedChannelKt.getCHANNEL_CLOSED();
                        Throwable closeCause = bufferedChannel.getCloseCause();
                        if (closeCause != null) {
                            throw StackTraceRecoveryKt.recoverStackTrace(closeCause);
                        }
                        z = false;
                    } else {
                        long andIncrement = bufferedChannel.receivers.getAndIncrement();
                        long j = BufferedChannelKt.SEGMENT_SIZE;
                        long j2 = andIncrement / j;
                        int i = (int) (andIncrement % j);
                        if (channelSegment3.id != j2) {
                            ChannelSegment channelSegmentFindSegmentReceive = bufferedChannel.findSegmentReceive(j2, channelSegment3);
                            if (channelSegmentFindSegmentReceive == null) {
                                continue;
                            } else {
                                channelSegment = channelSegmentFindSegmentReceive;
                            }
                        } else {
                            channelSegment = channelSegment3;
                        }
                        Object objUpdateCellReceive = bufferedChannel.updateCellReceive(channelSegment, i, andIncrement, null);
                        BufferedChannel$$ExternalSyntheticLambda1 bufferedChannel$$ExternalSyntheticLambda1 = null;
                        if (objUpdateCellReceive == BufferedChannelKt.SUSPEND) {
                            Path$$ExternalSyntheticBUOutline0.m$1("unreachable");
                            return null;
                        }
                        if (objUpdateCellReceive == BufferedChannelKt.FAILED) {
                            if (andIncrement < bufferedChannel.getSendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                                channelSegment.cleanPrev();
                            }
                            channelSegment3 = channelSegment;
                        } else {
                            if (objUpdateCellReceive == BufferedChannelKt.SUSPEND_NO_WAITER) {
                                CancellableContinuationImpl orCreateCancellableContinuation = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
                                try {
                                    this.continuation = orCreateCancellableContinuation;
                                    Object objUpdateCellReceive2 = bufferedChannel.updateCellReceive(channelSegment, i, andIncrement, this);
                                    if (objUpdateCellReceive2 == BufferedChannelKt.SUSPEND) {
                                        invokeOnCancellation(channelSegment, i);
                                    } else if (objUpdateCellReceive2 == BufferedChannelKt.FAILED) {
                                        if (andIncrement < bufferedChannel.getSendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                                            channelSegment.cleanPrev();
                                        }
                                        ChannelSegment channelSegment4 = (ChannelSegment) bufferedChannel.receiveSegment.getValue();
                                        while (true) {
                                            if (bufferedChannel.isClosedForReceive()) {
                                                CancellableContinuationImpl cancellableContinuationImpl = this.continuation;
                                                cancellableContinuationImpl.getClass();
                                                this.continuation = null;
                                                this.receiveResult = BufferedChannelKt.getCHANNEL_CLOSED();
                                                Throwable closeCause2 = bufferedChannel.getCloseCause();
                                                if (closeCause2 == null) {
                                                    cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(Boolean.FALSE));
                                                } else {
                                                    cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(ResultKt.createFailure(closeCause2)));
                                                }
                                            } else {
                                                long andIncrement2 = bufferedChannel.receivers.getAndIncrement();
                                                long j3 = BufferedChannelKt.SEGMENT_SIZE;
                                                long j4 = andIncrement2 / j3;
                                                int i2 = (int) (andIncrement2 % j3);
                                                if (channelSegment4.id != j4) {
                                                    ChannelSegment channelSegmentFindSegmentReceive2 = bufferedChannel.findSegmentReceive(j4, channelSegment4);
                                                    if (channelSegmentFindSegmentReceive2 != null) {
                                                        channelSegment2 = channelSegmentFindSegmentReceive2;
                                                    }
                                                } else {
                                                    channelSegment2 = channelSegment4;
                                                }
                                                Object objUpdateCellReceive3 = bufferedChannel.updateCellReceive(channelSegment2, i2, andIncrement2, this);
                                                ChannelSegment channelSegment5 = channelSegment2;
                                                if (objUpdateCellReceive3 == BufferedChannelKt.SUSPEND) {
                                                    invokeOnCancellation(channelSegment5, i2);
                                                    break;
                                                }
                                                if (objUpdateCellReceive3 == BufferedChannelKt.FAILED) {
                                                    if (andIncrement2 < bufferedChannel.getSendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                                                        channelSegment5.cleanPrev();
                                                    }
                                                    channelSegment4 = channelSegment5;
                                                } else {
                                                    if (objUpdateCellReceive3 == BufferedChannelKt.SUSPEND_NO_WAITER) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    channelSegment5.cleanPrev();
                                                    this.receiveResult = objUpdateCellReceive3;
                                                    this.continuation = null;
                                                    boolBoxBoolean = Boxing.boxBoolean(true);
                                                    Function1 function1 = bufferedChannel.onUndeliveredElement;
                                                    if (function1 != null) {
                                                        bufferedChannel$$ExternalSyntheticLambda1 = new BufferedChannel$$ExternalSyntheticLambda1();
                                                        bufferedChannel$$ExternalSyntheticLambda1.f$0 = function1;
                                                        bufferedChannel$$ExternalSyntheticLambda1.f$1 = objUpdateCellReceive3;
                                                    }
                                                }
                                            }
                                        }
                                        orCreateCancellableContinuation.resume((CancellableContinuationImpl) boolBoxBoolean, (Function3) bufferedChannel$$ExternalSyntheticLambda1);
                                    } else {
                                        channelSegment.cleanPrev();
                                        this.receiveResult = objUpdateCellReceive2;
                                        this.continuation = null;
                                        boolBoxBoolean = Boxing.boxBoolean(true);
                                        Function1 function12 = bufferedChannel.onUndeliveredElement;
                                        if (function12 != null) {
                                            bufferedChannel$$ExternalSyntheticLambda1 = new BufferedChannel$$ExternalSyntheticLambda1();
                                            bufferedChannel$$ExternalSyntheticLambda1.f$0 = function12;
                                            bufferedChannel$$ExternalSyntheticLambda1.f$1 = objUpdateCellReceive2;
                                            VarHandle.storeStoreFence();
                                        }
                                        orCreateCancellableContinuation.resume((CancellableContinuationImpl) boolBoxBoolean, (Function3) bufferedChannel$$ExternalSyntheticLambda1);
                                    }
                                    Object result = orCreateCancellableContinuation.getResult();
                                    if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                        DebugProbesKt.probeCoroutineSuspended(continuation);
                                    }
                                    return result;
                                } catch (Throwable th) {
                                    orCreateCancellableContinuation.releaseClaimedReusableContinuation$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
                                    throw th;
                                }
                            }
                            channelSegment.cleanPrev();
                            this.receiveResult = objUpdateCellReceive;
                        }
                    }
                }
            }
            return Boxing.boxBoolean(z);
        }

        @Override // kotlinx.coroutines.Waiter
        public void invokeOnCancellation(Segment segment, int i) {
            CancellableContinuationImpl cancellableContinuationImpl = this.continuation;
            if (cancellableContinuationImpl != null) {
                cancellableContinuationImpl.invokeOnCancellation(segment, i);
            }
        }

        public final Object next() throws Throwable {
            Object obj = this.receiveResult;
            if (obj == BufferedChannelKt.NO_RECEIVE_RESULT) {
                Path$$ExternalSyntheticBUOutline0.m$1("`hasNext()` has not been invoked");
                return null;
            }
            this.receiveResult = BufferedChannelKt.NO_RECEIVE_RESULT;
            if (obj != BufferedChannelKt.getCHANNEL_CLOSED()) {
                return obj;
            }
            throw StackTraceRecoveryKt.recoverStackTrace(BufferedChannel.this.getReceiveException());
        }

        public final boolean tryResumeHasNext(Object obj) {
            CancellableContinuationImpl cancellableContinuationImpl = this.continuation;
            cancellableContinuationImpl.getClass();
            BufferedChannel$$ExternalSyntheticLambda1 bufferedChannel$$ExternalSyntheticLambda1 = null;
            this.continuation = null;
            this.receiveResult = obj;
            Boolean bool = Boolean.TRUE;
            Function1 function1 = BufferedChannel.this.onUndeliveredElement;
            if (function1 != null) {
                bufferedChannel$$ExternalSyntheticLambda1 = new BufferedChannel$$ExternalSyntheticLambda1();
                bufferedChannel$$ExternalSyntheticLambda1.f$0 = function1;
                bufferedChannel$$ExternalSyntheticLambda1.f$1 = obj;
                VarHandle.storeStoreFence();
            }
            return BufferedChannelKt.tryResume0(cancellableContinuationImpl, bool, bufferedChannel$$ExternalSyntheticLambda1);
        }

        public final void tryResumeHasNextOnClosedChannel() {
            CancellableContinuationImpl cancellableContinuationImpl = this.continuation;
            cancellableContinuationImpl.getClass();
            this.continuation = null;
            this.receiveResult = BufferedChannelKt.getCHANNEL_CLOSED();
            Throwable closeCause = BufferedChannel.this.getCloseCause();
            if (closeCause == null) {
                cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(Boolean.FALSE));
            } else {
                cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(ResultKt.createFailure(closeCause)));
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class SendBroadcast implements Waiter {
        public final /* synthetic */ CancellableContinuationImpl $$delegate_0;
        private final CancellableContinuation cont;

        public SendBroadcast(CancellableContinuation cancellableContinuation) {
            this.$$delegate_0 = (CancellableContinuationImpl) cancellableContinuation;
            this.cont = cancellableContinuation;
        }

        public final CancellableContinuation getCont() {
            return this.cont;
        }

        @Override // kotlinx.coroutines.Waiter
        public void invokeOnCancellation(Segment segment, int i) {
            this.$$delegate_0.invokeOnCancellation(segment, i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.channels.BufferedChannel$bindCancellationFun$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function3 {
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Function1 function1 = ((BufferedChannel) this.receiver).onUndeliveredElement;
            function1.getClass();
            OnUndeliveredElementKt.callUndeliveredElement(function1, obj2, (CoroutineContext) obj3);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.channels.BufferedChannel$bindCancellationFunResult$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3 {
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Object objM11143unboximpl = ((ChannelResult) obj2).m11143unboximpl();
            Function1 function1 = ((BufferedChannel) this.receiver).onUndeliveredElement;
            function1.getClass();
            Object objM11141getOrNullimpl = ChannelResult.m11141getOrNullimpl(objM11143unboximpl);
            objM11141getOrNullimpl.getClass();
            OnUndeliveredElementKt.callUndeliveredElement(function1, objM11141getOrNullimpl, (CoroutineContext) obj3);
            return Unit.INSTANCE;
        }
    }

    public BufferedChannel(int i, Function1 function1) {
        BufferedChannel$$ExternalSyntheticLambda0 bufferedChannel$$ExternalSyntheticLambda0;
        this.capacity = i;
        this.onUndeliveredElement = function1;
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        this.sendersAndCloseStatus = AtomicFU.atomic(0L);
        this.receivers = AtomicFU.atomic(0L);
        int i2 = BufferedChannelKt.SEGMENT_SIZE;
        this.bufferEnd = AtomicFU.atomic(i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L);
        this.completedExpandBuffersAndPauseFlag = AtomicFU.atomic(getBufferEndCounter());
        ChannelSegment channelSegment = new ChannelSegment(0L, null, this, 3);
        this.sendSegment = AtomicFU.atomic(channelSegment);
        this.receiveSegment = AtomicFU.atomic(channelSegment);
        this.bufferEndSegment = AtomicFU.atomic(isRendezvousOrUnlimited() ? BufferedChannelKt.NULL_SEGMENT : channelSegment);
        if (function1 != null) {
            bufferedChannel$$ExternalSyntheticLambda0 = new BufferedChannel$$ExternalSyntheticLambda0();
            bufferedChannel$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
        } else {
            bufferedChannel$$ExternalSyntheticLambda0 = null;
        }
        this.onUndeliveredElementReceiveCancellationConstructor = bufferedChannel$$ExternalSyntheticLambda0;
        this._closeCause = AtomicFU.atomic(BufferedChannelKt.NO_CLOSE_CAUSE);
        this.closeHandler = AtomicFU.atomic((Object) null);
    }

    public static final ChannelSegment access$findSegmentSend(BufferedChannel bufferedChannel, long j, ChannelSegment channelSegment) {
        Object objFindSegmentInternal;
        long value;
        long j2;
        AtomicRef atomicRef = bufferedChannel.sendSegment;
        Function2 function2 = (Function2) BufferedChannelKt.createSegmentFunction();
        loop0: while (true) {
            objFindSegmentInternal = ConcurrentLinkedListKt.findSegmentInternal(channelSegment, j, function2);
            if (!SegmentOrClosed.m11164isClosedimpl(objFindSegmentInternal)) {
                Segment segmentM11163getSegmentimpl = SegmentOrClosed.m11163getSegmentimpl(objFindSegmentInternal);
                while (true) {
                    Segment segment = (Segment) atomicRef.getValue();
                    if (segment.id >= segmentM11163getSegmentimpl.id) {
                        break loop0;
                    }
                    if (!segmentM11163getSegmentimpl.tryIncPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                        break;
                    }
                    if (atomicRef.compareAndSet(segment, segmentM11163getSegmentimpl)) {
                        if (segment.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                            segment.remove();
                        }
                    } else if (segmentM11163getSegmentimpl.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                        segmentM11163getSegmentimpl.remove();
                    }
                }
            } else {
                break;
            }
        }
        if (SegmentOrClosed.m11164isClosedimpl(objFindSegmentInternal)) {
            bufferedChannel.isClosedForSend();
            if (channelSegment.id * BufferedChannelKt.SEGMENT_SIZE < bufferedChannel.getReceiversCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                channelSegment.cleanPrev();
                return null;
            }
        } else {
            ChannelSegment channelSegment2 = (ChannelSegment) SegmentOrClosed.m11163getSegmentimpl(objFindSegmentInternal);
            long j3 = channelSegment2.id;
            if (j3 <= j) {
                return channelSegment2;
            }
            long j4 = j3 * BufferedChannelKt.SEGMENT_SIZE;
            AtomicLong atomicLong = bufferedChannel.sendersAndCloseStatus;
            do {
                value = atomicLong.getValue();
                j2 = 1152921504606846975L & value;
                if (j2 >= j4) {
                    break;
                }
            } while (!bufferedChannel.sendersAndCloseStatus.compareAndSet(value, (((int) (value >> 60)) << 60) + j2));
            if (channelSegment2.id * BufferedChannelKt.SEGMENT_SIZE < bufferedChannel.getReceiversCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                channelSegment2.cleanPrev();
            }
        }
        return null;
    }

    public static final void access$onClosedSendOnNoWaiterSuspend(BufferedChannel bufferedChannel, Object obj, CancellableContinuationImpl cancellableContinuationImpl) {
        Function1 function1 = bufferedChannel.onUndeliveredElement;
        if (function1 != null) {
            OnUndeliveredElementKt.callUndeliveredElement(function1, obj, cancellableContinuationImpl.getContext());
        }
        cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(ResultKt.createFailure(bufferedChannel.getSendException())));
    }

    public static final void access$prepareSenderForSuspension(BufferedChannel bufferedChannel, Waiter waiter, ChannelSegment channelSegment, int i) {
        waiter.invokeOnCancellation(channelSegment, i + BufferedChannelKt.SEGMENT_SIZE);
    }

    public static final void access$processResultSelectReceive(BufferedChannel bufferedChannel, Object obj) throws Throwable {
        bufferedChannel.getClass();
        if (obj == BufferedChannelKt.getCHANNEL_CLOSED()) {
            throw bufferedChannel.getReceiveException();
        }
    }

    public static final Object access$processResultSelectReceiveOrNull(BufferedChannel bufferedChannel, Object obj) throws Throwable {
        bufferedChannel.getClass();
        if (obj != BufferedChannelKt.getCHANNEL_CLOSED()) {
            return obj;
        }
        if (bufferedChannel.getCloseCause() == null) {
            return null;
        }
        throw bufferedChannel.getReceiveException();
    }

    public static final void access$registerSelectForReceive(BufferedChannel bufferedChannel, SelectInstance selectInstance) {
        ChannelSegment channelSegment;
        BufferedChannel bufferedChannel2;
        SelectInstance selectInstance2;
        int i;
        ChannelSegment channelSegment2 = (ChannelSegment) bufferedChannel.receiveSegment.getValue();
        while (!bufferedChannel.isClosedForReceive()) {
            long andIncrement = bufferedChannel.receivers.getAndIncrement();
            long j = BufferedChannelKt.SEGMENT_SIZE;
            long j2 = andIncrement / j;
            int i2 = (int) (andIncrement % j);
            if (channelSegment2.id != j2) {
                ChannelSegment channelSegmentFindSegmentReceive = bufferedChannel.findSegmentReceive(j2, channelSegment2);
                if (channelSegmentFindSegmentReceive == null) {
                    continue;
                } else {
                    channelSegment = channelSegmentFindSegmentReceive;
                    selectInstance2 = selectInstance;
                    i = i2;
                    bufferedChannel2 = bufferedChannel;
                }
            } else {
                channelSegment = channelSegment2;
                bufferedChannel2 = bufferedChannel;
                selectInstance2 = selectInstance;
                i = i2;
            }
            Object objUpdateCellReceive = bufferedChannel2.updateCellReceive(channelSegment, i, andIncrement, selectInstance2);
            channelSegment2 = channelSegment;
            if (objUpdateCellReceive == BufferedChannelKt.SUSPEND) {
                Waiter waiter = selectInstance2 instanceof Waiter ? (Waiter) selectInstance2 : null;
                if (waiter != null) {
                    waiter.invokeOnCancellation(channelSegment2, i);
                    return;
                }
                return;
            }
            if (objUpdateCellReceive != BufferedChannelKt.FAILED) {
                if (objUpdateCellReceive == BufferedChannelKt.SUSPEND_NO_WAITER) {
                    Path$$ExternalSyntheticBUOutline0.m$1("unexpected");
                    return;
                } else {
                    channelSegment2.cleanPrev();
                    selectInstance2.selectInRegistrationPhase(objUpdateCellReceive);
                    return;
                }
            }
            if (andIncrement < bufferedChannel2.getSendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                channelSegment2.cleanPrev();
            }
            bufferedChannel = bufferedChannel2;
            selectInstance = selectInstance2;
        }
        selectInstance.selectInRegistrationPhase(BufferedChannelKt.getCHANNEL_CLOSED());
    }

    public static final int access$updateCellSend(BufferedChannel bufferedChannel, ChannelSegment channelSegment, int i, Object obj, long j, Object obj2, boolean z) {
        channelSegment.setElementLazy(i, obj);
        if (z) {
            return bufferedChannel.updateCellSendSlow(channelSegment, i, obj, j, obj2, z);
        }
        Object state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = channelSegment.getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i);
        if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host == null) {
            if (bufferedChannel.bufferOrRendezvousSend(j)) {
                if (channelSegment.casState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, null, BufferedChannelKt.BUFFERED)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (channelSegment.casState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host instanceof Waiter) {
            channelSegment.setElementLazy(i, null);
            if (bufferedChannel.tryResumeReceiver(state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host, obj)) {
                channelSegment.setState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, BufferedChannelKt.DONE_RCV);
                return 0;
            }
            if (channelSegment.getAndSetState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, BufferedChannelKt.INTERRUPTED_RCV) == BufferedChannelKt.INTERRUPTED_RCV) {
                return 5;
            }
            channelSegment.onCancelledRequest(i, true);
            return 5;
        }
        return bufferedChannel.updateCellSendSlow(channelSegment, i, obj, j, obj2, z);
    }

    private final long getBufferEndCounter() {
        return this.bufferEnd.getValue();
    }

    public static /* synthetic */ void getOnReceive$annotations() {
    }

    public static /* synthetic */ void getOnReceiveCatching$annotations() {
    }

    public static /* synthetic */ void getOnReceiveOrNull$annotations() {
    }

    public static /* synthetic */ void getOnSend$annotations() {
    }

    private static /* synthetic */ void getOnUndeliveredElementReceiveCancellationConstructor$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Throwable getReceiveException() {
        Throwable closeCause = getCloseCause();
        return closeCause == null ? new ClosedReceiveChannelException(ChannelsKt.DEFAULT_CLOSE_MESSAGE) : closeCause;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: receiveCatching-JP2dKIU$suspendImpl, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object m11129receiveCatchingJP2dKIU$suspendImpl(kotlinx.coroutines.channels.BufferedChannel r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.m11129receiveCatchingJP2dKIU$suspendImpl(kotlinx.coroutines.channels.BufferedChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final KFunction bindCancellationFun() {
        return new AnonymousClass2(3, this, BufferedChannel.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
    }

    public final KFunction bindCancellationFunResult() {
        return new AnonymousClass1(3, this, BufferedChannel.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
    }

    public final boolean bufferOrRendezvousSend(long j) {
        return j < getBufferEndCounter() || j < getReceiversCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() + ((long) this.capacity);
    }

    public final boolean cancel(Throwable th) {
        return cancelImpl$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(th);
    }

    public boolean cancelImpl$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(Throwable th) {
        if (th == null) {
            th = new CancellationException("Channel was cancelled");
        }
        return closeOrCancelImpl(th, true);
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.SendChannel
    public boolean close(Throwable th) {
        return closeOrCancelImpl(th, false);
    }

    public boolean closeOrCancelImpl(Throwable th, boolean z) {
        long value;
        long j;
        Object value2;
        long value3;
        long value4;
        if (z) {
            AtomicLong atomicLong = this.sendersAndCloseStatus;
            do {
                value4 = atomicLong.getValue();
                if (((int) (value4 >> 60)) != 0) {
                    break;
                }
                int i = BufferedChannelKt.SEGMENT_SIZE;
            } while (!atomicLong.compareAndSet(value4, 1152921504606846976L + (value4 & 1152921504606846975L)));
        }
        boolean zCompareAndSet = this._closeCause.compareAndSet(BufferedChannelKt.NO_CLOSE_CAUSE, th);
        AtomicLong atomicLong2 = this.sendersAndCloseStatus;
        if (z) {
            do {
                value3 = atomicLong2.getValue();
            } while (!atomicLong2.compareAndSet(value3, (value3 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                value = atomicLong2.getValue();
                int i2 = (int) (value >> 60);
                if (i2 == 0) {
                    j = (value & 1152921504606846975L) + 2305843009213693952L;
                } else {
                    if (i2 != 1) {
                        break;
                    }
                    j = (value & 1152921504606846975L) + 3458764513820540928L;
                }
            } while (!atomicLong2.compareAndSet(value, j));
        }
        isClosedForSend();
        if (zCompareAndSet) {
            AtomicRef atomicRef = this.closeHandler;
            do {
                value2 = atomicRef.getValue();
            } while (!atomicRef.compareAndSet(value2, value2 == null ? BufferedChannelKt.CLOSE_HANDLER_CLOSED : BufferedChannelKt.CLOSE_HANDLER_INVOKED));
            if (value2 != null) {
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(1, value2);
                ((Function1) value2).invoke(getCloseCause());
            }
        }
        return zCompareAndSet;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x007a, code lost:
    
        r1 = (kotlinx.coroutines.channels.ChannelSegment) r1.getPrev();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlinx.coroutines.channels.ChannelSegment completeClose(long r12) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.completeClose(long):kotlinx.coroutines.channels.ChannelSegment");
    }

    public final void dropFirstElementUntilTheSpecifiedCellIsInTheBuffer(long j) {
        ChannelSegment channelSegment;
        UndeliveredElementException undeliveredElementExceptionCallUndeliveredElementCatchingException;
        ChannelSegment channelSegment2 = (ChannelSegment) this.receiveSegment.getValue();
        while (true) {
            long value = this.receivers.getValue();
            if (j < Math.max(this.capacity + value, this.getBufferEndCounter())) {
                return;
            }
            if (this.receivers.compareAndSet(value, 1 + value)) {
                long j2 = BufferedChannelKt.SEGMENT_SIZE;
                long j3 = value / j2;
                int i = (int) (value % j2);
                if (channelSegment2.id != j3) {
                    ChannelSegment channelSegmentFindSegmentReceive = this.findSegmentReceive(j3, channelSegment2);
                    if (channelSegmentFindSegmentReceive != null) {
                        channelSegment = channelSegmentFindSegmentReceive;
                    }
                } else {
                    channelSegment = channelSegment2;
                }
                BufferedChannel bufferedChannel = this;
                Object objUpdateCellReceive = bufferedChannel.updateCellReceive(channelSegment, i, value, null);
                if (objUpdateCellReceive != BufferedChannelKt.FAILED) {
                    channelSegment.cleanPrev();
                    Function1 function1 = bufferedChannel.onUndeliveredElement;
                    if (function1 != null && (undeliveredElementExceptionCallUndeliveredElementCatchingException = OnUndeliveredElementKt.callUndeliveredElementCatchingException(function1, objUpdateCellReceive, null)) != null) {
                        throw undeliveredElementExceptionCallUndeliveredElementCatchingException;
                    }
                } else if (value < bufferedChannel.getSendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                    channelSegment.cleanPrev();
                }
                this = bufferedChannel;
                channelSegment2 = channelSegment;
            }
            this = this;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:96:0x0185, code lost:
    
        incCompletedExpandBufferAttempts(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0188, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void expandBuffer() {
        /*
            Method dump skipped, instructions count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.expandBuffer():void");
    }

    public final ChannelSegment findSegmentReceive(long j, ChannelSegment channelSegment) {
        Object objFindSegmentInternal;
        long value;
        AtomicRef atomicRef = this.receiveSegment;
        Function2 function2 = (Function2) BufferedChannelKt.createSegmentFunction();
        loop0: while (true) {
            objFindSegmentInternal = ConcurrentLinkedListKt.findSegmentInternal(channelSegment, j, function2);
            if (!SegmentOrClosed.m11164isClosedimpl(objFindSegmentInternal)) {
                Segment segmentM11163getSegmentimpl = SegmentOrClosed.m11163getSegmentimpl(objFindSegmentInternal);
                while (true) {
                    Segment segment = (Segment) atomicRef.getValue();
                    if (segment.id >= segmentM11163getSegmentimpl.id) {
                        break loop0;
                    }
                    if (!segmentM11163getSegmentimpl.tryIncPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                        break;
                    }
                    if (atomicRef.compareAndSet(segment, segmentM11163getSegmentimpl)) {
                        if (segment.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                            segment.remove();
                        }
                    } else if (segmentM11163getSegmentimpl.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                        segmentM11163getSegmentimpl.remove();
                    }
                }
            } else {
                break;
            }
        }
        if (SegmentOrClosed.m11164isClosedimpl(objFindSegmentInternal)) {
            isClosedForSend();
            if (channelSegment.id * BufferedChannelKt.SEGMENT_SIZE < getSendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                channelSegment.cleanPrev();
                return null;
            }
        } else {
            ChannelSegment channelSegment2 = (ChannelSegment) SegmentOrClosed.m11163getSegmentimpl(objFindSegmentInternal);
            if (!isRendezvousOrUnlimited() && j <= getBufferEndCounter() / BufferedChannelKt.SEGMENT_SIZE) {
                AtomicRef atomicRef2 = this.bufferEndSegment;
                while (true) {
                    Segment segment2 = (Segment) atomicRef2.getValue();
                    if (segment2.id >= channelSegment2.id || !channelSegment2.tryIncPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                        break;
                    }
                    if (atomicRef2.compareAndSet(segment2, channelSegment2)) {
                        if (segment2.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                            segment2.remove();
                        }
                    } else if (channelSegment2.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                        channelSegment2.remove();
                    }
                }
            }
            long j2 = channelSegment2.id;
            if (j2 <= j) {
                return channelSegment2;
            }
            long j3 = j2 * BufferedChannelKt.SEGMENT_SIZE;
            AtomicLong atomicLong = this.receivers;
            do {
                value = atomicLong.getValue();
                if (value >= j3) {
                    break;
                }
            } while (!this.receivers.compareAndSet(value, j3));
            if (channelSegment2.id * BufferedChannelKt.SEGMENT_SIZE < getSendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                channelSegment2.cleanPrev();
            }
        }
        return null;
    }

    public final Throwable getCloseCause() {
        return (Throwable) this._closeCause.getValue();
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    public SelectClause1 getOnReceive() {
        BufferedChannel$onReceive$1 bufferedChannel$onReceive$1 = BufferedChannel$onReceive$1.INSTANCE;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(3, bufferedChannel$onReceive$1);
        BufferedChannel$onReceive$2 bufferedChannel$onReceive$2 = BufferedChannel$onReceive$2.INSTANCE;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(3, bufferedChannel$onReceive$2);
        return new SelectClause1Impl(this, bufferedChannel$onReceive$1, bufferedChannel$onReceive$2, this.onUndeliveredElementReceiveCancellationConstructor);
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    public SelectClause1 getOnReceiveCatching() {
        BufferedChannel$onReceiveCatching$1 bufferedChannel$onReceiveCatching$1 = BufferedChannel$onReceiveCatching$1.INSTANCE;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(3, bufferedChannel$onReceiveCatching$1);
        BufferedChannel$onReceiveCatching$2 bufferedChannel$onReceiveCatching$2 = BufferedChannel$onReceiveCatching$2.INSTANCE;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(3, bufferedChannel$onReceiveCatching$2);
        return new SelectClause1Impl(this, bufferedChannel$onReceiveCatching$1, bufferedChannel$onReceiveCatching$2, this.onUndeliveredElementReceiveCancellationConstructor);
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    public SelectClause1 getOnReceiveOrNull() {
        BufferedChannel$onReceiveOrNull$1 bufferedChannel$onReceiveOrNull$1 = BufferedChannel$onReceiveOrNull$1.INSTANCE;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(3, bufferedChannel$onReceiveOrNull$1);
        BufferedChannel$onReceiveOrNull$2 bufferedChannel$onReceiveOrNull$2 = BufferedChannel$onReceiveOrNull$2.INSTANCE;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(3, bufferedChannel$onReceiveOrNull$2);
        return new SelectClause1Impl(this, bufferedChannel$onReceiveOrNull$1, bufferedChannel$onReceiveOrNull$2, this.onUndeliveredElementReceiveCancellationConstructor);
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.SendChannel
    public SelectClause2 getOnSend() {
        BufferedChannel$onSend$1 bufferedChannel$onSend$1 = BufferedChannel$onSend$1.INSTANCE;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(3, bufferedChannel$onSend$1);
        BufferedChannel$onSend$2 bufferedChannel$onSend$2 = BufferedChannel$onSend$2.INSTANCE;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(3, bufferedChannel$onSend$2);
        return new SelectClause2Impl(this, bufferedChannel$onSend$1, bufferedChannel$onSend$2, null);
    }

    public final long getReceiversCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() {
        return this.receivers.getValue();
    }

    public final Throwable getSendException() {
        Throwable closeCause = getCloseCause();
        return closeCause == null ? new ClosedSendChannelException(ChannelsKt.DEFAULT_CLOSE_MESSAGE) : closeCause;
    }

    public final long getSendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() {
        return this.sendersAndCloseStatus.getValue() & 1152921504606846975L;
    }

    public final void incCompletedExpandBufferAttempts(long j) {
        if ((this.completedExpandBuffersAndPauseFlag.addAndGet(j) & 4611686018427387904L) != 0) {
            while ((this.completedExpandBuffersAndPauseFlag.getValue() & 4611686018427387904L) != 0) {
            }
        }
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.SendChannel
    public void invokeOnClose(Function1 function1) {
        if (this.closeHandler.compareAndSet(null, function1)) {
            return;
        }
        AtomicRef atomicRef = this.closeHandler;
        do {
            Object value = atomicRef.getValue();
            if (value != BufferedChannelKt.CLOSE_HANDLER_CLOSED) {
                if (value == BufferedChannelKt.CLOSE_HANDLER_INVOKED) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Another handler was already registered and successfully invoked");
                    return;
                } else {
                    Path$$ExternalSyntheticBUOutline0.m$1(ComposeStackTraceBuilder$$ExternalSyntheticOutline0.m(value, "Another handler is already registered: "));
                    return;
                }
            }
        } while (!this.closeHandler.compareAndSet(BufferedChannelKt.CLOSE_HANDLER_CLOSED, BufferedChannelKt.CLOSE_HANDLER_INVOKED));
        function1.invoke(getCloseCause());
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x019c, code lost:
    
        r11.receivers.compareAndSet(r13, 1 + r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ce, code lost:
    
        r12 = (kotlinx.coroutines.channels.ChannelSegment) r12.getPrev();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isClosed(long r12, boolean r14) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.isClosed(long, boolean):boolean");
    }

    public final boolean isClosedForReceive() {
        return isClosed(this.sendersAndCloseStatus.getValue(), true);
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final boolean isClosedForSend() {
        return isClosed(this.sendersAndCloseStatus.getValue(), false);
    }

    public boolean isConflatedDropOldest() {
        return false;
    }

    public final boolean isRendezvousOrUnlimited() {
        long bufferEndCounter = getBufferEndCounter();
        return bufferEndCounter == 0 || bufferEndCounter == Long.MAX_VALUE;
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    public ChannelIterator iterator() {
        return new BufferedChannelIterator();
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void moveSegmentBufferEndToSpecifiedOrLast(long r5, kotlinx.coroutines.channels.ChannelSegment r7) {
        /*
            r4 = this;
        L0:
            long r0 = r7.id
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r0 = r7.getNext()
            kotlinx.coroutines.channels.ChannelSegment r0 = (kotlinx.coroutines.channels.ChannelSegment) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.isRemoved()
            if (r5 == 0) goto L22
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r5 = r7.getNext()
            kotlinx.coroutines.channels.ChannelSegment r5 = (kotlinx.coroutines.channels.ChannelSegment) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            kotlinx.atomicfu.AtomicRef r5 = r4.bufferEndSegment
        L24:
            java.lang.Object r6 = r5.getValue()
            kotlinx.coroutines.internal.Segment r6 = (kotlinx.coroutines.internal.Segment) r6
            long r0 = r6.id
            long r2 = r7.id
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L33
            goto L49
        L33:
            boolean r0 = r7.tryIncPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()
            if (r0 != 0) goto L3a
            goto L11
        L3a:
            boolean r0 = r5.compareAndSet(r6, r7)
            if (r0 == 0) goto L4a
            boolean r4 = r6.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()
            if (r4 == 0) goto L49
            r6.remove()
        L49:
            return
        L4a:
            boolean r6 = r7.decPointers$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()
            if (r6 == 0) goto L24
            r7.remove()
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.moveSegmentBufferEndToSpecifiedOrLast(long, kotlinx.coroutines.channels.ChannelSegment):void");
    }

    public final void onClosedSelectOnSend(SelectInstance selectInstance, Object obj) {
        Function1 function1 = this.onUndeliveredElement;
        if (function1 != null) {
            OnUndeliveredElementKt.callUndeliveredElement(function1, obj, selectInstance.getContext());
        }
        selectInstance.selectInRegistrationPhase(BufferedChannelKt.getCHANNEL_CLOSED());
    }

    public final Object onClosedSend(Object obj, Continuation continuation) {
        UndeliveredElementException undeliveredElementExceptionCallUndeliveredElementCatchingException;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        Function1 function1 = this.onUndeliveredElement;
        if (function1 == null || (undeliveredElementExceptionCallUndeliveredElementCatchingException = OnUndeliveredElementKt.callUndeliveredElementCatchingException(function1, obj, null)) == null) {
            cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(ResultKt.createFailure(getSendException())));
        } else {
            ExceptionsKt__ExceptionsKt.addSuppressed(undeliveredElementExceptionCallUndeliveredElementCatchingException, getSendException());
            cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(ResultKt.createFailure(undeliveredElementExceptionCallUndeliveredElementCatchingException)));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    @Deprecated
    public Object poll() {
        return super.poll();
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    public Object receive(Continuation continuation) throws Throwable {
        ChannelSegment channelSegment;
        ChannelSegment channelSegment2;
        CancellableContinuationImpl cancellableContinuationImpl;
        BufferedChannel bufferedChannel;
        ChannelSegment channelSegment3 = (ChannelSegment) this.receiveSegment.getValue();
        while (!this.isClosedForReceive()) {
            long andIncrement = this.receivers.getAndIncrement();
            long j = BufferedChannelKt.SEGMENT_SIZE;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (channelSegment3.id != j2) {
                ChannelSegment channelSegmentFindSegmentReceive = this.findSegmentReceive(j2, channelSegment3);
                if (channelSegmentFindSegmentReceive == null) {
                    continue;
                } else {
                    channelSegment = channelSegmentFindSegmentReceive;
                }
            } else {
                channelSegment = channelSegment3;
            }
            BufferedChannel bufferedChannel2 = this;
            Object objUpdateCellReceive = bufferedChannel2.updateCellReceive(channelSegment, i, andIncrement, null);
            KFunction kFunctionBindCancellationFun = null;
            kFunctionBindCancellationFun = null;
            if (objUpdateCellReceive == BufferedChannelKt.SUSPEND) {
                Path$$ExternalSyntheticBUOutline0.m$1("unexpected");
                return null;
            }
            if (objUpdateCellReceive == BufferedChannelKt.FAILED) {
                if (andIncrement < bufferedChannel2.getSendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                    channelSegment.cleanPrev();
                }
                this = bufferedChannel2;
                channelSegment3 = channelSegment;
            } else {
                if (objUpdateCellReceive != BufferedChannelKt.SUSPEND_NO_WAITER) {
                    channelSegment.cleanPrev();
                    return objUpdateCellReceive;
                }
                CancellableContinuationImpl orCreateCancellableContinuation = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
                try {
                    Object objUpdateCellReceive2 = bufferedChannel2.updateCellReceive(channelSegment, i, andIncrement, orCreateCancellableContinuation);
                    if (objUpdateCellReceive2 == BufferedChannelKt.SUSPEND) {
                        orCreateCancellableContinuation.invokeOnCancellation(channelSegment, i);
                    } else {
                        if (objUpdateCellReceive2 == BufferedChannelKt.FAILED) {
                            if (andIncrement < bufferedChannel2.getSendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                                channelSegment.cleanPrev();
                            }
                            ChannelSegment channelSegment4 = (ChannelSegment) bufferedChannel2.receiveSegment.getValue();
                            while (true) {
                                if (bufferedChannel2.isClosedForReceive()) {
                                    orCreateCancellableContinuation.resumeWith(Result.m10817constructorimpl(ResultKt.createFailure(bufferedChannel2.getReceiveException())));
                                    break;
                                }
                                long andIncrement2 = bufferedChannel2.receivers.getAndIncrement();
                                long j3 = BufferedChannelKt.SEGMENT_SIZE;
                                long j4 = andIncrement2 / j3;
                                int i2 = (int) (andIncrement2 % j3);
                                try {
                                    if (channelSegment4.id != j4) {
                                        ChannelSegment channelSegmentFindSegmentReceive2 = bufferedChannel2.findSegmentReceive(j4, channelSegment4);
                                        if (channelSegmentFindSegmentReceive2 == null) {
                                            continue;
                                        } else {
                                            channelSegment2 = channelSegmentFindSegmentReceive2;
                                        }
                                    } else {
                                        channelSegment2 = channelSegment4;
                                    }
                                    objUpdateCellReceive2 = bufferedChannel.updateCellReceive(channelSegment2, i2, andIncrement2, cancellableContinuationImpl);
                                    bufferedChannel2 = bufferedChannel;
                                    ChannelSegment channelSegment5 = channelSegment2;
                                    orCreateCancellableContinuation = cancellableContinuationImpl;
                                    if (objUpdateCellReceive2 == BufferedChannelKt.SUSPEND) {
                                        CancellableContinuationImpl cancellableContinuationImpl2 = orCreateCancellableContinuation != null ? orCreateCancellableContinuation : null;
                                        if (cancellableContinuationImpl2 != null) {
                                            cancellableContinuationImpl2.invokeOnCancellation(channelSegment5, i2);
                                        }
                                    } else if (objUpdateCellReceive2 == BufferedChannelKt.FAILED) {
                                        if (andIncrement2 < bufferedChannel2.getSendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                                            channelSegment5.cleanPrev();
                                        }
                                        channelSegment4 = channelSegment5;
                                    } else {
                                        if (objUpdateCellReceive2 == BufferedChannelKt.SUSPEND_NO_WAITER) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        channelSegment5.cleanPrev();
                                        if (bufferedChannel2.onUndeliveredElement != null) {
                                            kFunctionBindCancellationFun = bufferedChannel2.bindCancellationFun();
                                        }
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    orCreateCancellableContinuation = cancellableContinuationImpl;
                                    Throwable th2 = th;
                                    orCreateCancellableContinuation.releaseClaimedReusableContinuation$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
                                    throw th2;
                                }
                                cancellableContinuationImpl = orCreateCancellableContinuation;
                                bufferedChannel = bufferedChannel2;
                            }
                        } else {
                            channelSegment.cleanPrev();
                            if (bufferedChannel2.onUndeliveredElement != null) {
                                kFunctionBindCancellationFun = bufferedChannel2.bindCancellationFun();
                            }
                        }
                        orCreateCancellableContinuation.resume((CancellableContinuationImpl) objUpdateCellReceive2, (Function3) kFunctionBindCancellationFun);
                    }
                    Object result = orCreateCancellableContinuation.getResult();
                    if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(continuation);
                    }
                    return result;
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        }
        throw StackTraceRecoveryKt.recoverStackTrace(this.getReceiveException());
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    /* renamed from: receiveCatching-JP2dKIU, reason: not valid java name */
    public Object mo11130receiveCatchingJP2dKIU(Continuation continuation) {
        return m11129receiveCatchingJP2dKIU$suspendImpl(this, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: receiveCatchingOnNoWaiterSuspend-GKJJFZk, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m11131receiveCatchingOnNoWaiterSuspendGKJJFZk(kotlinx.coroutines.channels.ChannelSegment r11, int r12, long r13, kotlin.coroutines.jvm.internal.ContinuationImpl r15) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.m11131receiveCatchingOnNoWaiterSuspendGKJJFZk(kotlinx.coroutines.channels.ChannelSegment, int, long, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    @Deprecated
    public Object receiveOrNull(Continuation continuation) {
        return super.receiveOrNull(continuation);
    }

    public void registerSelectForSend(SelectInstance selectInstance, Object obj) {
        ChannelSegment channelSegment;
        ChannelSegment channelSegment2 = (ChannelSegment) this.sendSegment.getValue();
        while (true) {
            long andIncrement = this.sendersAndCloseStatus.getAndIncrement();
            long j = andIncrement & 1152921504606846975L;
            boolean zIsClosed = this.isClosed(andIncrement, false);
            int i = BufferedChannelKt.SEGMENT_SIZE;
            long j2 = j / i;
            int i2 = (int) (j % i);
            if (channelSegment2.id != j2) {
                ChannelSegment channelSegmentAccess$findSegmentSend = access$findSegmentSend(this, j2, channelSegment2);
                if (channelSegmentAccess$findSegmentSend != null) {
                    channelSegment = channelSegmentAccess$findSegmentSend;
                } else if (zIsClosed) {
                    this.onClosedSelectOnSend(selectInstance, obj);
                    return;
                }
            } else {
                channelSegment = channelSegment2;
            }
            BufferedChannel bufferedChannel = this;
            SelectInstance selectInstance2 = selectInstance;
            Object obj2 = obj;
            int iAccess$updateCellSend = access$updateCellSend(bufferedChannel, channelSegment, i2, obj2, j, selectInstance2, zIsClosed);
            channelSegment2 = channelSegment;
            if (iAccess$updateCellSend == 0) {
                channelSegment2.cleanPrev();
                selectInstance2.selectInRegistrationPhase(Unit.INSTANCE);
                return;
            }
            if (iAccess$updateCellSend == 1) {
                selectInstance2.selectInRegistrationPhase(Unit.INSTANCE);
                return;
            }
            if (iAccess$updateCellSend == 2) {
                if (zIsClosed) {
                    channelSegment2.onSlotCleaned();
                    bufferedChannel.onClosedSelectOnSend(selectInstance2, obj2);
                    return;
                } else {
                    Waiter waiter = selectInstance2 instanceof Waiter ? (Waiter) selectInstance2 : null;
                    if (waiter != null) {
                        access$prepareSenderForSuspension(bufferedChannel, waiter, channelSegment2, i2);
                        return;
                    }
                    return;
                }
            }
            if (iAccess$updateCellSend == 3) {
                Path$$ExternalSyntheticBUOutline0.m$1("unexpected");
                return;
            }
            if (iAccess$updateCellSend == 4) {
                if (j < bufferedChannel.getReceiversCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                    channelSegment2.cleanPrev();
                }
                bufferedChannel.onClosedSelectOnSend(selectInstance2, obj2);
                return;
            } else {
                if (iAccess$updateCellSend == 5) {
                    channelSegment2.cleanPrev();
                }
                this = bufferedChannel;
                obj = obj2;
                selectInstance = selectInstance2;
            }
        }
    }

    public final void resumeWaiterOnClosedChannel(Waiter waiter, boolean z) {
        if (waiter instanceof SendBroadcast) {
            ((SendBroadcast) waiter).getCont().resumeWith(Result.m10817constructorimpl(Boolean.FALSE));
            return;
        }
        if (waiter instanceof CancellableContinuation) {
            ((Continuation) waiter).resumeWith(Result.m10817constructorimpl(ResultKt.createFailure(z ? getReceiveException() : getSendException())));
            return;
        }
        if (waiter instanceof ReceiveCatching) {
            ((ReceiveCatching) waiter).cont.resumeWith(Result.m10817constructorimpl(new ChannelResult(ChannelResult.Companion.m11144closedJP2dKIU(getCloseCause()))));
            return;
        }
        if (waiter instanceof BufferedChannelIterator) {
            ((BufferedChannelIterator) waiter).tryResumeHasNextOnClosedChannel();
        } else if (waiter instanceof SelectInstance) {
            ((SelectInstance) waiter).trySelect(this, BufferedChannelKt.getCHANNEL_CLOSED());
        } else {
            JobSupport$$ExternalSyntheticBUOutline0.m(waiter, "Unexpected waiter: ");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0156 A[RETURN] */
    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.SendChannel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object send(java.lang.Object r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.send(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x008d, code lost:
    
        r8.resumeWith(kotlin.Result.m10817constructorimpl(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(true)));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object sendBroadcast$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(java.lang.Object r17, kotlin.coroutines.Continuation r18) {
        /*
            r16 = this;
            r0 = r16
            kotlinx.coroutines.CancellableContinuationImpl r8 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r18)
            r9 = 1
            r8.<init>(r1, r9)
            r8.initCancellability()
            kotlin.jvm.functions.Function1 r1 = r0.onUndeliveredElement
            r10 = 0
            if (r1 != 0) goto Lab
            kotlinx.coroutines.channels.BufferedChannel$SendBroadcast r6 = new kotlinx.coroutines.channels.BufferedChannel$SendBroadcast
            r6.<init>(r8)
            kotlinx.atomicfu.AtomicRef r1 = r0.sendSegment
            java.lang.Object r1 = r1.getValue()
            kotlinx.coroutines.channels.ChannelSegment r1 = (kotlinx.coroutines.channels.ChannelSegment) r1
        L21:
            kotlinx.atomicfu.AtomicLong r2 = r0.sendersAndCloseStatus
            long r2 = r2.getAndIncrement()
            r4 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r4 = r4 & r2
            r11 = 0
            boolean r7 = r0.isClosed(r2, r11)
            int r2 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r2 = (long) r2
            long r12 = r4 / r2
            long r2 = r4 % r2
            int r2 = (int) r2
            long r14 = r1.id
            int r3 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r3 == 0) goto L55
            kotlinx.coroutines.channels.ChannelSegment r3 = access$findSegmentSend(r0, r12, r1)
            if (r3 != 0) goto L54
            if (r7 == 0) goto L21
        L48:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r11)
            java.lang.Object r0 = kotlin.Result.m10817constructorimpl(r0)
            r8.resumeWith(r0)
            goto L9d
        L54:
            r1 = r3
        L55:
            r3 = r17
            int r12 = access$updateCellSend(r0, r1, r2, r3, r4, r6, r7)
            if (r12 == 0) goto L99
            if (r12 == r9) goto L8d
            r3 = 2
            if (r12 == r3) goto L83
            r2 = 3
            if (r12 == r2) goto L7c
            r2 = 4
            if (r12 == r2) goto L70
            r2 = 5
            if (r12 == r2) goto L6c
            goto L21
        L6c:
            r1.cleanPrev()
            goto L21
        L70:
            long r2 = r0.getReceiversCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 >= 0) goto L48
            r1.cleanPrev()
            goto L48
        L7c:
            java.lang.String r0 = "unexpected"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
            return r10
        L83:
            if (r7 == 0) goto L89
            r1.onSlotCleaned()
            goto L48
        L89:
            access$prepareSenderForSuspension(r0, r6, r1, r2)
            goto L9d
        L8d:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r9)
            java.lang.Object r0 = kotlin.Result.m10817constructorimpl(r0)
            r8.resumeWith(r0)
            goto L9d
        L99:
            r1.cleanPrev()
            goto L8d
        L9d:
            java.lang.Object r0 = r8.getResult()
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r1) goto Laa
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r18)
        Laa:
            return r0
        Lab:
            java.lang.String r0 = "the `onUndeliveredElement` feature is unsupported for `sendBroadcast(e)`"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.sendBroadcast$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x01c1, code lost:
    
        r3 = (kotlinx.coroutines.channels.ChannelSegment) r3.getNext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01c8, code lost:
    
        if (r3 != null) goto L93;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.toString():java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toStringDebug$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() {
        StringBuilder sb = new StringBuilder();
        long sendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = getSendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
        long receiversCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = getReceiversCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
        long bufferEndCounter = getBufferEndCounter();
        long value = this.completedExpandBuffersAndPauseFlag.getValue();
        int value2 = (int) (this.sendersAndCloseStatus.getValue() >> 60);
        StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(sendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host, "S=", ",R=");
        sbM.append(receiversCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host);
        DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sbM, ",B=", bufferEndCounter, ",B'=");
        sbM.append(value);
        sbM.append(",C=");
        sbM.append(value2);
        sbM.append(",");
        sb.append(sbM.toString());
        int value3 = (int) (this.sendersAndCloseStatus.getValue() >> 60);
        if (value3 == 1) {
            sb.append("CANCELLATION_STARTED,");
        } else if (value3 == 2) {
            sb.append("CLOSED,");
        } else if (value3 == 3) {
            sb.append("CANCELLED,");
        }
        sb.append("SEND_SEGM=" + DebugStringsKt.getHexAddress(this.sendSegment.getValue()) + ",RCV_SEGM=" + DebugStringsKt.getHexAddress(this.receiveSegment.getValue()));
        if (!isRendezvousOrUnlimited()) {
            sb.append(",EB_SEGM=" + DebugStringsKt.getHexAddress(this.bufferEndSegment.getValue()));
        }
        sb.append("  ");
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new ChannelSegment[]{this.receiveSegment.getValue(), this.sendSegment.getValue(), this.bufferEndSegment.getValue()});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((ChannelSegment) obj) != BufferedChannelKt.NULL_SEGMENT) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((ChannelSegment) next).id;
            do {
                Object next2 = it.next();
                long j2 = ((ChannelSegment) next2).id;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        ChannelSegment channelSegment = (ChannelSegment) next;
        do {
            String hexAddress = DebugStringsKt.getHexAddress(channelSegment);
            String str = channelSegment.isRemoved() ? "*" : "";
            long j3 = channelSegment.id;
            ChannelSegment channelSegment2 = (ChannelSegment) channelSegment.getPrev();
            sb.append(hexAddress + "=[" + str + j3 + ",prev=" + (channelSegment2 != null ? DebugStringsKt.getHexAddress(channelSegment2) : null) + ",");
            int i = BufferedChannelKt.SEGMENT_SIZE;
            for (int i2 = 0; i2 < i; i2++) {
                Object state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = channelSegment.getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i2);
                Object element$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = channelSegment.getElement$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i2);
                StringBuilder sbM2 = KeyguardLogger$$ExternalSyntheticOutline0.m(i2, "[", "]=(", state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host instanceof CancellableContinuation ? "cont" : state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host instanceof SelectInstance ? "select" : state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host instanceof ReceiveCatching ? "receiveCatching" : state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host instanceof SendBroadcast ? "send(broadcast)" : state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host instanceof WaiterEB ? Ripple_androidKt$$ExternalSyntheticOutline0.m(state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host, "EB(", ")") : String.valueOf(state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host), ",");
                sbM2.append(element$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host);
                sbM2.append("),");
                sb.append(sbM2.toString());
            }
            ChannelSegment channelSegment3 = (ChannelSegment) channelSegment.getNext();
            sb.append("next=" + (channelSegment3 != null ? DebugStringsKt.getHexAddress(channelSegment3) : null) + "]  ");
            channelSegment = (ChannelSegment) channelSegment.getNext();
        } while (channelSegment != null);
        return sb.toString();
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    /* renamed from: tryReceive-PtdJZtk, reason: not valid java name */
    public Object mo11132tryReceivePtdJZtk() {
        ChannelSegment channelSegmentFindSegmentReceive;
        long value = this.receivers.getValue();
        long value2 = this.sendersAndCloseStatus.getValue();
        if (isClosed(value2, true)) {
            return ChannelResult.Companion.m11144closedJP2dKIU(getCloseCause());
        }
        if (value >= (value2 & 1152921504606846975L)) {
            return ChannelResult.Companion.m11145failurePtdJZtk();
        }
        Object obj = BufferedChannelKt.INTERRUPTED_RCV;
        ChannelSegment channelSegment = (ChannelSegment) this.receiveSegment.getValue();
        while (!this.isClosedForReceive()) {
            long andIncrement = this.receivers.getAndIncrement();
            int i = BufferedChannelKt.SEGMENT_SIZE;
            long j = andIncrement / i;
            int i2 = (int) (andIncrement % i);
            if (channelSegment.id != j) {
                channelSegmentFindSegmentReceive = this.findSegmentReceive(j, channelSegment);
                if (channelSegmentFindSegmentReceive == null) {
                    continue;
                }
            } else {
                channelSegmentFindSegmentReceive = channelSegment;
            }
            BufferedChannel bufferedChannel = this;
            Object objUpdateCellReceive = bufferedChannel.updateCellReceive(channelSegmentFindSegmentReceive, i2, andIncrement, obj);
            channelSegment = channelSegmentFindSegmentReceive;
            if (objUpdateCellReceive == BufferedChannelKt.SUSPEND) {
                Waiter waiter = obj instanceof Waiter ? (Waiter) obj : null;
                if (waiter != null) {
                    waiter.invokeOnCancellation(channelSegment, i2);
                }
                bufferedChannel.waitExpandBufferCompletion$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(andIncrement);
                channelSegment.onSlotCleaned();
                return ChannelResult.Companion.m11145failurePtdJZtk();
            }
            if (objUpdateCellReceive != BufferedChannelKt.FAILED) {
                if (objUpdateCellReceive != BufferedChannelKt.SUSPEND_NO_WAITER) {
                    channelSegment.cleanPrev();
                    return ChannelResult.Companion.m11146successJP2dKIU(objUpdateCellReceive);
                }
                Path$$ExternalSyntheticBUOutline0.m$1("unexpected");
                return null;
            }
            if (andIncrement < bufferedChannel.getSendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                channelSegment.cleanPrev();
            }
            this = bufferedChannel;
        }
        return ChannelResult.Companion.m11144closedJP2dKIU(this.getCloseCause());
    }

    public final boolean tryResumeReceiver(Object obj, Object obj2) {
        if (obj instanceof SelectInstance) {
            return ((SelectInstance) obj).trySelect(this, obj2);
        }
        if (obj instanceof ReceiveCatching) {
            return BufferedChannelKt.tryResume0(((ReceiveCatching) obj).cont, new ChannelResult(ChannelResult.Companion.m11146successJP2dKIU(obj2)), (Function3) (this.onUndeliveredElement != null ? bindCancellationFunResult() : null));
        }
        if (obj instanceof BufferedChannelIterator) {
            return ((BufferedChannelIterator) obj).tryResumeHasNext(obj2);
        }
        if (obj instanceof CancellableContinuation) {
            return BufferedChannelKt.tryResume0((CancellableContinuation) obj, obj2, (Function3) (this.onUndeliveredElement != null ? bindCancellationFun() : null));
        }
        Path$$ExternalSyntheticBUOutline0.m$1(ComposeStackTraceBuilder$$ExternalSyntheticOutline0.m(obj, "Unexpected receiver type: "));
        return false;
    }

    public final boolean tryResumeSender(Object obj, ChannelSegment channelSegment, int i) {
        if (obj instanceof CancellableContinuation) {
            return BufferedChannelKt.tryResume0((CancellableContinuation) obj, Unit.INSTANCE, null);
        }
        if (obj instanceof SelectInstance) {
            TrySelectDetailedResult trySelectDetailedResultTrySelectDetailed = ((SelectImplementation) obj).trySelectDetailed(this, Unit.INSTANCE);
            if (trySelectDetailedResultTrySelectDetailed == TrySelectDetailedResult.REREGISTER) {
                channelSegment.setElementLazy(i, null);
            }
            return trySelectDetailedResultTrySelectDetailed == TrySelectDetailedResult.SUCCESSFUL;
        }
        if (obj instanceof SendBroadcast) {
            return BufferedChannelKt.tryResume0(((SendBroadcast) obj).getCont(), Boolean.TRUE, null);
        }
        Path$$ExternalSyntheticBUOutline0.m$1(ComposeStackTraceBuilder$$ExternalSyntheticOutline0.m(obj, "Unexpected waiter: "));
        return false;
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.SendChannel
    /* renamed from: trySend-JP2dKIU, reason: not valid java name */
    public Object mo11133trySendJP2dKIU(Object obj) {
        if (isClosed(this.sendersAndCloseStatus.getValue(), false) ? false : !bufferOrRendezvousSend(r1 & 1152921504606846975L)) {
            return ChannelResult.Companion.m11145failurePtdJZtk();
        }
        Object obj2 = BufferedChannelKt.INTERRUPTED_SEND;
        ChannelSegment channelSegment = (ChannelSegment) this.sendSegment.getValue();
        while (true) {
            long andIncrement = this.sendersAndCloseStatus.getAndIncrement();
            long j = andIncrement & 1152921504606846975L;
            boolean zIsClosed = isClosed(andIncrement, false);
            int i = BufferedChannelKt.SEGMENT_SIZE;
            long j2 = j / i;
            int i2 = (int) (j % i);
            if (channelSegment.id != j2) {
                ChannelSegment channelSegmentAccess$findSegmentSend = access$findSegmentSend(this, j2, channelSegment);
                if (channelSegmentAccess$findSegmentSend != null) {
                    channelSegment = channelSegmentAccess$findSegmentSend;
                } else if (zIsClosed) {
                    return ChannelResult.Companion.m11144closedJP2dKIU(getSendException());
                }
            }
            int iAccess$updateCellSend = access$updateCellSend(this, channelSegment, i2, obj, j, obj2, zIsClosed);
            if (iAccess$updateCellSend == 0) {
                channelSegment.cleanPrev();
                return ChannelResult.Companion.m11146successJP2dKIU(Unit.INSTANCE);
            }
            if (iAccess$updateCellSend == 1) {
                return ChannelResult.Companion.m11146successJP2dKIU(Unit.INSTANCE);
            }
            if (iAccess$updateCellSend == 2) {
                if (zIsClosed) {
                    channelSegment.onSlotCleaned();
                    return ChannelResult.Companion.m11144closedJP2dKIU(getSendException());
                }
                Waiter waiter = obj2 instanceof Waiter ? (Waiter) obj2 : null;
                if (waiter != null) {
                    access$prepareSenderForSuspension(this, waiter, channelSegment, i2);
                }
                channelSegment.onSlotCleaned();
                return ChannelResult.Companion.m11145failurePtdJZtk();
            }
            if (iAccess$updateCellSend == 3) {
                Path$$ExternalSyntheticBUOutline0.m$1("unexpected");
                return null;
            }
            if (iAccess$updateCellSend == 4) {
                if (j < getReceiversCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                    channelSegment.cleanPrev();
                }
                return ChannelResult.Companion.m11144closedJP2dKIU(getSendException());
            }
            if (iAccess$updateCellSend == 5) {
                channelSegment.cleanPrev();
            }
        }
    }

    /* renamed from: trySendDropOldest-JP2dKIU, reason: not valid java name */
    public final Object m11134trySendDropOldestJP2dKIU(Object obj) {
        ChannelSegment channelSegmentAccess$findSegmentSend;
        int i;
        BufferedChannel bufferedChannel;
        Object obj2 = BufferedChannelKt.BUFFERED;
        ChannelSegment channelSegment = (ChannelSegment) this.sendSegment.getValue();
        while (true) {
            long andIncrement = this.sendersAndCloseStatus.getAndIncrement();
            long j = andIncrement & 1152921504606846975L;
            boolean zIsClosed = this.isClosed(andIncrement, false);
            int i2 = BufferedChannelKt.SEGMENT_SIZE;
            long j2 = j / i2;
            int i3 = (int) (j % i2);
            if (channelSegment.id != j2) {
                channelSegmentAccess$findSegmentSend = access$findSegmentSend(this, j2, channelSegment);
                if (channelSegmentAccess$findSegmentSend != null) {
                    bufferedChannel = this;
                    i = i3;
                } else if (zIsClosed) {
                    return ChannelResult.Companion.m11144closedJP2dKIU(this.getSendException());
                }
            } else {
                channelSegmentAccess$findSegmentSend = channelSegment;
                i = i3;
                bufferedChannel = this;
            }
            Object obj3 = obj;
            int iAccess$updateCellSend = access$updateCellSend(bufferedChannel, channelSegmentAccess$findSegmentSend, i, obj3, j, obj2, zIsClosed);
            BufferedChannel bufferedChannel2 = bufferedChannel;
            channelSegment = channelSegmentAccess$findSegmentSend;
            if (iAccess$updateCellSend == 0) {
                channelSegment.cleanPrev();
                return ChannelResult.Companion.m11146successJP2dKIU(Unit.INSTANCE);
            }
            if (iAccess$updateCellSend == 1) {
                return ChannelResult.Companion.m11146successJP2dKIU(Unit.INSTANCE);
            }
            if (iAccess$updateCellSend == 2) {
                if (zIsClosed) {
                    channelSegment.onSlotCleaned();
                    return ChannelResult.Companion.m11144closedJP2dKIU(bufferedChannel2.getSendException());
                }
                Waiter waiter = obj2 instanceof Waiter ? (Waiter) obj2 : null;
                if (waiter != null) {
                    access$prepareSenderForSuspension(bufferedChannel2, waiter, channelSegment, i);
                }
                bufferedChannel2.dropFirstElementUntilTheSpecifiedCellIsInTheBuffer((channelSegment.id * i2) + i);
                return ChannelResult.Companion.m11146successJP2dKIU(Unit.INSTANCE);
            }
            if (iAccess$updateCellSend == 3) {
                Path$$ExternalSyntheticBUOutline0.m$1("unexpected");
                return null;
            }
            if (iAccess$updateCellSend == 4) {
                if (j < bufferedChannel2.getReceiversCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
                    channelSegment.cleanPrev();
                }
                return ChannelResult.Companion.m11144closedJP2dKIU(bufferedChannel2.getSendException());
            }
            if (iAccess$updateCellSend == 5) {
                channelSegment.cleanPrev();
            }
            this = bufferedChannel2;
            obj = obj3;
        }
    }

    public final Object updateCellReceive(ChannelSegment channelSegment, int i, long j, Object obj) {
        Object state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = channelSegment.getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i);
        if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host == null) {
            if (j >= (this.sendersAndCloseStatus.getValue() & 1152921504606846975L)) {
                if (obj == null) {
                    return BufferedChannelKt.SUSPEND_NO_WAITER;
                }
                if (channelSegment.casState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host, obj)) {
                    expandBuffer();
                    return BufferedChannelKt.SUSPEND;
                }
            }
        } else if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host == BufferedChannelKt.BUFFERED && channelSegment.casState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host, BufferedChannelKt.DONE_RCV)) {
            expandBuffer();
            Object element$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = channelSegment.getElement$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i);
            channelSegment.setElementLazy(i, null);
            return element$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host;
        }
        while (true) {
            Object state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2 = channelSegment.getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i);
            if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2 == null || state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2 == BufferedChannelKt.IN_BUFFER) {
                if (j < (this.sendersAndCloseStatus.getValue() & 1152921504606846975L)) {
                    if (channelSegment.casState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2, BufferedChannelKt.POISONED)) {
                        expandBuffer();
                        return BufferedChannelKt.FAILED;
                    }
                } else {
                    if (obj == null) {
                        return BufferedChannelKt.SUSPEND_NO_WAITER;
                    }
                    if (channelSegment.casState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2, obj)) {
                        expandBuffer();
                        return BufferedChannelKt.SUSPEND;
                    }
                }
            } else {
                if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2 != BufferedChannelKt.BUFFERED) {
                    if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2 != BufferedChannelKt.INTERRUPTED_SEND && state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2 != BufferedChannelKt.POISONED) {
                        if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2 == BufferedChannelKt.getCHANNEL_CLOSED()) {
                            expandBuffer();
                            return BufferedChannelKt.FAILED;
                        }
                        if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2 != BufferedChannelKt.RESUMING_BY_EB && channelSegment.casState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2, BufferedChannelKt.RESUMING_BY_RCV)) {
                            boolean z = state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2 instanceof WaiterEB;
                            if (z) {
                                state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2 = ((WaiterEB) state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2).waiter;
                            }
                            if (tryResumeSender(state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2, channelSegment, i)) {
                                channelSegment.setState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, BufferedChannelKt.DONE_RCV);
                                expandBuffer();
                                Object element$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2 = channelSegment.getElement$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i);
                                channelSegment.setElementLazy(i, null);
                                return element$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2;
                            }
                            channelSegment.setState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, BufferedChannelKt.INTERRUPTED_SEND);
                            channelSegment.onSlotCleaned();
                            if (z) {
                                expandBuffer();
                            }
                            return BufferedChannelKt.FAILED;
                        }
                    }
                    return BufferedChannelKt.FAILED;
                }
                if (channelSegment.casState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2, BufferedChannelKt.DONE_RCV)) {
                    expandBuffer();
                    Object element$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host3 = channelSegment.getElement$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i);
                    channelSegment.setElementLazy(i, null);
                    return element$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host3;
                }
            }
        }
    }

    public final int updateCellSendSlow(ChannelSegment channelSegment, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = channelSegment.getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i);
            if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host == null) {
                if (!bufferOrRendezvousSend(j) || z) {
                    if (z) {
                        if (channelSegment.casState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, null, BufferedChannelKt.INTERRUPTED_SEND)) {
                            channelSegment.onSlotCleaned();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (channelSegment.casState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (channelSegment.casState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, null, BufferedChannelKt.BUFFERED)) {
                    break;
                }
            } else {
                if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host != BufferedChannelKt.IN_BUFFER) {
                    if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host == BufferedChannelKt.INTERRUPTED_RCV) {
                        channelSegment.setElementLazy(i, null);
                        return 5;
                    }
                    if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host == BufferedChannelKt.POISONED) {
                        channelSegment.setElementLazy(i, null);
                        return 5;
                    }
                    if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host == BufferedChannelKt.getCHANNEL_CLOSED()) {
                        channelSegment.setElementLazy(i, null);
                        isClosedForSend();
                        return 4;
                    }
                    channelSegment.setElementLazy(i, null);
                    if (state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host instanceof WaiterEB) {
                        state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = ((WaiterEB) state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host).waiter;
                    }
                    if (tryResumeReceiver(state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host, obj)) {
                        channelSegment.setState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, BufferedChannelKt.DONE_RCV);
                        return 0;
                    }
                    if (channelSegment.getAndSetState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, BufferedChannelKt.INTERRUPTED_RCV) != BufferedChannelKt.INTERRUPTED_RCV) {
                        channelSegment.onCancelledRequest(i, true);
                    }
                    return 5;
                }
                if (channelSegment.casState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(i, state$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host, BufferedChannelKt.BUFFERED)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void waitExpandBufferCompletion$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(long j) {
        long value;
        long value2;
        if (isRendezvousOrUnlimited()) {
            return;
        }
        while (getBufferEndCounter() <= j) {
        }
        int i = BufferedChannelKt.EXPAND_BUFFER_COMPLETION_WAIT_ITERATIONS;
        for (int i2 = 0; i2 < i; i2++) {
            long bufferEndCounter = getBufferEndCounter();
            if (bufferEndCounter == (4611686018427387903L & this.completedExpandBuffersAndPauseFlag.getValue()) && bufferEndCounter == getBufferEndCounter()) {
                return;
            }
        }
        AtomicLong atomicLong = this.completedExpandBuffersAndPauseFlag;
        do {
            value = atomicLong.getValue();
        } while (!atomicLong.compareAndSet(value, (value & 4611686018427387903L) + 4611686018427387904L));
        while (true) {
            long bufferEndCounter2 = getBufferEndCounter();
            long value3 = this.completedExpandBuffersAndPauseFlag.getValue();
            long j2 = value3 & 4611686018427387903L;
            boolean z = (value3 & 4611686018427387904L) != 0;
            if (bufferEndCounter2 == j2 && bufferEndCounter2 == getBufferEndCounter()) {
                break;
            } else if (!z) {
                this.completedExpandBuffersAndPauseFlag.compareAndSet(value3, j2 + 4611686018427387904L);
            }
        }
        AtomicLong atomicLong2 = this.completedExpandBuffersAndPauseFlag;
        do {
            value2 = atomicLong2.getValue();
        } while (!atomicLong2.compareAndSet(value2, value2 & 4611686018427387903L));
    }

    @Override // kotlinx.coroutines.channels.Channel, kotlinx.coroutines.channels.ReceiveChannel
    public final void cancel(CancellationException cancellationException) {
        cancelImpl$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(cancellationException);
    }
}
