package com.android.systemui.keyguard.ui.view.layout;

import android.text.TextUtils;
import com.android.systemui.CoreStartable;
import com.android.systemui.keyguard.data.repository.KeyguardBlueprintRepository;
import com.android.systemui.keyguard.domain.interactor.KeyguardBlueprintInteractor;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardBlueprintCommandListener implements CoreStartable {
    public static final String COMMAND = "blueprint";
    public static final Companion Companion = new Companion();
    private final CommandRegistry commandRegistry;
    private final KeyguardBlueprintInteractor keyguardBlueprintInteractor;
    private final KeyguardBlueprintRepository keyguardBlueprintRepository;
    private final KeyguardLayoutManagerCommand layoutCommand;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class KeyguardLayoutManagerCommand implements Command {
        public /* synthetic */ KeyguardBlueprintCommandListener this$0;

        @Override // com.android.systemui.statusbar.commandline.Command
        public void execute(PrintWriter printWriter, List<String> list) {
            String str = (String) CollectionsKt___CollectionsKt.getOrNull(list, 0);
            if (str == null || Intrinsics.areEqual(str.toLowerCase(Locale.ROOT), "help")) {
                help(printWriter);
                return;
            }
            if (TextUtils.isDigitsOnly(str)) {
                printWriter.println("Invalid argument! Use string ids.");
            } else if (this.this$0.keyguardBlueprintInteractor.transitionOrRefreshBlueprint(str)) {
                printWriter.println("Transition succeeded!");
            } else {
                printWriter.println("Invalid argument! To see available blueprint ids, run:");
                printWriter.println("$ adb shell cmd statusbar blueprint help");
            }
        }

        @Override // com.android.systemui.statusbar.commandline.Command
        public void help(PrintWriter printWriter) {
            printWriter.println("Usage: $ adb shell cmd statusbar blueprint <blueprintId>");
            printWriter.println("Existing Blueprint Ids: ");
            this.this$0.keyguardBlueprintRepository.printBlueprints(printWriter);
        }
    }

    public KeyguardBlueprintCommandListener(CommandRegistry commandRegistry, KeyguardBlueprintRepository keyguardBlueprintRepository, KeyguardBlueprintInteractor keyguardBlueprintInteractor) {
        this.commandRegistry = commandRegistry;
        this.keyguardBlueprintRepository = keyguardBlueprintRepository;
        this.keyguardBlueprintInteractor = keyguardBlueprintInteractor;
        KeyguardLayoutManagerCommand keyguardLayoutManagerCommand = new KeyguardLayoutManagerCommand();
        keyguardLayoutManagerCommand.this$0 = this;
        VarHandle.storeStoreFence();
        this.layoutCommand = keyguardLayoutManagerCommand;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CommandRegistry commandRegistry = this.commandRegistry;
        KeyguardBlueprintCommandListener$$ExternalSyntheticLambda0 keyguardBlueprintCommandListener$$ExternalSyntheticLambda0 = new KeyguardBlueprintCommandListener$$ExternalSyntheticLambda0();
        keyguardBlueprintCommandListener$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry.registerCommand(COMMAND, keyguardBlueprintCommandListener$$ExternalSyntheticLambda0);
    }
}
