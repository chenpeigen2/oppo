package com.airbnb.lottie.compose;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.airbnb.lottie.LottieComposition;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LottieCompositionResultImpl implements LottieCompositionResult {
    private final State isComplete$delegate;
    private final State isFailure$delegate;
    private final State isLoading$delegate;
    private final State isSuccess$delegate;
    private final CompletableDeferred compositionDeferred = CompletableDeferredKt.CompletableDeferred((Job) null);
    private final MutableState value$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
    private final MutableState error$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());

    public LottieCompositionResultImpl() {
        LottieCompositionResultImpl$$ExternalSyntheticLambda0 lottieCompositionResultImpl$$ExternalSyntheticLambda0 = new LottieCompositionResultImpl$$ExternalSyntheticLambda0(0);
        lottieCompositionResultImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.isLoading$delegate = SnapshotStateKt.derivedStateOf(lottieCompositionResultImpl$$ExternalSyntheticLambda0);
        LottieCompositionResultImpl$$ExternalSyntheticLambda0 lottieCompositionResultImpl$$ExternalSyntheticLambda02 = new LottieCompositionResultImpl$$ExternalSyntheticLambda0(1);
        lottieCompositionResultImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.isComplete$delegate = SnapshotStateKt.derivedStateOf(lottieCompositionResultImpl$$ExternalSyntheticLambda02);
        LottieCompositionResultImpl$$ExternalSyntheticLambda0 lottieCompositionResultImpl$$ExternalSyntheticLambda03 = new LottieCompositionResultImpl$$ExternalSyntheticLambda0(2);
        lottieCompositionResultImpl$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.isFailure$delegate = SnapshotStateKt.derivedStateOf(lottieCompositionResultImpl$$ExternalSyntheticLambda03);
        LottieCompositionResultImpl$$ExternalSyntheticLambda0 lottieCompositionResultImpl$$ExternalSyntheticLambda04 = new LottieCompositionResultImpl$$ExternalSyntheticLambda0(3);
        lottieCompositionResultImpl$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.isSuccess$delegate = SnapshotStateKt.derivedStateOf(lottieCompositionResultImpl$$ExternalSyntheticLambda04);
    }

    private void setError(Throwable th) {
        this.error$delegate.setValue(th);
    }

    private void setValue(LottieComposition lottieComposition) {
        this.value$delegate.setValue(lottieComposition);
    }

    @Override // com.airbnb.lottie.compose.LottieCompositionResult
    public Object await(Continuation continuation) {
        return this.compositionDeferred.await(continuation);
    }

    public final synchronized void complete$external__lottie__android_common__lottie_compose(LottieComposition lottieComposition) {
        if (isComplete()) {
            return;
        }
        setValue(lottieComposition);
        ((CompletableDeferredImpl) this.compositionDeferred).makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(lottieComposition);
    }

    public final synchronized void completeExceptionally$external__lottie__android_common__lottie_compose(Throwable th) {
        if (isComplete()) {
            return;
        }
        setError(th);
        this.compositionDeferred.completeExceptionally(th);
    }

    @Override // com.airbnb.lottie.compose.LottieCompositionResult
    public Throwable getError() {
        return (Throwable) this.error$delegate.getValue();
    }

    @Override // com.airbnb.lottie.compose.LottieCompositionResult, androidx.compose.runtime.State
    public LottieComposition getValue() {
        return (LottieComposition) this.value$delegate.getValue();
    }

    public final boolean isComplete() {
        return ((Boolean) this.isComplete$delegate.getValue()).booleanValue();
    }

    public final boolean isSuccess() {
        return ((Boolean) this.isSuccess$delegate.getValue()).booleanValue();
    }
}
