package com.android.systemui.compose;

import android.util.Log;
import androidx.compose.runtime.Composer;
import com.android.systemui.statusbar.commandline.ParseableCommand;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DisableCommand extends ParseableCommand {
    private final RecompositionCauseTracing recompositionCauseTracing;

    public DisableCommand(RecompositionCauseTracing recompositionCauseTracing) {
        super("disable", null);
        this.recompositionCauseTracing = recompositionCauseTracing;
    }

    @Override // com.android.systemui.statusbar.commandline.ParseableCommand
    public void execute(PrintWriter printWriter) {
        Log.i("ComposeTracingStartable", "Disabling Composition tracing");
        printWriter.println("Disabling Composition tracing");
        CompositionSlicesTracing.INSTANCE.getClass();
        Composer.Companion.setTracer(null);
        this.recompositionCauseTracing.disable();
    }
}
