package com.android.systemui.statusbar.notification.collection.provider;

import android.os.Build;
import android.util.IndentingPrintWriter;
import android.util.Log;
import com.android.systemui.Dumpable;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.util.Assert;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.ListenerSet;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DebugModeFilterProvider implements Dumpable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "DebugModeFilterProvider";
    private final CommandRegistry commandRegistry;
    private List<String> allowedPackages = CollectionsKt__CollectionsKt.emptyList();
    private final ListenerSet listeners = new ListenerSet();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class NotifFilterCommand implements Command {
        public /* synthetic */ DebugModeFilterProvider this$0;

        @Override // com.android.systemui.statusbar.commandline.Command
        public void execute(PrintWriter printWriter, List<String> list) {
            DebugModeFilterProvider debugModeFilterProvider = this.this$0;
            String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
            if (Intrinsics.areEqual(str, "reset")) {
                if (list.size() > 1) {
                    invalidCommand(printWriter, "Unexpected arguments for 'reset' command");
                    return;
                }
                debugModeFilterProvider.allowedPackages = CollectionsKt__CollectionsKt.emptyList();
            } else {
                if (!Intrinsics.areEqual(str, "allowed-pkgs")) {
                    if (str == null) {
                        invalidCommand(printWriter, "Missing command");
                        return;
                    }
                    invalidCommand(printWriter, "Unknown command: " + CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list));
                    return;
                }
                debugModeFilterProvider.allowedPackages = CollectionsKt___CollectionsKt.drop(list, 1);
            }
            Log.d(DebugModeFilterProvider.TAG, "Updated allowedPackages: " + debugModeFilterProvider.allowedPackages);
            if (debugModeFilterProvider.allowedPackages.isEmpty()) {
                printWriter.print("Resetting allowedPackages ... ");
            } else {
                printWriter.print("Updating allowedPackages: " + debugModeFilterProvider.allowedPackages + " ... ");
            }
            Iterator<E> it = debugModeFilterProvider.listeners.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            printWriter.println("DONE");
        }

        @Override // com.android.systemui.statusbar.commandline.Command
        public void help(PrintWriter printWriter) {
            BiometricMessageDeferral$$ExternalSyntheticOutline0.m(printWriter, "Usage: adb shell cmd statusbar notif-filter <command>", "Available commands:", "  reset", "     Restore the default system behavior.");
            printWriter.println("  allowed-pkgs <package> ...");
            printWriter.println("     Hide all notification except from packages listed here.");
            printWriter.println("     Providing no packages is treated as a reset.");
        }

        public final void invalidCommand(PrintWriter printWriter, String str) {
            printWriter.println("Error: ".concat(str));
            printWriter.println();
            help(printWriter);
        }
    }

    public DebugModeFilterProvider(CommandRegistry commandRegistry, DumpManager dumpManager) {
        this.commandRegistry = commandRegistry;
        dumpManager.registerDumpable(this);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        DumpUtilsKt.println(indentingPrintWriterAsIndenting, "initialized", Boolean.valueOf(!this.listeners.isEmpty()));
        List<String> list = this.allowedPackages;
        indentingPrintWriterAsIndenting.append("allowedPackages").append((CharSequence) IssueRecordingState.TAG_TITLE_DELIMITER).println(list.size());
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                indentingPrintWriterAsIndenting.println(it.next());
            }
        } finally {
            indentingPrintWriterAsIndenting.decreaseIndent();
        }
    }

    public final void registerInvalidationListener(Runnable runnable) {
        Assert.isMainThread();
        if (Build.isDebuggable()) {
            boolean zIsEmpty = this.listeners.isEmpty();
            this.listeners.addIfAbsent(runnable);
            if (zIsEmpty) {
                CommandRegistry commandRegistry = this.commandRegistry;
                DebugModeFilterProvider$$ExternalSyntheticLambda0 debugModeFilterProvider$$ExternalSyntheticLambda0 = new DebugModeFilterProvider$$ExternalSyntheticLambda0();
                debugModeFilterProvider$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                commandRegistry.registerCommand("notif-filter", debugModeFilterProvider$$ExternalSyntheticLambda0);
                Log.d(TAG, "Registered notif-filter command");
            }
        }
    }

    public final boolean shouldFilterOut(NotificationEntry notificationEntry) {
        if (this.allowedPackages.isEmpty()) {
            return false;
        }
        return !this.allowedPackages.contains(notificationEntry.getSbn().getPackageName());
    }
}
