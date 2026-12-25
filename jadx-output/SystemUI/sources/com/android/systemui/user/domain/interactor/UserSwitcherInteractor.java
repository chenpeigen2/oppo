package com.android.systemui.user.domain.interactor;

import android.R;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.UserInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import android.view.View;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.SystemUISecondaryUserService;
import com.android.systemui.accessibility.keygesture.domain.KeyGestureDialogInteractor$$ExternalSyntheticLambda0;
import com.android.systemui.animation.Expandable;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.Flags;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.process.ProcessWrapper;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.qs.user.UserSwitchDialogController$DialogShower;
import com.android.systemui.telephony.domain.interactor.TelephonyInteractor;
import com.android.systemui.user.CreateUserActivity;
import com.android.systemui.user.data.model.UserSwitcherSettingsModel;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import com.android.systemui.user.data.source.UserRecord;
import com.android.systemui.user.domain.model.ShowDialogRequestModel;
import com.android.systemui.user.legacyhelper.data.LegacyUserDataHelper;
import com.android.systemui.user.shared.model.UserActionModel;
import com.android.systemui.user.utils.MultiUserActionsEvent;
import com.android.systemui.user.utils.MultiUserActionsEventHelper;
import com.android.systemui.util.kotlin.WithPrev;
import com.android.systemui.util.policy.UserRestrictionChecker;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class UserSwitcherInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "UserSwitcherInteractor";
    private final MutableStateFlow _dialogDismissRequests;
    private final MutableStateFlow _dialogShowRequests;
    private final ActivityManager activityManager;
    private final ActivityStarter activityStarter;
    private final Context applicationContext;
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher backgroundDispatcher;
    private final CopyOnWriteArrayList<UserCallback> callbacks = new CopyOnWriteArrayList<>();
    private final Flow dialogDismissRequests;
    private final Flow dialogShowRequests;
    private final FeatureFlags featureFlags;
    private final GuestUserInteractor guestUserInteractor;
    private final HeadlessSystemUserMode headlessSystemUserMode;
    public final boolean isGuestUserAutoCreated;
    public final boolean isGuestUserResetting;
    private final KeyguardInteractor keyguardInteractor;
    private final CoroutineDispatcher mainDispatcher;
    private final UserManager manager;
    private final ProcessWrapper processWrapper;
    private final RefreshUsersScheduler refreshUsersScheduler;
    private final UserRepository repository;
    private final StateFlow selectedUserRecord;
    private final UiEventLogger uiEventLogger;
    private final Flow userInfos;
    private final StateFlow userRecords;
    private final UserRestrictionChecker userRestrictionChecker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSwitcherInteractor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            UserSwitcherInteractor.this.refreshUsersScheduler.refreshIfNotPaused();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(3, (Continuation) obj3);
            anonymousClass4.L$0 = (Intent) obj;
            anonymousClass4.L$1 = (WithPrev) obj2;
            return anonymousClass4.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Intent intent = (Intent) this.L$0;
            WithPrev withPrev = (WithPrev) this.L$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return new Pair(intent, withPrev.getPreviousValue());
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$5, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass5 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public AnonymousClass5(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass5 anonymousClass5 = UserSwitcherInteractor.this.new AnonymousClass5(continuation);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass5) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Pair pair = (Pair) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Intent intent = (Intent) pair.component1();
                UserInfo userInfo = (UserInfo) pair.component2();
                UserSwitcherInteractor userSwitcherInteractor = UserSwitcherInteractor.this;
                this.L$0 = SpillingKt.nullOutSpilledVariable(pair);
                this.L$1 = SpillingKt.nullOutSpilledVariable(intent);
                this.L$2 = SpillingKt.nullOutSpilledVariable(userInfo);
                this.label = 1;
                if (UserSwitcherInteractor.access$onBroadcastReceived(userSwitcherInteractor, intent, userInfo, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface UserCallback {
        default boolean isEvictable() {
            return false;
        }

        void onUserStateChanged();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$canSwitchUsers$1, reason: invalid class name and case insensitive filesystem */
    final class C17111 extends ContinuationImpl {
        int I$0;
        int I$1;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public C17111(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserSwitcherInteractor.this.canSwitchUsers(0, false, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$canSwitchUsers$2, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $selectedUserId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, Continuation continuation) {
            super(2, continuation);
            this.$selectedUserId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSwitcherInteractor.this.new AnonymousClass2(this.$selectedUserId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxInt(UserSwitcherInteractor.this.manager.getUserSwitchability(UserHandle.of(this.$selectedUserId)));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$executeAction$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final /* synthetic */ class C17121 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ((UserSwitcherInteractor) this.receiver).dismissDialog();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$executeAction$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final /* synthetic */ class C17132 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((UserSwitcherInteractor) this.receiver).showDialog((ShowDialogRequestModel) obj);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$executeAction$3, reason: invalid class name */
    /* loaded from: classes7.dex */
    final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ((UserSwitcherInteractor) this.receiver).dismissDialog();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$executeAction$5, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final /* synthetic */ class C17145 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ((UserSwitcherInteractor) this.receiver).dismissDialog();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$exitGuestUser$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final /* synthetic */ class C17151 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((UserSwitcherInteractor) this.receiver).showDialog((ShowDialogRequestModel) obj);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$exitGuestUser$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final /* synthetic */ class C17162 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ((UserSwitcherInteractor) this.receiver).dismissDialog();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$exitGuestUser$3, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final /* synthetic */ class C17173 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((UserSwitcherInteractor) this.receiver).switchUser(((Number) obj).intValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$isAnyUserUnlocked$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C17181 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C17181(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserSwitcherInteractor.this.isAnyUserUnlocked(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$notifyCallbacks$1, reason: invalid class name and case insensitive filesystem */
    final class C17191 extends SuspendLambda implements Function2 {
        int label;

        public C17191(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSwitcherInteractor.this.new C17191(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17191) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            for (UserCallback userCallback : UserSwitcherInteractor.this.callbacks) {
                if (!userCallback.isEvictable()) {
                    userCallback.onUserStateChanged();
                }
            }
            CollectionsKt__MutableCollectionsKt.removeAll((List) UserSwitcherInteractor.this.callbacks, (Function1) new UserSwitcherInteractor$notifyCallbacks$1$$ExternalSyntheticLambda0());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$removeGuestUser$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C17201 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $guestUserId;
        final /* synthetic */ int $targetUserId;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$removeGuestUser$1$1, reason: invalid class name and collision with other inner class name */
        final /* synthetic */ class C05901 extends FunctionReferenceImpl implements Function1 {
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((UserSwitcherInteractor) this.receiver).showDialog((ShowDialogRequestModel) obj);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$removeGuestUser$1$2, reason: invalid class name */
        final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ((UserSwitcherInteractor) this.receiver).dismissDialog();
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$removeGuestUser$1$3, reason: invalid class name */
        final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1 {
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((UserSwitcherInteractor) this.receiver).switchUser(((Number) obj).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17201(int i, int i2, Continuation continuation) {
            super(2, continuation);
            this.$guestUserId = i;
            this.$targetUserId = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSwitcherInteractor.this.new C17201(this.$guestUserId, this.$targetUserId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17201) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                GuestUserInteractor guestUserInteractor = UserSwitcherInteractor.this.guestUserInteractor;
                int i2 = this.$guestUserId;
                int i3 = this.$targetUserId;
                C05901 c05901 = new C05901(1, UserSwitcherInteractor.this, UserSwitcherInteractor.class, "showDialog", "showDialog(Lcom/android/systemui/user/domain/model/ShowDialogRequestModel;)V", 0);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(0, UserSwitcherInteractor.this, UserSwitcherInteractor.class, "dismissDialog", "dismissDialog()V", 0);
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(1, UserSwitcherInteractor.this, UserSwitcherInteractor.class, "switchUser", "switchUser(I)V", 0);
                this.label = 1;
                if (guestUserInteractor.remove(i2, i3, c05901, anonymousClass2, anonymousClass3, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$selectUser$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final /* synthetic */ class C17211 extends FunctionReferenceImpl implements Function3 {
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            ((UserSwitcherInteractor) this.receiver).exitGuestUser(((Number) obj).intValue(), ((Number) obj2).intValue(), ((Boolean) obj3).booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$selectUser$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final /* synthetic */ class C17222 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ((UserSwitcherInteractor) this.receiver).dismissDialog();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$selectUser$3, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final /* synthetic */ class C17233 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ((UserSwitcherInteractor) this.receiver).dismissDialog();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$switchUser$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C17241 extends SuspendLambda implements Function2 {
        final /* synthetic */ Runnable $runnable;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$switchUser$1$1, reason: invalid class name and collision with other inner class name */
        final class C05911 extends SuspendLambda implements Function2 {
            final /* synthetic */ Runnable $runnable;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05911(Runnable runnable, Continuation continuation) {
                super(2, continuation);
                this.$runnable = runnable;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C05911(this.$runnable, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05911) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                this.$runnable.run();
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17241(Runnable runnable, Continuation continuation) {
            super(2, continuation);
            this.$runnable = runnable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSwitcherInteractor.this.new C17241(this.$runnable, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17241) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcher = UserSwitcherInteractor.this.backgroundDispatcher;
                C05911 c05911 = new C05911(this.$runnable, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcher, c05911, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$toUserModel$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C17251 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C17251(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserSwitcherInteractor.this.toUserModel(null, 0, false, this);
        }
    }

    public UserSwitcherInteractor(Context context, UserRepository userRepository, ActivityStarter activityStarter, KeyguardInteractor keyguardInteractor, FeatureFlags featureFlags, UserManager userManager, HeadlessSystemUserMode headlessSystemUserMode, CoroutineScope coroutineScope, TelephonyInteractor telephonyInteractor, BroadcastDispatcher broadcastDispatcher, KeyguardUpdateMonitor keyguardUpdateMonitor, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, ActivityManager activityManager, RefreshUsersScheduler refreshUsersScheduler, GuestUserInteractor guestUserInteractor, UiEventLogger uiEventLogger, UserRestrictionChecker userRestrictionChecker, ProcessWrapper processWrapper) {
        this.applicationContext = context;
        this.repository = userRepository;
        this.activityStarter = activityStarter;
        this.keyguardInteractor = keyguardInteractor;
        this.featureFlags = featureFlags;
        this.manager = userManager;
        this.headlessSystemUserMode = headlessSystemUserMode;
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.mainDispatcher = coroutineDispatcher2;
        this.activityManager = activityManager;
        this.refreshUsersScheduler = refreshUsersScheduler;
        this.guestUserInteractor = guestUserInteractor;
        this.uiEventLogger = uiEventLogger;
        this.userRestrictionChecker = userRestrictionChecker;
        this.processWrapper = processWrapper;
        Flow userInfos = userRepository.getUserInfos();
        UserSwitcherInteractor$special$$inlined$map$1 userSwitcherInteractor$special$$inlined$map$1 = new UserSwitcherInteractor$special$$inlined$map$1();
        userSwitcherInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = userInfos;
        VarHandle.storeStoreFence();
        this.userInfos = userSwitcherInteractor$special$$inlined$map$1;
        Flow flowOnEach = FlowKt.onEach(FlowKt.flowOn(FlowKt.combine(userSwitcherInteractor$special$$inlined$map$1, userRepository.selectedUserInfo(), getActions(), userRepository.getUserSwitcherSettings(), new UserSwitcherInteractor$userRecords$1(this, null)), coroutineDispatcher), new UserSwitcherInteractor$userRecords$2(this, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.userRecords = FlowKt.stateIn(flowOnEach, coroutineScope, companion.getEagerly(), new ArrayList());
        Flow flowSelectedUserInfo = userRepository.selectedUserInfo();
        UserSwitcherInteractor$special$$inlined$map$2 userSwitcherInteractor$special$$inlined$map$2 = new UserSwitcherInteractor$special$$inlined$map$2(0);
        userSwitcherInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = flowSelectedUserInfo;
        userSwitcherInteractor$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.selectedUserRecord = FlowKt.stateIn(userSwitcherInteractor$special$$inlined$map$2, coroutineScope, companion.getEagerly(), null);
        this.isGuestUserAutoCreated = guestUserInteractor.isGuestUserAutoCreated;
        this.isGuestUserResetting = guestUserInteractor.isGuestUserResetting;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._dialogShowRequests = MutableStateFlow;
        this.dialogShowRequests = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._dialogDismissRequests = MutableStateFlow2;
        this.dialogDismissRequests = FlowKt.asStateFlow(MutableStateFlow2);
        refreshUsersScheduler.refreshIfNotPaused();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(telephonyInteractor.getCallState()), new AnonymousClass1(null)), coroutineScope);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.USER_ADDED");
        intentFilter.addAction("android.intent.action.USER_REMOVED");
        intentFilter.addAction("android.intent.action.USER_INFO_CHANGED");
        intentFilter.addAction("android.intent.action.USER_SWITCHED");
        intentFilter.addAction("android.intent.action.USER_STOPPED");
        intentFilter.addAction("android.intent.action.USER_UNLOCKED");
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        FlowKt.launchIn(FlowKt.onEach(FlowKt.combine(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, intentFilter, UserHandle.SYSTEM, 0, new KeyGestureDialogInteractor$$ExternalSyntheticLambda0(), 12), com.android.systemui.util.kotlin.FlowKt.pairwise(userRepository.selectedUserInfo(), null), new AnonymousClass4(3, null)), new AnonymousClass5(null)), coroutineScope);
        restartSecondaryService(userRepository.getSelectedUserInfo().id);
    }

    public static final boolean access$canCreateGuestUser(UserSwitcherInteractor userSwitcherInteractor, UserSwitcherSettingsModel userSwitcherSettingsModel, boolean z) {
        return userSwitcherInteractor.guestUserInteractor.isGuestUserAutoCreated || UserActionsUtil.INSTANCE.canCreateGuest(userSwitcherInteractor.manager, userSwitcherInteractor.repository, userSwitcherSettingsModel.isUserSwitcherEnabled, z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$onBroadcastReceived(com.android.systemui.user.domain.interactor.UserSwitcherInteractor r6, android.content.Intent r7, android.content.pm.UserInfo r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r6.getClass()
            boolean r0 = r9 instanceof com.android.systemui.user.domain.interactor.UserSwitcherInteractor$onBroadcastReceived$1
            if (r0 == 0) goto L16
            r0 = r9
            com.android.systemui.user.domain.interactor.UserSwitcherInteractor$onBroadcastReceived$1 r0 = (com.android.systemui.user.domain.interactor.UserSwitcherInteractor$onBroadcastReceived$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.user.domain.interactor.UserSwitcherInteractor$onBroadcastReceived$1 r0 = new com.android.systemui.user.domain.interactor.UserSwitcherInteractor$onBroadcastReceived$1
            r0.<init>(r6, r9)
        L1b:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L35
            java.lang.Object r7 = r0.L$1
            android.content.pm.UserInfo r7 = (android.content.pm.UserInfo) r7
            java.lang.Object r7 = r0.L$0
            android.content.Intent r7 = (android.content.Intent) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto Lc4
        L35:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L3c:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.String r9 = r7.getAction()
            if (r9 == 0) goto Lc4
            int r2 = r9.hashCode()
            r4 = -10000(0xffffffffffffd8f0, float:NaN)
            java.lang.String r5 = "android.intent.extra.user_handle"
            switch(r2) {
                case -2061058799: goto Lae;
                case -201513518: goto La5;
                case -19011148: goto L9e;
                case 833559602: goto L8e;
                case 959232034: goto L52;
                default: goto L50;
            }
        L50:
            goto Lc4
        L52:
            java.lang.String r2 = "android.intent.action.USER_SWITCHED"
            boolean r9 = r9.equals(r2)
            if (r9 != 0) goto L5c
            goto Lc4
        L5c:
            r6.dismissDialog()
            r9 = -1
            int r9 = r7.getIntExtra(r5, r9)
            if (r8 == 0) goto L6b
            int r2 = r8.id
            if (r2 != r9) goto L6b
            goto L71
        L6b:
            r6.notifyCallbacks()
            r6.restartSecondaryService(r9)
        L71:
            com.android.systemui.user.domain.interactor.GuestUserInteractor r2 = r6.guestUserInteractor
            boolean r4 = r2.isGuestUserAutoCreated
            if (r4 == 0) goto Lc4
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r7
            r0.I$0 = r9
            r0.label = r3
            java.lang.Object r7 = r2.guaranteePresent(r0)
            if (r7 != r1) goto Lc4
            return r1
        L8e:
            java.lang.String r8 = "android.intent.action.USER_UNLOCKED"
            boolean r8 = r9.equals(r8)
            if (r8 != 0) goto L97
            goto Lc4
        L97:
            int r7 = r7.getIntExtra(r5, r4)
            if (r7 != 0) goto Lc9
            goto Lc4
        L9e:
            java.lang.String r7 = "android.intent.action.LOCALE_CHANGED"
            boolean r7 = r9.equals(r7)
            goto Lc4
        La5:
            java.lang.String r8 = "android.intent.action.USER_INFO_CHANGED"
            boolean r8 = r9.equals(r8)
            if (r8 != 0) goto Lb7
            goto Lc4
        Lae:
            java.lang.String r8 = "android.intent.action.USER_REMOVED"
            boolean r8 = r9.equals(r8)
            if (r8 != 0) goto Lb7
            goto Lc4
        Lb7:
            int r7 = r7.getIntExtra(r5, r4)
            if (r7 == r4) goto Lc4
            com.android.systemui.user.data.repository.UserRepository r8 = r6.repository
            com.android.systemui.user.data.repository.UserRepositoryImpl r8 = (com.android.systemui.user.data.repository.UserRepositoryImpl) r8
            r8.clearUserImageCacheForUser(r7)
        Lc4:
            com.android.systemui.user.domain.interactor.RefreshUsersScheduler r6 = r6.refreshUsersScheduler
            r6.unpauseAndRefresh()
        Lc9:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.domain.interactor.UserSwitcherInteractor.access$onBroadcastReceived(com.android.systemui.user.domain.interactor.UserSwitcherInteractor, android.content.Intent, android.content.pm.UserInfo, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$toRecord(com.android.systemui.user.domain.interactor.UserSwitcherInteractor r12, android.content.pm.UserInfo r13, int r14, kotlin.coroutines.jvm.internal.ContinuationImpl r15) {
        /*
            r12.getClass()
            boolean r0 = r15 instanceof com.android.systemui.user.domain.interactor.UserSwitcherInteractor$toRecord$1
            if (r0 == 0) goto L16
            r0 = r15
            com.android.systemui.user.domain.interactor.UserSwitcherInteractor$toRecord$1 r0 = (com.android.systemui.user.domain.interactor.UserSwitcherInteractor$toRecord$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.user.domain.interactor.UserSwitcherInteractor$toRecord$1 r0 = new com.android.systemui.user.domain.interactor.UserSwitcherInteractor$toRecord$1
            r0.<init>(r12, r15)
        L1b:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L5b
            if (r2 == r5) goto L51
            if (r2 != r4) goto L4a
            int r12 = r0.I$1
            java.lang.Object r13 = r0.L$4
            android.graphics.Bitmap r13 = (android.graphics.Bitmap) r13
            java.lang.Object r14 = r0.L$3
            android.os.UserManager r14 = (android.os.UserManager) r14
            java.lang.Object r1 = r0.L$2
            android.content.Context r1 = (android.content.Context) r1
            java.lang.Object r2 = r0.L$1
            android.graphics.drawable.Drawable r2 = (android.graphics.drawable.Drawable) r2
            java.lang.Object r0 = r0.L$0
            android.content.pm.UserInfo r0 = (android.content.pm.UserInfo) r0
            kotlin.ResultKt.throwOnFailure(r15)
            r8 = r13
            r7 = r14
            r9 = r0
            r6 = r1
            goto La6
        L4a:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
            r12 = 0
            return r12
        L51:
            int r14 = r0.I$0
            java.lang.Object r13 = r0.L$0
            android.content.pm.UserInfo r13 = (android.content.pm.UserInfo) r13
            kotlin.ResultKt.throwOnFailure(r15)
            goto L75
        L5b:
            kotlin.ResultKt.throwOnFailure(r15)
            com.android.systemui.user.data.repository.UserRepository r15 = r12.repository
            int r2 = r13.id
            android.content.Context r6 = r12.applicationContext
            int r6 = com.android.systemui.user.legacyhelper.data.LegacyUserDataHelper.getAvatarSize(r6)
            r0.L$0 = r13
            r0.I$0 = r14
            r0.label = r5
            java.lang.Object r15 = r15.getUserImage(r2, r6, r0)
            if (r15 != r1) goto L75
            goto La0
        L75:
            android.graphics.drawable.Drawable r15 = (android.graphics.drawable.Drawable) r15
            android.content.Context r2 = r12.applicationContext
            android.os.UserManager r6 = r12.manager
            android.graphics.Bitmap r7 = com.android.systemui.util.HeadsUpToZoomUtils.drawableToBitmap(r15)
            int r8 = r13.id
            if (r8 != r14) goto L85
            r8 = r5
            goto L86
        L85:
            r8 = r3
        L86:
            r0.L$0 = r13
            java.lang.Object r15 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r15)
            r0.L$1 = r15
            r0.L$2 = r2
            r0.L$3 = r6
            r0.L$4 = r7
            r0.I$0 = r14
            r0.I$1 = r8
            r0.label = r4
            java.lang.Object r15 = r12.canSwitchUsers(r14, r3, r0)
            if (r15 != r1) goto La1
        La0:
            return r1
        La1:
            r9 = r13
            r12 = r8
            r8 = r7
            r7 = r6
            r6 = r2
        La6:
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r11 = r15.booleanValue()
            if (r12 == 0) goto Lb0
            r10 = r5
            goto Lb1
        Lb0:
            r10 = r3
        Lb1:
            com.android.systemui.user.data.source.UserRecord r12 = com.android.systemui.user.legacyhelper.data.LegacyUserDataHelper.createRecord(r6, r7, r8, r9, r10, r11)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.domain.interactor.UserSwitcherInteractor.access$toRecord(com.android.systemui.user.domain.interactor.UserSwitcherInteractor, android.content.pm.UserInfo, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0091, code lost:
    
        if (r7 == r4) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x013d -> B:41:0x013f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$toUserModels(com.android.systemui.user.domain.interactor.UserSwitcherInteractor r16, java.util.List r17, int r18, boolean r19, kotlin.coroutines.jvm.internal.ContinuationImpl r20) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.domain.interactor.UserSwitcherInteractor.access$toUserModels(com.android.systemui.user.domain.interactor.UserSwitcherInteractor, java.util.List, int, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSupervisedUserPackageName() {
        return this.applicationContext.getString(R.string.dream_preview_title);
    }

    public static /* synthetic */ void showUserSwitcher$default(UserSwitcherInteractor userSwitcherInteractor, Expandable expandable, Context context, int i) {
        if ((i & 2) != 0) {
            context = null;
        }
        userSwitcherInteractor.showUserSwitcher(expandable, context, null);
    }

    public final void addCallback(UserCallback userCallback) {
        this.callbacks.add(userCallback);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a5, code lost:
    
        if (r13 == r1) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object canSwitchUsers(int r11, boolean r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof com.android.systemui.user.domain.interactor.UserSwitcherInteractor.C17111
            if (r0 == 0) goto L13
            r0 = r13
            com.android.systemui.user.domain.interactor.UserSwitcherInteractor$canSwitchUsers$1 r0 = (com.android.systemui.user.domain.interactor.UserSwitcherInteractor.C17111) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.user.domain.interactor.UserSwitcherInteractor$canSwitchUsers$1 r0 = new com.android.systemui.user.domain.interactor.UserSwitcherInteractor$canSwitchUsers$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 0
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L4a
            if (r2 == r7) goto L42
            if (r2 == r6) goto L38
            if (r2 != r5) goto L32
            kotlin.ResultKt.throwOnFailure(r13)
            goto La8
        L32:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            return r4
        L38:
            boolean r11 = r0.Z$1
            boolean r12 = r0.Z$0
            int r2 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r13)
            goto L7e
        L42:
            boolean r12 = r0.Z$0
            int r11 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r13)
            goto L61
        L4a:
            kotlin.ResultKt.throwOnFailure(r13)
            kotlinx.coroutines.CoroutineDispatcher r13 = r10.backgroundDispatcher
            com.android.systemui.user.domain.interactor.UserSwitcherInteractor$canSwitchUsers$isHeadlessSystemUserMode$1 r2 = new com.android.systemui.user.domain.interactor.UserSwitcherInteractor$canSwitchUsers$isHeadlessSystemUserMode$1
            r2.<init>(r10, r4)
            r0.I$0 = r11
            r0.Z$0 = r12
            r0.label = r7
            java.lang.Object r13 = kotlinx.coroutines.BuildersKt.withContext(r13, r2, r0)
            if (r13 != r1) goto L61
            goto La7
        L61:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r12 == 0) goto L8b
            if (r13 == 0) goto L8b
            r0.I$0 = r11
            r0.Z$0 = r12
            r0.Z$1 = r13
            r0.label = r6
            java.lang.Object r2 = r10.isAnyUserUnlocked(r0)
            if (r2 != r1) goto L7a
            goto La7
        L7a:
            r9 = r2
            r2 = r11
            r11 = r13
            r13 = r9
        L7e:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L89
            r13 = r11
            r11 = r2
            goto L8b
        L89:
            r13 = r3
            goto L8e
        L8b:
            r2 = r11
            r11 = r13
            r13 = r7
        L8e:
            if (r13 == 0) goto Lb1
            kotlinx.coroutines.CoroutineDispatcher r6 = r10.backgroundDispatcher
            com.android.systemui.user.domain.interactor.UserSwitcherInteractor$canSwitchUsers$2 r8 = new com.android.systemui.user.domain.interactor.UserSwitcherInteractor$canSwitchUsers$2
            r8.<init>(r2, r4)
            r0.I$0 = r2
            r0.Z$0 = r12
            r0.Z$1 = r11
            r0.I$1 = r13
            r0.label = r5
            java.lang.Object r13 = kotlinx.coroutines.BuildersKt.withContext(r6, r8, r0)
            if (r13 != r1) goto La8
        La7:
            return r1
        La8:
            java.lang.Number r13 = (java.lang.Number) r13
            int r10 = r13.intValue()
            if (r10 != 0) goto Lb1
            r3 = r7
        Lb1:
            java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.domain.interactor.UserSwitcherInteractor.canSwitchUsers(int, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void dismissDialog() {
        this._dialogDismissRequests.setValue(Unit.INSTANCE);
    }

    public final void dump(PrintWriter printWriter) {
        int i;
        int i2;
        printWriter.println("UserInteractor state:");
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("  lastSelectedNonGuestUserId=", this.repository.getLastSelectedNonGuestUserId(), printWriter);
        Iterable iterable = (Iterable) this.userRecords.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (((UserRecord) obj).info != null) {
                arrayList.add(obj);
            }
        }
        Iterable iterable2 = (Iterable) this.userRecords.getValue();
        if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
            i = 0;
        } else {
            Iterator it = iterable2.iterator();
            i = 0;
            while (it.hasNext()) {
                if (LegacyUserDataHelper.INSTANCE.isUser((UserRecord) it.next()) && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                    throw null;
                }
            }
        }
        printWriter.println("  userCount=" + i);
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            printWriter.println("    " + arrayList.get(i3));
        }
        Iterable iterable3 = (Iterable) this.userRecords.getValue();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : iterable3) {
            if (((UserRecord) obj2).info == null) {
                arrayList2.add(obj2);
            }
        }
        Iterable iterable4 = (Iterable) this.userRecords.getValue();
        if ((iterable4 instanceof Collection) && ((Collection) iterable4).isEmpty()) {
            i2 = 0;
        } else {
            Iterator it2 = iterable4.iterator();
            i2 = 0;
            while (it2.hasNext()) {
                if (!LegacyUserDataHelper.INSTANCE.isUser((UserRecord) it2.next()) && (i2 = i2 + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                    throw null;
                }
            }
        }
        printWriter.println("  actionCount=" + i2);
        int size2 = arrayList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            printWriter.println("    " + arrayList2.get(i4));
        }
        printWriter.println("isSimpleUserSwitcher=" + isSimpleUserSwitcher());
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "isUserSwitcherEnabled=", isUserSwitcherEnabled());
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "isGuestUserAutoCreated=", this.isGuestUserAutoCreated);
    }

    public final void executeAction(UserActionModel userActionModel, UserSwitchDialogController$DialogShower userSwitchDialogController$DialogShower) {
        int iOrdinal = userActionModel.ordinal();
        if (iOrdinal == 0) {
            this.uiEventLogger.log(MultiUserActionsEvent.CREATE_GUEST_FROM_USER_SWITCHER);
            if (((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getUserSwitcherControllerHelperEx().confirmSwitchToGuest(null, 0, new C17121(0, this, UserSwitcherInteractor.class, "dismissDialog", "dismissDialog()V", 0))) {
                return;
            }
            GuestUserInteractor guestUserInteractor = this.guestUserInteractor;
            C17132 c17132 = new C17132(1, this, UserSwitcherInteractor.class, "showDialog", "showDialog(Lcom/android/systemui/user/domain/model/ShowDialogRequestModel;)V", 0);
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(0, this, UserSwitcherInteractor.class, "dismissDialog", "dismissDialog()V", 0);
            UserSwitcherInteractor$$ExternalSyntheticLambda0 userSwitcherInteractor$$ExternalSyntheticLambda0 = new UserSwitcherInteractor$$ExternalSyntheticLambda0();
            userSwitcherInteractor$$ExternalSyntheticLambda0.f$0 = this;
            userSwitcherInteractor$$ExternalSyntheticLambda0.f$1 = userSwitchDialogController$DialogShower;
            VarHandle.storeStoreFence();
            guestUserInteractor.createAndSwitchTo(c17132, anonymousClass3, userSwitcherInteractor$$ExternalSyntheticLambda0);
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                this.uiEventLogger.log(MultiUserActionsEvent.CREATE_RESTRICTED_USER_FROM_USER_SWITCHER);
                dismissDialog();
                this.activityStarter.startActivity(new Intent().setAction("android.os.action.CREATE_SUPERVISED_USER").setPackage(getSupervisedUserPackageName()).addFlags(268435456), true);
                return;
            } else if (iOrdinal == 3) {
                this.activityStarter.startActivity(new Intent("android.settings.USER_SETTINGS"), true);
                return;
            } else {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
        }
        this.uiEventLogger.log(MultiUserActionsEvent.CREATE_USER_FROM_USER_SWITCHER);
        UserInfo selectedUserInfo = this.repository.getSelectedUserInfo();
        if (((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getUserSwitcherControllerHelperEx().addUserDialog(this.applicationContext, new C17145(0, this, UserSwitcherInteractor.class, "dismissDialog", "dismissDialog()V", 0))) {
            return;
        }
        dismissDialog();
        ActivityStarter activityStarter = this.activityStarter;
        Context context = this.applicationContext;
        boolean zIsKeyguardCurrentlyShowing = this.keyguardInteractor.isKeyguardCurrentlyShowing();
        int i = CreateUserActivity.$r8$clinit;
        Intent intent = new Intent(context, (Class<?>) CreateUserActivity.class);
        intent.addFlags(335544320);
        intent.putExtra("extra_is_keyguard_showing", zIsKeyguardCurrentlyShowing);
        activityStarter.startActivity(intent, true, null, true, selectedUserInfo.getUserHandle());
    }

    public final void exitGuestUser(int i, int i2, boolean z) {
        this.guestUserInteractor.exit(i, i2, z, new C17151(1, this, UserSwitcherInteractor.class, "showDialog", "showDialog(Lcom/android/systemui/user/domain/model/ShowDialogRequestModel;)V", 0), new C17162(0, this, UserSwitcherInteractor.class, "dismissDialog", "dismissDialog()V", 0), new C17173(1, this, UserSwitcherInteractor.class, "switchUser", "switchUser(I)V", 0));
    }

    public final Flow getActions() {
        return FlowKt.flowOn(FlowKt.combine(this.repository.selectedUserInfo(), this.userInfos, this.repository.getUserSwitcherSettings(), this.keyguardInteractor.isKeyguardShowing(), new UserSwitcherInteractor$actions$1(this, null)), this.backgroundDispatcher);
    }

    public final Flow getDialogDismissRequests() {
        return this.dialogDismissRequests;
    }

    public final Flow getDialogShowRequests() {
        return this.dialogShowRequests;
    }

    public final Flow getSelectedUser() {
        Flow flowSelectedUserInfo = this.repository.selectedUserInfo();
        UserSwitcherInteractor$special$$inlined$map$2 userSwitcherInteractor$special$$inlined$map$2 = new UserSwitcherInteractor$special$$inlined$map$2(1);
        userSwitcherInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = flowSelectedUserInfo;
        userSwitcherInteractor$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        return userSwitcherInteractor$special$$inlined$map$2;
    }

    public final StateFlow getSelectedUserRecord() {
        return this.selectedUserRecord;
    }

    public final Object getUserImage(int i, boolean z, Continuation continuation) throws Resources.NotFoundException {
        Context context = this.applicationContext;
        if (!z) {
            return this.repository.getUserImage(i, context.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.bouncer_user_switcher_icon_size), continuation);
        }
        Drawable drawable = context.getDrawable(com.android.systemui.R.drawable.ic_account_circle);
        if (drawable != null) {
            return drawable;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
        return null;
    }

    public final StateFlow getUserRecords() {
        return this.userRecords;
    }

    public final Flow getUsers() {
        return FlowKt.combine(this.userInfos, this.repository.selectedUserInfo(), this.repository.getUserSwitcherSettings(), new UserSwitcherInteractor$users$1(this, null));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a4, code lost:
    
        if (r13 == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a4, code lost:
    
        r13 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0096 -> B:27:0x0099). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isAnyUserUnlocked(kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof com.android.systemui.user.domain.interactor.UserSwitcherInteractor.C17181
            if (r0 == 0) goto L13
            r0 = r13
            com.android.systemui.user.domain.interactor.UserSwitcherInteractor$isAnyUserUnlocked$1 r0 = (com.android.systemui.user.domain.interactor.UserSwitcherInteractor.C17181) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.user.domain.interactor.UserSwitcherInteractor$isAnyUserUnlocked$1 r0 = new com.android.systemui.user.domain.interactor.UserSwitcherInteractor$isAnyUserUnlocked$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3f
            if (r2 != r4) goto L39
            int r2 = r0.I$0
            java.lang.Object r6 = r0.L$3
            android.content.pm.UserInfo r6 = (android.content.pm.UserInfo) r6
            java.lang.Object r6 = r0.L$1
            java.util.Iterator r6 = (java.util.Iterator) r6
            java.lang.Object r7 = r0.L$0
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            kotlin.ResultKt.throwOnFailure(r13)
            goto L99
        L39:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
            return r3
        L3f:
            kotlin.ResultKt.throwOnFailure(r13)
            android.os.UserManager r13 = r12.manager
            java.util.List r13 = r13.getAliveUsers()
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            boolean r2 = r13 instanceof java.util.Collection
            if (r2 == 0) goto L59
            r2 = r13
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L59
        L57:
            r4 = r5
            goto La6
        L59:
            java.util.Iterator r2 = r13.iterator()
            r7 = r13
            r6 = r2
            r2 = r5
        L60:
            boolean r13 = r6.hasNext()
            if (r13 == 0) goto L57
            java.lang.Object r13 = r6.next()
            r8 = r13
            android.content.pm.UserInfo r8 = (android.content.pm.UserInfo) r8
            int r9 = r8.id
            if (r9 == 0) goto La3
            kotlinx.coroutines.CoroutineDispatcher r9 = r12.backgroundDispatcher
            com.android.systemui.user.domain.interactor.UserSwitcherInteractor$isAnyUserUnlocked$2$1 r10 = new com.android.systemui.user.domain.interactor.UserSwitcherInteractor$isAnyUserUnlocked$2$1
            r10.<init>(r12, r8, r3)
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r11
            r0.L$1 = r6
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
            r0.L$2 = r13
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$3 = r13
            r0.I$0 = r2
            r0.I$1 = r5
            r0.label = r4
            java.lang.Object r13 = kotlinx.coroutines.BuildersKt.withContext(r9, r10, r0)
            if (r13 != r1) goto L99
            return r1
        L99:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto La3
            r13 = r4
            goto La4
        La3:
            r13 = r5
        La4:
            if (r13 == 0) goto L60
        La6:
            java.lang.Boolean r12 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.domain.interactor.UserSwitcherInteractor.isAnyUserUnlocked(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final boolean isSimpleUserSwitcher() {
        return ((UserRepositoryImpl) this.repository).isSimpleUserSwitcher();
    }

    public final boolean isStatusBarUserChipEnabled() {
        return ((UserRepositoryImpl) this.repository).isStatusBarUserChipEnabled;
    }

    public final boolean isUserSwitcherEnabled() {
        return ((UserRepositoryImpl) this.repository).isUserSwitcherEnabled();
    }

    public final void notifyCallbacks() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new C17191(null), 7);
    }

    public final void onDialogDismissed() {
        this._dialogDismissRequests.setValue(null);
    }

    public final void onDialogShown() {
        this._dialogShowRequests.setValue(null);
    }

    public final void onRecordSelected(UserRecord userRecord, UserSwitchDialogController$DialogShower userSwitchDialogController$DialogShower) {
        LegacyUserDataHelper legacyUserDataHelper = LegacyUserDataHelper.INSTANCE;
        if (!legacyUserDataHelper.isUser(userRecord)) {
            executeAction(legacyUserDataHelper.toUserActionModel(userRecord), userSwitchDialogController$DialogShower);
            return;
        }
        UiEventLogger uiEventLogger = this.uiEventLogger;
        MultiUserActionsEventHelper.Companion companion = MultiUserActionsEventHelper.Companion;
        UserInfo userInfo = userRecord.info;
        if (userInfo == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            return;
        }
        uiEventLogger.log(companion.userSwitchMetric(userInfo));
        UserInfo userInfo2 = userRecord.info;
        if (userInfo2 != null) {
            selectUser(userInfo2.id, userSwitchDialogController$DialogShower);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
        }
    }

    public final void refreshUsers() {
        this.refreshUsersScheduler.refreshIfNotPaused();
    }

    public final void removeCallback(UserCallback userCallback) {
        this.callbacks.remove(userCallback);
    }

    public final void removeGuestUser(int i) {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new C17201(i, -10000, null), 7);
    }

    public final void restartSecondaryService(int i) {
        if (this.manager.isUserRunning(i)) {
            Intent intent = new Intent(this.applicationContext, (Class<?>) SystemUISecondaryUserService.class);
            int secondaryUserId = this.repository.getSecondaryUserId();
            if (secondaryUserId != -10000) {
                this.applicationContext.stopServiceAsUser(intent, UserHandle.of(secondaryUserId));
                this.repository.setSecondaryUserId(-10000);
            }
            this.processWrapper.getClass();
            if (i != Process.myUserHandle().getIdentifier()) {
                this.processWrapper.getClass();
                if (ProcessWrapper.isSystemUser()) {
                    return;
                }
                this.applicationContext.startServiceAsUser(intent, UserHandle.of(i));
                this.repository.setSecondaryUserId(i);
            }
        }
    }

    public final void selectUser(int i, UserSwitchDialogController$DialogShower userSwitchDialogController$DialogShower) {
        Object next;
        UserInfo selectedUserInfo = this.repository.getSelectedUserInfo();
        if (i == selectedUserInfo.id && selectedUserInfo.isGuest()) {
            showDialog(new ShowDialogRequestModel.ShowExitGuestDialog(selectedUserInfo.id, this.repository.getLastSelectedNonGuestUserId(), selectedUserInfo.isEphemeral(), this.keyguardInteractor.isKeyguardCurrentlyShowing(), new C17211(3, this, UserSwitcherInteractor.class, "exitGuestUser", "exitGuestUser(IIZ)V", 0), userSwitchDialogController$DialogShower, new C17222(0, this, UserSwitcherInteractor.class, "dismissDialog", "dismissDialog()V", 0)));
            return;
        }
        if (userSwitchDialogController$DialogShower != null) {
            userSwitchDialogController$DialogShower.dismiss();
        }
        Iterator it = ((Iterable) this.userRecords.getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            UserInfo userInfo = ((UserRecord) next).info;
            if (userInfo != null && i == userInfo.id) {
                break;
            }
        }
        if (((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getUserSwitcherControllerHelperEx().confirmSwitchToNewUser((UserRecord) next, i, new C17233(0, this, UserSwitcherInteractor.class, "dismissDialog", "dismissDialog()V", 0))) {
            return;
        }
        switchUser(i);
    }

    public final void showDialog(ShowDialogRequestModel showDialogRequestModel) {
        this._dialogShowRequests.setValue(showDialogRequestModel);
    }

    public final void showUserSwitcher(Expandable expandable, Context context, View view) {
        if (this.featureFlags.isEnabled(Flags.FULL_SCREEN_USER_SWITCHER)) {
            showDialog(new ShowDialogRequestModel.ShowUserSwitcherFullscreenDialog(expandable, context));
            return;
        }
        if (context == null) {
            context = view != null ? view.getContext() : null;
        }
        showDialog(new ShowDialogRequestModel.ShowUserSwitcherDialog(expandable, context, view));
    }

    public final void switchUser(int i) {
        this.refreshUsersScheduler.pause();
        UserSwitcherInteractor$switchUser$runnable$1 userSwitcherInteractor$switchUser$runnable$1 = new UserSwitcherInteractor$switchUser$runnable$1();
        userSwitcherInteractor$switchUser$runnable$1.this$0 = this;
        userSwitcherInteractor$switchUser$runnable$1.$userId = i;
        VarHandle.storeStoreFence();
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new C17241(userSwitcherInteractor$switchUser$runnable$1, null), 7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Type inference failed for: r18v0, types: [com.android.systemui.user.domain.interactor.UserSwitcherInteractor] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.android.systemui.common.shared.model.Text] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.android.systemui.common.shared.model.Text] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object toUserModel(android.content.pm.UserInfo r19, int r20, boolean r21, kotlin.coroutines.jvm.internal.ContinuationImpl r22) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.domain.interactor.UserSwitcherInteractor.toUserModel(android.content.pm.UserInfo, int, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$toRecord(com.android.systemui.user.domain.interactor.UserSwitcherInteractor r10, com.android.systemui.user.shared.model.UserActionModel r11, int r12, boolean r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            r10.getClass()
            boolean r0 = r14 instanceof com.android.systemui.user.domain.interactor.UserSwitcherInteractor$toRecord$2
            if (r0 == 0) goto L16
            r0 = r14
            com.android.systemui.user.domain.interactor.UserSwitcherInteractor$toRecord$2 r0 = (com.android.systemui.user.domain.interactor.UserSwitcherInteractor$toRecord$2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.user.domain.interactor.UserSwitcherInteractor$toRecord$2 r0 = new com.android.systemui.user.domain.interactor.UserSwitcherInteractor$toRecord$2
            r0.<init>(r10, r14)
        L1b:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L47
            if (r2 != r3) goto L40
            boolean r13 = r0.Z$1
            int r12 = r0.I$1
            java.lang.Object r11 = r0.L$2
            com.android.systemui.user.shared.model.UserActionModel r11 = (com.android.systemui.user.shared.model.UserActionModel) r11
            java.lang.Object r1 = r0.L$1
            android.content.Context r1 = (android.content.Context) r1
            java.lang.Object r0 = r0.L$0
            com.android.systemui.user.shared.model.UserActionModel r0 = (com.android.systemui.user.shared.model.UserActionModel) r0
            kotlin.ResultKt.throwOnFailure(r14)
            r4 = r1
        L3c:
            r6 = r11
            r5 = r12
            r7 = r13
            goto L6a
        L40:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            r10 = 0
            return r10
        L47:
            kotlin.ResultKt.throwOnFailure(r14)
            android.content.Context r14 = r10.applicationContext
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r0.L$0 = r2
            r0.L$1 = r14
            r0.L$2 = r11
            r0.I$0 = r12
            r0.Z$0 = r13
            r0.I$1 = r12
            r0.Z$1 = r13
            r0.label = r3
            java.lang.Object r0 = r10.canSwitchUsers(r12, r3, r0)
            if (r0 != r1) goto L67
            return r1
        L67:
            r4 = r14
            r14 = r0
            goto L3c
        L6a:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r11 = r14.booleanValue()
            if (r11 == 0) goto L7c
            boolean r11 = r10.isGuestUserAutoCreated
            if (r11 == 0) goto L7a
            boolean r11 = r10.isGuestUserResetting
            if (r11 != 0) goto L7c
        L7a:
            r8 = r3
            goto L7e
        L7c:
            r3 = 0
            goto L7a
        L7e:
            com.android.systemui.util.policy.UserRestrictionChecker r9 = r10.userRestrictionChecker
            com.android.systemui.user.data.source.UserRecord r10 = com.android.systemui.user.legacyhelper.data.LegacyUserDataHelper.createRecord(r4, r5, r6, r7, r8, r9)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.domain.interactor.UserSwitcherInteractor.access$toRecord(com.android.systemui.user.domain.interactor.UserSwitcherInteractor, com.android.systemui.user.shared.model.UserActionModel, int, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
