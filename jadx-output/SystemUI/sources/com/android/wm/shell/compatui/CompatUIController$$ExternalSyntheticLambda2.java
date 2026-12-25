package com.android.wm.shell.compatui;

import android.util.Pair;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class CompatUIController$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CompatUIController f$0;

    public /* synthetic */ CompatUIController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        CompatUIController compatUIController = this.f$0;
        switch (i) {
            case 0:
                compatUIController.setHasShownUserAspectRatioSettingsButton(((Boolean) obj).booleanValue());
                break;
            case 1:
                compatUIController.lambda$onKeyguardVisibilityChanged$4((CompatUIWindowManagerAbstract) obj);
                break;
            case 2:
                compatUIController.onRestartButtonClicked((Pair) obj);
                break;
            case 3:
                compatUIController.onRestartDialogCallback((Pair) obj);
                break;
            case 4:
                compatUIController.onRestartDialogDismissCallback((Pair) obj);
                break;
            default:
                compatUIController.lambda$createLetterboxEduWindowManager$5((Pair) obj);
                break;
        }
    }
}
