package com.android.wm.shell.pip;

import android.app.RemoteAction;
import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.pip.PipTaskOrganizer;
import java.util.StringJoiner;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipTaskOrganizer$$ExternalSyntheticLambda5 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ PipTaskOrganizer$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                PipTaskOrganizer.lambda$logRemoteActions$6((StringJoiner) obj2, (RemoteAction) obj);
                break;
            default:
                ((PipTaskOrganizer.AnonymousClass1) obj2).onHighPerfSessionTimeout((PipPerfHintController.PipHighPerfSession) obj);
                break;
        }
    }
}
