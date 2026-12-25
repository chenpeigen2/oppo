package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import com.android.systemui.lifecycle.SysUiViewModelKt;
import com.android.systemui.lifecycle.WindowLifecycleState;
import com.android.systemui.statusbar.phone.PhoneStatusBarView;
import com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.DelayKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class StatusBarRootKt$bindRegionSamplingViewModel$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ int $displayId;
    final /* synthetic */ PhoneStatusBarView $phoneStatusBarView;
    final /* synthetic */ StatusBarRegionSamplingViewModel.Factory $statusBarRegionSamplingViewModelFactory;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.composable.StatusBarRootKt$bindRegionSamplingViewModel$1$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return new AnonymousClass2(3, (Continuation) obj3).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.awaitCancellation(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusBarRootKt$bindRegionSamplingViewModel$1(PhoneStatusBarView phoneStatusBarView, StatusBarRegionSamplingViewModel.Factory factory, int i, Continuation continuation) {
        super(3, continuation);
        this.$phoneStatusBarView = phoneStatusBarView;
        this.$statusBarRegionSamplingViewModelFactory = factory;
        this.$displayId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return new StatusBarRootKt$bindRegionSamplingViewModel$1(this.$phoneStatusBarView, this.$statusBarRegionSamplingViewModelFactory, this.$displayId, (Continuation) obj3).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PhoneStatusBarView phoneStatusBarView = this.$phoneStatusBarView;
            WindowLifecycleState windowLifecycleState = WindowLifecycleState.ATTACHED;
            StatusBarRegionSamplingViewModel.Factory factory = this.$statusBarRegionSamplingViewModelFactory;
            int i2 = this.$displayId;
            StatusBarRootKt$bindRegionSamplingViewModel$1$$ExternalSyntheticLambda0 statusBarRootKt$bindRegionSamplingViewModel$1$$ExternalSyntheticLambda0 = new StatusBarRootKt$bindRegionSamplingViewModel$1$$ExternalSyntheticLambda0();
            statusBarRootKt$bindRegionSamplingViewModel$1$$ExternalSyntheticLambda0.f$0 = factory;
            statusBarRootKt$bindRegionSamplingViewModel$1$$ExternalSyntheticLambda0.f$1 = i2;
            statusBarRootKt$bindRegionSamplingViewModel$1$$ExternalSyntheticLambda0.f$2 = phoneStatusBarView;
            VarHandle.storeStoreFence();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(3, null);
            this.label = 1;
            if (SysUiViewModelKt.viewModel(phoneStatusBarView, "StatusBarRegionSamplingViewModel", windowLifecycleState, statusBarRootKt$bindRegionSamplingViewModel$1$$ExternalSyntheticLambda0, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }
}
