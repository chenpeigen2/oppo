package com.android.systemui.shutdown;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class ShutDownDependencyEx {
    private final Lazy assistManagerEx$delegate;
    private final Lazy globalActionsDialog$delegate;
    private final Lazy globalActionsDialogSubDisplay$delegate;
    private final Lazy oplusManuallyLockEx$delegate;

    public ShutDownDependencyEx() {
        final int i = 0;
        this.globalActionsDialog$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.shutdown.ShutDownDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return new GlobalActionsDialogEx();
                    case 1:
                        return new GlobalActionsDialogSubDisplayEx();
                    case 2:
                        return new AssistManagerEx();
                    default:
                        return new OplusManuallyLockEx();
                }
            }
        });
        final int i2 = 1;
        this.globalActionsDialogSubDisplay$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.shutdown.ShutDownDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return new GlobalActionsDialogEx();
                    case 1:
                        return new GlobalActionsDialogSubDisplayEx();
                    case 2:
                        return new AssistManagerEx();
                    default:
                        return new OplusManuallyLockEx();
                }
            }
        });
        final int i3 = 2;
        this.assistManagerEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.shutdown.ShutDownDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return new GlobalActionsDialogEx();
                    case 1:
                        return new GlobalActionsDialogSubDisplayEx();
                    case 2:
                        return new AssistManagerEx();
                    default:
                        return new OplusManuallyLockEx();
                }
            }
        });
        final int i4 = 3;
        this.oplusManuallyLockEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.shutdown.ShutDownDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        return new GlobalActionsDialogEx();
                    case 1:
                        return new GlobalActionsDialogSubDisplayEx();
                    case 2:
                        return new AssistManagerEx();
                    default:
                        return new OplusManuallyLockEx();
                }
            }
        });
    }

    public AssistManagerEx getAssistManagerEx() {
        return (AssistManagerEx) this.assistManagerEx$delegate.getValue();
    }

    public GlobalActionsDialogEx getGlobalActionsDialog() {
        return (GlobalActionsDialogEx) this.globalActionsDialog$delegate.getValue();
    }

    public GlobalActionsDialogSubDisplayEx getGlobalActionsDialogSubDisplay() {
        return (GlobalActionsDialogSubDisplayEx) this.globalActionsDialogSubDisplay$delegate.getValue();
    }

    public OplusManuallyLockEx getOplusManuallyLockEx() {
        return (OplusManuallyLockEx) this.oplusManuallyLockEx$delegate.getValue();
    }
}
