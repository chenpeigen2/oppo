package com.android.systemui.qs.tiles;

import com.android.systemui.animation.Expandable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HearingDevicesTile$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ HearingDevicesTile f$0;
    public /* synthetic */ Expandable f$1;

    @Override // java.lang.Runnable
    public final void run() {
        HearingDevicesTile hearingDevicesTile = this.f$0;
        hearingDevicesTile.mDialogManager.showDialog(this.f$1, 2);
    }
}
