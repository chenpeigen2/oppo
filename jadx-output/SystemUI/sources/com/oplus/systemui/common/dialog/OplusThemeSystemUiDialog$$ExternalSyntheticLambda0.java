package com.oplus.systemui.common.dialog;

import com.android.systemui.Dependency;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.oplus.systemui.common.dialog.OplusThemeSystemUiDialog;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusThemeSystemUiDialog$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusThemeSystemUiDialog f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusThemeSystemUiDialog oplusThemeSystemUiDialog = this.f$0;
        OplusThemeSystemUiDialog.Companion companion = OplusThemeSystemUiDialog.Companion;
        return new SystemUIDialog.DismissReceiver(oplusThemeSystemUiDialog, (BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class), (DialogTransitionAnimator) Dependency.sDependency.getDependencyInner(DialogTransitionAnimator.class), true);
    }
}
