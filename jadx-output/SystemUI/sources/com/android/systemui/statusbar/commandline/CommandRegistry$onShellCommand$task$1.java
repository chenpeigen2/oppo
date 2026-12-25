package com.android.systemui.statusbar.commandline;

import java.io.PrintWriter;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommandRegistry$onShellCommand$task$1 implements Callable {
    public /* synthetic */ String[] $args;
    public /* synthetic */ Command $command;
    public /* synthetic */ PrintWriter $pw;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        this.$command.execute(this.$pw, ArraysKt___ArraysKt.drop(this.$args, 1));
        return Unit.INSTANCE;
    }
}
