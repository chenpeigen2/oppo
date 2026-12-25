package com.android.systemui.actioncorner.domain.interactor;

import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import android.view.IWindowManager;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.actioncorner.data.model.ActionCornerRegion;
import com.android.systemui.actioncorner.data.model.ActionCornerState;
import com.android.systemui.actioncorner.data.model.ActionType;
import com.android.systemui.actioncorner.data.repository.ActionCornerRepository;
import com.android.systemui.actioncorner.data.repository.ActionCornerSettingRepository;
import com.android.systemui.inputdevice.data.repository.PointerDeviceRepository;
import com.android.systemui.keyguard.domain.interactor.WindowManagerLockscreenVisibilityInteractor;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.notetask.NoteTaskController;
import com.android.systemui.notetask.NoteTaskEntryPoint;
import com.android.systemui.shared.recents.ILauncherProxy;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.policy.data.repository.UserSetupRepository;
import com.android.wm.shell.desktopmode.api.DesktopMode;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ActionCornerInteractor extends ExclusiveActivatable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ActionCornerInteractor";
    private final ActionCornerSettingRepository actionCornerSettingRepository;
    private final CommandQueue commandQueue;
    private final Optional<DesktopMode> desktopMode;
    private final LauncherProxyService launcherProxyService;
    private final WindowManagerLockscreenVisibilityInteractor lockscreenVisibilityInteractor;
    private final NoteTaskController noteTaskController;
    private final PointerDeviceRepository pointerDeviceRepository;
    private final ActionCornerRepository repository;
    private final UserSetupRepository userSetupRepository;
    private final IWindowManager windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.actioncorner.domain.interactor.ActionCornerInteractor$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function4 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(4, (Continuation) obj4);
            anonymousClass2.Z$0 = zBooleanValue;
            anonymousClass2.Z$1 = zBooleanValue2;
            anonymousClass2.Z$2 = zBooleanValue3;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && z2 && z3);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.actioncorner.domain.interactor.ActionCornerInteractor$onActivated$5, reason: invalid class name */
    public final class AnonymousClass5 implements FlowCollector {
        public /* synthetic */ ActionCornerInteractor this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            ActionCornerState.ActiveActionCorner activeActionCorner = (ActionCornerState.ActiveActionCorner) obj;
            ActionCornerInteractor actionCornerInteractor = this.this$0;
            switch (ActionCornerInteractor.access$getAction(actionCornerInteractor, activeActionCorner.getRegion()).ordinal()) {
                case 0:
                    break;
                case 1:
                    LauncherProxyService launcherProxyService = actionCornerInteractor.launcherProxyService;
                    int displayId = activeActionCorner.getDisplayId();
                    launcherProxyService.getClass();
                    try {
                        ILauncherProxy iLauncherProxy = launcherProxyService.mLauncherProxy;
                        if (iLauncherProxy != null) {
                            iLauncherProxy.onActionCornerActivated(0, displayId);
                            break;
                        }
                    } catch (RemoteException e) {
                        Log.e("LauncherProxyService", "Failed to call onActionCornerActivated()", e);
                        break;
                    }
                    break;
                case 2:
                    LauncherProxyService launcherProxyService2 = actionCornerInteractor.launcherProxyService;
                    int displayId2 = activeActionCorner.getDisplayId();
                    launcherProxyService2.getClass();
                    try {
                        ILauncherProxy iLauncherProxy2 = launcherProxyService2.mLauncherProxy;
                        if (iLauncherProxy2 != null) {
                            iLauncherProxy2.onActionCornerActivated(1, displayId2);
                            break;
                        }
                    } catch (RemoteException e2) {
                        Log.e("LauncherProxyService", "Failed to call onActionCornerActivated()", e2);
                        break;
                    }
                    break;
                case 3:
                    actionCornerInteractor.commandQueue.toggleNotificationsPanel();
                    break;
                case 4:
                    actionCornerInteractor.commandQueue.toggleQuickSettingsPanel();
                    break;
                case 5:
                    actionCornerInteractor.windowManager.lockNow((Bundle) null);
                    break;
                case 6:
                    actionCornerInteractor.noteTaskController.showNoteTask(NoteTaskEntryPoint.ACTION_CORNER);
                    break;
                case 7:
                    if (!actionCornerInteractor.desktopMode.isPresent()) {
                        Boxing.boxInt(Log.w(ActionCornerInteractor.TAG, "TOGGLE_DESKTOP_HOME_SCREEN_PEEK, desktopMode expected to be present, but is not."));
                        break;
                    } else {
                        ((DesktopMode) actionCornerInteractor.desktopMode.get()).togglePeek(activeActionCorner.getDisplayId());
                        break;
                    }
                default:
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
            }
            return Unit.INSTANCE;
        }
    }

    public ActionCornerInteractor(ActionCornerRepository actionCornerRepository, LauncherProxyService launcherProxyService, ActionCornerSettingRepository actionCornerSettingRepository, PointerDeviceRepository pointerDeviceRepository, WindowManagerLockscreenVisibilityInteractor windowManagerLockscreenVisibilityInteractor, UserSetupRepository userSetupRepository, CommandQueue commandQueue, IWindowManager iWindowManager, NoteTaskController noteTaskController, Optional<DesktopMode> optional) {
        this.repository = actionCornerRepository;
        this.launcherProxyService = launcherProxyService;
        this.actionCornerSettingRepository = actionCornerSettingRepository;
        this.pointerDeviceRepository = pointerDeviceRepository;
        this.lockscreenVisibilityInteractor = windowManagerLockscreenVisibilityInteractor;
        this.userSetupRepository = userSetupRepository;
        this.commandQueue = commandQueue;
        this.windowManager = iWindowManager;
        this.noteTaskController = noteTaskController;
        this.desktopMode = optional;
    }

    public static final ActionType access$getAction(ActionCornerInteractor actionCornerInteractor, ActionCornerRegion actionCornerRegion) {
        int iOrdinal = actionCornerRegion.ordinal();
        if (iOrdinal == 0) {
            return (ActionType) actionCornerInteractor.actionCornerSettingRepository.getTopLeftCornerAction().getValue();
        }
        if (iOrdinal == 1) {
            return (ActionType) actionCornerInteractor.actionCornerSettingRepository.getTopRightCornerAction().getValue();
        }
        if (iOrdinal == 2) {
            return (ActionType) actionCornerInteractor.actionCornerSettingRepository.getBottomLeftCornerAction().getValue();
        }
        if (iOrdinal == 3) {
            return (ActionType) actionCornerInteractor.actionCornerSettingRepository.getBottomRightCornerAction().getValue();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onActivated(Continuation continuation) {
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.transformLatest(FlowKt.transformLatest(FlowKt.distinctUntilChanged(FlowKt.combine(this.pointerDeviceRepository.isAnyPointerDeviceConnected(), this.actionCornerSettingRepository.isAnyActionConfigured(), this.userSetupRepository.isUserSetUp(), new AnonymousClass2(4, null))), new ActionCornerInteractor$onActivated$$inlined$flatMapLatest$1(null, this)), new ActionCornerInteractor$onActivated$$inlined$flatMapLatest$2(null, this)));
        ActionCornerInteractor$onActivated$lambda$1$$inlined$map$1 actionCornerInteractor$onActivated$lambda$1$$inlined$map$1 = new ActionCornerInteractor$onActivated$lambda$1$$inlined$map$1(1);
        actionCornerInteractor$onActivated$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        Object objCollect = actionCornerInteractor$onActivated$lambda$1$$inlined$map$1.collect(anonymousClass5, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
