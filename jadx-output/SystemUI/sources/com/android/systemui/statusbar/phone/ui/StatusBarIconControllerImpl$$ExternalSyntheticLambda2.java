package com.android.systemui.statusbar.phone.ui;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StatusBarIconControllerImpl$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;

    public /* synthetic */ StatusBarIconControllerImpl$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        int i2 = this.f$0;
        IconManager iconManager = (IconManager) obj;
        switch (i) {
            case 0:
                String str = StatusBarIconControllerImpl.EXTERNAL_SLOT_SUFFIX;
                iconManager.onRemoveIcon(i2);
                break;
            default:
                String str2 = StatusBarIconControllerImpl.EXTERNAL_SLOT_SUFFIX;
                iconManager.onRemoveIcon(i2);
                break;
        }
    }
}
