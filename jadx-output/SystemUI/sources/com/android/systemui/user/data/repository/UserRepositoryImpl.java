package com.android.systemui.user.data.repository;

import android.R;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.UserInfo;
import android.content.res.Resources;
import android.os.UserHandle;
import android.os.UserManager;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.user.data.model.SelectedUserModel;
import com.android.systemui.user.data.model.SelectionStatus;
import com.android.systemui.user.data.model.UserSwitcherSettingsModel;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class UserRepositoryImpl implements UserRepository {
    public static final Companion Companion = new Companion();
    public static final String SETTING_SIMPLE_USER_SWITCHER = "lockscreenSimpleUserSwitcher";
    private static final String TAG = "UserRepository";
    private final MutableStateFlow _userInfos;
    private final StateFlow _userSwitcherSettings;
    private final ActivityManager activityManager;
    private final Context appContext;
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher backgroundDispatcher;
    private final BroadcastDispatcher broadcastDispatcher;
    private final DevicePolicyManager devicePolicyManager;
    private final Flow devicePolicyManagerStateChangeEvents;
    private final GlobalSettings globalSettings;
    private final StateFlow isCurrentUserHeadlessSystemUser;
    public final boolean isGuestUserAutoCreated;
    private final AtomicBoolean isGuestUserCreationScheduled;
    public boolean isGuestUserResetting;

    @SuppressLint({"MissingPermission"})
    private final StateFlow isPolicyManagerLogoutEnabled;
    public final boolean isStatusBarUserChipEnabled;

    @SuppressLint({"MissingPermission"})
    private final StateFlow isUserManagerLogoutEnabled;
    public int lastSelectedNonGuestUserId;
    private final CoroutineDispatcher mainDispatcher;
    public int mainUserId;
    private final UserManager manager;
    private final Resources resources;
    public int secondaryUserId;
    private final StateFlow selectedUser;
    private final Flow selectedUserInfo;
    private final UserTracker tracker;
    private final UserIconProvider userIconProvider;
    private final Flow userInfos;
    private final Flow userSwitcherSettings;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public static /* synthetic */ void getSETTING_SIMPLE_USER_SWITCHER$annotations() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.data.repository.UserRepositoryImpl$getMainUserId$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserRepositoryImpl.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            UserHandle mainUser = UserRepositoryImpl.this.manager.getMainUser();
            if (mainUser != null) {
                return Boxing.boxInt(mainUser.getIdentifier());
            }
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.data.repository.UserRepositoryImpl$isPolicyManagerLogoutEnabled$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = UserRepositoryImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((SelectedUserModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SelectedUserModel selectedUserModel = (SelectedUserModel) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (selectedUserModel.getSelectionStatus() != SelectionStatus.SELECTION_COMPLETE) {
                return FlowKt.flowOf(Boxing.boxBoolean(false));
            }
            Flow flow = UserRepositoryImpl.this.devicePolicyManagerStateChangeEvents;
            UserRepositoryImpl userRepositoryImpl = UserRepositoryImpl.this;
            UserRepositoryImpl$special$$inlined$map$1 userRepositoryImpl$special$$inlined$map$1 = new UserRepositoryImpl$special$$inlined$map$1(1);
            userRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flow;
            userRepositoryImpl$special$$inlined$map$1.this$0 = userRepositoryImpl;
            VarHandle.storeStoreFence();
            return FlowKt.flowOn(userRepositoryImpl$special$$inlined$map$1, userRepositoryImpl.backgroundDispatcher);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.data.repository.UserRepositoryImpl$isUserUnlocked$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C16992 extends SuspendLambda implements Function2 {
        final /* synthetic */ UserHandle $userHandle;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ UserRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16992(UserHandle userHandle, UserRepositoryImpl userRepositoryImpl, Continuation continuation) {
            super(2, continuation);
            this.this$0 = userRepositoryImpl;
            this.$userHandle = userHandle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C16992 c16992 = new C16992(this.$userHandle, this.this$0, continuation);
            c16992.L$0 = obj;
            return c16992;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16992) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
        
            if (r2.emit(r7, r6) == r1) goto L16;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = r6.L$0
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r6.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L25
                if (r2 == r4) goto L1d
                if (r2 != r3) goto L16
                kotlin.ResultKt.throwOnFailure(r7)
                goto L50
            L16:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                r6 = 0
                return r6
            L1d:
                java.lang.Object r2 = r6.L$1
                kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
                kotlin.ResultKt.throwOnFailure(r7)
                goto L3e
            L25:
                kotlin.ResultKt.throwOnFailure(r7)
                com.android.systemui.user.data.repository.UserRepositoryImpl r7 = r6.this$0
                android.os.UserHandle r2 = r6.$userHandle
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r6.L$0 = r5
                r6.L$1 = r0
                r6.label = r4
                java.lang.Object r7 = com.android.systemui.user.data.repository.UserRepositoryImpl.access$getUnlockedState(r7, r2, r6)
                if (r7 != r1) goto L3d
                goto L4f
            L3d:
                r2 = r0
            L3e:
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r6.L$0 = r0
                r0 = 0
                r6.L$1 = r0
                r6.label = r3
                java.lang.Object r6 = r2.emit(r7, r6)
                if (r6 != r1) goto L50
            L4f:
                return r1
            L50:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.data.repository.UserRepositoryImpl.C16992.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.data.repository.UserRepositoryImpl$logOutWithPolicyManager$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C17002 extends SuspendLambda implements Function2 {
        int label;

        public C17002(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserRepositoryImpl.this.new C17002(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17002) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxInt(UserRepositoryImpl.this.devicePolicyManager.logoutUser());
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.data.repository.UserRepositoryImpl$logOutWithUserManager$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C17012 extends SuspendLambda implements Function2 {
        int label;

        public C17012(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserRepositoryImpl.this.new C17012(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17012) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(UserRepositoryImpl.this.activityManager.logoutUser(UserRepositoryImpl.this.tracker.getUserId()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.data.repository.UserRepositoryImpl$refreshUsers$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    final class C17021 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.user.data.repository.UserRepositoryImpl$refreshUsers$1$1, reason: invalid class name and collision with other inner class name */
        final class C05881 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ UserRepositoryImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05881(UserRepositoryImpl userRepositoryImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = userRepositoryImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C05881(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05881) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return this.this$0.manager.getAliveUsers();
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        public C17021(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserRepositoryImpl.this.new C17021(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17021) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x007b, code lost:
        
            if (r8 == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L21
                if (r1 == r3) goto L19
                if (r1 != r2) goto L13
                kotlin.ResultKt.throwOnFailure(r8)
                goto L7e
            L13:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                return r4
            L19:
                java.lang.Object r1 = r7.L$0
                kotlinx.coroutines.flow.MutableStateFlow r1 = (kotlinx.coroutines.flow.MutableStateFlow) r1
                kotlin.ResultKt.throwOnFailure(r8)
                goto L42
            L21:
                kotlin.ResultKt.throwOnFailure(r8)
                com.android.systemui.user.data.repository.UserRepositoryImpl r8 = com.android.systemui.user.data.repository.UserRepositoryImpl.this
                kotlinx.coroutines.flow.MutableStateFlow r1 = com.android.systemui.user.data.repository.UserRepositoryImpl.access$get_userInfos$p(r8)
                com.android.systemui.user.data.repository.UserRepositoryImpl r8 = com.android.systemui.user.data.repository.UserRepositoryImpl.this
                kotlinx.coroutines.CoroutineDispatcher r8 = com.android.systemui.user.data.repository.UserRepositoryImpl.access$getBackgroundDispatcher$p(r8)
                com.android.systemui.user.data.repository.UserRepositoryImpl$refreshUsers$1$1 r5 = new com.android.systemui.user.data.repository.UserRepositoryImpl$refreshUsers$1$1
                com.android.systemui.user.data.repository.UserRepositoryImpl r6 = com.android.systemui.user.data.repository.UserRepositoryImpl.this
                r5.<init>(r6, r4)
                r7.L$0 = r1
                r7.label = r3
                java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r5, r7)
                if (r8 != r0) goto L42
                goto L7d
            L42:
                java.lang.Iterable r8 = (java.lang.Iterable) r8
                com.android.systemui.user.data.repository.UserRepositoryImpl$refreshUsers$1$invokeSuspend$$inlined$sortedBy$1 r5 = new com.android.systemui.user.data.repository.UserRepositoryImpl$refreshUsers$1$invokeSuspend$$inlined$sortedBy$1
                r6 = 0
                r5.<init>()
                java.util.List r8 = kotlin.collections.CollectionsKt___CollectionsKt.sortedWith(r8, r5)
                java.lang.Iterable r8 = (java.lang.Iterable) r8
                com.android.systemui.user.data.repository.UserRepositoryImpl$refreshUsers$1$invokeSuspend$$inlined$sortedBy$1 r5 = new com.android.systemui.user.data.repository.UserRepositoryImpl$refreshUsers$1$invokeSuspend$$inlined$sortedBy$1
                r5.<init>()
                java.util.List r8 = kotlin.collections.CollectionsKt___CollectionsKt.sortedWith(r8, r5)
                r1.setValue(r8)
                com.android.systemui.user.data.repository.UserRepositoryImpl r8 = com.android.systemui.user.data.repository.UserRepositoryImpl.this
                int r8 = r8.getMainUserId()
                r1 = -10000(0xffffffffffffd8f0, float:NaN)
                if (r8 != r1) goto L8a
                com.android.systemui.user.data.repository.UserRepositoryImpl r8 = com.android.systemui.user.data.repository.UserRepositoryImpl.this
                kotlinx.coroutines.CoroutineDispatcher r8 = com.android.systemui.user.data.repository.UserRepositoryImpl.access$getBackgroundDispatcher$p(r8)
                com.android.systemui.user.data.repository.UserRepositoryImpl$refreshUsers$1$mainUser$1 r1 = new com.android.systemui.user.data.repository.UserRepositoryImpl$refreshUsers$1$mainUser$1
                com.android.systemui.user.data.repository.UserRepositoryImpl r3 = com.android.systemui.user.data.repository.UserRepositoryImpl.this
                r1.<init>(r3, r4)
                r7.L$0 = r4
                r7.label = r2
                java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r1, r7)
                if (r8 != r0) goto L7e
            L7d:
                return r0
            L7e:
                android.os.UserHandle r8 = (android.os.UserHandle) r8
                if (r8 == 0) goto L8a
                com.android.systemui.user.data.repository.UserRepositoryImpl r7 = com.android.systemui.user.data.repository.UserRepositoryImpl.this
                int r8 = r8.getIdentifier()
                r7.mainUserId = r8
            L8a:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.data.repository.UserRepositoryImpl.C17021.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, com.android.systemui.user.data.model.SelectionStatus] */
    public UserRepositoryImpl(Context context, Resources resources, UserManager userManager, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, GlobalSettings globalSettings, UserTracker userTracker, DevicePolicyManager devicePolicyManager, BroadcastDispatcher broadcastDispatcher, ActivityManager activityManager, UserIconProvider userIconProvider) {
        this.appContext = context;
        this.resources = resources;
        this.manager = userManager;
        this.applicationScope = coroutineScope;
        this.mainDispatcher = coroutineDispatcher;
        this.backgroundDispatcher = coroutineDispatcher2;
        this.globalSettings = globalSettings;
        this.tracker = userTracker;
        this.devicePolicyManager = devicePolicyManager;
        this.broadcastDispatcher = broadcastDispatcher;
        this.activityManager = activityManager;
        this.userIconProvider = userIconProvider;
        Flow flowOnStart = FlowKt.onStart(SettingsProxyExt.INSTANCE.observerFlow(globalSettings, SETTING_SIMPLE_USER_SWITCHER, "add_users_when_locked", QsSettingsValueProxy.USER_SWITCHER_ENABLED), new UserRepositoryImpl$_userSwitcherSettings$1(2, null));
        boolean z = false;
        z = false;
        UserRepositoryImpl$special$$inlined$map$1 userRepositoryImpl$special$$inlined$map$1 = new UserRepositoryImpl$special$$inlined$map$1(z ? 1 : 0);
        userRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        userRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(userRepositoryImpl$special$$inlined$map$1, coroutineScope, companion.getEagerly(), (UserSwitcherSettingsModel) CoroutineTracingKt.runBlockingTraced$default(null, new UserRepositoryImpl$_userSwitcherSettings$3(this, null), 3));
        this._userSwitcherSettings = stateFlowStateIn;
        this.userSwitcherSettings = stateFlowStateIn;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._userInfos = MutableStateFlow;
        this.userInfos = FlowKt.filterNotNull(MutableStateFlow);
        this.mainUserId = -10000;
        this.lastSelectedNonGuestUserId = -10000;
        this.isGuestUserAutoCreated = context.getResources().getBoolean(R.bool.config_notificationReviewPermissions);
        this.isGuestUserResetting = false;
        this.isGuestUserCreationScheduled = new AtomicBoolean();
        this.isStatusBarUserChipEnabled = context.getResources().getBoolean(com.android.systemui.R.bool.flag_user_switcher_chip);
        this.secondaryUserId = -10000;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = SelectionStatus.SELECTION_COMPLETE;
        this.selectedUser = FlowKt.stateIn(FlowKt.onEach(FlowConflatedKt.conflatedCallbackFlow(new UserRepositoryImpl$selectedUser$1$1(this, ref$ObjectRef, null)), new UserRepositoryImpl$selectedUser$1$2(this, null)), coroutineScope, companion.getEagerly(), new SelectedUserModel(userTracker.getUserInfo(), (SelectionStatus) ref$ObjectRef.element));
        StateFlow selectedUser = getSelectedUser();
        UserRepositoryImpl$special$$inlined$map$2 userRepositoryImpl$special$$inlined$map$2 = new UserRepositoryImpl$special$$inlined$map$2();
        userRepositoryImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = selectedUser;
        VarHandle.storeStoreFence();
        this.selectedUserInfo = userRepositoryImpl$special$$inlined$map$2;
        this.devicePolicyManagerStateChangeEvents = FlowKt.onStart(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("android.app.action.DEVICE_POLICY_MANAGER_STATE_CHANGED"), (UserHandle) null, 0, (String) null, 14), new UserRepositoryImpl$devicePolicyManagerStateChangeEvents$1(2, null));
        Flow flowFlatMapLatestConflated = LatestConflatedKt.flatMapLatestConflated(getSelectedUser(), new AnonymousClass1(null));
        SharingStarted eagerly = companion.getEagerly();
        Boolean bool = Boolean.FALSE;
        this.isPolicyManagerLogoutEnabled = FlowKt.stateIn(flowFlatMapLatestConflated, coroutineScope, eagerly, bool);
        StateFlow selectedUser2 = getSelectedUser();
        UserRepositoryImpl$special$$inlined$map$3 userRepositoryImpl$special$$inlined$map$3 = new UserRepositoryImpl$special$$inlined$map$3(z ? 1 : 0);
        userRepositoryImpl$special$$inlined$map$3.$this_unsafeTransform$inlined = selectedUser2;
        userRepositoryImpl$special$$inlined$map$3.this$0 = this;
        VarHandle.storeStoreFence();
        this.isUserManagerLogoutEnabled = FlowKt.stateIn(userRepositoryImpl$special$$inlined$map$3, coroutineScope, companion.getEagerly(), bool);
        StateFlow selectedUser3 = getSelectedUser();
        UserRepositoryImpl$special$$inlined$map$3 userRepositoryImpl$special$$inlined$map$32 = new UserRepositoryImpl$special$$inlined$map$3(1);
        userRepositoryImpl$special$$inlined$map$32.$this_unsafeTransform$inlined = selectedUser3;
        userRepositoryImpl$special$$inlined$map$32.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(userRepositoryImpl$special$$inlined$map$32);
        SharingStarted lazily = companion.getLazily();
        SelectedUserModel selectedUserModel = (SelectedUserModel) getSelectedUser().getValue();
        if (selectedUserModel.getUserInfo().id == 0 && !selectedUserModel.getUserInfo().isFull()) {
            z = true;
        }
        this.isCurrentUserHeadlessSystemUser = FlowKt.stateIn(flowDistinctUntilChanged, coroutineScope, lazily, Boolean.valueOf(z));
    }

    public static final Object access$getUnlockedState(UserRepositoryImpl userRepositoryImpl, UserHandle userHandle, ContinuationImpl continuationImpl) {
        return BuildersKt.withContext(userRepositoryImpl.backgroundDispatcher, new UserRepositoryImpl$getUnlockedState$2(userHandle, userRepositoryImpl, null), continuationImpl);
    }

    public final void clearUserImageCacheForUser(int i) {
        this.userIconProvider.clearCacheForUser(i);
    }

    @Override // com.android.systemui.user.data.repository.UserRepository
    public /* bridge */ /* synthetic */ Flow getHasMultipleFullUsers() {
        return super.getHasMultipleFullUsers();
    }

    @Override // com.android.systemui.user.data.repository.UserRepository
    public int getLastSelectedNonGuestUserId() {
        return this.lastSelectedNonGuestUserId;
    }

    @Override // com.android.systemui.user.data.repository.UserRepository
    public Object getMainUserId(Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(null), continuation);
    }

    @Override // com.android.systemui.user.data.repository.UserRepository
    public int getSecondaryUserId() {
        return this.secondaryUserId;
    }

    @Override // com.android.systemui.user.data.repository.UserRepository
    public StateFlow getSelectedUser() {
        return this.selectedUser;
    }

    @Override // com.android.systemui.user.data.repository.UserRepository
    public UserInfo getSelectedUserInfo() {
        return ((SelectedUserModel) getSelectedUser().getValue()).getUserInfo();
    }

    @Override // com.android.systemui.user.data.repository.UserRepository
    public Object getUserImage(int i, int i2, Continuation continuation) {
        return this.userIconProvider.getUserImage(i, i2, continuation);
    }

    @Override // com.android.systemui.user.data.repository.UserRepository
    public Flow getUserInfos() {
        return this.userInfos;
    }

    @Override // com.android.systemui.user.data.repository.UserRepository
    public Flow getUserSwitcherSettings() {
        return this.userSwitcherSettings;
    }

    @Override // com.android.systemui.user.data.repository.UserRepository
    public StateFlow isCurrentUserHeadlessSystemUser() {
        return this.isCurrentUserHeadlessSystemUser;
    }

    @Override // com.android.systemui.user.data.repository.UserRepository
    public AtomicBoolean isGuestUserCreationScheduled() {
        return this.isGuestUserCreationScheduled;
    }

    @Override // com.android.systemui.user.data.repository.UserRepository
    public StateFlow isPolicyManagerLogoutEnabled() {
        return this.isPolicyManagerLogoutEnabled;
    }

    public final boolean isSimpleUserSwitcher() {
        return ((UserSwitcherSettingsModel) this._userSwitcherSettings.getValue()).isSimpleUserSwitcher;
    }

    @Override // com.android.systemui.user.data.repository.UserRepository
    public StateFlow isUserManagerLogoutEnabled() {
        return this.isUserManagerLogoutEnabled;
    }

    public final boolean isUserSwitcherEnabled() {
        return ((UserSwitcherSettingsModel) this._userSwitcherSettings.getValue()).isUserSwitcherEnabled;
    }

    @Override // com.android.systemui.user.data.repository.UserRepository
    public Flow isUserUnlocked(UserHandle userHandle) {
        Flow flowBroadcastFlow$default = BroadcastDispatcher.broadcastFlow$default(this.broadcastDispatcher, new IntentFilter("android.intent.action.USER_UNLOCKED"), (UserHandle) null, 0, (String) null, 14);
        UserRepositoryImpl$isUserUnlocked$$inlined$map$1 userRepositoryImpl$isUserUnlocked$$inlined$map$1 = new UserRepositoryImpl$isUserUnlocked$$inlined$map$1();
        userRepositoryImpl$isUserUnlocked$$inlined$map$1.$this_unsafeTransform$inlined = flowBroadcastFlow$default;
        userRepositoryImpl$isUserUnlocked$$inlined$map$1.this$0 = this;
        userRepositoryImpl$isUserUnlocked$$inlined$map$1.$userHandle$inlined = userHandle;
        VarHandle.storeStoreFence();
        return FlowKt.onStart(userRepositoryImpl$isUserUnlocked$$inlined$map$1, new C16992(userHandle, this, null));
    }

    @Override // com.android.systemui.user.data.repository.UserRepository
    @SuppressLint({"MissingPermission"})
    public Object logOutWithPolicyManager(Continuation continuation) {
        Object objWithContext;
        return (((Boolean) isPolicyManagerLogoutEnabled().getValue()).booleanValue() && (objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C17002(null), continuation)) == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.systemui.user.data.repository.UserRepository
    public Object logOutWithUserManager(Continuation continuation) {
        Object objWithContext;
        return (((Boolean) isUserManagerLogoutEnabled().getValue()).booleanValue() && (objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C17012(null), continuation)) == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objWithContext : Unit.INSTANCE;
    }

    public final void refreshUsers() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new C17021(null), 7);
    }

    @Override // com.android.systemui.user.data.repository.UserRepository
    public void setGuestUserResetting(boolean z) {
        this.isGuestUserResetting = z;
    }

    @Override // com.android.systemui.user.data.repository.UserRepository
    public void setRefreshUsersPaused(boolean z) {
    }

    @Override // com.android.systemui.user.data.repository.UserRepository
    public void setSecondaryUserId(int i) {
        this.secondaryUserId = i;
    }

    @Override // com.android.systemui.user.data.repository.UserRepository
    public int getMainUserId() {
        return this.mainUserId;
    }

    @Override // com.android.systemui.user.data.repository.UserRepository
    /* renamed from: getSelectedUserInfo, reason: collision with other method in class and merged with bridge method [inline-methods] */
    public Flow selectedUserInfo() {
        return this.selectedUserInfo;
    }
}
