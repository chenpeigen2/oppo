package com.oplus.systemui.notification.lockscreen.statemanager;

import android.os.Bundle;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.custom.CustomRowEntry;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.NotificationPanelView;
import com.android.systemui.util.settings.GlobalSettings;
import com.oplus.synergynotificationsdk.contants.Constants;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.capsule.CapsuleItemView;
import com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainer;
import com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainerControllerImpl;
import com.oplus.systemui.notification.lockscreen.capsule.modle.CapsuleItemData;
import com.oplus.systemui.notification.lockscreen.capsule.utils.CapsuleViewExpandKtKt;
import com.oplus.systemui.notification.lockscreen.immersive.OplusImmersiveViewManager;
import com.oplus.systemui.notification.lockscreen.lightos.CapsuleLightOSController;
import com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationData;
import com.oplus.systemui.notification.lockscreen.seedling.CapsuleSeedingData;
import com.oplus.systemui.notification.lockscreen.seedling.SeedlingViewModel;
import com.oplus.systemui.notification.lockscreen.statistic.LockScreenDataCollectHelper;
import com.oplus.systemui.notification.lockscreen.statistic.LockScreenStatisticUtil;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRowControllerManager;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LockScreenNotificationViewBinder {
    private static final String BUBBLE_KEY_CARD_SUPPORT_IMMERSIVE = "enableLockImmersive";
    public static final Companion Companion = new Companion();
    private static final String TAG = "LockScreenNotificationViewBinder";
    private final Lazy capsuleContainer;
    private final NotificationCapsuleContainerControllerImpl capsuleContainerController;
    private final Lazy capsuleLightOSManager;
    private final LockScreenNotificationExtStateDecider extStateDecider;
    private final LockScreenDataCollectHelper lockScreenDataCollectHelper;
    private final ILockScreenExtStateController lockScreenExtStateController;
    private final Lazy notificationPanelViewController;
    private final kotlin.Lazy oplusCustomContainerManager$delegate = LazyKt__LazyJVMKt.lazy(new LockScreenNotificationViewBinder$$ExternalSyntheticLambda0());
    private final OplusImmersiveViewManager oplusImmersiveViewManager;
    private final SeedlingViewModel seedlingViewModel;
    private final GlobalSettings settings;
    private final Lazy userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class ClickHelper {
        public static final ClickHelper INSTANCE = new ClickHelper();
        private static ClickedItem lastClickedItem = new ClickedItem(null, 0);

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class ClickedItem {
            private final CapsuleItemData data;
            public final long lastClickTime;

            public ClickedItem(CapsuleItemData capsuleItemData, long j) {
                this.data = capsuleItemData;
                this.lastClickTime = j;
            }

            public final CapsuleItemData component1() {
                return this.data;
            }

            public final ClickedItem copy(CapsuleItemData capsuleItemData, long j) {
                return new ClickedItem(capsuleItemData, j);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ClickedItem)) {
                    return false;
                }
                ClickedItem clickedItem = (ClickedItem) obj;
                return Intrinsics.areEqual(this.data, clickedItem.data) && this.lastClickTime == clickedItem.lastClickTime;
            }

            public final CapsuleItemData getData() {
                return this.data;
            }

            public final long getLastClickTime() {
                return this.lastClickTime;
            }

            public final int hashCode() {
                CapsuleItemData capsuleItemData = this.data;
                return Long.hashCode(this.lastClickTime) + ((capsuleItemData == null ? 0 : capsuleItemData.hashCode()) * 31);
            }

            public String toString() {
                return "ClickedItem(data=" + this.data + ", lastClickTime=" + this.lastClickTime + ")";
            }
        }

        public final boolean fastClicked(CapsuleItemData capsuleItemData) {
            boolean z = false;
            if (Intrinsics.areEqual(capsuleItemData, lastClickedItem.getData()) && Math.abs(SystemClock.uptimeMillis() - lastClickedItem.getLastClickTime()) < 500) {
                z = true;
            }
            if (!z) {
                lastClickedItem = new ClickedItem(capsuleItemData, SystemClock.uptimeMillis());
            }
            return z;
        }

        public final boolean isRemoved(NotificationCapsuleContainer notificationCapsuleContainer, CapsuleItemData capsuleItemData) {
            List<CapsuleItemView> capsuleChildren = CapsuleViewExpandKtKt.getCapsuleChildren(notificationCapsuleContainer);
            if ((capsuleChildren instanceof Collection) && capsuleChildren.isEmpty()) {
                return true;
            }
            Iterator<T> it = capsuleChildren.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((CapsuleItemView) it.next()).getEntry(), capsuleItemData)) {
                    return false;
                }
            }
            return true;
        }

        public final boolean isRemoving(NotificationCapsuleContainer notificationCapsuleContainer, CapsuleItemData capsuleItemData) {
            int transientViewCount = notificationCapsuleContainer.getTransientViewCount();
            if (transientViewCount >= 0) {
                int i = 0;
                while (true) {
                    View transientView = notificationCapsuleContainer.getTransientView(i);
                    CapsuleItemView capsuleItemView = transientView instanceof CapsuleItemView ? (CapsuleItemView) transientView : null;
                    if (!Intrinsics.areEqual(capsuleItemView != null ? capsuleItemView.getEntry() : null, capsuleItemData)) {
                        if (i == transientViewCount) {
                            break;
                        }
                        i++;
                    } else {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationViewBinder$bindWhileAttached$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationViewBinder$bindWhileAttached$1$1, reason: invalid class name and collision with other inner class name */
        final class C07711 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ LockScreenNotificationViewBinder this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationViewBinder$bindWhileAttached$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C07721 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ LockScreenNotificationViewBinder this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationViewBinder$bindWhileAttached$1$1$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes2.dex */
                public final class C07731 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ LockScreenNotificationViewBinder this$0;

                    public /* synthetic */ C07731(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) throws JSONException {
                        switch (this.$r8$classId) {
                            case 0:
                                ILockScreenExtStateController.ExtStateEvent extStateEvent = (ILockScreenExtStateController.ExtStateEvent) obj;
                                LockScreenNotificationViewBinder lockScreenNotificationViewBinder = this.this$0;
                                int newState = extStateEvent.getNewState();
                                Bundle extra = extStateEvent.getExtra();
                                LockScreenNotificationViewBinder.access$saveExtToSetting(lockScreenNotificationViewBinder, newState, extra != null ? ILockScreenExtStateController.ExtStateEvent.Companion.getImmersiveKey(extra) : null);
                                lockScreenNotificationViewBinder.lockScreenDataCollectHelper.collectExtStateAndReport(extStateEvent.getOldState(), extStateEvent.getNewState(), extStateEvent.getReason());
                                break;
                            default:
                                int iIntValue = ((Number) obj).intValue();
                                LockScreenNotificationViewBinder lockScreenNotificationViewBinder2 = this.this$0;
                                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                                    KeyguardService$$ExternalSyntheticOutline0.m(iIntValue, "childCountFlow: ", "LockScreenNotificationViewBinder-->", "SystemUi--Notification");
                                }
                                if (iIntValue == 0) {
                                    ((CapsuleLightOSController) lockScreenNotificationViewBinder2.capsuleLightOSManager.get()).resetLightOSViewState();
                                    lockScreenNotificationViewBinder2.lockScreenExtStateController.goToExtState(false, lockScreenNotificationViewBinder2.lockScreenExtStateController.getDefaultExtState(), "all child removed", 304, null);
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C07721(LockScreenNotificationViewBinder lockScreenNotificationViewBinder, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = lockScreenNotificationViewBinder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C07721(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C07721) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow extStateEvent = this.this$0.lockScreenExtStateController.getExtStateEvent();
                        LockScreenNotificationViewBinder lockScreenNotificationViewBinder = this.this$0;
                        C07731 c07731 = new C07731(0);
                        c07731.this$0 = lockScreenNotificationViewBinder;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (extStateEvent.collect(c07731, this) == coroutine_suspended) {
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
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationViewBinder$bindWhileAttached$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ LockScreenNotificationViewBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(LockScreenNotificationViewBinder lockScreenNotificationViewBinder, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = lockScreenNotificationViewBinder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow childCountFlow = ((NotificationCapsuleContainer) this.this$0.capsuleContainer.get()).getChildCountFlow();
                        LockScreenNotificationViewBinder lockScreenNotificationViewBinder = this.this$0;
                        C07721.C07731 c07731 = new C07721.C07731(i2);
                        c07731.this$0 = lockScreenNotificationViewBinder;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (childCountFlow.collect(c07731, this) == coroutine_suspended) {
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
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C07711(LockScreenNotificationViewBinder lockScreenNotificationViewBinder, Continuation continuation) {
                super(2, continuation);
                this.this$0 = lockScreenNotificationViewBinder;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C07711 c07711 = new C07711(this.this$0, continuation);
                c07711.L$0 = obj;
                return c07711;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C07711) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                BuildersKt.launch$default(coroutineScope, null, null, new C07721(this.this$0, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.this$0, null), 3);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = LockScreenNotificationViewBinder.this.new AnonymousClass1((Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new C07711(LockScreenNotificationViewBinder.this, null), 3);
            return Unit.INSTANCE;
        }
    }

    public LockScreenNotificationViewBinder(Lazy lazy, NotificationCapsuleContainerControllerImpl notificationCapsuleContainerControllerImpl, SeedlingViewModel seedlingViewModel, OplusImmersiveViewManager oplusImmersiveViewManager, ILockScreenExtStateController iLockScreenExtStateController, GlobalSettings globalSettings, Lazy lazy2, LockScreenDataCollectHelper lockScreenDataCollectHelper, Lazy lazy3, LockScreenNotificationExtStateDecider lockScreenNotificationExtStateDecider, Lazy lazy4) {
        this.capsuleContainer = lazy;
        this.capsuleContainerController = notificationCapsuleContainerControllerImpl;
        this.seedlingViewModel = seedlingViewModel;
        this.oplusImmersiveViewManager = oplusImmersiveViewManager;
        this.lockScreenExtStateController = iLockScreenExtStateController;
        this.settings = globalSettings;
        this.userTracker = lazy2;
        this.lockScreenDataCollectHelper = lockScreenDataCollectHelper;
        this.capsuleLightOSManager = lazy3;
        this.extStateDecider = lockScreenNotificationExtStateDecider;
        this.notificationPanelViewController = lazy4;
    }

    public static final void access$immerToImmer(LockScreenNotificationViewBinder lockScreenNotificationViewBinder, String str) {
        ILockScreenExtStateController.ExtStateEvent.Companion companion;
        String lastImmersiveKey;
        if (lockScreenNotificationViewBinder.lockScreenExtStateController.canAcceptImmersiveToImmersive(str)) {
            Bundle extra = ((ILockScreenExtStateController.ExtStateEvent) lockScreenNotificationViewBinder.lockScreenExtStateController.getExtStateEvent().getValue()).getExtra();
            if (extra != null && (lastImmersiveKey = (companion = ILockScreenExtStateController.ExtStateEvent.Companion).getLastImmersiveKey(extra)) != null) {
                lockScreenNotificationViewBinder.lockScreenExtStateController.goToExtState(true, 2, "ImmersiveToImmersive:".concat(str), 201, companion.withImmersiveKey(new Bundle(), lastImmersiveKey));
            } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m("onImmerToImmerCapsuleClickGesture:", str, ":no lastFocusCard", "LockScreenNotificationViewBinder-->", "SystemUi--Notification");
            }
        }
    }

    public static final void access$onCapsuleItemClick(LockScreenNotificationViewBinder lockScreenNotificationViewBinder, CapsuleItemData capsuleItemData) {
        ClickHelper clickHelper = ClickHelper.INSTANCE;
        if (clickHelper.fastClicked(capsuleItemData)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("onCapsuleItemViewClick fastClicked: ", capsuleItemData.getKey(), "LockScreenNotificationViewBinder-->", "SystemUi--Notification");
                return;
            }
            return;
        }
        if (clickHelper.isRemoved((NotificationCapsuleContainer) lockScreenNotificationViewBinder.capsuleContainer.get(), capsuleItemData) || clickHelper.isRemoving((NotificationCapsuleContainer) lockScreenNotificationViewBinder.capsuleContainer.get(), capsuleItemData)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("onCapsuleItemViewClick isRemoved or isRemoving: ", capsuleItemData.getKey(), "LockScreenNotificationViewBinder-->", "SystemUi--Notification");
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("onCapsuleItemViewClick: ", capsuleItemData.getKey(), "LockScreenNotificationViewBinder-->", "SystemUi--Notification");
        }
        if (capsuleItemData instanceof CapsuleNotificationData) {
            ILockScreenExtStateController iLockScreenExtStateController = lockScreenNotificationViewBinder.lockScreenExtStateController;
            ILockScreenExtStateController.Companion companion = ILockScreenExtStateController.Companion;
            iLockScreenExtStateController.goToExtState(true, 0, "CapsuleContainerClick", 303, null);
            return;
        }
        if (capsuleItemData instanceof CapsuleSeedingData) {
            if (SystemProperties.getBoolean("debug.capsule.force.immersion", false)) {
                CustomRowEntry customRowEntry = ((CapsuleSeedingData) capsuleItemData).getCustomRowEntry();
                if (lockScreenNotificationViewBinder.isSameImmersionItem(customRowEntry)) {
                    LogUtil.w$default(LogUtil.TAG_NOTIFICATION, TAG, "onRequestImmersiveState:fail, because of not in immersive state", null, 8);
                    return;
                } else {
                    lockScreenNotificationViewBinder.lockScreenExtStateController.goToExtState(true, 2, "onItemClick:test", 303, ILockScreenExtStateController.ExtStateEvent.Companion.withImmersiveKey(new Bundle(), customRowEntry.getKey()));
                    return;
                }
            }
            Bundle bundleCallPluginStartActivity = lockScreenNotificationViewBinder.getOplusCustomContainerManager().callPluginStartActivity(((CapsuleSeedingData) capsuleItemData).getCustomRowEntry().getKey(), 1);
            if (bundleCallPluginStartActivity == null || bundleCallPluginStartActivity.getBoolean(BUBBLE_KEY_CARD_SUPPORT_IMMERSIVE, false)) {
                return;
            }
            ILockScreenExtStateController iLockScreenExtStateController2 = lockScreenNotificationViewBinder.lockScreenExtStateController;
            ILockScreenExtStateController.Companion companion2 = ILockScreenExtStateController.Companion;
            iLockScreenExtStateController2.goToExtState(true, 0, "NoImmersiveCapsuleClick", 303, null);
        }
    }

    public static final void access$saveExtToSetting(LockScreenNotificationViewBinder lockScreenNotificationViewBinder, int i, String str) throws JSONException {
        lockScreenNotificationViewBinder.getClass();
        ILockScreenExtStateController.Companion.getClass();
        String strValueOf = String.valueOf(i == 3 ? 0 : i);
        String strValueOf2 = String.valueOf(((UserTracker) lockScreenNotificationViewBinder.userTracker.get()).getUserId());
        if (i != 2) {
            str = null;
        } else if (str == null) {
            str = LockScreenStatisticUtil.REPORT_ERROR;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mode", strValueOf);
        jSONObject.put("userId", strValueOf2);
        jSONObject.put(OplusCustomRowControllerManager.KEY_LOCK_IMMERSIVE_ENABLE, "1");
        if (str != null) {
            jSONObject.put(Constants.KEY, str);
        }
        String string = jSONObject.toString();
        lockScreenNotificationViewBinder.settings.putString("live_alert_lock_state", string);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("saveExtToSetting: ", string, "LockScreenNotificationViewBinder-->", "SystemUi--Notification");
        }
    }

    private final OplusCustomRowControllerManager getOplusCustomContainerManager() {
        return (OplusCustomRowControllerManager) this.oplusCustomContainerManager$delegate.getValue();
    }

    public final void bindWhileAttached(NotificationPanelView notificationPanelView) {
        this.capsuleContainerController.init();
        NotificationCapsuleContainerControllerImpl notificationCapsuleContainerControllerImpl = this.capsuleContainerController;
        LockScreenNotificationViewBinder$initCapsule$1 lockScreenNotificationViewBinder$initCapsule$1 = new LockScreenNotificationViewBinder$initCapsule$1();
        lockScreenNotificationViewBinder$initCapsule$1.this$0 = this;
        VarHandle.storeStoreFence();
        notificationCapsuleContainerControllerImpl.setupOutActionListener(lockScreenNotificationViewBinder$initCapsule$1);
        SeedlingViewModel seedlingViewModel = this.seedlingViewModel;
        LockScreenNotificationViewBinder$initCapsule$1 lockScreenNotificationViewBinder$initCapsule$12 = new LockScreenNotificationViewBinder$initCapsule$1();
        lockScreenNotificationViewBinder$initCapsule$12.this$0 = this;
        VarHandle.storeStoreFence();
        seedlingViewModel.setSeedingStateCallback(lockScreenNotificationViewBinder$initCapsule$12);
        OplusImmersiveViewManager oplusImmersiveViewManager = this.oplusImmersiveViewManager;
        LockScreenNotificationViewBinder$initCapsule$1 lockScreenNotificationViewBinder$initCapsule$13 = new LockScreenNotificationViewBinder$initCapsule$1();
        lockScreenNotificationViewBinder$initCapsule$13.this$0 = this;
        VarHandle.storeStoreFence();
        oplusImmersiveViewManager.setImmersiveTouchCallback(lockScreenNotificationViewBinder$initCapsule$13);
        RepeatWhenAttachedKt.repeatWhenAttached$default(notificationPanelView, null, new AnonymousClass1(null), 3);
    }

    public final boolean isSameImmersionItem(CustomRowEntry customRowEntry) {
        if (customRowEntry != null && this.lockScreenExtStateController.isImmersiveState()) {
            Bundle extra = ((ILockScreenExtStateController.ExtStateEvent) this.lockScreenExtStateController.getExtStateEvent().getValue()).getExtra();
            if (Intrinsics.areEqual(extra != null ? ILockScreenExtStateController.ExtStateEvent.Companion.getImmersiveKey(extra) : null, customRowEntry.getKey())) {
                return true;
            }
        }
        return false;
    }
}
