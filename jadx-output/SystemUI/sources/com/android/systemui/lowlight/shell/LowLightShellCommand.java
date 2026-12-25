package com.android.systemui.lowlight.shell;

import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LowLightShellCommand {
    public static final String COMMAND_ROOT = "low-light";
    public static final Companion Companion = new Companion();
    private static final String TAG = "LowLightMonitor";
    private final MutableStateFlow _forcedLowLight;
    private final CommandRegistry commandRegistry;
    public boolean enabled;
    private final Flow forcedLowLight;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class LowLightCommand implements Command {
        private final Function1 update;

        public LowLightCommand(Function1 function1) {
            this.update = function1;
        }

        @Override // com.android.systemui.statusbar.commandline.Command
        public void execute(PrintWriter printWriter, List<String> list) {
            String str = (String) CollectionsKt___CollectionsKt.getOrNull(list, 0);
            if (str != null) {
                Locale locale = Locale.ROOT;
                if (!Intrinsics.areEqual(str.toLowerCase(locale), "help")) {
                    String lowerCase = str.toLowerCase(locale);
                    int iHashCode = lowerCase.hashCode();
                    if (iHashCode != -1298848381) {
                        if (iHashCode != 94746189) {
                            if (iHashCode == 1671308008 && lowerCase.equals("disable")) {
                                this.update.invoke(Boolean.FALSE);
                                return;
                            }
                        } else if (lowerCase.equals("clear")) {
                            this.update.invoke(null);
                            return;
                        }
                    } else if (lowerCase.equals("enable")) {
                        this.update.invoke(Boolean.TRUE);
                        return;
                    }
                    printWriter.println("Invalid argument!");
                    help(printWriter);
                    return;
                }
            }
            help(printWriter);
        }

        @Override // com.android.systemui.statusbar.commandline.Command
        public void help(PrintWriter printWriter) {
            BiometricMessageDeferral$$ExternalSyntheticOutline0.m(printWriter, "Usage: adb shell cmd statusbar low-light <cmd>", "Supported commands:", "  - enable", "    forces device into low-light");
            BiometricMessageDeferral$$ExternalSyntheticOutline0.m(printWriter, "  - disable", "    forces device to not enter low-light", "  - clear", "    clears any previously forced state");
        }
    }

    public static Unit $r8$lambda$r0SZnivN5zhoAZmL7x4cuKbaSVE(LowLightShellCommand lowLightShellCommand, Boolean bool) {
        lowLightShellCommand._forcedLowLight.setValue(bool);
        return Unit.INSTANCE;
    }

    public LowLightShellCommand(CommandRegistry commandRegistry) {
        this.commandRegistry = commandRegistry;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._forcedLowLight = MutableStateFlow;
        this.forcedLowLight = MutableStateFlow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Command setEnabled$lambda$1(LowLightShellCommand lowLightShellCommand) {
        LowLightShellCommand$$ExternalSyntheticLambda1 lowLightShellCommand$$ExternalSyntheticLambda1 = new LowLightShellCommand$$ExternalSyntheticLambda1();
        lowLightShellCommand$$ExternalSyntheticLambda1.f$0 = lowLightShellCommand;
        VarHandle.storeStoreFence();
        return new LowLightCommand(lowLightShellCommand$$ExternalSyntheticLambda1);
    }

    public final Flow getForcedLowLight() {
        return this.forcedLowLight;
    }

    public final void setEnabled(boolean z) {
        if (this.enabled == z) {
            return;
        }
        this.enabled = z;
        CommandRegistry commandRegistry = this.commandRegistry;
        if (!z) {
            commandRegistry.unregisterCommand(COMMAND_ROOT);
            return;
        }
        LowLightShellCommand$$ExternalSyntheticLambda0 lowLightShellCommand$$ExternalSyntheticLambda0 = new LowLightShellCommand$$ExternalSyntheticLambda0();
        lowLightShellCommand$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry.registerCommand(COMMAND_ROOT, lowLightShellCommand$$ExternalSyntheticLambda0);
    }
}
