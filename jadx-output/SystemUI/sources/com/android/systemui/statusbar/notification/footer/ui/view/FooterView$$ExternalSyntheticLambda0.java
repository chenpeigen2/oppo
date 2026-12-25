package com.android.systemui.statusbar.notification.footer.ui.view;

import android.util.IndentingPrintWriter;
import com.android.systemui.util.DumpUtilsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class FooterView$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ FooterView f$0;
    public /* synthetic */ IndentingPrintWriter f$1;

    @Override // java.lang.Runnable
    public final void run() {
        FooterView footerView = this.f$0;
        IndentingPrintWriter indentingPrintWriter = this.f$1;
        int i = FooterView.$r8$clinit;
        indentingPrintWriter.println("visibility: " + DumpUtilsKt.visibilityString(footerView.getVisibility()));
        if (footerView.mHistoryButton != null) {
            indentingPrintWriter.println("mHistoryButton visibility: " + DumpUtilsKt.visibilityString(footerView.mHistoryButton.getVisibility()));
        }
        if (footerView.mClearAllButton != null) {
            indentingPrintWriter.println("mClearAllButton visibility: " + DumpUtilsKt.visibilityString(footerView.mClearAllButton.getVisibility()));
        }
        if (footerView.mSettingsButton != null) {
            indentingPrintWriter.println("mSettingsButton visibility: " + DumpUtilsKt.visibilityString(footerView.mSettingsButton.getVisibility()));
        }
        if (footerView.mSeenNotifsFooterTextView != null) {
            indentingPrintWriter.println("mSeenNotifsFooterTextView visibility: " + DumpUtilsKt.visibilityString(footerView.mSeenNotifsFooterTextView.getVisibility()));
        }
    }
}
