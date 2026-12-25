package com.android.wm.shell.desktopai.api;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class CujHandlerId {
    private final String id;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PersonalContextCujHandler extends CujHandlerId {
        public static final PersonalContextCujHandler INSTANCE = new PersonalContextCujHandler();

        private PersonalContextCujHandler() {
            super("CONTEXT_ENGINE_HINT_HANDLER", null);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ShellCujHandler extends CujHandlerId {
        public static final ShellCujHandler INSTANCE = new ShellCujHandler();

        private ShellCujHandler() {
            super("SHELL_CONTEXT_HANDLER", null);
        }
    }

    private CujHandlerId(String str) {
        this.id = str;
    }

    public final String getId() {
        return this.id;
    }

    public /* synthetic */ CujHandlerId(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }
}
