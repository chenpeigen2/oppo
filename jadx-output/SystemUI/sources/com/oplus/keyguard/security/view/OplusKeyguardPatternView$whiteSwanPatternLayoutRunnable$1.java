package com.oplus.keyguard.security.view;

import android.view.View;
import com.android.systemui.R;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardPatternView$whiteSwanPatternLayoutRunnable$1 implements Runnable {
    public /* synthetic */ OplusKeyguardPatternView this$0;

    @Override // java.lang.Runnable
    public final void run() {
        View viewFindViewById;
        if (this.this$0.isAttachedToWindow()) {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isWhiteSwanFoldDevice() && (viewFindViewById = this.this$0.findViewById(R.id.kgd_security_pattern_content)) != null) {
                viewFindViewById.setPaddingRelative(viewFindViewById.getPaddingStart(), viewFindViewById.getPaddingTop(), viewFindViewById.getPaddingEnd(), this.this$0.getResources().getDimensionPixelSize(DeviceStateController.getInstance().isOpenOrHalfOpen() ? R.dimen.kgd_security_padding_bottom_WhiteSwanFolding : R.dimen.kgd_security_padding_bottom));
            }
        }
    }
}
