package com.android.keyguard;

import android.view.ViewGroup;
import com.android.systemui.util.ViewController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class KeyguardBouncerContainerController extends ViewController {
    public KeyguardBouncerContainerController(ViewGroup viewGroup) {
        super(viewGroup);
    }

    public final ViewGroup getBouncerContainer() {
        return (ViewGroup) this.mView;
    }

    public void handleAbnormalAlphaWithSimMode(KeyguardSecurityContainerController keyguardSecurityContainerController) {
    }

    public void onBouncerVisibilityChanged(boolean z) {
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
    }
}
