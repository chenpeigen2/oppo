package com.android.systemui.biometrics.ui.viewmodel;

import android.graphics.Rect;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.biometrics.ui.PromptPosition;
import com.android.systemui.biometrics.ui.PromptSize;
import com.android.systemui.biometrics.ui.PromptSizeKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PromptIconViewModel$iconPosition$1 extends SuspendLambda implements Function5 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ Object L$3;
    int label;
    final /* synthetic */ PromptIconViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromptIconViewModel$iconPosition$1(PromptIconViewModel promptIconViewModel, Continuation continuation) {
        super(5, continuation);
        this.this$0 = promptIconViewModel;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        PromptIconViewModel$iconPosition$1 promptIconViewModel$iconPosition$1 = new PromptIconViewModel$iconPosition$1(this.this$0, (Continuation) obj5);
        promptIconViewModel$iconPosition$1.L$0 = (Rect) obj;
        promptIconViewModel$iconPosition$1.L$1 = (PromptSize) obj2;
        promptIconViewModel$iconPosition$1.L$2 = (PromptPosition) obj3;
        promptIconViewModel$iconPosition$1.L$3 = (BiometricModalities) obj4;
        return promptIconViewModel$iconPosition$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Rect rect = (Rect) this.L$0;
        PromptSize promptSize = (PromptSize) this.L$1;
        PromptPosition promptPosition = (PromptPosition) this.L$2;
        BiometricModalities biometricModalities = (BiometricModalities) this.L$3;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        int iOrdinal = promptPosition.ordinal();
        if (iOrdinal == 0) {
            return PromptSizeKt.isSmall(promptSize) ? new Rect(0, 0, 0, this.this$0.getPortraitSmallBottomPadding()) : (PromptSizeKt.isMedium(promptSize) && biometricModalities.getHasUdfps()) ? new Rect(0, 0, 0, rect.bottom) : new Rect(0, 0, 0, this.this$0.getPortraitMediumBottomPadding());
        }
        if (iOrdinal == 1) {
            return PromptSizeKt.isSmall(promptSize) ? new Rect(0, 0, 0, this.this$0.getPortraitSmallBottomPadding()) : (PromptSizeKt.isMedium(promptSize) && biometricModalities.getHasUdfps()) ? new Rect(0, 0, 0, ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPromptIconViewBinder().getFingerIconMarginBottom(rect)) : PromptSizeKt.isMedium(promptSize) ? new Rect(0, 0, 0, ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPromptIconViewBinder().getSfpsFingerIconMarginBottom(this.this$0.getPortraitMediumBottomPadding())) : new Rect(0, 0, 0, ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPromptIconViewBinder().getSfpsFingerIconMarginBottom(this.this$0.getPortraitLargeScreenBottomPadding()));
        }
        if (iOrdinal == 2) {
            return (PromptSizeKt.isSmall(promptSize) || biometricModalities.getHasFaceOnly()) ? new Rect(this.this$0.getLandscapeSmallHorizontalPadding(), 0, 0, this.this$0.getLandscapeSmallBottomPadding()) : (PromptSizeKt.isMedium(promptSize) && biometricModalities.getHasUdfps()) ? new Rect(rect.left, 0, 0, rect.bottom) : new Rect(this.this$0.getLandscapeMediumHorizontalPadding(), 0, 0, this.this$0.getLandscapeMediumBottomPadding());
        }
        if (iOrdinal == 3) {
            return (PromptSizeKt.isSmall(promptSize) || biometricModalities.getHasFaceOnly()) ? new Rect(0, 0, this.this$0.getLandscapeSmallHorizontalPadding(), this.this$0.getLandscapeSmallBottomPadding()) : (PromptSizeKt.isMedium(promptSize) && biometricModalities.getHasUdfps()) ? new Rect(0, 0, rect.right, rect.bottom) : new Rect(0, 0, this.this$0.getLandscapeMediumHorizontalPadding(), this.this$0.getLandscapeMediumBottomPadding());
        }
        if (iOrdinal == 4) {
            return new Rect(0, 0, 0, 0);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
