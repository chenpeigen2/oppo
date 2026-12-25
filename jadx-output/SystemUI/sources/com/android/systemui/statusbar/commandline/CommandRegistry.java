package com.android.systemui.statusbar.commandline;

import android.content.Context;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommandRegistry {
    private final Map<String, CommandWrapper> commandMap = new LinkedHashMap();
    private final Context context;
    public boolean initialized;
    private final Executor mainExecutor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.commandline.CommandRegistry$onShellCommand$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ FutureTask $task;

        @Override // java.lang.Runnable
        public final void run() {
            this.$task.run();
        }
    }

    /* renamed from: $r8$lambda$WDm-IFP4XzZNuNZ3s-7JZzqONIg, reason: not valid java name */
    public static PrefsCommand m6736$r8$lambda$WDmIFP4XzZNuNZ3s7JZzqONIg(CommandRegistry commandRegistry) {
        return new PrefsCommand(commandRegistry.context);
    }

    public CommandRegistry(Context context, Executor executor) {
        this.context = context;
        this.mainExecutor = executor;
    }

    public final Context getContext() {
        return this.context;
    }

    public final Executor getMainExecutor() {
        return this.mainExecutor;
    }

    public final void help(PrintWriter printWriter) {
        printWriter.println("Usage: adb shell cmd statusbar <command>");
        printWriter.println("  known commands:");
        Iterator<String> it = this.commandMap.keySet().iterator();
        while (it.hasNext()) {
            ActionReceiver$$ExternalSyntheticOutline1.m("   ", it.next(), printWriter);
        }
    }

    public final void onShellCommand(PrintWriter printWriter, String[] strArr) throws ExecutionException, InterruptedException {
        if (!this.initialized) {
            this.initialized = true;
            CommandRegistry$$ExternalSyntheticLambda0 commandRegistry$$ExternalSyntheticLambda0 = new CommandRegistry$$ExternalSyntheticLambda0();
            commandRegistry$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            registerCommand("prefs", commandRegistry$$ExternalSyntheticLambda0);
        }
        if (strArr.length == 0) {
            help(printWriter);
            return;
        }
        CommandWrapper commandWrapper = this.commandMap.get(strArr[0]);
        if (commandWrapper == null) {
            help(printWriter);
            return;
        }
        Command command = (Command) commandWrapper.getCommandFactory().invoke();
        CommandRegistry$onShellCommand$task$1 commandRegistry$onShellCommand$task$1 = new CommandRegistry$onShellCommand$task$1();
        commandRegistry$onShellCommand$task$1.$command = command;
        commandRegistry$onShellCommand$task$1.$pw = printWriter;
        commandRegistry$onShellCommand$task$1.$args = strArr;
        VarHandle.storeStoreFence();
        FutureTask futureTask = new FutureTask(commandRegistry$onShellCommand$task$1);
        Executor executor = commandWrapper.getExecutor();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$task = futureTask;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
        futureTask.get();
    }

    public final synchronized void registerCommand(String str, Function0 function0, Executor executor) {
        if (this.commandMap.get(str) != null) {
            throw new IllegalStateException("A command is already registered for (" + str + ")");
        }
        this.commandMap.put(str, new CommandWrapper(function0, executor));
    }

    public final synchronized void unregisterCommand(String str) {
        this.commandMap.remove(str);
    }

    public final synchronized void registerCommand(String str, Function0 function0) {
        registerCommand(str, function0, this.mainExecutor);
    }
}
