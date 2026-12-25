package com.android.wm.shell.compatui.api;

import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CompatUISpec {
    private final CompatUILayout layout;
    private final CompatUILifecyclePredicates lifecycle;
    private final Function1 log;
    private final String name;

    public /* synthetic */ CompatUISpec(Function1 function1, String str, CompatUILifecyclePredicates compatUILifecyclePredicates, CompatUILayout compatUILayout, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new CompatUISpec$$ExternalSyntheticLambda0() : function1, str, compatUILifecyclePredicates, compatUILayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String str) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_COMPAT_UI, str, new Object[0]);
        return Unit.INSTANCE;
    }

    public final CompatUILayout getLayout() {
        return this.layout;
    }

    public final CompatUILifecyclePredicates getLifecycle() {
        return this.lifecycle;
    }

    public final Function1 getLog() {
        return this.log;
    }

    public final String getName() {
        return this.name;
    }

    public CompatUISpec(Function1 function1, String str, CompatUILifecyclePredicates compatUILifecyclePredicates, CompatUILayout compatUILayout) {
        this.log = function1;
        this.name = str;
        this.lifecycle = compatUILifecyclePredicates;
        this.layout = compatUILayout;
    }
}
