package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.phone.ManagedProfileController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ManagedProfileControllerImpl$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ManagedProfileController.Callback callback = (ManagedProfileController.Callback) obj;
        switch (this.$r8$classId) {
            case 0:
                callback.getClass();
                break;
            default:
                callback.onManagedProfileChanged();
                break;
        }
    }
}
