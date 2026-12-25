package com.android.systemui.statusbar.pipeline.shared.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.shared.domain.model.StatusBarDisableFlagsVisibilityModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.VisibilityModel;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final class HomeStatusBarViewModelImpl$isSystemInfoVisible$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ HomeStatusBarViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeStatusBarViewModelImpl$isSystemInfoVisible$1(HomeStatusBarViewModelImpl homeStatusBarViewModelImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = homeStatusBarViewModelImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        HomeStatusBarViewModelImpl$isSystemInfoVisible$1 homeStatusBarViewModelImpl$isSystemInfoVisible$1 = new HomeStatusBarViewModelImpl$isSystemInfoVisible$1(this.this$0, (Continuation) obj3);
        homeStatusBarViewModelImpl$isSystemInfoVisible$1.Z$0 = zBooleanValue;
        homeStatusBarViewModelImpl$isSystemInfoVisible$1.L$0 = (StatusBarDisableFlagsVisibilityModel) obj2;
        return homeStatusBarViewModelImpl$isSystemInfoVisible$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        StatusBarDisableFlagsVisibilityModel statusBarDisableFlagsVisibilityModel = (StatusBarDisableFlagsVisibilityModel) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        boolean z2 = z && statusBarDisableFlagsVisibilityModel.isSystemInfoAllowed && this.this$0.shouldShowForDisplay.getShowSystemIcons();
        HomeStatusBarViewModelImpl homeStatusBarViewModelImpl = this.this$0;
        HomeStatusBarViewModelImpl.Companion companion = HomeStatusBarViewModelImpl.Companion;
        homeStatusBarViewModelImpl.getClass();
        return new VisibilityModel(z2 ? 0 : 4, statusBarDisableFlagsVisibilityModel.getAnimate());
    }
}
