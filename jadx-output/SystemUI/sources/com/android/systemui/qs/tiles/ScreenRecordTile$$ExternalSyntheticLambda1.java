package com.android.systemui.qs.tiles;

import android.app.Dialog;
import com.android.systemui.animation.Expandable;
import com.android.systemui.screenrecord.ScreenRecordUxController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenRecordTile$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ ScreenRecordTile f$0;
    public /* synthetic */ Expandable f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ScreenRecordTile screenRecordTile = this.f$0;
        Expandable expandable = this.f$1;
        ScreenRecordUxController screenRecordUxController = screenRecordTile.mController;
        ScreenRecordTile$$ExternalSyntheticLambda0 screenRecordTile$$ExternalSyntheticLambda0 = new ScreenRecordTile$$ExternalSyntheticLambda0(1);
        screenRecordTile$$ExternalSyntheticLambda0.f$0 = screenRecordTile;
        VarHandle.storeStoreFence();
        Dialog dialogCreateScreenRecordDialog = screenRecordUxController.createScreenRecordDialog(screenRecordTile$$ExternalSyntheticLambda0);
        ScreenRecordTile$$ExternalSyntheticLambda3 screenRecordTile$$ExternalSyntheticLambda3 = new ScreenRecordTile$$ExternalSyntheticLambda3();
        screenRecordTile$$ExternalSyntheticLambda3.f$0 = screenRecordTile;
        screenRecordTile$$ExternalSyntheticLambda3.f$1 = expandable;
        screenRecordTile$$ExternalSyntheticLambda3.f$2 = dialogCreateScreenRecordDialog;
        VarHandle.storeStoreFence();
        ScreenRecordTile$$ExternalSyntheticLambda5 screenRecordTile$$ExternalSyntheticLambda5 = new ScreenRecordTile$$ExternalSyntheticLambda5();
        screenRecordTile$$ExternalSyntheticLambda5.f$0 = screenRecordTile;
        screenRecordTile$$ExternalSyntheticLambda5.f$1 = screenRecordTile$$ExternalSyntheticLambda3;
        VarHandle.storeStoreFence();
        screenRecordTile.mKeyguardDismissUtil.executeWhenUnlocked(screenRecordTile$$ExternalSyntheticLambda5, false, true);
    }
}
