package com.android.systemui.biometrics.ui.binder;

import android.content.res.Resources;
import android.hardware.biometrics.PromptContentView;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BiometricCustomizedViewBinder {
    public static final BiometricCustomizedViewBinder INSTANCE = new BiometricCustomizedViewBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricCustomizedViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ PromptContentView $contentView;
        final /* synthetic */ LinearLayout $customizedViewContainer;
        final /* synthetic */ Function0 $onMoreOptionsPressed;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LinearLayout linearLayout, PromptContentView promptContentView, Function0 function0, Continuation continuation) {
            super(3, continuation);
            this.$customizedViewContainer = linearLayout;
            this.$contentView = promptContentView;
            this.$onMoreOptionsPressed = function0;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$customizedViewContainer, this.$contentView, this.$onMoreOptionsPressed, (Continuation) obj3);
            anonymousClass1.L$0 = (View) obj2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
            View view = (View) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            this.$customizedViewContainer.removeAllViews();
            PromptContentView promptContentView = this.$contentView;
            if (promptContentView == null) {
                view.setVisibility(8);
                return Unit.INSTANCE;
            }
            LinearLayout linearLayout = this.$customizedViewContainer;
            Function0 function0 = this.$onMoreOptionsPressed;
            BiometricCustomizedViewBinder$bind$1$$ExternalSyntheticLambda0 biometricCustomizedViewBinder$bind$1$$ExternalSyntheticLambda0 = new BiometricCustomizedViewBinder$bind$1$$ExternalSyntheticLambda0();
            biometricCustomizedViewBinder$bind$1$$ExternalSyntheticLambda0.f$0 = linearLayout;
            biometricCustomizedViewBinder$bind$1$$ExternalSyntheticLambda0.f$1 = promptContentView;
            biometricCustomizedViewBinder$bind$1$$ExternalSyntheticLambda0.f$2 = view;
            biometricCustomizedViewBinder$bind$1$$ExternalSyntheticLambda0.f$3 = function0;
            VarHandle.storeStoreFence();
            if (view.getWidth() == 0) {
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                BiometricCustomizedViewBinderKt$width$1 biometricCustomizedViewBinderKt$width$1 = new BiometricCustomizedViewBinderKt$width$1();
                biometricCustomizedViewBinderKt$width$1.$this_width = view;
                biometricCustomizedViewBinderKt$width$1.$function = biometricCustomizedViewBinder$bind$1$$ExternalSyntheticLambda0;
                VarHandle.storeStoreFence();
                viewTreeObserver.addOnGlobalLayoutListener(biometricCustomizedViewBinderKt$width$1);
            } else {
                biometricCustomizedViewBinder$bind$1$$ExternalSyntheticLambda0.invoke(Integer.valueOf(view.getMeasuredWidth()));
            }
            return Unit.INSTANCE;
        }
    }

    public final void bind(LinearLayout linearLayout, PromptContentView promptContentView, Function0 function0) {
        RepeatWhenAttachedKt.repeatWhenAttached$default(linearLayout, null, new AnonymousClass1(linearLayout, promptContentView, function0, null), 3);
    }
}
