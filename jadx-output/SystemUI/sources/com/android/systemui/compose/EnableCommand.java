package com.android.systemui.compose;

import android.util.Log;
import androidx.compose.runtime.Composer;
import com.android.systemui.statusbar.commandline.Flag;
import com.android.systemui.statusbar.commandline.ParseableCommand;
import java.io.PrintWriter;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EnableCommand extends ParseableCommand {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final RecompositionCauseTracing recompositionCauseTracing;
    private final Flag verbose$delegate;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EnableCommand.class, "verbose", "getVerbose()Z", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public EnableCommand(RecompositionCauseTracing recompositionCauseTracing) {
        super("enable", null);
        this.recompositionCauseTracing = recompositionCauseTracing;
        this.verbose$delegate = ParseableCommand.flag$default(this, "verbose", null, 4);
    }

    private final boolean getVerbose() {
        return this.verbose$delegate.getValue((Object) this, $$delegatedProperties[0]).booleanValue();
    }

    @Override // com.android.systemui.statusbar.commandline.ParseableCommand
    public void execute(PrintWriter printWriter) {
        Log.i("ComposeTracingStartable", "Enabling Composition tracing");
        printWriter.println("Enabling Composition tracing");
        CompositionSlicesTracing.INSTANCE.getClass();
        Composer.Companion.setTracer(new CompositionSlicesTracing$enable$1());
        if (getVerbose()) {
            Log.i("ComposeTracingStartable", "Enabling recomposition cause tracing");
            printWriter.println("Enabling recomposition cause tracing");
            this.recompositionCauseTracing.enable();
        }
    }
}
