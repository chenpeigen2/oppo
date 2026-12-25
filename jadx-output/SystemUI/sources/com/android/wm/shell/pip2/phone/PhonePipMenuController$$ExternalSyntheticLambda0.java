package com.android.wm.shell.pip2.phone;

import com.android.wm.shell.pip2.phone.PhonePipMenuController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PhonePipMenuController$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        PhonePipMenuController.Listener listener = (PhonePipMenuController.Listener) obj;
        switch (this.$r8$classId) {
            case 0:
                listener.onPipDismiss();
                break;
            case 1:
                listener.onPipShowMenu();
                break;
            default:
                listener.onPipExpand();
                break;
        }
    }
}
