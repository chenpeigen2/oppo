package com.android.systemui.statusbar.commandline;

import android.content.Context;
import com.android.systemui.Prefs;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PrefsCommand implements Command {
    private final Context context;

    public PrefsCommand(Context context) {
        this.context = context;
    }

    @Override // com.android.systemui.statusbar.commandline.Command
    public void execute(PrintWriter printWriter, List<String> list) {
        if (list.isEmpty()) {
            help(printWriter);
            return;
        }
        if (!Intrinsics.areEqual(list.get(0), "list-prefs")) {
            help(printWriter);
            return;
        }
        printWriter.println("Available keys:");
        Iterator it = ArrayIteratorKt.iterator(Prefs.Key.class.getDeclaredFields());
        while (it.hasNext()) {
            Field field = (Field) it.next();
            printWriter.print("  ");
            printWriter.println(field.get(Prefs.Key.class));
        }
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.statusbar.commandline.Command
    public void help(PrintWriter printWriter) {
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m(printWriter, "usage: prefs <command> [args]", "Available commands:", "  list-prefs", "  set-pref <pref name> <value>");
    }
}
