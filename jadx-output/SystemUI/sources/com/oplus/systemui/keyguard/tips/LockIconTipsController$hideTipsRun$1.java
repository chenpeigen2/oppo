package com.oplus.systemui.keyguard.tips;

import android.content.res.Resources;
import android.text.TextPaint;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.tips.view.LockIconTipsView;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LockIconTipsController$hideTipsRun$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockIconTipsController this$0;

    public /* synthetic */ LockIconTipsController$hideTipsRun$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        int dimensionPixelSize;
        TextPaint paint;
        switch (this.$r8$classId) {
            case 0:
                this.this$0.hideTips();
                break;
            default:
                LockIconTipsView lockIconTipsView = this.this$0.tipsView;
                if (lockIconTipsView == null || (paint = lockIconTipsView.getPaint()) == null) {
                    dimensionPixelSize = this.this$0.context.getResources().getDimensionPixelSize(R.dimen.keyguard_lock_width);
                } else {
                    LockIconTipsController lockIconTipsController = this.this$0;
                    dimensionPixelSize = (int) paint.measureText(lockIconTipsController.getInitialTipsMessage(lockIconTipsController.getTipsState()));
                }
                LockIconTipsController lockIconTipsController2 = this.this$0;
                if (dimensionPixelSize != lockIconTipsController2.textWidth && lockIconTipsController2.tipsShow) {
                    lockIconTipsController2.textWidth = dimensionPixelSize;
                    LockIconTipsView lockIconTipsView2 = lockIconTipsController2.tipsView;
                    if (lockIconTipsView2 != null) {
                        lockIconTipsView2.setWidth(this.this$0.textWidth);
                    }
                    LockIconTipsView lockIconTipsView3 = this.this$0.tipsView;
                    if (lockIconTipsView3 != null) {
                        lockIconTipsView3.requestLayout();
                    }
                    LockIconTipsController lockIconTipsController3 = this.this$0;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        KeyguardService$$ExternalSyntheticOutline0.m(lockIconTipsController3.textWidth, "LockIconTipsController->widthChange,textWidth=", "LockIconTipsController-->", "SystemUi--Keyguard");
                        break;
                    }
                }
                break;
        }
    }
}
