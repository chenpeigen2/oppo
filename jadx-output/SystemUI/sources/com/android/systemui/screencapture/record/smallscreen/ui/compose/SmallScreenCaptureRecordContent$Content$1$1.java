package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import android.graphics.Region;
import android.view.ViewTreeObserver;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel;
import com.android.systemui.util.view.ViewTreeObserverExtKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class SmallScreenCaptureRecordContent$Content$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Region $dimBounds;
    final /* synthetic */ Region $settingsBounds;
    final /* synthetic */ Region $toolbarBounds;
    final /* synthetic */ SmallScreenCaptureRecordViewModel $viewModel;
    final /* synthetic */ ViewTreeObserver $viewTreeObserver;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmallScreenCaptureRecordContent$Content$1$1(ViewTreeObserver viewTreeObserver, SmallScreenCaptureRecordViewModel smallScreenCaptureRecordViewModel, Region region, Region region2, Region region3, Continuation continuation) {
        super(2, continuation);
        this.$viewTreeObserver = viewTreeObserver;
        this.$viewModel = smallScreenCaptureRecordViewModel;
        this.$dimBounds = region;
        this.$toolbarBounds = region2;
        this.$settingsBounds = region3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SmallScreenCaptureRecordContent$Content$1$1(this.$viewTreeObserver, this.$viewModel, this.$dimBounds, this.$toolbarBounds, this.$settingsBounds, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SmallScreenCaptureRecordContent$Content$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ViewTreeObserver viewTreeObserver = this.$viewTreeObserver;
            if (viewTreeObserver != null) {
                SmallScreenCaptureRecordViewModel smallScreenCaptureRecordViewModel = this.$viewModel;
                Region region = this.$dimBounds;
                Region region2 = this.$toolbarBounds;
                Region region3 = this.$settingsBounds;
                SmallScreenCaptureRecordContent$Content$1$1$$ExternalSyntheticLambda0 smallScreenCaptureRecordContent$Content$1$1$$ExternalSyntheticLambda0 = new SmallScreenCaptureRecordContent$Content$1$1$$ExternalSyntheticLambda0();
                smallScreenCaptureRecordContent$Content$1$1$$ExternalSyntheticLambda0.f$0 = smallScreenCaptureRecordViewModel;
                smallScreenCaptureRecordContent$Content$1$1$$ExternalSyntheticLambda0.f$1 = region;
                smallScreenCaptureRecordContent$Content$1$1$$ExternalSyntheticLambda0.f$2 = region2;
                smallScreenCaptureRecordContent$Content$1$1$$ExternalSyntheticLambda0.f$3 = region3;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (ViewTreeObserverExtKt.listenToComputeInternalInsets(viewTreeObserver, smallScreenCaptureRecordContent$Content$1$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
