package com.android.systemui.display.domain.interactor;

import android.content.Context;
import android.content.res.Configuration;
import com.android.systemui.display.data.repository.DisplayRepository;
import com.android.systemui.display.data.repository.DisplayStateRepository;
import com.android.systemui.unfold.compat.ScreenSizeFoldProvider;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisplayStateInteractorImpl implements DisplayStateInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "DisplayStateInteractor";
    private final StateFlow currentRotation;
    private final Flow displayChanges;
    private final StateFlow isDefaultDisplayOff;
    private final StateFlow isExtraLargeScreen;
    private final Flow isFolded;
    private final StateFlow isInRearDisplayMode;
    private final StateFlow isLargeScreen;
    private final StateFlow isWideScreen;
    private ScreenSizeFoldProvider screenSizeFoldProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.display.domain.interactor.DisplayStateInteractorImpl$isFolded$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Executor $mainExecutor;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Executor executor, Continuation continuation) {
            super(2, continuation);
            this.$mainExecutor = executor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = DisplayStateInteractorImpl.this.new AnonymousClass1(this.$mainExecutor, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DisplayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda0 displayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda0 = new DisplayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda0();
                displayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda0.f$0 = producerScope;
                VarHandle.storeStoreFence();
                DisplayStateInteractorImpl$sam$com_android_systemui_unfold_updates_FoldProvider_FoldCallback$0 displayStateInteractorImpl$sam$com_android_systemui_unfold_updates_FoldProvider_FoldCallback$0 = new DisplayStateInteractorImpl$sam$com_android_systemui_unfold_updates_FoldProvider_FoldCallback$0();
                displayStateInteractorImpl$sam$com_android_systemui_unfold_updates_FoldProvider_FoldCallback$0.function = displayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda0;
                VarHandle.storeStoreFence();
                displayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda0.invoke(Boxing.boxBoolean(false));
                DisplayStateInteractorImpl.this.screenSizeFoldProvider.registerCallback(displayStateInteractorImpl$sam$com_android_systemui_unfold_updates_FoldProvider_FoldCallback$0, this.$mainExecutor);
                DisplayStateInteractorImpl displayStateInteractorImpl = DisplayStateInteractorImpl.this;
                DisplayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda1 displayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda1 = new DisplayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda1();
                displayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda1.f$0 = displayStateInteractorImpl;
                displayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda1.f$1 = displayStateInteractorImpl$sam$com_android_systemui_unfold_updates_FoldProvider_FoldCallback$0;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(displayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda0);
                this.L$2 = SpillingKt.nullOutSpilledVariable(displayStateInteractorImpl$sam$com_android_systemui_unfold_updates_FoldProvider_FoldCallback$0);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, displayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda1, this) == coroutine_suspended) {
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

    public DisplayStateInteractorImpl(CoroutineScope coroutineScope, Context context, Executor executor, DisplayStateRepository displayStateRepository, DisplayRepository displayRepository) {
        this.screenSizeFoldProvider = new ScreenSizeFoldProvider(context);
        this.displayChanges = displayRepository.getDisplayChangeEvent();
        this.isFolded = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(executor, null)), coroutineScope, SharingStarted.Companion.getEagerly(), Boolean.FALSE);
        this.isInRearDisplayMode = displayStateRepository.isInRearDisplayMode();
        this.currentRotation = displayStateRepository.getCurrentRotation();
        this.isDefaultDisplayOff = displayRepository.getDefaultDisplayOff();
        this.isLargeScreen = displayStateRepository.isLargeScreen();
        this.isExtraLargeScreen = displayStateRepository.isExtraLargeScreen();
        this.isWideScreen = displayStateRepository.isWideScreen();
    }

    @Override // com.android.systemui.display.domain.interactor.DisplayStateInteractor
    public StateFlow getCurrentRotation() {
        return this.currentRotation;
    }

    @Override // com.android.systemui.display.domain.interactor.DisplayStateInteractor
    public Flow getDisplayChanges() {
        return this.displayChanges;
    }

    @Override // com.android.systemui.display.domain.interactor.DisplayStateInteractor
    public StateFlow isDefaultDisplayOff() {
        return this.isDefaultDisplayOff;
    }

    @Override // com.android.systemui.display.domain.interactor.DisplayStateInteractor
    public StateFlow isExtraLargeScreen() {
        return this.isExtraLargeScreen;
    }

    @Override // com.android.systemui.display.domain.interactor.DisplayStateInteractor
    public Flow isFolded() {
        return this.isFolded;
    }

    @Override // com.android.systemui.display.domain.interactor.DisplayStateInteractor
    public StateFlow isInRearDisplayMode() {
        return this.isInRearDisplayMode;
    }

    @Override // com.android.systemui.display.domain.interactor.DisplayStateInteractor
    public StateFlow isLargeScreen() {
        return this.isLargeScreen;
    }

    @Override // com.android.systemui.display.domain.interactor.DisplayStateInteractor
    public StateFlow isWideScreen() {
        return this.isWideScreen;
    }

    @Override // com.android.systemui.display.domain.interactor.DisplayStateInteractor
    public void onConfigurationChanged(Configuration configuration) {
        this.screenSizeFoldProvider.onConfigurationChange(configuration);
    }

    public final void setScreenSizeFoldProvider(ScreenSizeFoldProvider screenSizeFoldProvider) {
        this.screenSizeFoldProvider = screenSizeFoldProvider;
    }
}
