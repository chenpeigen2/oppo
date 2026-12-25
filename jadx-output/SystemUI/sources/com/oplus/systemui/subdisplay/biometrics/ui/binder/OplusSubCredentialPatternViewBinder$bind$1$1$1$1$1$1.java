package com.oplus.systemui.subdisplay.biometrics.ui.binder;

import com.android.internal.widget.LockPatternView;
import com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import com.oplus.systemui.subdisplay.security.SubCOUILockPatternView;
import java.util.ArrayList;
import java.util.List;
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
final class OplusSubCredentialPatternViewBinder$bind$1$1$1$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ CredentialHeaderViewModel $header;
    final /* synthetic */ List<SubCOUILockPatternView.Cell> $patternTemp;
    final /* synthetic */ CredentialViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusSubCredentialPatternViewBinder$bind$1$1$1$1$1$1(CredentialHeaderViewModel credentialHeaderViewModel, CredentialViewModel credentialViewModel, List list, Continuation continuation) {
        super(2, continuation);
        this.$patternTemp = list;
        this.$viewModel = credentialViewModel;
        this.$header = credentialHeaderViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        List<SubCOUILockPatternView.Cell> list = this.$patternTemp;
        return new OplusSubCredentialPatternViewBinder$bind$1$1$1$1$1$1(this.$header, this.$viewModel, list, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusSubCredentialPatternViewBinder$bind$1$1$1$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList(this.$patternTemp.size());
            for (SubCOUILockPatternView.Cell cell : this.$patternTemp) {
                arrayList.add(LockPatternView.Cell.of(cell.getRow(), cell.getColumn()));
            }
            CredentialViewModel credentialViewModel = this.$viewModel;
            CredentialHeaderViewModel credentialHeaderViewModel = this.$header;
            this.L$0 = SpillingKt.nullOutSpilledVariable(arrayList);
            this.label = 1;
            if (credentialViewModel.checkCredential(arrayList, credentialHeaderViewModel, this) == coroutine_suspended) {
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
