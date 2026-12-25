package com.android.systemui.shade;

import com.android.systemui.CoreStartable;
import com.android.systemui.display.data.repository.DisplayRepository;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepository;
import com.android.systemui.shade.display.ShadeDisplayPolicy;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.util.settings.GlobalSettings;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShadePrimaryDisplayCommand implements Command, CoreStartable {
    private final CommandRegistry commandRegistry;
    private final ShadeDisplayPolicy defaultPolicy;
    private final DisplayRepository displaysRepository;
    private final GlobalSettings globalSettings;
    private final Set<ShadeDisplayPolicy> policies;
    private final ShadeDisplaysRepository positionRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class CommandHandler {
        private final List<String> args;
        private final PrintWriter pw;

        public CommandHandler(PrintWriter printWriter, List<String> list) {
            this.pw = printWriter;
            this.args = list;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x00b2, code lost:
        
            if (r0.equals("list") == false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00bc, code lost:
        
            if (r0.equals("status") == false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00bf, code lost:
        
            r0 = (java.util.Set) r1.displaysRepository.getDisplays().getValue();
            r1 = ((java.lang.Number) r1.positionRepository.getDisplayId().getValue()).intValue();
            r8.pw.println("Available displays: ");
            r0 = r0.iterator();
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00f0, code lost:
        
            if (r0.hasNext() == false) goto L65;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00f2, code lost:
        
            r2 = (android.view.Display) r0.next();
            r8.pw.print(" - " + r2.getDisplayId());
            r3 = r8.pw;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0113, code lost:
        
            if (r2.getDisplayId() != r1) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0115, code lost:
        
            r2 = " (Shade window is here)";
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0118, code lost:
        
            r2 = "";
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0119, code lost:
        
            r3.println(r2);
         */
        /* JADX WARN: Removed duplicated region for block: B:46:0x0130  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x013a  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0144  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void execute() {
            /*
                Method dump skipped, instructions count: 406
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ShadePrimaryDisplayCommand.CommandHandler.execute():void");
        }
    }

    public ShadePrimaryDisplayCommand(GlobalSettings globalSettings, CommandRegistry commandRegistry, DisplayRepository displayRepository, ShadeDisplaysRepository shadeDisplaysRepository, Set<ShadeDisplayPolicy> set, ShadeDisplayPolicy shadeDisplayPolicy) {
        this.globalSettings = globalSettings;
        this.commandRegistry = commandRegistry;
        this.displaysRepository = displayRepository;
        this.positionRepository = shadeDisplaysRepository;
        this.policies = set;
        this.defaultPolicy = shadeDisplayPolicy;
    }

    @Override // com.android.systemui.statusbar.commandline.Command
    public void execute(PrintWriter printWriter, List<String> list) {
        new CommandHandler(printWriter, list).execute();
    }

    @Override // com.android.systemui.statusbar.commandline.Command
    public void help(PrintWriter printWriter) {
        printWriter.println("shade_display_override <policyName> ");
        printWriter.println("Set the display which is holding the shade, or the policy that defines it.");
        printWriter.println();
        printWriter.println("shade_display_override display_id) ");
        printWriter.println("Print the ID of the display which is holding the shade");
        printWriter.println();
        printWriter.println("shade_display_override policies");
        printWriter.println("List available policies");
        printWriter.println();
        printWriter.println("shade_display_override reset ");
        printWriter.println("Reset the display which is holding the shade.");
        printWriter.println();
        printWriter.println("shade_display_override (list|status) ");
        printWriter.println("List available displays and which has the shade");
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CommandRegistry commandRegistry = this.commandRegistry;
        ShadePrimaryDisplayCommand$$ExternalSyntheticLambda0 shadePrimaryDisplayCommand$$ExternalSyntheticLambda0 = new ShadePrimaryDisplayCommand$$ExternalSyntheticLambda0();
        shadePrimaryDisplayCommand$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry.registerCommand("shade_display_override", shadePrimaryDisplayCommand$$ExternalSyntheticLambda0);
    }
}
