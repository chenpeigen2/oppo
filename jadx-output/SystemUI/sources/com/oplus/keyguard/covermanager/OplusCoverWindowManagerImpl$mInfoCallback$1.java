package com.oplus.keyguard.covermanager;

import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.oplus.systemui.media.covermedia.OplusCoverMediaView;
import java.util.TimeZone;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusCoverWindowManagerImpl$mInfoCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ OplusCoverWindowManagerImpl this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onTimeChanged() {
        OplusCoverWindowManagerImpl oplusCoverWindowManagerImpl = this.this$0;
        CoverView coverView = oplusCoverWindowManagerImpl.mKeyguardCoverView;
        if (coverView != null) {
            coverView.update();
        }
        OplusCoverMediaView oplusCoverMediaView = oplusCoverWindowManagerImpl.mCoverMediaView;
        if (oplusCoverMediaView != null) {
            oplusCoverMediaView.updateStandardTime$1();
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onTimeFormatChanged() {
        OplusCoverWindowManagerImpl oplusCoverWindowManagerImpl = this.this$0;
        CoverView coverView = oplusCoverWindowManagerImpl.mKeyguardCoverView;
        if (coverView != null) {
            coverView.update();
        }
        OplusCoverMediaView oplusCoverMediaView = oplusCoverWindowManagerImpl.mCoverMediaView;
        if (oplusCoverMediaView != null) {
            oplusCoverMediaView.updateStandardTime$1();
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onTimeZoneChanged(TimeZone timeZone) {
        OplusCoverWindowManagerImpl oplusCoverWindowManagerImpl = this.this$0;
        CoverView coverView = oplusCoverWindowManagerImpl.mKeyguardCoverView;
        if (coverView != null) {
            coverView.update();
        }
        OplusCoverMediaView oplusCoverMediaView = oplusCoverWindowManagerImpl.mCoverMediaView;
        if (oplusCoverMediaView != null) {
            oplusCoverMediaView.updateStandardTime$1();
        }
    }
}
