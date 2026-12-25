package com.oplus.systemui.biometrics.ui.binder;

import com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import com.coui.appcompat.lockview.COUILockPatternView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusCredentialPatternViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ CoroutineScope f$0;
    public /* synthetic */ CredentialViewModel f$1;
    public /* synthetic */ CredentialHeaderViewModel f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CoroutineScope coroutineScope = this.f$0;
        CredentialViewModel credentialViewModel = this.f$1;
        CredentialHeaderViewModel credentialHeaderViewModel = this.f$2;
        List list = (List) obj;
        if (list.size() < 4) {
            COUILockPatternView cOUILockPatternView = OplusCredentialPatternViewBinder.lockPatternView;
            if (cOUILockPatternView != null) {
                cOUILockPatternView.setTactileFeedbackEnabled(false);
            }
            OplusCredentialPatternViewBinder.access$doWrongAnim(OplusCredentialPatternViewBinder.INSTANCE);
            COUILockPatternView cOUILockPatternView2 = OplusCredentialPatternViewBinder.lockPatternView;
            if (cOUILockPatternView2 != null) {
                cOUILockPatternView2.setTactileFeedbackEnabled(true);
            }
        } else {
            COUILockPatternView cOUILockPatternView3 = OplusCredentialPatternViewBinder.lockPatternView;
            if (cOUILockPatternView3 != null) {
                cOUILockPatternView3.setEnabled(false);
            }
            BuildersKt.launch$default(coroutineScope, null, null, new OplusCredentialPatternViewBinder$bind$1$1$1$1$1$1(credentialHeaderViewModel, credentialViewModel, list, null), 3);
        }
        return Unit.INSTANCE;
    }
}
