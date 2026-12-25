package com.android.systemui.compose;

import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.commandline.OptionalSubCommand;
import com.android.systemui.statusbar.commandline.ParseableCommand;
import java.io.PrintWriter;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CompositionTracingCommand extends ParseableCommand {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(CompositionTracingCommand.class, "enable", "getEnable()Lcom/android/systemui/compose/EnableCommand;", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, CompositionTracingCommand.class, "disable", "getDisable()Lcom/android/systemui/compose/DisableCommand;", 0)};
    private final OptionalSubCommand disable$delegate;
    private final OptionalSubCommand enable$delegate;

    public CompositionTracingCommand(RecompositionCauseTracing recompositionCauseTracing) {
        super("composition-tracing", null);
        this.enable$delegate = subCommand(new EnableCommand(recompositionCauseTracing));
        this.disable$delegate = subCommand(new DisableCommand(recompositionCauseTracing));
    }

    @Override // com.android.systemui.statusbar.commandline.ParseableCommand
    public void execute(PrintWriter printWriter) {
        if (!((getEnable() != null) ^ (getDisable() != null))) {
            help(printWriter);
            return;
        }
        EnableCommand enable = getEnable();
        if (enable != null) {
            enable.execute(printWriter);
        }
        DisableCommand disable = getDisable();
        if (disable != null) {
            disable.execute(printWriter);
        }
    }

    public final DisableCommand getDisable() {
        return (DisableCommand) this.disable$delegate.getValue((Object) this, $$delegatedProperties[1]);
    }

    public final EnableCommand getEnable() {
        return (EnableCommand) this.enable$delegate.getValue((Object) this, $$delegatedProperties[0]);
    }
}
