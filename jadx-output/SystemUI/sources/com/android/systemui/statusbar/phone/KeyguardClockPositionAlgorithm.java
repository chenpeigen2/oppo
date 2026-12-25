package com.android.systemui.statusbar.phone;

import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class KeyguardClockPositionAlgorithm {
    public boolean mBypassEnabled;
    public final AnonymousClass1 mExt;
    public boolean mIsSplitShade;
    public float mOverStretchAmount;
    public int mSplitShadeTargetTopMargin;
    public int mSplitShadeTopNotificationsMargin;
    public int mUnlockedStackScrollerPadding;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.KeyguardClockPositionAlgorithm$1, reason: invalid class name */
    public final class AnonymousClass1 implements Supplier {
        public KeyguardClockPositionAlgorithmEx mExt;
        public /* synthetic */ KeyguardClockPositionAlgorithm this$0;

        @Override // java.util.function.Supplier
        public KeyguardClockPositionAlgorithmEx get() {
            if (this.mExt == null) {
                this.mExt = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).createKeyguardClockPositionAlgorithmEx(this.this$0);
            }
            return this.mExt;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Result {
        public int stackScrollerPadding;
        public int stackScrollerPaddingExpanded;
    }

    public KeyguardClockPositionAlgorithm() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mExt = anonymousClass1;
    }

    private int getStackScrollerPadding() {
        return this.mBypassEnabled ? (int) (this.mUnlockedStackScrollerPadding + this.mOverStretchAmount) : this.mIsSplitShade ? this.mSplitShadeTargetTopMargin - this.mSplitShadeTopNotificationsMargin : ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getKeyguardStyleClockController().getStyleClockBottomPositionForNotification();
    }

    private int getStackScrollerPaddingExpanded() {
        return this.mBypassEnabled ? this.mUnlockedStackScrollerPadding : this.mIsSplitShade ? this.mSplitShadeTargetTopMargin : ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getKeyguardStyleClockController().getStyleClockBottomPositionForNotification();
    }

    public KeyguardClockPositionAlgorithmEx getExt() {
        return (KeyguardClockPositionAlgorithmEx) this.mExt.get();
    }

    public final void run(Result result) {
        result.stackScrollerPadding = getStackScrollerPadding();
        result.stackScrollerPaddingExpanded = getStackScrollerPaddingExpanded();
    }
}
