package com.coui.appcompat.dialog;

import android.view.accessibility.AccessibilityManager;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUIAlertDialogBuilder$1$$ExternalSyntheticLambda1 implements AccessibilityManager.TouchExplorationStateChangeListener {
    public /* synthetic */ COUIAlertDialogBuilder.AnonymousClass1 f$0;

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = this.f$0.this$0;
        COUIAlertDialogBuilder.access$200(cOUIAlertDialogBuilder.mDialog, cOUIAlertDialogBuilder);
    }
}
