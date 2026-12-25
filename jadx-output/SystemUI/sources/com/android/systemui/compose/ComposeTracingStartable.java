package com.android.systemui.compose;

import android.util.Log;
import androidx.compose.runtime.Composer;
import com.android.systemui.CoreStartable;
import com.android.systemui.flags.SystemPropertiesHelper;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ComposeTracingStartable implements CoreStartable {
    private final CommandRegistry commandRegistry;
    private final RecompositionCauseTracing recompositionCauseTracing;
    private final SystemPropertiesHelper systemPropertiesHelper;

    public static CompositionTracingCommand $r8$lambda$dU6HNNqEkr7ewiaqqwEMnhc5r1o(ComposeTracingStartable composeTracingStartable) {
        return new CompositionTracingCommand(composeTracingStartable.recompositionCauseTracing);
    }

    public ComposeTracingStartable(CommandRegistry commandRegistry, RecompositionCauseTracing recompositionCauseTracing, SystemPropertiesHelper systemPropertiesHelper) {
        this.commandRegistry = commandRegistry;
        this.recompositionCauseTracing = recompositionCauseTracing;
        this.systemPropertiesHelper = systemPropertiesHelper;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        Log.i("ComposeTracingStartable", "Set up Compose tracing command");
        CommandRegistry commandRegistry = this.commandRegistry;
        ComposeTracingStartable$$ExternalSyntheticLambda0 composeTracingStartable$$ExternalSyntheticLambda0 = new ComposeTracingStartable$$ExternalSyntheticLambda0();
        composeTracingStartable$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry.registerCommand("composition-tracing", composeTracingStartable$$ExternalSyntheticLambda0);
        if (this.systemPropertiesHelper.getBoolean("persist.debug.enable_verbose_compose_tracing_in_sysui_on_startup", false)) {
            CompositionSlicesTracing.INSTANCE.getClass();
            Composer.Companion.setTracer(new CompositionSlicesTracing$enable$1());
            this.recompositionCauseTracing.enable();
        }
    }
}
