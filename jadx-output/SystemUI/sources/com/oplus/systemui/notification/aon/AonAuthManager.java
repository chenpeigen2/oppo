package com.oplus.systemui.notification.aon;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.UserHandle;
import android.util.Log;
import com.aiunit.aon.AON.AntiPeeping;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.ScreenPowerState;
import com.android.systemui.qs.pipeline.data.repository.SuperPowerSaveRepository;
import com.android.systemui.qs.pipeline.data.repository.WellBeingAssistantRepository;
import com.oplusos.systemui.common.feature.NotificationFeatureOption;
import com.oplusos.systemui.common.multiuser.IMultiUserListener;
import com.oplusos.systemui.common.multiuser.MultiUserManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AonAuthManager {
    public static final Companion Companion = new Companion();
    private static final String TAG = "AonAuthManager";
    private final AntiPeeping antiPeeping;
    private volatile Boolean aonAuthResult;
    private final Lazy aonBgHandler$delegate;
    private final AonEnableObserver aonEnableObserver;
    private final AonAuthManager$aonEventCallback$1 aonEventCallback;
    private final AonAuthManager$aonHandler$1 aonHandler;
    private final Lazy aonRuleManager$delegate;
    private final CopyOnWriteArraySet<IAonAuthStateListener> authStateListeners;
    public volatile boolean cameraOpening;
    private Context context;
    private final Lazy faceAuth$delegate;
    private final dagger.Lazy mainHandler;
    private final Runnable notifyListenersTask;
    private final PowerInteractor powerInteractor;
    private final CoroutineScope scope;
    private final SuperPowerSaveRepository superPowerRepository;
    private final WellBeingAssistantRepository wellBeingRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface IAonAuthStateListener {
        void onAuthStateChange(Boolean bool);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.aon.AonAuthManager$init$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements IMultiUserListener {
        public /* synthetic */ AonAuthManager this$0;

        @Override // com.oplusos.systemui.common.multiuser.IMultiUserListener
        public final void onSwitched(int i) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                KeyguardService$$ExternalSyntheticOutline0.m(i, "[onSwitched] newUserId: ", "AonAuthManager-->", "SystemUi--Notification");
            }
            AonAuthManager aonAuthManager = this.this$0;
            try {
                aonAuthManager.antiPeeping.destroy();
                aonAuthManager.context = aonAuthManager.context.createPackageContextAsUser(aonAuthManager.context.getPackageName(), 0, UserHandle.of(i));
                AonAuthManager.access$disableAon(aonAuthManager, "onUserSwitched");
                Result.m10817constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.aon.AonAuthManager$init$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.notification.aon.AonAuthManager$init$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ AonAuthManager this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.notification.aon.AonAuthManager$init$2$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes.dex */
            final class C07461 extends SuspendLambda implements Function2 {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ AonAuthManager this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C07461(AonAuthManager aonAuthManager, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = aonAuthManager;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C07461 c07461 = new C07461(this.this$0, continuation);
                    c07461.L$0 = obj;
                    return c07461;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C07461) create((ScreenPowerState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    ScreenPowerState screenPowerState = (ScreenPowerState) this.L$0;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    if (ScreenPowerState.SCREEN_OFF == screenPowerState) {
                        this.this$0.closeCamera(true);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AonAuthManager aonAuthManager, Continuation continuation) {
                super(2, continuation);
                this.this$0 = aonAuthManager;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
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
                    StateFlow screenPowerState = this.this$0.powerInteractor.getScreenPowerState();
                    C07461 c07461 = new C07461(this.this$0, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(screenPowerState, c07461, this) == coroutine_suspended) {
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
        /* renamed from: com.oplus.systemui.notification.aon.AonAuthManager$init$2$2, reason: invalid class name and collision with other inner class name */
        final class C07472 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ AonAuthManager this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.notification.aon.AonAuthManager$init$2$2$1, reason: invalid class name */
            final class AnonymousClass1 extends SuspendLambda implements Function2 {
                /* synthetic */ boolean Z$0;
                int label;
                final /* synthetic */ AonAuthManager this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(AonAuthManager aonAuthManager, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = aonAuthManager;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                    anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
                    return anonymousClass1;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Boolean bool = (Boolean) obj;
                    bool.booleanValue();
                    return ((AnonymousClass1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    boolean z = this.Z$0;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    if (z) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                            Log.d("SystemUi--QuickSettings", "AonAuthManager-->superPowerSaveMode: AON closeCamera");
                        }
                        AonAuthManager.access$disableAon(this.this$0, "superPowerMode");
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C07472(AonAuthManager aonAuthManager, Continuation continuation) {
                super(2, continuation);
                this.this$0 = aonAuthManager;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C07472(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C07472) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow superPowerSaveMode = this.this$0.superPowerRepository.getSuperPowerSaveMode();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(superPowerSaveMode, anonymousClass1, this) == coroutine_suspended) {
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
        /* renamed from: com.oplus.systemui.notification.aon.AonAuthManager$init$2$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ AonAuthManager this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.notification.aon.AonAuthManager$init$2$3$1, reason: invalid class name */
            final class AnonymousClass1 extends SuspendLambda implements Function2 {
                /* synthetic */ boolean Z$0;
                int label;
                final /* synthetic */ AonAuthManager this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(AonAuthManager aonAuthManager, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = aonAuthManager;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                    anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
                    return anonymousClass1;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Boolean bool = (Boolean) obj;
                    bool.booleanValue();
                    return ((AnonymousClass1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    boolean z = this.Z$0;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    if (z) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                            Log.d("SystemUi--QuickSettings", "AonAuthManager-->wellBeingMode: AON closeCamera");
                        }
                        AonAuthManager.access$disableAon(this.this$0, "wellBeingMode");
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(AonAuthManager aonAuthManager, Continuation continuation) {
                super(2, continuation);
                this.this$0 = aonAuthManager;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow wellBeingAssistantMode = this.this$0.wellBeingRepository.getWellBeingAssistantMode();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(wellBeingAssistantMode, anonymousClass1, this) == coroutine_suspended) {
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = AonAuthManager.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(AonAuthManager.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new C07472(AonAuthManager.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(AonAuthManager.this, null), 3);
            return Unit.INSTANCE;
        }
    }

    public static AonRuleManager $r8$lambda$8Zx_j0GFnDZn7S7eKCEic1BdQe4(AonAuthManager aonAuthManager) {
        Context context = aonAuthManager.context;
        Handler handler = (Handler) aonAuthManager.mainHandler.get();
        AonAuthManager$aonHandler$1 aonAuthManager$aonHandler$1 = aonAuthManager.aonHandler;
        AonAuthManager$$ExternalSyntheticLambda3 aonAuthManager$$ExternalSyntheticLambda3 = new AonAuthManager$$ExternalSyntheticLambda3();
        aonAuthManager$$ExternalSyntheticLambda3.f$0 = aonAuthManager;
        VarHandle.storeStoreFence();
        return new AonRuleManager(context, handler, aonAuthManager$aonHandler$1, aonAuthManager$$ExternalSyntheticLambda3);
    }

    /* renamed from: $r8$lambda$Ko2Uduz1ISZzdsFDoy_YzhUmU-Q, reason: not valid java name */
    public static Unit m10285$r8$lambda$Ko2Uduz1ISZzdsFDoy_YzhUmUQ(AonAuthManager aonAuthManager, boolean z) {
        synchronized (aonAuthManager) {
            if (!z) {
                if (!aonAuthManager.aonHandler.getCameraIntentState()) {
                    aonAuthManager.setAuthState(null, false);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$XGifQ-e7873HQw0ayLsd82hnUVk, reason: not valid java name */
    public static FaceAuth m10286$r8$lambda$XGifQe7873HQw0ayLsd82hnUVk(AonAuthManager aonAuthManager) {
        FaceAuth faceAuth = new FaceAuth(aonAuthManager.context);
        AonAuthManager$$ExternalSyntheticLambda0 aonAuthManager$$ExternalSyntheticLambda0 = new AonAuthManager$$ExternalSyntheticLambda0(3);
        aonAuthManager$$ExternalSyntheticLambda0.f$0 = aonAuthManager;
        VarHandle.storeStoreFence();
        faceAuth.setFaceAuthSuccessAction(aonAuthManager$$ExternalSyntheticLambda0);
        return faceAuth;
    }

    public static Unit $r8$lambda$a5fsIOMgQVzpFgI9HPjkVpOukZU(AonAuthManager aonAuthManager) {
        synchronized (aonAuthManager) {
            NotificationFeatureOption.INSTANCE.getClass();
            if (NotificationFeatureOption.isSoftwareAonSubCamEnable() && aonAuthManager.aonEventCallback.getLastAuthStateFromAonEvent()) {
                aonAuthManager.setAuthState(Boolean.TRUE, true);
            }
        }
        return Unit.INSTANCE;
    }

    public AonAuthManager(Context context, dagger.Lazy lazy, SuperPowerSaveRepository superPowerSaveRepository, WellBeingAssistantRepository wellBeingAssistantRepository, PowerInteractor powerInteractor, CoroutineScope coroutineScope) {
        this.context = context;
        this.mainHandler = lazy;
        this.superPowerRepository = superPowerSaveRepository;
        this.wellBeingRepository = wellBeingAssistantRepository;
        this.powerInteractor = powerInteractor;
        this.scope = coroutineScope;
        this.antiPeeping = new AntiPeeping(context);
        AonAuthManager$$ExternalSyntheticLambda0 aonAuthManager$$ExternalSyntheticLambda0 = new AonAuthManager$$ExternalSyntheticLambda0(0);
        aonAuthManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.aonBgHandler$delegate = LazyKt__LazyJVMKt.lazy(aonAuthManager$$ExternalSyntheticLambda0);
        AonAuthManager$$ExternalSyntheticLambda0 aonAuthManager$$ExternalSyntheticLambda02 = new AonAuthManager$$ExternalSyntheticLambda0(1);
        aonAuthManager$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.faceAuth$delegate = LazyKt__LazyJVMKt.lazy(aonAuthManager$$ExternalSyntheticLambda02);
        AonAuthManager$$ExternalSyntheticLambda0 aonAuthManager$$ExternalSyntheticLambda03 = new AonAuthManager$$ExternalSyntheticLambda0(2);
        aonAuthManager$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.aonRuleManager$delegate = LazyKt__LazyJVMKt.lazy(aonAuthManager$$ExternalSyntheticLambda03);
        this.authStateListeners = new CopyOnWriteArraySet<>();
        AonAuthManager$notifyListenersTask$1 aonAuthManager$notifyListenersTask$1 = new AonAuthManager$notifyListenersTask$1();
        aonAuthManager$notifyListenersTask$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.notifyListenersTask = aonAuthManager$notifyListenersTask$1;
        this.aonEnableObserver = new AonEnableObserver() { // from class: com.oplus.systemui.notification.aon.AonAuthManager$aonEnableObserver$1
            @Override // com.oplus.systemui.notification.aon.AonEnableObserver, com.oplusos.systemui.common.observer.AbstractObserver
            public final void onChange(boolean z) {
                super.onChange(z);
                if (this.isAonEnabled) {
                    return;
                }
                AonAuthManager.access$disableAon(this.this$0, "switchOff");
            }
        };
        this.aonHandler = new AonAuthManager$aonHandler$1(this, getFaceAuth().getFaceAuthHandler$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic().getLooper());
        AonAuthManager$aonEventCallback$1 aonAuthManager$aonEventCallback$1 = new AonAuthManager$aonEventCallback$1();
        aonAuthManager$aonEventCallback$1.this$0 = this;
        aonAuthManager$aonEventCallback$1.eventOld = -1;
        VarHandle.storeStoreFence();
        this.aonEventCallback = aonAuthManager$aonEventCallback$1;
    }

    public static final void access$disableAon(AonAuthManager aonAuthManager, String str) {
        aonAuthManager.getClass();
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "[disableAon] reason=".concat(str), null, 8);
        aonAuthManager.closeCamera(true);
        aonAuthManager.getAonRuleManager().reset();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0057 A[Catch: all -> 0x0071, TRY_ENTER, TryCatch #1 {all -> 0x0071, blocks: (B:3:0x0006, B:10:0x0017, B:13:0x0026, B:27:0x004f, B:30:0x0057, B:32:0x005d, B:36:0x0076, B:45:0x0095, B:47:0x009b, B:49:0x00a1, B:53:0x00b9, B:55:0x00c6, B:57:0x00ca, B:59:0x00d7, B:61:0x00dd, B:62:0x00e2, B:39:0x0087, B:42:0x008d, B:44:0x0092, B:68:0x0120, B:14:0x002c, B:17:0x0032, B:18:0x003a, B:24:0x0047, B:25:0x004b, B:63:0x00fc, B:65:0x0115, B:67:0x011b), top: B:75:0x0006, inners: #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0076 A[Catch: all -> 0x0071, TRY_LEAVE, TryCatch #1 {all -> 0x0071, blocks: (B:3:0x0006, B:10:0x0017, B:13:0x0026, B:27:0x004f, B:30:0x0057, B:32:0x005d, B:36:0x0076, B:45:0x0095, B:47:0x009b, B:49:0x00a1, B:53:0x00b9, B:55:0x00c6, B:57:0x00ca, B:59:0x00d7, B:61:0x00dd, B:62:0x00e2, B:39:0x0087, B:42:0x008d, B:44:0x0092, B:68:0x0120, B:14:0x002c, B:17:0x0032, B:18:0x003a, B:24:0x0047, B:25:0x004b, B:63:0x00fc, B:65:0x0115, B:67:0x011b), top: B:75:0x0006, inners: #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$startAntiPeeping(com.oplus.systemui.notification.aon.AonAuthManager r13) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.aon.AonAuthManager.access$startAntiPeeping(com.oplus.systemui.notification.aon.AonAuthManager):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0048 A[Catch: all -> 0x0062, TRY_ENTER, TryCatch #0 {all -> 0x0062, blocks: (B:3:0x000a, B:9:0x0019, B:20:0x0040, B:23:0x0048, B:25:0x004e, B:28:0x0065, B:39:0x0088, B:41:0x008e, B:43:0x0094, B:44:0x00a7, B:51:0x00d2, B:31:0x0076, B:37:0x0081, B:38:0x0085, B:13:0x0031, B:16:0x0037, B:18:0x003c, B:45:0x00aa, B:47:0x00b0, B:49:0x00b6, B:50:0x00bb), top: B:61:0x000a, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008e A[Catch: all -> 0x0062, TryCatch #0 {all -> 0x0062, blocks: (B:3:0x000a, B:9:0x0019, B:20:0x0040, B:23:0x0048, B:25:0x004e, B:28:0x0065, B:39:0x0088, B:41:0x008e, B:43:0x0094, B:44:0x00a7, B:51:0x00d2, B:31:0x0076, B:37:0x0081, B:38:0x0085, B:13:0x0031, B:16:0x0037, B:18:0x003c, B:45:0x00aa, B:47:0x00b0, B:49:0x00b6, B:50:0x00bb), top: B:61:0x000a, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$stopAntiPeeping(com.oplus.systemui.notification.aon.AonAuthManager r12, android.os.Message r13) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.aon.AonAuthManager.access$stopAntiPeeping(com.oplus.systemui.notification.aon.AonAuthManager, android.os.Message):void");
    }

    private final AonRuleManager getAonRuleManager() {
        return (AonRuleManager) this.aonRuleManager$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FaceAuth getFaceAuth() {
        return (FaceAuth) this.faceAuth$delegate.getValue();
    }

    private final void setAonAuthResult(Boolean bool) {
        if (Intrinsics.areEqual(this.aonAuthResult, bool)) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "AonAuthManager-->".concat("[setAuthState]" + bool + ", lastState=" + this.aonAuthResult));
        }
        this.aonAuthResult = bool;
        ((Handler) this.mainHandler.get()).removeCallbacks(this.notifyListenersTask);
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            this.notifyListenersTask.run();
        } else {
            ((Handler) this.mainHandler.get()).post(this.notifyListenersTask);
        }
    }

    public final void addAonAuthStateListener(IAonAuthStateListener iAonAuthStateListener) {
        this.authStateListeners.add(iAonAuthStateListener);
    }

    public final synchronized void closeCamera(boolean z) {
        try {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "AonAuthManager-->[closeCamera]");
            }
            this.aonHandler.removeMessages(0);
            this.aonHandler.removeMessages(1);
            AonAuthManager$aonHandler$1 aonAuthManager$aonHandler$1 = this.aonHandler;
            aonAuthManager$aonHandler$1.sendMessage(aonAuthManager$aonHandler$1.obtainMessage(1, z ? 1 : 0, 0));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter) {
        getAonRuleManager().dump(fileDescriptor, printWriter);
    }

    public final Boolean getAonAuthResult() {
        return this.aonAuthResult;
    }

    public final Handler getAonBgHandler() {
        return (Handler) this.aonBgHandler$delegate.getValue();
    }

    public final boolean getCameraOpening() {
        return this.cameraOpening;
    }

    public final void init() {
        this.aonEnableObserver.registerForUserSwitch(this.context, false);
        NotificationFeatureOption.INSTANCE.getClass();
        if (NotificationFeatureOption.isHardwareAonEnable()) {
            MultiUserManager companion = MultiUserManager.Companion.getInstance();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            companion.addListener(anonymousClass1);
        }
        BuildersKt.launch$default(this.scope, null, null, new AnonymousClass2(null), 3);
    }

    public final boolean isAonEnable() {
        if (!this.aonEnableObserver.isAonEnabled) {
            return false;
        }
        NotificationFeatureOption.INSTANCE.getClass();
        return (!NotificationFeatureOption.isHardwareAonEnable() || NotificationFeatureOption.isAntPeepingDisable() || this.superPowerRepository.getInSuperPowerSaveMode() || this.wellBeingRepository.getInWellBeingAssistantMode()) ? false : true;
    }

    public final void markNotificationIncreased() {
        if (isAonEnable()) {
            AonRuleManager aonRuleManager = getAonRuleManager();
            synchronized (aonRuleManager) {
                if (aonRuleManager.isEnabled) {
                    aonRuleManager.notificationCount++;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                        Log.d("SystemUi--Notification", "AonRuleManager-->".concat("[markNotificationIncreased] " + aonRuleManager.notificationCount));
                    }
                }
            }
        }
    }

    public final synchronized void openCamera() {
        try {
            if (isAonEnable()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "AonAuthManager-->[openCamera]");
                }
                this.aonHandler.removeMessages(0);
                this.aonHandler.removeMessages(1);
                this.aonHandler.sendEmptyMessage(0);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void removeAonAuthStateListener(IAonAuthStateListener iAonAuthStateListener) {
        this.authStateListeners.remove(iAonAuthStateListener);
    }

    public final synchronized void setAuthState(Boolean bool, boolean z) {
        if (bool == null && z) {
            try {
                getAonRuleManager().trySetCooling();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bool == null) {
            bool = getAonRuleManager().getCooling() ? this.aonAuthResult : null;
        }
        setAonAuthResult(bool);
    }
}
