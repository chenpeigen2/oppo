package com.android.systemui.statusbar.events;

import com.android.systemui.statusbar.layout.StatusBarContentInsetsChangedListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PrivacyDotViewControllerImpl$insetsChangedListener$1 implements StatusBarContentInsetsChangedListener {
    public /* synthetic */ PrivacyDotViewControllerImpl this$0;

    @Override // com.android.systemui.statusbar.layout.StatusBarContentInsetsChangedListener
    public final void onStatusBarContentInsetsChanged() {
        PrivacyDotViewControllerKt.access$dlog("onStatusBarContentInsetsChanged: ");
        PrivacyDotViewControllerImpl.access$setNewLayoutRects(this.this$0);
    }
}
