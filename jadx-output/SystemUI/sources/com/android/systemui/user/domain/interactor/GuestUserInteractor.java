package com.android.systemui.user.domain.interactor;

import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.content.pm.UserInfo;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.Log;
import android.widget.Toast;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.GuestResetOrExitSessionReceiver;
import com.android.systemui.GuestResumeSessionReceiver;
import com.android.systemui.R;
import com.android.systemui.qs.QSUserSwitcherEvent;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import com.android.systemui.user.domain.model.ShowDialogRequestModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class GuestUserInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "GuestUserInteractor";
    private final Context applicationContext;
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher backgroundDispatcher;
    private final DevicePolicyManager devicePolicyManager;
    private final DeviceProvisionedController deviceProvisionedController;
    public final boolean isGuestUserAutoCreated;
    public final boolean isGuestUserResetting;
    private final CoroutineDispatcher mainDispatcher;
    private final UserManager manager;
    private final RefreshUsersScheduler refreshUsersScheduler;
    private final UserRepository repository;
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.GuestUserInteractor$create$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0 $dismissDialog;
        final /* synthetic */ Function1 $showDialog;
        int label;
        final /* synthetic */ GuestUserInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function1 function1, GuestUserInteractor guestUserInteractor, Function0 function0, Continuation continuation) {
            super(2, continuation);
            this.$showDialog = function1;
            this.this$0 = guestUserInteractor;
            this.$dismissDialog = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$showDialog, this.this$0, this.$dismissDialog, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.$showDialog.invoke(new ShowDialogRequestModel.ShowUserCreationDialog(true));
                GuestUserInteractor guestUserInteractor = this.this$0;
                this.label = 1;
                obj = GuestUserInteractor.access$createInBackground(guestUserInteractor, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            int iIntValue = ((Number) obj).intValue();
            this.$dismissDialog.invoke();
            GuestUserInteractor guestUserInteractor2 = this.this$0;
            if (iIntValue != -10000) {
                guestUserInteractor2.uiEventLogger.log(QSUserSwitcherEvent.QS_USER_GUEST_ADD);
            } else {
                Toast.makeText(guestUserInteractor2.applicationContext, R.string.add_guest_failed, 0).show();
            }
            return Boxing.boxInt(iIntValue);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.GuestUserInteractor$createAndSwitchTo$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0 $dismissDialog;
        final /* synthetic */ Function1 $selectUser;
        final /* synthetic */ Function1 $showDialog;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function1 function1, Function0 function0, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.$showDialog = function1;
            this.$dismissDialog = function0;
            this.$selectUser = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GuestUserInteractor.this.new AnonymousClass1(this.$showDialog, this.$dismissDialog, this.$selectUser, continuation);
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
                GuestUserInteractor guestUserInteractor = GuestUserInteractor.this;
                Function1 function1 = this.$showDialog;
                Function0 function0 = this.$dismissDialog;
                this.label = 1;
                obj = guestUserInteractor.create(function1, function0, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue != -10000) {
                this.$selectUser.invoke(Boxing.boxInt(iIntValue));
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.GuestUserInteractor$exit$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C17031 extends SuspendLambda implements Function2 {
        final /* synthetic */ UserInfo $currentUserInfo;
        final /* synthetic */ Function0 $dismissDialog;
        final /* synthetic */ boolean $forceRemoveGuestOnExit;
        final /* synthetic */ Function1 $showDialog;
        final /* synthetic */ Function1 $switchUser;
        final /* synthetic */ int $targetUserId;
        int I$0;
        int I$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17031(int i, UserInfo userInfo, boolean z, Function1 function1, Function0 function0, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.$targetUserId = i;
            this.$currentUserInfo = userInfo;
            this.$forceRemoveGuestOnExit = z;
            this.$showDialog = function1;
            this.$dismissDialog = function0;
            this.$switchUser = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GuestUserInteractor.this.new C17031(this.$targetUserId, this.$currentUserInfo, this.$forceRemoveGuestOnExit, this.$showDialog, this.$dismissDialog, this.$switchUser, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17031) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0060, code lost:
        
            if (r12 == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00ba, code lost:
        
            if (r4.remove(r5, r6, r7, r8, r9, r11) == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00bc, code lost:
        
            return r0;
         */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0080  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r11.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L20
                if (r1 == r4) goto L1a
                if (r1 != r3) goto L14
                kotlin.ResultKt.throwOnFailure(r12)
                goto Lbd
            L14:
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
                return r2
            L1a:
                int r1 = r11.I$0
                kotlin.ResultKt.throwOnFailure(r12)
                goto L63
            L20:
                kotlin.ResultKt.throwOnFailure(r12)
                com.android.systemui.user.domain.interactor.GuestUserInteractor r12 = com.android.systemui.user.domain.interactor.GuestUserInteractor.this
                com.android.systemui.user.data.repository.UserRepository r12 = com.android.systemui.user.domain.interactor.GuestUserInteractor.access$getRepository$p(r12)
                int r1 = r12.getMainUserId()
                int r12 = r11.$targetUserId
                r5 = -10000(0xffffffffffffd8f0, float:NaN)
                if (r12 != r5) goto L77
                com.android.systemui.user.domain.interactor.GuestUserInteractor r12 = com.android.systemui.user.domain.interactor.GuestUserInteractor.this
                com.android.systemui.user.data.repository.UserRepository r12 = com.android.systemui.user.domain.interactor.GuestUserInteractor.access$getRepository$p(r12)
                int r12 = r12.getLastSelectedNonGuestUserId()
                com.android.systemui.user.domain.interactor.GuestUserInteractor r5 = com.android.systemui.user.domain.interactor.GuestUserInteractor.this
                com.android.systemui.user.data.repository.UserRepository r5 = com.android.systemui.user.domain.interactor.GuestUserInteractor.access$getRepository$p(r5)
                int r5 = r5.getMainUserId()
                if (r12 == r5) goto L75
                com.android.systemui.user.domain.interactor.GuestUserInteractor r5 = com.android.systemui.user.domain.interactor.GuestUserInteractor.this
                kotlinx.coroutines.CoroutineDispatcher r5 = com.android.systemui.user.domain.interactor.GuestUserInteractor.access$getBackgroundDispatcher$p(r5)
                com.android.systemui.user.domain.interactor.GuestUserInteractor$exit$1$info$1 r6 = new com.android.systemui.user.domain.interactor.GuestUserInteractor$exit$1$info$1
                com.android.systemui.user.domain.interactor.GuestUserInteractor r7 = com.android.systemui.user.domain.interactor.GuestUserInteractor.this
                r6.<init>(r7, r12, r2)
                r11.I$0 = r1
                r11.I$1 = r12
                r11.label = r4
                java.lang.Object r12 = kotlinx.coroutines.BuildersKt.withContext(r5, r6, r11)
                if (r12 != r0) goto L63
                goto Lbc
            L63:
                android.content.pm.UserInfo r12 = (android.content.pm.UserInfo) r12
                if (r12 == 0) goto L75
                boolean r2 = r12.isEnabled()
                if (r2 == 0) goto L75
                boolean r2 = r12.supportsSwitchTo()
                if (r2 == 0) goto L75
                int r1 = r12.id
            L75:
                r6 = r1
                goto L78
            L77:
                r6 = r12
            L78:
                android.content.pm.UserInfo r12 = r11.$currentUserInfo
                boolean r12 = r12.isEphemeral()
                if (r12 != 0) goto L9a
                boolean r12 = r11.$forceRemoveGuestOnExit
                if (r12 == 0) goto L85
                goto L9a
            L85:
                com.android.systemui.user.domain.interactor.GuestUserInteractor r12 = com.android.systemui.user.domain.interactor.GuestUserInteractor.this
                com.android.internal.logging.UiEventLogger r12 = com.android.systemui.user.domain.interactor.GuestUserInteractor.access$getUiEventLogger$p(r12)
                com.android.systemui.qs.QSUserSwitcherEvent r0 = com.android.systemui.qs.QSUserSwitcherEvent.QS_USER_SWITCH
                r12.log(r0)
                kotlin.jvm.functions.Function1 r11 = r11.$switchUser
                java.lang.Integer r12 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)
                r11.invoke(r12)
                goto Lbd
            L9a:
                com.android.systemui.user.domain.interactor.GuestUserInteractor r12 = com.android.systemui.user.domain.interactor.GuestUserInteractor.this
                com.android.internal.logging.UiEventLogger r12 = com.android.systemui.user.domain.interactor.GuestUserInteractor.access$getUiEventLogger$p(r12)
                com.android.systemui.qs.QSUserSwitcherEvent r1 = com.android.systemui.qs.QSUserSwitcherEvent.QS_USER_GUEST_REMOVE
                r12.log(r1)
                com.android.systemui.user.domain.interactor.GuestUserInteractor r4 = com.android.systemui.user.domain.interactor.GuestUserInteractor.this
                android.content.pm.UserInfo r12 = r11.$currentUserInfo
                int r5 = r12.id
                kotlin.jvm.functions.Function1 r7 = r11.$showDialog
                kotlin.jvm.functions.Function0 r8 = r11.$dismissDialog
                kotlin.jvm.functions.Function1 r9 = r11.$switchUser
                r11.I$0 = r6
                r11.label = r3
                r10 = r11
                java.lang.Object r11 = r4.remove(r5, r6, r7, r8, r9, r10)
                if (r11 != r0) goto Lbd
            Lbc:
                return r0
            Lbd:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.domain.interactor.GuestUserInteractor.C17031.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.GuestUserInteractor$guaranteePresent$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C17041 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C17041(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GuestUserInteractor.this.guaranteePresent(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.GuestUserInteractor$onDeviceBootCompleted$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C17051 extends SuspendLambda implements Function2 {
        int I$0;
        Object L$0;
        int label;

        public C17051(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GuestUserInteractor.this.new C17051(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17051) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x003c, code lost:
        
            if (r1.guaranteePresent(r6) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x008f, code lost:
        
            if (r7.guaranteePresent(r6) == r0) goto L28;
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L29
                if (r1 == r5) goto L25
                if (r1 == r4) goto L1d
                if (r1 != r3) goto L17
                kotlin.ResultKt.throwOnFailure(r7)
                goto L92
            L17:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                return r2
            L1d:
                java.lang.Object r1 = r6.L$0
                com.android.systemui.user.domain.interactor.GuestUserInteractor r1 = (com.android.systemui.user.domain.interactor.GuestUserInteractor) r1
                kotlin.ResultKt.throwOnFailure(r7)
                goto L7d
            L25:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L3f
            L29:
                kotlin.ResultKt.throwOnFailure(r7)
                com.android.systemui.user.domain.interactor.GuestUserInteractor r7 = com.android.systemui.user.domain.interactor.GuestUserInteractor.this
                boolean r7 = r7.isDeviceAllowedToAddGuest()
                com.android.systemui.user.domain.interactor.GuestUserInteractor r1 = com.android.systemui.user.domain.interactor.GuestUserInteractor.this
                if (r7 == 0) goto L42
                r6.label = r5
                java.lang.Object r6 = r1.guaranteePresent(r6)
                if (r6 != r0) goto L3f
                goto L91
            L3f:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            L42:
                r6.L$0 = r1
                r7 = 0
                r6.I$0 = r7
                r6.label = r4
                kotlinx.coroutines.CancellableContinuationImpl r7 = new kotlinx.coroutines.CancellableContinuationImpl
                kotlin.coroutines.Continuation r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r6)
                r7.<init>(r4, r5)
                r7.initCancellability()
                com.android.systemui.user.domain.interactor.GuestUserInteractor$onDeviceBootCompleted$1$1$callback$1 r4 = new com.android.systemui.user.domain.interactor.GuestUserInteractor$onDeviceBootCompleted$1$1$callback$1
                r4.<init>()
                r4.$continuation = r7
                r4.this$0 = r1
                java.lang.invoke.VarHandle.storeStoreFence()
                com.android.systemui.statusbar.policy.DeviceProvisionedController r1 = com.android.systemui.user.domain.interactor.GuestUserInteractor.access$getDeviceProvisionedController$p(r1)
                com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl r1 = (com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl) r1
                r1.getClass()
                r1.addCallback(r4)
                java.lang.Object r7 = r7.getResult()
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                if (r7 != r1) goto L7a
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r6)
            L7a:
                if (r7 != r0) goto L7d
                goto L91
            L7d:
                com.android.systemui.user.domain.interactor.GuestUserInteractor r7 = com.android.systemui.user.domain.interactor.GuestUserInteractor.this
                boolean r7 = r7.isDeviceAllowedToAddGuest()
                if (r7 == 0) goto L92
                com.android.systemui.user.domain.interactor.GuestUserInteractor r7 = com.android.systemui.user.domain.interactor.GuestUserInteractor.this
                r6.L$0 = r2
                r6.label = r3
                java.lang.Object r6 = r7.guaranteePresent(r6)
                if (r6 != r0) goto L92
            L91:
                return r0
            L92:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.domain.interactor.GuestUserInteractor.C17051.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.GuestUserInteractor$remove$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C17061 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C17061(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GuestUserInteractor.this.remove(0, 0, null, null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.GuestUserInteractor$remove$3, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ UserInfo $currentUser;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(UserInfo userInfo, Continuation continuation) {
            super(2, continuation);
            this.$currentUser = userInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GuestUserInteractor.this.new AnonymousClass3(this.$currentUser, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxInt(GuestUserInteractor.this.manager.removeUserWhenPossible(UserHandle.of(this.$currentUser.id), false));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.GuestUserInteractor$remove$4, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ UserInfo $currentUser;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(UserInfo userInfo, Continuation continuation) {
            super(2, continuation);
            this.$currentUser = userInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GuestUserInteractor.this.new AnonymousClass4(this.$currentUser, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxInt(GuestUserInteractor.this.manager.removeUserWhenPossible(UserHandle.of(this.$currentUser.id), false));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public GuestUserInteractor(Context context, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, UserManager userManager, UserRepository userRepository, DeviceProvisionedController deviceProvisionedController, DevicePolicyManager devicePolicyManager, RefreshUsersScheduler refreshUsersScheduler, UiEventLogger uiEventLogger, GuestResumeSessionReceiver guestResumeSessionReceiver, GuestResetOrExitSessionReceiver guestResetOrExitSessionReceiver) {
        this.applicationContext = context;
        this.applicationScope = coroutineScope;
        this.mainDispatcher = coroutineDispatcher;
        this.backgroundDispatcher = coroutineDispatcher2;
        this.manager = userManager;
        this.repository = userRepository;
        this.deviceProvisionedController = deviceProvisionedController;
        this.devicePolicyManager = devicePolicyManager;
        this.refreshUsersScheduler = refreshUsersScheduler;
        this.uiEventLogger = uiEventLogger;
        this.isGuestUserAutoCreated = ((UserRepositoryImpl) userRepository).isGuestUserAutoCreated;
        this.isGuestUserResetting = ((UserRepositoryImpl) userRepository).isGuestUserResetting;
    }

    public static final Object access$createInBackground(GuestUserInteractor guestUserInteractor, SuspendLambda suspendLambda) {
        return BuildersKt.withContext(guestUserInteractor.backgroundDispatcher, new GuestUserInteractor$createInBackground$2(guestUserInteractor, null), suspendLambda);
    }

    public final Object create(Function1 function1, Function0 function0, ContinuationImpl continuationImpl) {
        return BuildersKt.withContext(this.mainDispatcher, new AnonymousClass2(function1, this, function0, null), continuationImpl);
    }

    public final void createAndSwitchTo(Function1 function1, Function0 function0, Function1 function12) {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new AnonymousClass1(function1, function0, function12, null), 7);
    }

    public final void exit(int i, int i2, boolean z, Function1 function1, Function0 function0, Function1 function12) {
        UserInfo selectedUserInfo = this.repository.getSelectedUserInfo();
        int i3 = selectedUserInfo.id;
        if (i3 != i) {
            Log.w(TAG, MutableVectorKt$$ExternalSyntheticOutline0.m("User requesting to start a new session (", i, i3, ") is not current user (", ")"));
        } else if (selectedUserInfo.isGuest()) {
            CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new C17031(i2, selectedUserInfo, z, function1, function0, function12, null), 7);
        } else {
            ChildHelper$$ExternalSyntheticOutline0.m(i, "User requesting to start a new session (", ") is not a guest", TAG);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0087, code lost:
    
        if (r6 == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object guaranteePresent(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.android.systemui.user.domain.interactor.GuestUserInteractor.C17041
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.user.domain.interactor.GuestUserInteractor$guaranteePresent$1 r0 = (com.android.systemui.user.domain.interactor.GuestUserInteractor.C17041) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.user.domain.interactor.GuestUserInteractor$guaranteePresent$1 r0 = new com.android.systemui.user.domain.interactor.GuestUserInteractor$guaranteePresent$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L37
            if (r2 != r4) goto L31
            java.lang.Object r6 = r0.L$0
            android.content.pm.UserInfo r6 = (android.content.pm.UserInfo) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L8a
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L57
        L3b:
            kotlin.ResultKt.throwOnFailure(r7)
            boolean r7 = r6.isDeviceAllowedToAddGuest()
            if (r7 != 0) goto L47
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L47:
            kotlinx.coroutines.CoroutineDispatcher r7 = r6.backgroundDispatcher
            com.android.systemui.user.domain.interactor.GuestUserInteractor$guaranteePresent$guestUser$1 r2 = new com.android.systemui.user.domain.interactor.GuestUserInteractor$guaranteePresent$guestUser$1
            r2.<init>(r6, r3)
            r0.label = r5
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r7 != r1) goto L57
            goto L89
        L57:
            android.content.pm.UserInfo r7 = (android.content.pm.UserInfo) r7
            if (r7 != 0) goto L8d
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            r0.label = r4
            com.android.systemui.user.data.repository.UserRepository r7 = r6.repository
            java.util.concurrent.atomic.AtomicBoolean r7 = r7.isGuestUserCreationScheduled()
            r2 = 0
            boolean r7 = r7.compareAndSet(r2, r5)
            if (r7 != 0) goto L73
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            goto L87
        L73:
            kotlinx.coroutines.CoroutineDispatcher r7 = r6.backgroundDispatcher
            com.android.systemui.user.domain.interactor.GuestUserInteractor$scheduleCreation$2 r2 = new com.android.systemui.user.domain.interactor.GuestUserInteractor$scheduleCreation$2
            r2.<init>(r6, r3)
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r6 != r7) goto L85
            goto L87
        L85:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
        L87:
            if (r6 != r1) goto L8a
        L89:
            return r1
        L8a:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L8d:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.domain.interactor.GuestUserInteractor.guaranteePresent(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean isDeviceAllowedToAddGuest() {
        return ((DeviceProvisionedControllerImpl) this.deviceProvisionedController).isDeviceProvisioned() && !this.devicePolicyManager.isDeviceManaged();
    }

    public final void onDeviceBootCompleted() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new C17051(null), 7);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01e2, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r8, r15, r3) != r4) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0234, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r2, r6, r3) == r4) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object remove(int r17, int r18, kotlin.jvm.functions.Function1 r19, kotlin.jvm.functions.Function0 r20, kotlin.jvm.functions.Function1 r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.domain.interactor.GuestUserInteractor.remove(int, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
