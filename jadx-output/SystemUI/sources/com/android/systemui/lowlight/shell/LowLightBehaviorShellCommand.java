package com.android.systemui.lowlight.shell;

import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.lowlight.shared.model.LowLightDisplayBehavior;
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
public final class LowLightBehaviorShellCommand {
    public static final String COMMAND_ROOT = "low-light-behavior";
    public static final Companion Companion = new Companion();
    private final MutableStateFlow _forcedBehavior;
    private final CommandRegistry commandRegistry;
    public boolean enabled;
    private final Flow forcedBehavior;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class LowLightBehaviorCommand implements Command {
        private final Function1 update;

        public LowLightBehaviorCommand(Function1 function1) {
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
                    if (iHashCode != -451570441) {
                        if (iHashCode != 961445779) {
                            if (iHashCode == 1671308008 && lowerCase.equals("disable")) {
                                this.update.invoke(null);
                                return;
                            }
                        } else if (lowerCase.equals("low-light-dream")) {
                            this.update.invoke(LowLightDisplayBehavior.LOW_LIGHT_DREAM);
                            return;
                        }
                    } else if (lowerCase.equals("no-dream")) {
                        this.update.invoke(LowLightDisplayBehavior.NO_DREAM);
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
            BiometricMessageDeferral$$ExternalSyntheticOutline0.m(printWriter, "Usage: adb shell cmd statusbar low-light-behavior <cmd>", "Supported commands:", "  - low-light-dream", "    device will use low light dream");
            BiometricMessageDeferral$$ExternalSyntheticOutline0.m(printWriter, "  - no-dream", "    device will not enter dream", "  - disable", "    disables low-light behavior");
        }
    }

    public static Unit $r8$lambda$fBr5ZTa5xqbGqyZPRPB3RoYiURU(LowLightBehaviorShellCommand lowLightBehaviorShellCommand, LowLightDisplayBehavior lowLightDisplayBehavior) {
        lowLightBehaviorShellCommand._forcedBehavior.setValue(lowLightDisplayBehavior);
        return Unit.INSTANCE;
    }

    public LowLightBehaviorShellCommand(CommandRegistry commandRegistry) {
        this.commandRegistry = commandRegistry;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._forcedBehavior = MutableStateFlow;
        this.forcedBehavior = MutableStateFlow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Command setEnabled$lambda$1(LowLightBehaviorShellCommand lowLightBehaviorShellCommand) {
        LowLightBehaviorShellCommand$$ExternalSyntheticLambda1 lowLightBehaviorShellCommand$$ExternalSyntheticLambda1 = new LowLightBehaviorShellCommand$$ExternalSyntheticLambda1();
        lowLightBehaviorShellCommand$$ExternalSyntheticLambda1.f$0 = lowLightBehaviorShellCommand;
        VarHandle.storeStoreFence();
        return new LowLightBehaviorCommand(lowLightBehaviorShellCommand$$ExternalSyntheticLambda1);
    }

    public final Flow getForcedBehavior() {
        return this.forcedBehavior;
    }

    public final void setEnabled(boolean z) {
        if (this.enabled == z) {
            return;
        }
        this.enabled = z;
        CommandRegistry commandRegistry = this.commandRegistry;
        if (!z) {
            commandRegistry.unregisterCommand(COMMAND_ROOT);
            this._forcedBehavior.setValue(null);
        } else {
            LowLightBehaviorShellCommand$$ExternalSyntheticLambda0 lowLightBehaviorShellCommand$$ExternalSyntheticLambda0 = new LowLightBehaviorShellCommand$$ExternalSyntheticLambda0();
            lowLightBehaviorShellCommand$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            commandRegistry.registerCommand(COMMAND_ROOT, lowLightBehaviorShellCommand$$ExternalSyntheticLambda0);
        }
    }
}
