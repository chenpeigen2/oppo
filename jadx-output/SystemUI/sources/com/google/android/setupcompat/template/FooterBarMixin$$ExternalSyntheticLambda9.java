package com.google.android.setupcompat.template;

import android.view.WindowInsets;
import androidx.core.view.WindowInsetsCompat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FooterBarMixin$$ExternalSyntheticLambda9 implements Runnable {
    public /* synthetic */ FooterBarMixin f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        FooterBarMixin footerBarMixin = this.f$0;
        int i = this.f$1;
        WindowInsets rootWindowInsets = footerBarMixin.buttonContainer.getRootWindowInsets();
        boolean zIsVisible = rootWindowInsets != null ? WindowInsetsCompat.toWindowInsetsCompat(footerBarMixin.buttonContainer, rootWindowInsets).mImpl.isVisible(8) : false;
        if (!footerBarMixin.footerBarHiddenByIme) {
            footerBarMixin.originalFooterVisibility = i;
        }
        if (!zIsVisible || footerBarMixin.buttonContainer.getVisibility() == 8) {
            return;
        }
        FooterBarMixin.LOG.atInfo("OnVisibilityChangeListener: FooterBar visibility is " + i + " but IME is visible. Forcing GONE.");
        footerBarMixin.buttonContainer.setVisibility(8);
    }
}
