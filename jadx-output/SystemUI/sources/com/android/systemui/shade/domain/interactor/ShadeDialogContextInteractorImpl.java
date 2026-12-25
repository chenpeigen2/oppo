package com.android.systemui.shade.domain.interactor;

import android.content.Context;
import android.os.Trace;
import android.util.Log;
import com.android.app.tracing.TraceUtilsKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.display.data.repository.DisplayWindowPropertiesRepository;
import com.android.systemui.display.shared.model.DisplayWindowProperties;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepository;
import com.oplus.flexibletask.utils.FlexibleUtils;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ShadeDialogContextInteractorImpl implements CoreStartable, ShadeDialogContextInteractor {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "ShadeDialogContextRepo";
    private final CoroutineScope bgScope;
    private final Context defaultContext;
    private final Provider displayWindowPropertyRepository;
    private final Provider shadeDisplaysRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl$start$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl$start$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            /* synthetic */ int I$0;
            int label;
            final /* synthetic */ ShadeDialogContextInteractorImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(ShadeDialogContextInteractorImpl shadeDialogContextInteractorImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shadeDialogContextInteractorImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.I$0 = ((Number) obj).intValue();
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i = this.I$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.getContextOrDefault(i);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ShadeDialogContextInteractorImpl.this.new AnonymousClass1(continuation);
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
                StateFlow displayId = ((ShadeDisplaysRepository) ShadeDialogContextInteractorImpl.this.shadeDisplaysRepository.get()).getDisplayId();
                ShadeDialogContextInteractorImpl$start$1$invokeSuspend$$inlined$filter$1 shadeDialogContextInteractorImpl$start$1$invokeSuspend$$inlined$filter$1 = new ShadeDialogContextInteractorImpl$start$1$invokeSuspend$$inlined$filter$1();
                shadeDialogContextInteractorImpl$start$1$invokeSuspend$$inlined$filter$1.$this_unsafeTransform$inlined = displayId;
                VarHandle.storeStoreFence();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(ShadeDialogContextInteractorImpl.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(shadeDialogContextInteractorImpl$start$1$invokeSuspend$$inlined$filter$1, anonymousClass2, this) == coroutine_suspended) {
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

    public ShadeDialogContextInteractorImpl(Context context, Provider provider, Provider provider2, CoroutineScope coroutineScope) {
        this.defaultContext = context;
        this.displayWindowPropertyRepository = provider;
        this.shadeDisplaysRepository = provider2;
        this.bgScope = coroutineScope;
    }

    private final int getShadeDisplayId() {
        return ((Number) ((ShadeDisplaysRepository) this.shadeDisplaysRepository.get()).getDisplayId().getValue()).intValue();
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractor
    public Context getContext() {
        return getContextOrDefault(getShadeDisplayId());
    }

    public final Context getContextOrDefault(int i) {
        String str;
        Context context;
        try {
            if (Trace.isTagEnabled(4096L)) {
                str = "Getting dialog context for displayId=" + i;
            } else {
                str = null;
            }
            boolean z = str != null;
            if (z) {
                TraceUtilsKt.beginSlice(4096L, str);
            }
            try {
                DisplayWindowProperties displayWindowProperties = ((DisplayWindowPropertiesRepository) this.displayWindowPropertyRepository.get()).get(i, FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT);
                if (displayWindowProperties == null) {
                    Log.e(TAG, "DisplayWindowPropertiesRepository returned null for display " + i + ". Returning default one");
                    context = this.defaultContext;
                } else {
                    context = displayWindowProperties.getContext();
                }
                if (z) {
                    Trace.traceEnd(4096L);
                }
                return context;
            } catch (Throwable th) {
                if (z) {
                    Trace.traceEnd(4096L);
                }
                throw th;
            }
        } catch (Exception e) {
            Log.e(TAG, "Couldn't get dialog context for displayId=" + i + ". Returning default one", e);
            return this.defaultContext;
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.bgScope, TAG, null, null, new AnonymousClass1(null), 6);
    }
}
