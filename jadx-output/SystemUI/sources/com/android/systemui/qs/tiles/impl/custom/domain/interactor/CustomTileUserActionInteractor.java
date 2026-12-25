package com.android.systemui.qs.tiles.impl.custom.domain.interactor;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.IWindowManager;
import com.android.systemui.animation.Expandable;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger;
import com.android.systemui.settings.DisplayTracker;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CustomTileUserActionInteractor implements QSTileUserActionInteractor {
    private final CoroutineContext backgroundContext;
    private final Context context;
    private final DisplayTracker displayTracker;
    public boolean isShowingDialog;
    public boolean isTokenGranted;
    private final QSTileIntentUserInputHandler qsTileIntentUserInputHandler;
    private final QSTileLogger qsTileLogger;
    private final CustomTileServiceInteractor serviceInteractor;
    private final TileSpec tileSpec;
    private final IWindowManager windowManager;
    private final IBinder token = new Binder();
    private final AtomicReference<Expandable> lastClickedExpandable = new AtomicReference<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileUserActionInteractor$click$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CustomTileUserActionInteractor.this.click(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileUserActionInteractor$handleInput$1, reason: invalid class name and case insensitive filesystem */
    final class C15211 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C15211(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CustomTileUserActionInteractor.this.handleInput(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileUserActionInteractor$longClick$1, reason: invalid class name and case insensitive filesystem */
    final class C15221 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C15221(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CustomTileUserActionInteractor.this.longClick(null, null, null, 0, this);
        }
    }

    public CustomTileUserActionInteractor(Context context, TileSpec tileSpec, QSTileLogger qSTileLogger, IWindowManager iWindowManager, DisplayTracker displayTracker, QSTileIntentUserInputHandler qSTileIntentUserInputHandler, CoroutineContext coroutineContext, CustomTileServiceInteractor customTileServiceInteractor) {
        this.context = context;
        this.tileSpec = tileSpec;
        this.qsTileLogger = qSTileLogger;
        this.windowManager = iWindowManager;
        this.displayTracker = displayTracker;
        this.qsTileIntentUserInputHandler = qSTileIntentUserInputHandler;
        this.backgroundContext = coroutineContext;
        this.serviceInteractor = customTileServiceInteractor;
    }

    public final void clearLastClickedView() {
        this.lastClickedExpandable.set(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object click(com.android.systemui.animation.Expandable r9, android.app.PendingIntent r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileUserActionInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r11
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileUserActionInteractor$click$1 r0 = (com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileUserActionInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileUserActionInteractor$click$1 r0 = new com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileUserActionInteractor$click$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3b
            if (r2 != r4) goto L35
            java.lang.Object r9 = r0.L$1
            r10 = r9
            android.app.PendingIntent r10 = (android.app.PendingIntent) r10
            java.lang.Object r9 = r0.L$0
            com.android.systemui.animation.Expandable r9 = (com.android.systemui.animation.Expandable) r9
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: android.os.RemoteException -> L33
            goto L73
        L33:
            r9 = move-exception
            goto L89
        L35:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r3
        L3b:
            kotlin.ResultKt.throwOnFailure(r11)
            android.os.IBinder r11 = r8.token
            monitor-enter(r11)
            boolean r2 = r8.isTokenGranted     // Catch: java.lang.Throwable -> L55
            if (r2 != 0) goto L63
            android.view.IWindowManager r2 = r8.windowManager     // Catch: java.lang.Throwable -> L55 android.os.RemoteException -> L57
            android.os.IBinder r5 = r8.token     // Catch: java.lang.Throwable -> L55 android.os.RemoteException -> L57
            com.android.systemui.settings.DisplayTracker r6 = r8.displayTracker     // Catch: java.lang.Throwable -> L55 android.os.RemoteException -> L57
            int r6 = r6.getDefaultDisplayId()     // Catch: java.lang.Throwable -> L55 android.os.RemoteException -> L57
            r7 = 2035(0x7f3, float:2.852E-42)
            r2.addWindowToken(r5, r7, r6, r3)     // Catch: java.lang.Throwable -> L55 android.os.RemoteException -> L57
            goto L61
        L55:
            r8 = move-exception
            goto L95
        L57:
            r2 = move-exception
            com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger r3 = r8.qsTileLogger     // Catch: java.lang.Throwable -> L55
            com.android.systemui.qs.pipeline.shared.TileSpec r5 = r8.tileSpec     // Catch: java.lang.Throwable -> L55
            java.lang.String r6 = "Failed to grant a window token"
            r3.logError(r5, r6, r2)     // Catch: java.lang.Throwable -> L55
        L61:
            r8.isTokenGranted = r4     // Catch: java.lang.Throwable -> L55
        L63:
            monitor-exit(r11)
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileServiceInteractor r11 = r8.serviceInteractor     // Catch: android.os.RemoteException -> L33
            r0.L$0 = r9     // Catch: android.os.RemoteException -> L33
            r0.L$1 = r10     // Catch: android.os.RemoteException -> L33
            r0.label = r4     // Catch: android.os.RemoteException -> L33
            java.lang.Object r11 = r11.bindOnClick(r0)     // Catch: android.os.RemoteException -> L33
            if (r11 != r1) goto L73
            return r1
        L73:
            if (r10 != 0) goto L82
            java.util.concurrent.atomic.AtomicReference<com.android.systemui.animation.Expandable> r10 = r8.lastClickedExpandable     // Catch: android.os.RemoteException -> L33
            r10.set(r9)     // Catch: android.os.RemoteException -> L33
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileServiceInteractor r9 = r8.serviceInteractor     // Catch: android.os.RemoteException -> L33
            android.os.IBinder r10 = r8.token     // Catch: android.os.RemoteException -> L33
            r9.onClick(r10)     // Catch: android.os.RemoteException -> L33
            goto L92
        L82:
            com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler r11 = r8.qsTileIntentUserInputHandler     // Catch: android.os.RemoteException -> L33
            r0 = 0
            r11.handle(r9, r10, r0)     // Catch: android.os.RemoteException -> L33
            goto L92
        L89:
            com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger r10 = r8.qsTileLogger
            com.android.systemui.qs.pipeline.shared.TileSpec r8 = r8.tileSpec
            java.lang.String r11 = "Failed to deliver click"
            r10.logError(r8, r11, r9)
        L92:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L95:
            monitor-exit(r11)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileUserActionInteractor.click(com.android.systemui.animation.Expandable, android.app.PendingIntent, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0075, code lost:
    
        if (click(r10, r1, r6) == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00bb, code lost:
    
        if (r1.longClick(r2, r10, r4, r1, r6) == r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handleInput(com.android.systemui.qs.tiles.base.domain.model.QSTileInput r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileUserActionInteractor.C15211
            if (r0 == 0) goto L14
            r0 = r10
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileUserActionInteractor$handleInput$1 r0 = (com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileUserActionInteractor.C15211) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileUserActionInteractor$handleInput$1 r0 = new com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileUserActionInteractor$handleInput$1
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L3d
            if (r1 == r4) goto L2b
            if (r1 != r3) goto L37
        L2b:
            java.lang.Object r9 = r6.L$1
            com.android.systemui.qs.tiles.base.domain.model.QSTileInput r9 = (com.android.systemui.qs.tiles.base.domain.model.QSTileInput) r9
            java.lang.Object r9 = r6.L$0
            com.android.systemui.qs.tiles.base.domain.model.QSTileInput r9 = (com.android.systemui.qs.tiles.base.domain.model.QSTileInput) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L78
        L37:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r2
        L3d:
            kotlin.ResultKt.throwOnFailure(r10)
            com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction r10 = r9.getAction()
            boolean r1 = r10 instanceof com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.Click
            r5 = 0
            if (r1 == 0) goto L7a
            com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction r10 = r9.getAction()
            com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction$Click r10 = (com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.Click) r10
            com.android.systemui.animation.Expandable r10 = r10.getExpandable()
            java.lang.Object r1 = r9.getData()
            com.android.systemui.qs.tiles.impl.custom.domain.model.CustomTileDataModel r1 = (com.android.systemui.qs.tiles.impl.custom.domain.model.CustomTileDataModel) r1
            android.service.quicksettings.Tile r1 = r1.getTile()
            android.app.PendingIntent r1 = r1.getActivityLaunchForClick()
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r6.L$0 = r2
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r6.L$1 = r9
            r6.I$0 = r5
            r6.label = r4
            java.lang.Object r9 = r8.click(r10, r1, r6)
            if (r9 != r0) goto L78
            goto Lbd
        L78:
            r1 = r8
            goto Lc3
        L7a:
            boolean r1 = r10 instanceof com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.LongClick
            if (r1 == 0) goto Lbe
            android.os.UserHandle r2 = r9.getUser()
            com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction r10 = r9.getAction()
            com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction$LongClick r10 = (com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.LongClick) r10
            com.android.systemui.animation.Expandable r10 = r10.getExpandable()
            java.lang.Object r1 = r9.getData()
            com.android.systemui.qs.tiles.impl.custom.domain.model.CustomTileDataModel r1 = (com.android.systemui.qs.tiles.impl.custom.domain.model.CustomTileDataModel) r1
            android.content.ComponentName r4 = r1.getComponentName()
            java.lang.Object r1 = r9.getData()
            com.android.systemui.qs.tiles.impl.custom.domain.model.CustomTileDataModel r1 = (com.android.systemui.qs.tiles.impl.custom.domain.model.CustomTileDataModel) r1
            android.service.quicksettings.Tile r1 = r1.getTile()
            int r1 = r1.getState()
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r6.L$0 = r7
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r6.L$1 = r9
            r6.I$0 = r5
            r6.label = r3
            r3 = r10
            r5 = r1
            r1 = r8
            java.lang.Object r8 = r1.longClick(r2, r3, r4, r5, r6)
            if (r8 != r0) goto Lc3
        Lbd:
            return r0
        Lbe:
            r1 = r8
            boolean r8 = r10 instanceof com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.ToggleClick
            if (r8 == 0) goto Lcd
        Lc3:
            com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger r8 = r1.qsTileLogger
            com.android.systemui.qs.pipeline.shared.TileSpec r9 = r1.tileSpec
            r8.logCustomTileUserActionDelivered(r9)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        Lcd:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileUserActionInteractor.handleInput(com.android.systemui.qs.tiles.base.domain.model.QSTileInput, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object longClick(android.os.UserHandle r6, com.android.systemui.animation.Expandable r7, android.content.ComponentName r8, int r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r5 = this;
            boolean r0 = r10 instanceof com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileUserActionInteractor.C15221
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileUserActionInteractor$longClick$1 r0 = (com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileUserActionInteractor.C15221) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileUserActionInteractor$longClick$1 r0 = new com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileUserActionInteractor$longClick$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L40
            if (r2 != r3) goto L3a
            int r9 = r0.I$0
            java.lang.Object r6 = r0.L$2
            r8 = r6
            android.content.ComponentName r8 = (android.content.ComponentName) r8
            java.lang.Object r6 = r0.L$1
            r7 = r6
            com.android.systemui.animation.Expandable r7 = (com.android.systemui.animation.Expandable) r7
            java.lang.Object r6 = r0.L$0
            android.os.UserHandle r6 = (android.os.UserHandle) r6
            kotlin.ResultKt.throwOnFailure(r10)
            goto L6d
        L3a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r4
        L40:
            kotlin.ResultKt.throwOnFailure(r10)
            android.content.Intent r10 = new android.content.Intent
            java.lang.String r2 = "android.service.quicksettings.action.QS_TILE_PREFERENCES"
            r10.<init>(r2)
            java.lang.String r2 = r8.getPackageName()
            r10.setPackage(r2)
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r2
            r0.L$1 = r7
            r0.L$2 = r8
            r0.I$0 = r9
            r0.label = r3
            kotlin.coroutines.CoroutineContext r2 = r5.backgroundContext
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileUserActionInteractor$resolveIntent$2 r3 = new com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileUserActionInteractor$resolveIntent$2
            r3.<init>(r5, r10, r6, r4)
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r2, r3, r0)
            if (r10 != r1) goto L6d
            return r1
        L6d:
            android.content.Intent r10 = (android.content.Intent) r10
            if (r10 == 0) goto L7d
            java.lang.String r6 = "android.intent.extra.COMPONENT_NAME"
            r10.putExtra(r6, r8)
            java.lang.String r6 = "state"
            r10.putExtra(r6, r9)
            goto L7e
        L7d:
            r10 = r4
        L7e:
            com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler r5 = r5.qsTileIntentUserInputHandler
            r6 = 0
            if (r10 != 0) goto L9c
            android.content.Intent r9 = new android.content.Intent
            java.lang.String r10 = "android.settings.APPLICATION_DETAILS_SETTINGS"
            r9.<init>(r10)
            java.lang.String r10 = "package"
            java.lang.String r8 = r8.getPackageName()
            android.net.Uri r8 = android.net.Uri.fromParts(r10, r8, r4)
            android.content.Intent r8 = r9.setData(r8)
            r5.handle(r7, r8, r6)
            goto L9f
        L9c:
            r5.handle(r7, r10, r6)
        L9f:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileUserActionInteractor.longClick(android.os.UserHandle, com.android.systemui.animation.Expandable, android.content.ComponentName, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void revokeToken(boolean z) {
        synchronized (this.token) {
            if (this.isTokenGranted && (z || !this.isShowingDialog)) {
                try {
                    this.windowManager.removeWindowToken(this.token, this.displayTracker.getDefaultDisplayId());
                } catch (RemoteException e) {
                    this.qsTileLogger.logError(this.tileSpec, "Failed to remove a window token", e);
                }
                this.isTokenGranted = false;
            }
        }
    }

    public final void setShowingDialog(boolean z) {
        synchronized (this.token) {
            this.isShowingDialog = z;
        }
    }

    public final void startActivityAndCollapse(PendingIntent pendingIntent) {
        if (this.isTokenGranted) {
            this.qsTileIntentUserInputHandler.handle(this.lastClickedExpandable.getAndSet(null), pendingIntent, false);
        }
    }
}
