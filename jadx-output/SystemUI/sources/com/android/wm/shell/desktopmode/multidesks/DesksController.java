package com.android.wm.shell.desktopmode.multidesks;

import android.os.UserManager;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializer;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SpreadBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesksController implements DesktopRepositoryInitializer.DeskRootHelper {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DesksController";
    private DesktopTasksController backDependency;
    private final DesksOrganizer desksOrganizer;
    private final DesktopConfig desktopConfig;
    private final DesktopState desktopState;
    private final DisplayController displayController;
    private final ShellController shellController;
    private final ShellTaskOrganizer shellTaskOrganizer;
    private final DesktopUserRepositories userRepositories;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.multidesks.DesksController$createDeskSuspending$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18821 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public C18821(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DesksController.this.createDeskSuspending(0, 0, false, false, null, this);
        }
    }

    public DesksController(ShellController shellController, DesktopUserRepositories desktopUserRepositories, DesktopConfig desktopConfig, DesktopState desktopState, DisplayController displayController, DesksOrganizer desksOrganizer, ShellTaskOrganizer shellTaskOrganizer) {
        this.shellController = shellController;
        this.userRepositories = desktopUserRepositories;
        this.desktopConfig = desktopConfig;
        this.desktopState = desktopState;
        this.displayController = displayController;
        this.desksOrganizer = desksOrganizer;
        this.shellTaskOrganizer = shellTaskOrganizer;
    }

    public static /* synthetic */ boolean canCreateDeskInDisplay$default(DesksController desksController, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = desksController.shellController.getCurrentUserId();
        }
        if ((i3 & 4) != 0) {
            z = true;
        }
        return desksController.canCreateDeskInDisplay(i, i2, z);
    }

    public static /* synthetic */ boolean canCreateDesks$default(DesksController desksController, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = desksController.shellController.getCurrentUserId();
        }
        return desksController.canCreateDesks(i);
    }

    public static /* synthetic */ void createDesk$default(DesksController desksController, int i, int i2, boolean z, boolean z2, DesktopModeEventLogger.Companion.EnterReason enterReason, Function1 function1, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = desksController.shellController.getCurrentUserId();
        }
        int i4 = i2;
        if ((i3 & 4) != 0) {
            z = true;
        }
        boolean z3 = z;
        if ((i3 & 8) != 0) {
            z2 = false;
        }
        boolean z4 = z2;
        if ((i3 & 16) != 0) {
            enterReason = DesktopModeEventLogger.Companion.EnterReason.UNKNOWN_ENTER;
        }
        DesktopModeEventLogger.Companion.EnterReason enterReason2 = enterReason;
        if ((i3 & 32) != 0) {
            function1 = new DesksController$$ExternalSyntheticLambda0();
        }
        desksController.createDesk(i, i4, z3, z4, enterReason2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createDesk$lambda$0(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createDesk$lambda$1(DesksController desksController, int i, int i2, DesktopRepository desktopRepository, Function1 function1, boolean z, DesktopModeEventLogger.Companion.EnterReason enterReason, Integer num) {
        if (num == null) {
            desksController.logW("Failed to add desk in displayId=%d for userId=%d", Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            DesktopRepository.addDesk$default(desktopRepository, i, num.intValue(), desksController.displayController.getDisplayUniqueId(i), false, 8, null);
            function1.invoke(num);
            if (z) {
                DesktopTasksController desktopTasksController = desksController.backDependency;
                if (desktopTasksController == null) {
                    desktopTasksController = null;
                }
                DesktopTasksController.activateDesk$default(desktopTasksController, num.intValue(), i2, null, null, enterReason, 12, null);
            }
        }
        return Unit.INSTANCE;
    }

    private final void createDeskRoot(final int i, final int i2, final Function1 function1) {
        if (i == -1) {
            logW("createDesk attempt with invalid displayId: %d", Integer.valueOf(i));
            function1.invoke(null);
        } else if (!UserManager.isHeadlessSystemUserMode() || i2 != 0) {
            this.desksOrganizer.createDesk(i, i2, new DesksOrganizer.OnCreateCallback() { // from class: com.android.wm.shell.desktopmode.multidesks.DesksController.createDeskRoot.1
                @Override // com.android.wm.shell.desktopmode.multidesks.DesksOrganizer.OnCreateCallback
                public final void onCreated(int i3) {
                    DesksController.this.logD("createDesk obtained deskId=%d for displayId=%d and userId=%d", Integer.valueOf(i3), Integer.valueOf(i), Integer.valueOf(i2));
                    function1.invoke(Integer.valueOf(i3));
                }
            });
        } else {
            logW("createDesk ignoring attempt for system user", new Object[0]);
            function1.invoke(null);
        }
    }

    public static /* synthetic */ Object createDeskSuspending$default(DesksController desksController, int i, int i2, boolean z, boolean z2, DesktopModeEventLogger.Companion.EnterReason enterReason, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = desksController.shellController.getCurrentUserId();
        }
        int i4 = i2;
        if ((i3 & 4) != 0) {
            z = true;
        }
        boolean z3 = z;
        if ((i3 & 8) != 0) {
            z2 = false;
        }
        boolean z4 = z2;
        if ((i3 & 16) != 0) {
            enterReason = DesktopModeEventLogger.Companion.EnterReason.UNKNOWN_ENTER;
        }
        return desksController.createDeskSuspending(i, i4, z3, z4, enterReason, continuation);
    }

    public static /* synthetic */ Integer getActiveDeskId$default(DesksController desksController, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = desksController.shellController.getCurrentUserId();
        }
        return desksController.getActiveDeskId(i, i2);
    }

    public static /* synthetic */ boolean isAnyDeskActive$default(DesksController desksController, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = desksController.shellController.getCurrentUserId();
        }
        return desksController.isAnyDeskActive(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.d(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.v(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final void logW(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.w(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public final boolean canCreateDeskInDisplay(int i, int i2, boolean z) {
        if (this.desktopState.isDesktopModeSupportedOnDisplay(i)) {
            return !z || canCreateDesks(i2);
        }
        return false;
    }

    public final boolean canCreateDesks(int i) {
        int maxDeskLimit = this.desktopConfig.getMaxDeskLimit();
        return maxDeskLimit == 0 || this.userRepositories.getProfile(i).getNumberOfDesks() < maxDeskLimit;
    }

    public final void createDesk(int i, int i2, boolean z, boolean z2, DesktopModeEventLogger.Companion.EnterReason enterReason, Function1 function1) {
        logV("createDesk displayId=%d, userId=%d enforceDeskLimit=%b", Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z));
        if (!canCreateDeskInDisplay(i, i2, z)) {
            logW("createDesk new desk cannot be created, ignoring request", new Object[0]);
            return;
        }
        DesktopRepository profile = this.userRepositories.getProfile(i2);
        DesksController$$ExternalSyntheticLambda1 desksController$$ExternalSyntheticLambda1 = new DesksController$$ExternalSyntheticLambda1();
        desksController$$ExternalSyntheticLambda1.f$0 = this;
        desksController$$ExternalSyntheticLambda1.f$1 = i;
        desksController$$ExternalSyntheticLambda1.f$2 = i2;
        desksController$$ExternalSyntheticLambda1.f$3 = profile;
        desksController$$ExternalSyntheticLambda1.f$4 = function1;
        desksController$$ExternalSyntheticLambda1.f$5 = z2;
        desksController$$ExternalSyntheticLambda1.f$6 = enterReason;
        VarHandle.storeStoreFence();
        createDeskRoot(i, i2, desksController$$ExternalSyntheticLambda1);
    }

    public final Object createDeskRootSuspending(int i, int i2, Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        createDeskRoot(i, i2, new Function1() { // from class: com.android.wm.shell.desktopmode.multidesks.DesksController$createDeskRootSuspending$2$1
            public final void invoke(Integer num) {
                safeContinuation.resumeWith(Result.m10817constructorimpl(num));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Integer) obj);
                return Unit.INSTANCE;
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createDeskSuspending(int r19, int r20, boolean r21, boolean r22, com.android.wm.shell.desktopmode.DesktopModeEventLogger.Companion.EnterReason r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.multidesks.DesksController.createDeskSuspending(int, int, boolean, boolean, com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$EnterReason, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Integer getActiveDeskId(int i, int i2) {
        return this.userRepositories.getProfile(i2).getActiveDeskId(i);
    }

    public final boolean isAnyDeskActive(int i, int i2) {
        return this.userRepositories.getProfile(i2).isAnyDeskActive(i);
    }

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializer.DeskRootHelper
    public Object recreateDeskRoot(int i, int i2, int i3, Continuation continuation) {
        return createDeskRootSuspending(i2, i, continuation);
    }

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializer.DeskRootHelper
    public Object removeDeskRoots(List<DesktopRepositoryInitializer.DeskRootHelper.DeskRootRemovalRequest> list, Continuation continuation) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        for (DesktopRepositoryInitializer.DeskRootHelper.DeskRootRemovalRequest deskRootRemovalRequest : list) {
            this.desksOrganizer.removeDesk(windowContainerTransaction, deskRootRemovalRequest.getDeskId(), deskRootRemovalRequest.getUserId());
        }
        if (!windowContainerTransaction.isEmpty()) {
            ProtoLog.d(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesksController: removeDeskRoots: applying removal of %s", new Object[]{list});
            this.shellTaskOrganizer.applyTransaction(windowContainerTransaction);
        }
        return Unit.INSTANCE;
    }

    public final void setBackDependency(DesktopTasksController desktopTasksController) {
        this.backDependency = desktopTasksController;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final Integer getActiveDeskId(int i) {
        return getActiveDeskId$default(this, i, 0, 2, null);
    }

    public final boolean isAnyDeskActive(int i) {
        return isAnyDeskActive$default(this, i, 0, 2, null);
    }
}
