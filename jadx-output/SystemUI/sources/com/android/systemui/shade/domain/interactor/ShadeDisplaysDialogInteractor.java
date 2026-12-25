package com.android.systemui.shade.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepository;
import com.android.systemui.statusbar.phone.SystemUIDialogManager;
import com.android.systemui.statusbar.phone.SystemUIDialogManager$$ExternalSyntheticLambda1;
import com.android.systemui.statusbar.phone.SystemUIDialogManager$$ExternalSyntheticLambda2;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.systemui.util.kotlin.WithPrev;
import java.lang.invoke.VarHandle;
import java.util.stream.Stream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShadeDisplaysDialogInteractor implements CoreStartable {
    private final CoroutineScope coroutineScope;
    private final SystemUIDialogManager dialogManager;
    private final ShadeDisplaysRepository shadeDisplaysRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.domain.interactor.ShadeDisplaysDialogInteractor$start$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.shade.domain.interactor.ShadeDisplaysDialogInteractor$start$1$1, reason: invalid class name and collision with other inner class name */
        public final class C04361 implements FlowCollector {
            public /* synthetic */ ShadeDisplaysDialogInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                int iIntValue = ((Number) ((WithPrev) obj).previousValue).intValue();
                Stream stream = this.this$0.dialogManager.mDialogsShowing.stream();
                SystemUIDialogManager$$ExternalSyntheticLambda1 systemUIDialogManager$$ExternalSyntheticLambda1 = new SystemUIDialogManager$$ExternalSyntheticLambda1();
                systemUIDialogManager$$ExternalSyntheticLambda1.f$0 = iIntValue;
                VarHandle.storeStoreFence();
                stream.filter(systemUIDialogManager$$ExternalSyntheticLambda1).forEach(new SystemUIDialogManager$$ExternalSyntheticLambda2());
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ShadeDisplaysDialogInteractor.this.new AnonymousClass1(continuation);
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
                Flow flowPairwise = FlowKt.pairwise(ShadeDisplaysDialogInteractor.this.shadeDisplaysRepository.getPendingDisplayId());
                ShadeDisplaysDialogInteractor shadeDisplaysDialogInteractor = ShadeDisplaysDialogInteractor.this;
                C04361 c04361 = new C04361();
                c04361.this$0 = shadeDisplaysDialogInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowPairwise.collect(c04361, this) == coroutine_suspended) {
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

    public ShadeDisplaysDialogInteractor(SystemUIDialogManager systemUIDialogManager, ShadeDisplaysRepository shadeDisplaysRepository, CoroutineScope coroutineScope) {
        this.dialogManager = systemUIDialogManager;
        this.shadeDisplaysRepository = shadeDisplaysRepository;
        this.coroutineScope = coroutineScope;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.coroutineScope, "ShadeDisplayDialogInteractor", null, null, new AnonymousClass1(null), 6);
    }
}
