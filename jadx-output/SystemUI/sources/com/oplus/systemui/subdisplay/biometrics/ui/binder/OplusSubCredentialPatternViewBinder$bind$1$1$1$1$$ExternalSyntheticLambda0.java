package com.oplus.systemui.subdisplay.biometrics.ui.binder;

import com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import com.coui.appcompat.lockview.COUILockPatternView;
import com.oplus.systemui.subdisplay.security.SubCOUILockPatternView;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusSubCredentialPatternViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ CredentialViewModel f$0;
    public /* synthetic */ SubCOUILockPatternView f$1;
    public /* synthetic */ Runnable f$2;
    public /* synthetic */ CoroutineScope f$3;
    public /* synthetic */ CredentialHeaderViewModel f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CredentialViewModel credentialViewModel = this.f$0;
        SubCOUILockPatternView subCOUILockPatternView = this.f$1;
        Runnable runnable = this.f$2;
        CoroutineScope coroutineScope = this.f$3;
        CredentialHeaderViewModel credentialHeaderViewModel = this.f$4;
        List list = CollectionsKt___CollectionsKt.toList((List) obj);
        OplusSubCredentialPatternViewBinder.INSTANCE.getClass();
        if (list.size() < 4) {
            credentialViewModel.showPatternTooShortError();
            subCOUILockPatternView.setTactileFeedbackEnabled(false);
            subCOUILockPatternView.setEnabled(true);
            subCOUILockPatternView.mInputEnabled = true;
            subCOUILockPatternView.setDisplayMode(COUILockPatternView.DisplayMode.Wrong);
            subCOUILockPatternView.postDelayed(runnable, 1200L);
            subCOUILockPatternView.setTactileFeedbackEnabled(true);
        } else {
            subCOUILockPatternView.setEnabled(false);
            BuildersKt.launch$default(coroutineScope, null, null, new OplusSubCredentialPatternViewBinder$bind$1$1$1$1$1$1(credentialHeaderViewModel, credentialViewModel, list, null), 3);
        }
        return Unit.INSTANCE;
    }
}
