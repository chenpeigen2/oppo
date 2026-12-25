package com.android.systemui.biometrics.ui.view;

import androidx.compose.runtime.State;
import com.android.internal.widget.LockPatternView;
import com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class CredentialScreenKt$CredentialScreen$verifyPatternAction$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ State $header$delegate;
    final /* synthetic */ CredentialViewModel $viewModel;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialScreenKt$CredentialScreen$verifyPatternAction$1$1(CredentialViewModel credentialViewModel, State state, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = credentialViewModel;
        this.$header$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CredentialScreenKt$CredentialScreen$verifyPatternAction$1$1 credentialScreenKt$CredentialScreen$verifyPatternAction$1$1 = new CredentialScreenKt$CredentialScreen$verifyPatternAction$1$1(this.$viewModel, this.$header$delegate, continuation);
        credentialScreenKt$CredentialScreen$verifyPatternAction$1$1.L$0 = obj;
        return credentialScreenKt$CredentialScreen$verifyPatternAction$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CredentialScreenKt$CredentialScreen$verifyPatternAction$1$1) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<LockPatternView.Cell> list = (List) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        CredentialViewModel credentialViewModel = this.$viewModel;
        CredentialHeaderViewModel credentialHeaderViewModel = (CredentialHeaderViewModel) this.$header$delegate.getValue();
        this.L$0 = SpillingKt.nullOutSpilledVariable(list);
        this.label = 1;
        Object objCheckCredential = credentialViewModel.checkCredential(list, credentialHeaderViewModel, this);
        return objCheckCredential == coroutine_suspended ? coroutine_suspended : objCheckCredential;
    }
}
