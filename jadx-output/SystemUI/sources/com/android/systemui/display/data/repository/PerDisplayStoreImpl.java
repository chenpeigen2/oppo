package com.android.systemui.display.data.repository;

import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class PerDisplayStoreImpl implements PerDisplayStore, CoreStartable {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "PerDisplayStore";
    private final CoroutineScope backgroundApplicationScope;
    private final DisplayRepository displayRepository;
    private final ConcurrentHashMap<Integer, Object> perDisplayInstances = new ConcurrentHashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.display.data.repository.PerDisplayStoreImpl$start$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.display.data.repository.PerDisplayStoreImpl$start$1$1, reason: invalid class name and collision with other inner class name */
        public final class C01811 implements FlowCollector {
            public /* synthetic */ PerDisplayStoreImpl this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                int iIntValue = ((Number) obj).intValue();
                PerDisplayStoreImpl perDisplayStoreImpl = this.this$0;
                Object objRemove = perDisplayStoreImpl.getPerDisplayInstances().remove(Boxing.boxInt(iIntValue));
                if (objRemove != null) {
                    perDisplayStoreImpl.logRemovalAction(iIntValue);
                    Object objOnDisplayRemovalAction = perDisplayStoreImpl.onDisplayRemovalAction(objRemove, continuation);
                    if (objOnDisplayRemovalAction == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objOnDisplayRemovalAction;
                    }
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return PerDisplayStoreImpl.this.new AnonymousClass1(continuation);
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
                Flow displayRemovalEvent = PerDisplayStoreImpl.this.displayRepository.getDisplayRemovalEvent();
                PerDisplayStoreImpl perDisplayStoreImpl = PerDisplayStoreImpl.this;
                C01811 c01811 = new C01811();
                c01811.this$0 = perDisplayStoreImpl;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (displayRemovalEvent.collect(c01811, this) == coroutine_suspended) {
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

    public PerDisplayStoreImpl(CoroutineScope coroutineScope, DisplayRepository displayRepository) {
        this.backgroundApplicationScope = coroutineScope;
        this.displayRepository = displayRepository;
    }

    public abstract Object createInstanceForDisplay(int i);

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println(this.perDisplayInstances);
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStore
    public Object forDisplay(int i) {
        if (!((DisplayRepositoryImpl) this.displayRepository).containsDisplay(i)) {
            Log.e(TAG, ConstraintSet$$ExternalSyntheticOutline0.m(i, "<", getInstanceClass().getSimpleName(), ">: Display with id ", " doesn't exist."));
            return null;
        }
        synchronized (this.perDisplayInstances) {
            try {
                Object obj = this.perDisplayInstances.get(Integer.valueOf(i));
                if (obj != null) {
                    return obj;
                }
                Object objCreateInstanceForDisplay = createInstanceForDisplay(i);
                if (objCreateInstanceForDisplay == null) {
                    Log.e(TAG, "<" + getInstanceClass().getSimpleName() + "> returning null because createInstanceForDisplay(" + i + ") returned null.");
                } else {
                    Log.d(TAG, "<" + getInstanceClass().getSimpleName() + "> new instance created for displayId=" + i);
                    this.perDisplayInstances.put(Integer.valueOf(i), objCreateInstanceForDisplay);
                }
                return objCreateInstanceForDisplay;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStore
    public Object getDefaultDisplay() {
        Object objForDisplay = forDisplay(0);
        objForDisplay.getClass();
        return objForDisplay;
    }

    public abstract Class<Object> getInstanceClass();

    public final ConcurrentHashMap<Integer, Object> getPerDisplayInstances() {
        return this.perDisplayInstances;
    }

    public final void logRemovalAction(int i) {
        Log.d(TAG, "<" + getInstanceClass().getSimpleName() + "> removing instance created for displayId=" + i);
    }

    @Deprecated
    public Object onDisplayRemovalAction(Object obj, Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.CoreStartable
    public void start() {
        CoroutineTracingKt.launchTraced$default(this.backgroundApplicationScope, Bundler$$ExternalSyntheticOutline0.m("PerDisplayStore#<", getInstanceClass().getSimpleName(), ">start"), null, null, new AnonymousClass1(null), 6);
    }
}
