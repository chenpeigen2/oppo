package com.oplus.systemui.biometrics.ui.binder;

import android.text.TextUtils;
import com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import com.coui.appcompat.edittext.COUIEditText;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OplusCredentialPasswordViewBinder$bind$1$1$2$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ CredentialHeaderViewModel $header;
    final /* synthetic */ COUIEditText $passwordField;
    final /* synthetic */ CharSequence $text;
    final /* synthetic */ CredentialViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusCredentialPasswordViewBinder$bind$1$1$2$1$1$1(COUIEditText cOUIEditText, CredentialViewModel credentialViewModel, CharSequence charSequence, CredentialHeaderViewModel credentialHeaderViewModel, Continuation continuation) {
        super(2, continuation);
        this.$passwordField = cOUIEditText;
        this.$viewModel = credentialViewModel;
        this.$text = charSequence;
        this.$header = credentialHeaderViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusCredentialPasswordViewBinder$bind$1$1$2$1$1$1(this.$passwordField, this.$viewModel, this.$text, this.$header, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusCredentialPasswordViewBinder$bind$1$1$2$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String strValueOf = String.valueOf(this.$passwordField.getText());
            if (!OplusCredentialPasswordViewBinder.access$isPinFourOrPinSix(OplusCredentialPasswordViewBinder.INSTANCE) && !TextUtils.isEmpty(strValueOf)) {
                if (strValueOf.length() >= 4) {
                    CredentialViewModel credentialViewModel = this.$viewModel;
                    CharSequence charSequence = this.$text;
                    CredentialHeaderViewModel credentialHeaderViewModel = this.$header;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(strValueOf);
                    this.label = 1;
                    if (credentialViewModel.checkCredential(charSequence, credentialHeaderViewModel, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    this.$passwordField.setText("");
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
