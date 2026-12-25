package com.android.systemui.biometrics.ui.view;

import com.android.internal.widget.LockPatternView;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CredentialPatternViewKt$CredentialPatternView$1$1$1$1$1 implements LockPatternView.OnPatternListener {
    public /* synthetic */ Function0 $onPatternCellAdded;
    public /* synthetic */ Function1 $onSuccess;
    public /* synthetic */ Function2 $onVerify;
    public /* synthetic */ CoroutineScope $scope;
    public /* synthetic */ LockPatternView $this_apply;

    public final void onPatternCellAdded(List list) {
        this.$onPatternCellAdded.invoke();
    }

    public final void onPatternCleared() {
    }

    public final void onPatternDetected(List list) {
        if (list.isEmpty()) {
            return;
        }
        this.$this_apply.setEnabled(false);
        BuildersKt.launch$default(this.$scope, null, null, new CredentialPatternViewKt$CredentialPatternView$1$1$1$1$1$onPatternDetected$1(this.$onVerify, list, this.$onSuccess, this.$this_apply, null), 3);
    }

    public final void onPatternStart() {
    }
}
