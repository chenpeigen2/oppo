package com.android.systemui.accessibility.floatingmenu;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MenuView$$ExternalSyntheticLambda8 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MenuView f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ MenuView$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                MenuView menuView = this.f$0;
                int i = this.f$1;
                int i2 = this.f$2;
                AccessibilityTargetAdapter accessibilityTargetAdapter = menuView.mAdapter;
                accessibilityTargetAdapter.mHearingDeviceStatus = i;
                if (i2 >= 0) {
                    accessibilityTargetAdapter.notifyItemChanged(i2, 1);
                    break;
                }
                break;
            default:
                MenuView menuView2 = this.f$0;
                int i3 = this.f$1;
                int i4 = this.f$2;
                AccessibilityTargetAdapter accessibilityTargetAdapter2 = menuView2.mAdapter;
                accessibilityTargetAdapter2.mHearingDeviceStatus = i3;
                if (i4 >= 0) {
                    accessibilityTargetAdapter2.notifyItemChanged(i4, 1);
                    break;
                }
                break;
        }
    }
}
