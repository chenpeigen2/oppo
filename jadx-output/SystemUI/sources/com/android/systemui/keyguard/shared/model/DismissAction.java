package com.android.systemui.keyguard.shared.model;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DismissAction {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class None implements DismissAction {
        public static final None INSTANCE = new None();
        private static final Function0 onDismissAction = new DismissAction$None$$ExternalSyntheticLambda0();
        private static final Runnable onCancelAction = DismissAction$None$onCancelAction$1.INSTANCE;
        private static final String message = "";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof None);
        }

        @Override // com.android.systemui.keyguard.shared.model.DismissAction
        public String getMessage() {
            return message;
        }

        @Override // com.android.systemui.keyguard.shared.model.DismissAction
        public Runnable getOnCancelAction() {
            return onCancelAction;
        }

        @Override // com.android.systemui.keyguard.shared.model.DismissAction
        public Function0 getOnDismissAction() {
            return onDismissAction;
        }

        @Override // com.android.systemui.keyguard.shared.model.DismissAction
        public boolean getRunAfterKeyguardGone() {
            return false;
        }

        @Override // com.android.systemui.keyguard.shared.model.DismissAction
        public boolean getWillAnimateOnLockscreen() {
            return false;
        }

        public final int hashCode() {
            return 1219445227;
        }

        public String toString() {
            return "None";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class RunImmediately implements DismissAction {
        private final String message;
        private final Runnable onCancelAction;
        private final Function0 onDismissAction;
        public final boolean willAnimateOnLockscreen;

        public RunImmediately(Function0 function0, Runnable runnable, String str, boolean z) {
            this.onDismissAction = function0;
            this.onCancelAction = runnable;
            this.message = str;
            this.willAnimateOnLockscreen = z;
        }

        @Override // com.android.systemui.keyguard.shared.model.DismissAction
        public String getMessage() {
            return this.message;
        }

        @Override // com.android.systemui.keyguard.shared.model.DismissAction
        public Runnable getOnCancelAction() {
            return this.onCancelAction;
        }

        @Override // com.android.systemui.keyguard.shared.model.DismissAction
        public Function0 getOnDismissAction() {
            return this.onDismissAction;
        }

        @Override // com.android.systemui.keyguard.shared.model.DismissAction
        public boolean getRunAfterKeyguardGone() {
            return false;
        }

        @Override // com.android.systemui.keyguard.shared.model.DismissAction
        public boolean getWillAnimateOnLockscreen() {
            return this.willAnimateOnLockscreen;
        }
    }

    String getMessage();

    Runnable getOnCancelAction();

    Function0 getOnDismissAction();

    boolean getRunAfterKeyguardGone();

    boolean getWillAnimateOnLockscreen();
}
