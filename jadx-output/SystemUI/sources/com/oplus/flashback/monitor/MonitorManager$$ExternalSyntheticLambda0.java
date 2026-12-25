package com.oplus.flashback.monitor;

import android.os.RemoteCallbackList;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.oplus.flashbackmsgsdk.MessageTag;
import java.io.PrintWriter;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MonitorManager$$ExternalSyntheticLambda0 implements BiConsumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PrintWriter f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i = this.$r8$classId;
        PrintWriter printWriter = this.f$0;
        switch (i) {
            case 0:
                printWriter.println(" tag: ".concat(MessageTag.tagToString(((Integer) obj).intValue())));
                ((RemoteCallbackList) obj2).dump(printWriter, "  ");
                break;
            default:
                ActionReceiver$$ExternalSyntheticOutline1.m(" package: ", (String) obj, printWriter);
                ((RemoteCallbackList) obj2).dump(printWriter, "  ");
                break;
        }
    }
}
