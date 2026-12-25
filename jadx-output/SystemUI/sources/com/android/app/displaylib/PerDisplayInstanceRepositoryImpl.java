package com.android.app.displaylib;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.app.tracing.coroutines.TrackTracer;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt__IndentKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PerDisplayInstanceRepositoryImpl implements PerDisplayRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "PerDisplayInstanceRepo";
    private final StateFlow allowedDisplays;
    private final CoroutineScope bgApplicationScope;
    public final boolean createInstanceEagerly;
    private final String debugName;
    private final DisplayRepository displayRepository;
    private final PerDisplayRepository.InitCallback initCallback;
    private final PerDisplayInstanceProvider instanceProvider;
    private final CoroutineContext mainContext;
    public final boolean mainThreadForDefaultDisplayEagerlyCreation;
    private final TrackTracer t = new TrackTracer(getDebugName(), TAG, 2);
    private final ConcurrentHashMap<Integer, Object> perDisplayInstances = new ConcurrentHashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return PerDisplayInstanceRepositoryImpl.this.new AnonymousClass1(continuation);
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
                PerDisplayInstanceRepositoryImpl perDisplayInstanceRepositoryImpl = PerDisplayInstanceRepositoryImpl.this;
                this.label = 1;
                if (PerDisplayInstanceRepositoryImpl.access$start(perDisplayInstanceRepositoryImpl, this) == coroutine_suspended) {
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
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        PerDisplayInstanceRepositoryImpl create(String str, PerDisplayInstanceProvider perDisplayInstanceProvider, DisplayInstanceLifecycleManager displayInstanceLifecycleManager, boolean z, boolean z2);
    }

    /* renamed from: $r8$lambda$IdZ8Vxr1pwCAv-QLx-YDuTu9-Eo, reason: not valid java name */
    public static Unit m4832$r8$lambda$IdZ8Vxr1pwCAvQLxYDuTu9Eo(PerDisplayInstanceRepositoryImpl perDisplayInstanceRepositoryImpl, int i) {
        Object objRemove = perDisplayInstanceRepositoryImpl.perDisplayInstances.remove(Integer.valueOf(i));
        if (objRemove != null) {
            PerDisplayInstanceProvider perDisplayInstanceProvider = perDisplayInstanceRepositoryImpl.instanceProvider;
            PerDisplayInstanceProviderWithTeardown perDisplayInstanceProviderWithTeardown = perDisplayInstanceProvider instanceof PerDisplayInstanceProviderWithTeardown ? (PerDisplayInstanceProviderWithTeardown) perDisplayInstanceProvider : null;
            if (perDisplayInstanceProviderWithTeardown != null) {
                perDisplayInstanceProviderWithTeardown.destroyInstance(objRemove);
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$iucwqeRFaHSeGgvzYJXzbsvm8uk(PerDisplayInstanceRepositoryImpl perDisplayInstanceRepositoryImpl, Object obj) {
        ((PerDisplayInstanceProviderWithSetup) perDisplayInstanceRepositoryImpl.instanceProvider).setupInstance(obj);
        return Unit.INSTANCE;
    }

    public PerDisplayInstanceRepositoryImpl(String str, PerDisplayInstanceProvider perDisplayInstanceProvider, DisplayInstanceLifecycleManager displayInstanceLifecycleManager, CoroutineContext coroutineContext, CoroutineScope coroutineScope, DisplayRepository displayRepository, PerDisplayRepository.InitCallback initCallback, boolean z, boolean z2) {
        this.debugName = str;
        this.instanceProvider = perDisplayInstanceProvider;
        this.mainContext = coroutineContext;
        this.bgApplicationScope = coroutineScope;
        this.displayRepository = displayRepository;
        this.initCallback = initCallback;
        this.createInstanceEagerly = z;
        this.mainThreadForDefaultDisplayEagerlyCreation = z2;
        this.allowedDisplays = FlowExtKt.stateInTraced(displayInstanceLifecycleManager == null ? displayRepository.getDisplayIds() : FlowKt.combine(displayInstanceLifecycleManager.getDisplayIds(), displayRepository.getDisplayIds(), new PerDisplayInstanceRepositoryImpl$allowedDisplays$1(3, null)), FileProvider$$ExternalSyntheticOutline0.m("allowed displays for ", getDebugName()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), displayInstanceLifecycleManager == null ? (Set) displayRepository.getDisplayIds().getValue() : CollectionsKt___CollectionsKt.intersect((Iterable) displayRepository.getDisplayIds().getValue(), (Iterable) displayInstanceLifecycleManager.getDisplayIds().getValue()));
        CoroutineTracingKt.launchTraced$default(coroutineScope, Bundler$$ExternalSyntheticOutline0.m(getDebugName(), "#start"), null, null, new AnonymousClass1(null), 6);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x010b A[Catch: all -> 0x019a, TryCatch #2 {all -> 0x019a, blocks: (B:27:0x0105, B:29:0x010b, B:32:0x0121, B:35:0x012d, B:34:0x0126), top: B:57:0x0105 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x018f -> B:40:0x0191). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$eagerlyCreateInstanceForDisplays(com.android.app.displaylib.PerDisplayInstanceRepositoryImpl r29, java.util.Set r30, kotlin.coroutines.jvm.internal.ContinuationImpl r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.app.displaylib.PerDisplayInstanceRepositoryImpl.access$eagerlyCreateInstanceForDisplays(com.android.app.displaylib.PerDisplayInstanceRepositoryImpl, java.util.Set, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final void access$removeInstances(PerDisplayInstanceRepositoryImpl perDisplayInstanceRepositoryImpl, Set set) {
        perDisplayInstanceRepositoryImpl.getClass();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            perDisplayInstanceRepositoryImpl.log("destroying instance for displayId=" + iIntValue + ".");
            TrackTracer trackTracer = perDisplayInstanceRepositoryImpl.t;
            PerDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda3 perDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda3 = new PerDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda3();
            perDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda3.f$0 = iIntValue;
            VarHandle.storeStoreFence();
            PerDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda1 perDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda1 = new PerDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda1(1);
            perDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda1.f$0 = perDisplayInstanceRepositoryImpl;
            perDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda1.f$1 = iIntValue;
            VarHandle.storeStoreFence();
            trackTracer.traceSyncAndAsync(perDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda3, perDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda1);
        }
    }

    public static final Object access$start(PerDisplayInstanceRepositoryImpl perDisplayInstanceRepositoryImpl, Continuation continuation) {
        perDisplayInstanceRepositoryImpl.initCallback.onInit(perDisplayInstanceRepositoryImpl.getDebugName(), perDisplayInstanceRepositoryImpl);
        Object objCollectLatest = FlowKt.collectLatest(perDisplayInstanceRepositoryImpl.allowedDisplays, new PerDisplayInstanceRepositoryImpl$start$2(perDisplayInstanceRepositoryImpl, null), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    public final void errorLog(String str) {
        Log.e(TAG, CarZone$$ExternalSyntheticOutline0.m("<", getDebugName(), "> ", str, "."));
    }

    @Override // com.android.app.displaylib.PerDisplayRepository
    public void forEach(boolean z, Consumer<Object> consumer) {
        if (z) {
            Iterator it = ((Iterable) this.allowedDisplays.getValue()).iterator();
            while (it.hasNext()) {
                Object obj = get(((Number) it.next()).intValue());
                if (obj != null) {
                    consumer.accept(obj);
                }
            }
            return;
        }
        Iterator<Map.Entry<Integer, Object>> it2 = this.perDisplayInstances.entrySet().iterator();
        while (it2.hasNext()) {
            Object value = it2.next().getValue();
            if (value != null) {
                consumer.accept(value);
            }
        }
    }

    @Override // com.android.app.displaylib.PerDisplayRepository
    public Object get(int i) {
        Object objComputeIfAbsent;
        if (!this.displayRepository.containsDisplay(i) || this.displayRepository.getDisplay(i) == null) {
            errorLog("get(displayId=" + i + "): display doesn't exist.");
            return null;
        }
        if (!((Set) this.allowedDisplays.getValue()).contains(Integer.valueOf(i))) {
            errorLog("get(displayId=" + i + "): display exists but it's not allowed by lifecycle manager.");
            return null;
        }
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        synchronized (this) {
            ConcurrentHashMap<Integer, Object> concurrentHashMap = this.perDisplayInstances;
            Integer numValueOf = Integer.valueOf(i);
            PerDisplayInstanceRepositoryImpl$get$instance$1$1 perDisplayInstanceRepositoryImpl$get$instance$1$1 = new PerDisplayInstanceRepositoryImpl$get$instance$1$1();
            perDisplayInstanceRepositoryImpl$get$instance$1$1.this$0 = this;
            perDisplayInstanceRepositoryImpl$get$instance$1$1.$displayId = i;
            perDisplayInstanceRepositoryImpl$get$instance$1$1.$newlyCreated = ref$BooleanRef;
            VarHandle.storeStoreFence();
            objComputeIfAbsent = concurrentHashMap.computeIfAbsent(numValueOf, perDisplayInstanceRepositoryImpl$get$instance$1$1);
        }
        if (ref$BooleanRef.element && objComputeIfAbsent != null && (this.instanceProvider instanceof PerDisplayInstanceProviderWithSetup)) {
            TrackTracer trackTracer = this.t;
            int i2 = 0;
            PerDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda1 perDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda1 = new PerDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda1(i2);
            perDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda1.f$0 = this;
            perDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            PerDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda2 perDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda2 = new PerDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda2(i2);
            perDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda2.f$0 = this;
            perDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda2.f$1 = objComputeIfAbsent;
            VarHandle.storeStoreFence();
            trackTracer.traceSyncAndAsync(perDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda1, perDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda2);
        }
        return objComputeIfAbsent;
    }

    @Override // com.android.app.displaylib.PerDisplayRepository
    public String getDebugName() {
        return this.debugName;
    }

    public final Object getOrDefault(int i) {
        Object obj = get(i);
        if (obj != null) {
            return obj;
        }
        Log.e("PerDisplayRepository", StringsKt__IndentKt.trimMargin(ConstraintSet$$ExternalSyntheticOutline0.m(i, "<", getDebugName(), "> getOrDefault: instance for display with id ", " returned\n                    |null. The display likely doesn't exist anymore. Returning an instance for the\n                    |default display."), "|"));
        Object obj2 = get(0);
        obj2.getClass();
        return obj2;
    }

    public final void log(String str) {
        Log.d(TAG, CarZone$$ExternalSyntheticOutline0.m("<", getDebugName(), "> ", str, "."));
    }

    public String toString() {
        return "PerDisplayInstanceRepositoryImpl(debugName='" + getDebugName() + "', instances=" + this.perDisplayInstances + ")";
    }
}
