package com.coui.appcompat.dialog;

import android.view.View;
import com.coui.appcompat.buttonBar.COUIButtonBarLayout;
import com.coui.appcompat.dialog.COUIAlertDialogOverlayHelper;
import com.coui.appcompat.dialog.adapter.SummaryAdapter;
import com.coui.appcompat.dialog.widget.COUIAlertDialogMaxLinearLayout;
import com.coui.appcompat.uiutil.COUIBackgroundBlurBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUIAlertDialogBuilder$$ExternalSyntheticLambda0 implements COUIBackgroundBlurBuilder.OnBlurryStateChangeListener {
    public /* synthetic */ COUIAlertDialogBuilder f$0;
    public /* synthetic */ COUIAlertDialogMaxLinearLayout f$1;
    public /* synthetic */ View f$2;

    @Override // com.coui.appcompat.uiutil.COUIBackgroundBlurBuilder.OnBlurryStateChangeListener
    public final void onBlurryStateChanged(boolean z) {
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = this.f$0;
        COUIAlertDialogMaxLinearLayout cOUIAlertDialogMaxLinearLayout = this.f$1;
        View view = this.f$2;
        boolean z2 = cOUIAlertDialogBuilder.mOverlayHelper.mOverlay != null;
        boolean z3 = z2 || z;
        if (cOUIAlertDialogMaxLinearLayout != null) {
            cOUIAlertDialogMaxLinearLayout.setBlurBackgroundWindow(z3);
            if (z2) {
                cOUIAlertDialogMaxLinearLayout.updateDialogOverlay(COUIAlertDialogOverlayHelper.OverlayMode.BLUR_DEGRADED);
            }
        }
        if (view instanceof COUIButtonBarLayout) {
            ((COUIButtonBarLayout) view).setBlurBackgroundWindow(z3);
        }
        SummaryAdapter summaryAdapter = cOUIAlertDialogBuilder.mSummaryAdapter;
        if (summaryAdapter != null) {
            summaryAdapter.setBlurState(z3);
        }
        COUIBackgroundBlurBuilder.OnBlurryStateChangeListener onBlurryStateChangeListener = cOUIAlertDialogBuilder.mBlurryStateChangeListener;
        if (onBlurryStateChangeListener != null) {
            onBlurryStateChangeListener.onBlurryStateChanged(z);
        }
    }
}
