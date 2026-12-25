package com.android.systemui.statusbar.notification.collection;

import android.util.IndentingPrintWriter;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.statusbar.notification.collection.coordinator.BubbleCoordinator;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.Pluggable;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifDismissInterceptor;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender;
import com.android.systemui.util.DumpUtilsKt;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PipelineDumper {
    private final IndentingPrintWriter ipw;

    public PipelineDumper(PrintWriter printWriter) {
        this.ipw = DumpUtilsKt.asIndenting(printWriter);
    }

    public final void dump(Object obj) {
        if (obj == null || (obj instanceof String) || (obj instanceof Integer)) {
            this.ipw.println(obj);
            return;
        }
        if (obj instanceof Collection) {
            Collection collection = (Collection) obj;
            this.ipw.println(collection.size());
            this.ipw.increaseIndent();
            try {
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    dump(it.next());
                }
                return;
            } finally {
            }
        }
        IndentingPrintWriter indentingPrintWriter = this.ipw;
        String name = obj instanceof NotifLifetimeExtender ? ((NotifLifetimeExtender) obj).getName() : obj instanceof NotifDismissInterceptor ? ((BubbleCoordinator.AnonymousClass2) ((NotifDismissInterceptor) obj)).getName() : obj instanceof Pluggable ? ((Pluggable) obj).getName() : null;
        indentingPrintWriter.println(name != null ? CarZone$$ExternalSyntheticOutline0.m("\"", name, "\" (", PipelineDumperKt.getBareClassName(obj), ")") : PipelineDumperKt.getBareClassName(obj));
        PipelineDumpable pipelineDumpable = obj instanceof PipelineDumpable ? (PipelineDumpable) obj : null;
        if (pipelineDumpable != null) {
            this.ipw.increaseIndent();
            try {
                pipelineDumpable.dumpPipeline(this);
            } finally {
            }
        }
    }

    public final void println(Object obj) {
        this.ipw.println(obj);
    }

    public final void dump(String str, Object obj) {
        this.ipw.print(str + IssueRecordingState.TAG_TITLE_DELIMITER);
        dump(obj);
    }
}
