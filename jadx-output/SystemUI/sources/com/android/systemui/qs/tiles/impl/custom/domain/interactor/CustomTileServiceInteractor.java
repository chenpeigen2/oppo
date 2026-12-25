package com.android.systemui.qs.tiles.impl.custom.domain.interactor;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.UserHandle;
import android.service.quicksettings.IQSTileService;
import android.service.quicksettings.Tile;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.external.CustomTileInterface;
import com.android.systemui.qs.external.TileServiceManager;
import com.android.systemui.qs.external.TileServices;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger;
import com.android.systemui.user.data.repository.UserRepository;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CustomTileServiceInteractor {
    private final ActivityStarter activityStarter;
    private UserHandle currentUser;
    private final CustomTileInteractor customTileInteractor;
    private Job destructionJob;
    private final QSTileLogger qsTileLogger;
    private final ReceivingInterface tileReceivingInterface = new ReceivingInterface();
    private final CoroutineScope tileScope;
    private TileServiceManager tileServiceManager;
    private final TileServices tileServices;
    private final TileSpec.CustomTileSpec tileSpec;
    private final Lazy userActionInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ReceivingInterface implements CustomTileInterface {
        private final ComponentName component;
        private final MutableStateFlow mutableCallingAppIds = StateFlowKt.MutableStateFlow(-1);
        private final MutableSharedFlow mutableRefreshEvents = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);

        public ReceivingInterface() {
            this.component = CustomTileServiceInteractor.this.tileSpec.getComponentName();
        }

        @Override // com.android.systemui.qs.external.CustomTileInterface
        public ComponentName getComponent() {
            return this.component;
        }

        public final MutableStateFlow getMutableCallingAppIds() {
            return this.mutableCallingAppIds;
        }

        public final MutableSharedFlow getMutableRefreshEvents() {
            return this.mutableRefreshEvents;
        }

        @Override // com.android.systemui.qs.external.CustomTileInterface
        public Tile getQsTile() {
            CustomTileServiceInteractor customTileServiceInteractor = CustomTileServiceInteractor.this;
            return customTileServiceInteractor.customTileInteractor.getTile(customTileServiceInteractor.currentUser);
        }

        @Override // com.android.systemui.qs.external.CustomTileInterface
        public String getTileSpec() {
            return CustomTileServiceInteractor.this.tileSpec.getSpec();
        }

        @Override // com.android.systemui.qs.external.CustomTileInterface
        public int getUser() {
            return CustomTileServiceInteractor.this.currentUser.getIdentifier();
        }

        @Override // com.android.systemui.qs.external.CustomTileInterface
        public final void onDialogHidden() {
            CustomTileUserActionInteractor customTileUserActionInteractor = (CustomTileUserActionInteractor) CustomTileServiceInteractor.this.userActionInteractor.get();
            customTileUserActionInteractor.setShowingDialog(false);
            customTileUserActionInteractor.revokeToken(true);
        }

        @Override // com.android.systemui.qs.external.CustomTileInterface
        public final void onDialogShown() {
            ((CustomTileUserActionInteractor) CustomTileServiceInteractor.this.userActionInteractor.get()).setShowingDialog(true);
        }

        @Override // com.android.systemui.qs.external.CustomTileInterface
        public final void refreshState() {
            CoroutineTracingKt.launchTraced$default(CustomTileServiceInteractor.this.tileScope, null, null, null, new CustomTileServiceInteractor$ReceivingInterface$refreshState$1(this, null), 7);
        }

        @Override // com.android.systemui.qs.external.CustomTileInterface
        public void startActivityAndCollapse(PendingIntent pendingIntent) {
            ((CustomTileUserActionInteractor) CustomTileServiceInteractor.this.userActionInteractor.get()).startActivityAndCollapse(pendingIntent);
        }

        @Override // com.android.systemui.qs.external.CustomTileInterface
        public final void startUnlockAndRun() {
            CustomTileServiceInteractor customTileServiceInteractor = CustomTileServiceInteractor.this;
            ActivityStarter activityStarter = customTileServiceInteractor.activityStarter;
            CustomTileServiceInteractor$ReceivingInterface$startUnlockAndRun$1 customTileServiceInteractor$ReceivingInterface$startUnlockAndRun$1 = new CustomTileServiceInteractor$ReceivingInterface$startUnlockAndRun$1();
            customTileServiceInteractor$ReceivingInterface$startUnlockAndRun$1.this$0 = customTileServiceInteractor;
            VarHandle.storeStoreFence();
            activityStarter.postQSRunnableDismissingKeyguard(customTileServiceInteractor$ReceivingInterface$startUnlockAndRun$1);
        }

        @Override // com.android.systemui.qs.external.CustomTileInterface
        public void updateTileState(Tile tile, int i) {
            CustomTileServiceInteractor.this.customTileInteractor.updateTile(tile);
            ((StateFlowImpl) this.mutableCallingAppIds).setValue(Integer.valueOf(i));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileServiceInteractor$bindOnClick$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CustomTileServiceInteractor.this.bindOnClick(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileServiceInteractor$bindOnStart$1, reason: invalid class name and case insensitive filesystem */
    final class C15201 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C15201(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CustomTileServiceInteractor.this.bindOnStart(this);
        }
    }

    public CustomTileServiceInteractor(TileSpec.CustomTileSpec customTileSpec, ActivityStarter activityStarter, Lazy lazy, CustomTileInteractor customTileInteractor, UserRepository userRepository, QSTileLogger qSTileLogger, TileServices tileServices, CoroutineScope coroutineScope) {
        this.tileSpec = customTileSpec;
        this.activityStarter = activityStarter;
        this.userActionInteractor = lazy;
        this.customTileInteractor = customTileInteractor;
        this.qsTileLogger = qSTileLogger;
        this.tileServices = tileServices;
        this.tileScope = coroutineScope;
        this.currentUser = userRepository.getSelectedUserInfo().getUserHandle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IQSTileService getTileServiceInterface() {
        return getTileServiceManager().getTileService();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TileServiceManager getTileServiceManager() {
        TileServiceManager tileWrapper;
        synchronized (this.tileServices) {
            this.qsTileLogger.logInfo(this.tileSpec, "getTileServiceManager called");
            tileWrapper = this.tileServiceManager;
            if (tileWrapper == null) {
                tileWrapper = this.tileServices.getTileWrapper(this.tileReceivingInterface);
                this.destructionJob = CoroutineTracingKt.launchTraced$default(this.tileScope, null, null, null, new CustomTileServiceInteractor$createDestructionJob$1(this, null), 7);
                this.tileServiceManager = tileWrapper;
            }
        }
        return tileWrapper;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object bindOnClick(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileServiceInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileServiceInteractor$bindOnClick$1 r0 = (com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileServiceInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileServiceInteractor$bindOnClick$1 r0 = new com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileServiceInteractor$bindOnClick$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2f
            java.lang.Object r0 = r0.L$0
            com.android.systemui.qs.external.TileServiceManager r0 = (com.android.systemui.qs.external.TileServiceManager) r0
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: android.os.RemoteException -> L2d
            goto L50
        L2d:
            r7 = move-exception
            goto L63
        L2f:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L36:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.qs.external.TileServiceManager r7 = r6.getTileServiceManager()     // Catch: android.os.RemoteException -> L2d
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileInteractor r2 = r6.customTileInteractor     // Catch: android.os.RemoteException -> L2d
            r0.L$0 = r7     // Catch: android.os.RemoteException -> L2d
            r4 = 0
            r0.I$0 = r4     // Catch: android.os.RemoteException -> L2d
            r0.label = r3     // Catch: android.os.RemoteException -> L2d
            java.lang.Object r0 = r2.isTileActive(r0)     // Catch: android.os.RemoteException -> L2d
            if (r0 != r1) goto L4d
            return r1
        L4d:
            r5 = r0
            r0 = r7
            r7 = r5
        L50:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: android.os.RemoteException -> L2d
            boolean r7 = r7.booleanValue()     // Catch: android.os.RemoteException -> L2d
            if (r7 == 0) goto L6c
            r0.setBindRequested(r3)     // Catch: android.os.RemoteException -> L2d
            android.service.quicksettings.IQSTileService r7 = r6.getTileServiceInterface()     // Catch: android.os.RemoteException -> L2d
            r7.onStartListening()     // Catch: android.os.RemoteException -> L2d
            goto L6c
        L63:
            com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger r0 = r6.qsTileLogger
            com.android.systemui.qs.pipeline.shared.TileSpec$CustomTileSpec r6 = r6.tileSpec
            java.lang.String r1 = "Binding to the service on click failed"
            r0.logError(r6, r1, r7)
        L6c:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileServiceInteractor.bindOnClick(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object bindOnStart(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileServiceInteractor.C15201
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileServiceInteractor$bindOnStart$1 r0 = (com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileServiceInteractor.C15201) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileServiceInteractor$bindOnStart$1 r0 = new com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileServiceInteractor$bindOnStart$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L30
            java.lang.Object r0 = r0.L$0
            com.android.systemui.qs.external.TileServiceManager r0 = (com.android.systemui.qs.external.TileServiceManager) r0
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: android.os.RemoteException -> L2e
            goto L50
        L2e:
            r7 = move-exception
            goto L66
        L30:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.qs.external.TileServiceManager r7 = r6.getTileServiceManager()     // Catch: android.os.RemoteException -> L2e
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileInteractor r2 = r6.customTileInteractor     // Catch: android.os.RemoteException -> L2e
            r0.L$0 = r7     // Catch: android.os.RemoteException -> L2e
            r0.I$0 = r3     // Catch: android.os.RemoteException -> L2e
            r0.label = r4     // Catch: android.os.RemoteException -> L2e
            java.lang.Object r0 = r2.isTileActive(r0)     // Catch: android.os.RemoteException -> L2e
            if (r0 != r1) goto L4d
            return r1
        L4d:
            r5 = r0
            r0 = r7
            r7 = r5
        L50:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: android.os.RemoteException -> L2e
            boolean r7 = r7.booleanValue()     // Catch: android.os.RemoteException -> L2e
            if (r7 == 0) goto L5b
            r0.mPendingBind = r3     // Catch: android.os.RemoteException -> L2e
            goto L6f
        L5b:
            r0.setBindRequested(r4)     // Catch: android.os.RemoteException -> L2e
            android.service.quicksettings.IQSTileService r7 = r6.getTileServiceInterface()     // Catch: android.os.RemoteException -> L2e
            r7.onStartListening()     // Catch: android.os.RemoteException -> L2e
            goto L6f
        L66:
            com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger r0 = r6.qsTileLogger
            com.android.systemui.qs.pipeline.shared.TileSpec$CustomTileSpec r6 = r6.tileSpec
            java.lang.String r1 = "Binding to the service failed"
            r0.logError(r6, r1, r7)
        L6f:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileServiceInteractor.bindOnStart(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Flow getCallingAppIds() {
        return this.tileReceivingInterface.getMutableCallingAppIds();
    }

    public final Flow getRefreshEvents() {
        return this.tileReceivingInterface.getMutableRefreshEvents();
    }

    public final boolean hasPendingBind() {
        return getTileServiceManager().mPendingBind;
    }

    public final void onClick(IBinder iBinder) {
        getTileServiceInterface().onClick(iBinder);
    }

    public final void setUser(UserHandle userHandle) {
        if (Intrinsics.areEqual(userHandle, this.currentUser)) {
            return;
        }
        this.currentUser = userHandle;
        Job job = this.destructionJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.tileServiceManager = null;
    }

    public final void unbind() {
        try {
            CustomTileUserActionInteractor customTileUserActionInteractor = (CustomTileUserActionInteractor) this.userActionInteractor.get();
            customTileUserActionInteractor.clearLastClickedView();
            getTileServiceInterface().onStopListening();
            customTileUserActionInteractor.revokeToken(false);
            customTileUserActionInteractor.setShowingDialog(false);
            getTileServiceManager().setBindRequested(false);
        } catch (RemoteException e) {
            this.qsTileLogger.logError(this.tileSpec, "Unbinding failed", e);
        }
    }
}
