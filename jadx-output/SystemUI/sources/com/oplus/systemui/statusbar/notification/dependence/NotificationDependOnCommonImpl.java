package com.oplus.systemui.statusbar.notification.dependence;

import android.content.Context;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepository;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.window.StatusBarWindowStateListener;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.lang.invoke.VarHandle;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationDependOnCommonImpl implements NotificationDependOnCommon {
    private static final Companion Companion = new Companion();
    private static final String TAG = "NotificationDependOnCom";
    private final Context context;
    private final PerDisplayRepository displaySubComponentRepository;
    private final Set<StatusBarWindowStateListener> listeners = new CopyOnWriteArraySet();
    public SelectedUserInteractor selectedUserInteractor;
    private final ShadeDisplaysRepository shadeDisplaysRepository;
    private final ShadeInteractor shadeInteractor;
    public int windowState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public NotificationDependOnCommonImpl(Context context, ShadeInteractor shadeInteractor, ShadeDisplaysRepository shadeDisplaysRepository, PerDisplayRepository perDisplayRepository) {
        this.context = context;
        this.shadeInteractor = shadeInteractor;
        this.shadeDisplaysRepository = shadeDisplaysRepository;
        this.displaySubComponentRepository = perDisplayRepository;
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(null), 3);
    }

    @Override // com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommon
    public void addListener(StatusBarWindowStateListener statusBarWindowStateListener) {
        this.listeners.add(statusBarWindowStateListener);
    }

    @Override // com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommon
    public Context getApplicationContext() {
        return this.context;
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommon
    public int getCurrentUser() {
        return getSelectedUserInteractor().getSelectedUserId();
    }

    public final SelectedUserInteractor getSelectedUserInteractor() {
        SelectedUserInteractor selectedUserInteractor = this.selectedUserInteractor;
        if (selectedUserInteractor != null) {
            return selectedUserInteractor;
        }
        return null;
    }

    public final ShadeDisplaysRepository getShadeDisplaysRepository() {
        return this.shadeDisplaysRepository;
    }

    public final ShadeInteractor getShadeInteractor() {
        return this.shadeInteractor;
    }

    @Override // com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommon
    public int getWindowState() {
        return this.windowState;
    }

    public final boolean isFullyCollapsed() {
        return !((Boolean) this.shadeInteractor.isAnyExpanded().getValue()).booleanValue();
    }

    @Override // com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommon
    public void removeListener(StatusBarWindowStateListener statusBarWindowStateListener) {
        this.listeners.remove(statusBarWindowStateListener);
    }

    public final void setSelectedUserInteractor(SelectedUserInteractor selectedUserInteractor) {
        this.selectedUserInteractor = selectedUserInteractor;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommonImpl$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NotificationDependOnCommonImpl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow displayId = NotificationDependOnCommonImpl.this.getShadeDisplaysRepository().getDisplayId();
                NotificationDependOnCommonImpl notificationDependOnCommonImpl = NotificationDependOnCommonImpl.this;
                C09071 c09071 = new C09071();
                c09071.this$0 = notificationDependOnCommonImpl;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (displayId.collect(c09071, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommonImpl$1$1, reason: invalid class name and collision with other inner class name */
        public final class C09071 implements FlowCollector {
            public /* synthetic */ NotificationDependOnCommonImpl this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommonImpl$1$1$2, reason: invalid class name */
            /* loaded from: classes2.dex */
            public final class AnonymousClass2 implements FlowCollector {
                public /* synthetic */ NotificationDependOnCommonImpl this$0;

                /* JADX WARN: Removed duplicated region for block: B:14:0x003a A[PHI: r0
  0x003a: PHI (r0v2 int) = (r0v1 int), (r0v3 int) binds: [B:10:0x0034, B:12:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
                    /*
                        r1 = this;
                        com.android.systemui.statusbar.window.shared.model.StatusBarWindowState r2 = (com.android.systemui.statusbar.window.shared.model.StatusBarWindowState) r2
                        com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommonImpl r1 = r1.this$0
                        boolean r3 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
                        if (r3 == 0) goto L2c
                        java.lang.String r3 = "Notification"
                        boolean r3 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r3)
                        if (r3 == 0) goto L2c
                        java.lang.StringBuilder r3 = new java.lang.StringBuilder
                        java.lang.String r0 = "onStatusBarWindowStateChanged:"
                        r3.<init>(r0)
                        r3.append(r2)
                        java.lang.String r3 = r3.toString()
                        java.lang.String r0 = "NotificationDependOnCom-->"
                        java.lang.String r3 = r0.concat(r3)
                        java.lang.String r0 = "SystemUi--Notification"
                        android.util.Log.d(r0, r3)
                    L2c:
                        int r2 = r2.ordinal()
                        r3 = 0
                        if (r2 == 0) goto L3b
                        r0 = 1
                        if (r2 == r0) goto L3a
                        r0 = 2
                        if (r2 == r0) goto L3a
                        goto L3b
                    L3a:
                        r3 = r0
                    L3b:
                        r1.windowState = r3
                        java.util.Set r2 = com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommonImpl.access$getListeners$p(r1)
                        java.lang.Iterable r2 = (java.lang.Iterable) r2
                        java.util.Iterator r2 = r2.iterator()
                    L47:
                        boolean r3 = r2.hasNext()
                        if (r3 == 0) goto L59
                        java.lang.Object r3 = r2.next()
                        com.android.systemui.statusbar.window.StatusBarWindowStateListener r3 = (com.android.systemui.statusbar.window.StatusBarWindowStateListener) r3
                        int r0 = r1.windowState
                        r3.onStatusBarWindowStateChanged(r0)
                        goto L47
                    L59:
                        kotlin.Unit r1 = kotlin.Unit.INSTANCE
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommonImpl.AnonymousClass1.C09071.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(int r7, kotlin.coroutines.Continuation r8) {
                /*
                    r6 = this;
                    com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommonImpl r0 = r6.this$0
                    boolean r1 = r8 instanceof com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommonImpl$1$1$emit$1
                    if (r1 == 0) goto L15
                    r1 = r8
                    com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommonImpl$1$1$emit$1 r1 = (com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommonImpl$1$1$emit$1) r1
                    int r2 = r1.label
                    r3 = -2147483648(0xffffffff80000000, float:-0.0)
                    r4 = r2 & r3
                    if (r4 == 0) goto L15
                    int r2 = r2 - r3
                    r1.label = r2
                    goto L1a
                L15:
                    com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommonImpl$1$1$emit$1 r1 = new com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommonImpl$1$1$emit$1
                    r1.<init>(r6, r8)
                L1a:
                    java.lang.Object r6 = r1.result
                    java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r1.label
                    r3 = 0
                    r4 = 1
                    if (r2 == 0) goto L36
                    if (r2 == r4) goto L2e
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                    return r3
                L2e:
                    java.lang.Object r7 = r1.L$0
                    com.android.systemui.statusbar.window.data.repository.StatusBarWindowStatePerDisplayRepository r7 = (com.android.systemui.statusbar.window.data.repository.StatusBarWindowStatePerDisplayRepository) r7
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L7f
                L36:
                    kotlin.ResultKt.throwOnFailure(r6)
                    boolean r6 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
                    if (r6 == 0) goto L50
                    java.lang.String r6 = "Notification"
                    boolean r6 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r6)
                    if (r6 == 0) goto L50
                    java.lang.String r6 = "displayId changed:"
                    java.lang.String r2 = "NotificationDependOnCom-->"
                    java.lang.String r5 = "SystemUi--Notification"
                    com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0.m(r7, r6, r2, r5)
                L50:
                    com.android.app.displaylib.PerDisplayRepository r6 = com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommonImpl.access$getDisplaySubComponentRepository$p(r0)
                    com.android.app.displaylib.PerDisplayInstanceRepositoryImpl r6 = (com.android.app.displaylib.PerDisplayInstanceRepositoryImpl) r6
                    java.lang.Object r6 = r6.getOrDefault(r7)
                    com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent r6 = (com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent) r6
                    com.android.systemui.statusbar.window.data.repository.StatusBarWindowStatePerDisplayRepository r6 = r6.getStatusBarWindowStateRepository()
                    kotlinx.coroutines.flow.StateFlow r2 = r6.getWindowState()
                    com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommonImpl$1$1$2 r5 = new com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommonImpl$1$1$2
                    r5.<init>()
                    r5.this$0 = r0
                    java.lang.invoke.VarHandle.storeStoreFence()
                    java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                    r1.L$0 = r6
                    r1.I$0 = r7
                    r1.label = r4
                    java.lang.Object r6 = r2.collect(r5, r1)
                    if (r6 != r8) goto L7f
                    return r8
                L7f:
                    kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommonImpl.AnonymousClass1.C09071.emit(int, kotlin.coroutines.Continuation):java.lang.Object");
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit(((Number) obj).intValue(), continuation);
            }
        }
    }
}
