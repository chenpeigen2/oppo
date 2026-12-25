package kotlinx.coroutines.scheduling;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlinx.coroutines.DebugStringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TaskImpl extends Task {
    public final Runnable block;

    public TaskImpl(Runnable runnable, long j, boolean z) {
        super(j, z);
        this.block = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.block.run();
    }

    public String toString() {
        String classSimpleName = DebugStringsKt.getClassSimpleName(this.block);
        String hexAddress = DebugStringsKt.getHexAddress(this.block);
        long j = this.submissionTime;
        boolean z = this.taskContext;
        String str = TasksKt.DEFAULT_SCHEDULER_NAME;
        String str2 = z ? "Blocking" : "Non-blocking";
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Task[", classSimpleName, "@", hexAddress, ", ");
        sbM.append(j);
        sbM.append(", ");
        sbM.append(str2);
        sbM.append("]");
        return sbM.toString();
    }
}
