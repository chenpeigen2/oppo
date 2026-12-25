package com.oplus.systemui.aod.display;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.OplusPackageManager;
import android.database.ContentObserver;
import android.hardware.display.OplusDisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.authentication.shared.model.AuthenticationResultModel$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.doze.DozeLogger$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.notification.helper.OsenseHelper;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.keyguard.IOplusKeyguardStyleServiceCallback;
import com.oplus.keyguard.OplusPowerBlockController;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.keyguard.utils.OplusAdfrRefreshRateController;
import com.oplus.systemui.KeyguardRotationTransitionController;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.off.battery.BatteryStatus;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.common.AodManager;
import com.oplus.systemui.aod.display.BaseDisplayUtil;
import com.oplus.systemui.aod.proxy.AodSettingsValueProxy;
import com.oplus.systemui.aod.sensor.AodSensorManager;
import com.oplus.systemui.aod.sensor.backlight.OplusAODLightController;
import com.oplus.systemui.aod.sensor.backlight.OplusPanoramicAODLightController;
import com.oplus.systemui.aod.stealthmode.AodStealthModeManager;
import com.oplus.systemui.aod.utils.AodPeakRefreshRateObserver;
import com.oplus.systemui.aod.utils.OplusOSAodManager;
import com.oplus.systemui.aod.zenmode.ZenAodUtils;
import com.oplus.systemui.keyguard.oneshot.OneShotAnimState;
import com.oplus.systemui.keyguard.oneshot.data.OneShotState;
import com.oplus.systemui.statusbar.notification.helper.OsenseHelperImpl;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.PendingResult;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;
import vendor.oplus.hardware.displaypanelfeature.V1_0.IDisplayPanelFeature;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SmoothTransitionController {
    private static final String AOD_HAS_SET_DEFAULT_AOD_STYLE_AND_MODE = "aod_has_set_default_aod_style_and_mode";
    private static final String AOD_SMOOTH_TRANSITION_CONTROLLER_PREFERENCE = "aod_smooth_transition_controller_settings";
    public static final String SMTSCREENTAG = "SmoothTransitionClient";
    private static final String TAG = "SmoothTransitionController";
    public static volatile int currentUserId;
    public static volatile boolean duringSmtProcessing;
    public static boolean hadBeenScreenOffLastGoingSleep;
    public static boolean isDreaming;
    public static volatile boolean isGoingToSleep;
    public static volatile boolean isKeyGuardVisible;
    public static volatile boolean isOccludedState;
    public static volatile boolean powerBlock;
    private static SmoothTransitionController sSmoothTransitionController;
    public static boolean smtDEBUG;
    private final Lazy aodDisplayUtil$delegate;
    private AODType aodTypeForClient;
    private final CopyOnWriteArrayList<SmoothTransitionClient> clients = new CopyOnWriteArrayList<>();
    private Runnable curEnableAdfrOtiPwRunnable;
    public int currentDeburninPostionY;
    private volatile SmoothTransitionUiState currentUiState;
    public volatile boolean deferredWorkshopKeyguard;
    public int delayLeaveAodByDisplay;
    public int displayState;
    private final BaseDisplayUtil.OplusDisplayStateListener displayStateListener;
    public boolean enableAnimForPanoramicDeBurnIn;
    public boolean gotoDozeWithOff;
    public boolean hasSwitchDarkModeInSleep;
    public volatile boolean inDisplayAodByDisplayFeature;
    public volatile boolean interceptScreenOnPowerUnblock;
    public volatile boolean isBiometricAuthenticated;
    public boolean isInit;
    public boolean isPwmPulseSupported;
    public boolean isSupportPanoramic;
    public boolean isSupportPanoramicAllDay;
    public boolean isSupportPanoramicAllDayByPanelFeature;
    public boolean isSupportPanoramicByPanelFeature;
    public boolean isSupportSmoothTransition;
    private KeyguardUpdateMonitor keyguardMonitor;
    private final ContentObserver keyguardStyleAodClockMarginTopObserver;
    private KeyguardViewMediator keyguardViewMediator;
    private String kgClockPkg;
    public long lastSysUiComponentRequestElapsed;
    private SmoothTransitionUiState lastUiState;
    private final BatteryStatus mBatteryStatus;
    private Context mContext;
    private final KeyguardUpdateMonitorCallback mKeyguardUpdateMonitorCB;
    public boolean mNotifyADFRState;
    private final WakefulnessLifecycle.Observer mWakefullnessLifeLifecycle;
    private final Object panoramicAodStateLock;
    public boolean panoramicAodUiState;
    private final OplusPowerBlockController.PowerBlockListener powerBlockListener;
    private volatile Runnable powerBlockRunnable;
    public int pwmPulseStateValue;
    private WeakReference<OplusPowerBlockController> referencePowerBlockController;
    private final ScreenLifecycle.Observer screenLifecycleListener;
    public int userBacklightAnimation;
    public int userDleayAfterSmoothTransitionAnimEND;
    public int userDurationOfAodMaskSmtAnim;
    public boolean userEnablePanoramic;
    public boolean userEnablePanoramicAllDay;
    public long userScrimAnimDuration;
    public int userSmoothTransitionDuration;
    public int userTargetBrightnessOfAod;
    public static final Companion Companion = new Companion();
    public static final String KEYGUARD_GALLERY_CLOCK = "com.oplus.keyguard.clock.gallery";
    public static final String KEYGUARD_GRAFFITI_CLOCK = "com.oplus.keyguard.clock.graffiti";
    private static final List<String> SHOW_WALLPAPER_STYLE_CLOCK_THEME_NAME_LIST = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{KEYGUARD_GALLERY_CLOCK, KEYGUARD_GRAFFITI_CLOCK});
    public static final String KEYGUARD_MAGAZINE_CLOCK = "com.oplus.keyguard.clock.magazine";
    public static final String KEYGUARD_TEXT_CLOCK = "com.oplus.keyguard.clock.text";
    private static final List<String> NOT_SHOW_WALLPAPER_HEIGHT_CLOCK_THEME_NAME_LIST = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{KEYGUARD_GRAFFITI_CLOCK, KEYGUARD_MAGAZINE_CLOCK, KEYGUARD_TEXT_CLOCK});
    public static volatile boolean isScreenON = true;
    private static final Set<String> IGNORED_REASONS = SetsKt__SetsKt.setOf((Object[]) new String[]{OplusPowerBlockController.REASON_TRUNON, "BiometricError", "onFinishedWakingUp", "GlobalLayout", "keyguardGone"});

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class AODType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AODType[] $VALUES;
        public static final AODType CLASSIC_AOD;
        public static final AODType OFF;
        public static final AODType ON;
        public static final AODType PANORAMIC_AOD;
        public static final AODType WORKSHOP_AOD;

        static {
            AODType aODType = new AODType("OFF", 0);
            OFF = aODType;
            AODType aODType2 = new AODType("ON", 1);
            ON = aODType2;
            AODType aODType3 = new AODType("CLASSIC_AOD", 2);
            CLASSIC_AOD = aODType3;
            AODType aODType4 = new AODType("WORKSHOP_AOD", 3);
            WORKSHOP_AOD = aODType4;
            AODType aODType5 = new AODType("PANORAMIC_AOD", 4);
            PANORAMIC_AOD = aODType5;
            AODType[] aODTypeArr = {aODType, aODType2, aODType3, aODType4, aODType5};
            $VALUES = aODTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(aODTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static AODType valueOf(String str) {
            return (AODType) Enum.valueOf(AODType.class, str);
        }

        public static AODType[] values() {
            return (AODType[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final boolean getHadBeenScreenOffLastGoingSleep() {
            return SmoothTransitionController.hadBeenScreenOffLastGoingSleep;
        }

        public final synchronized SmoothTransitionController getInstance(Context context) {
            SmoothTransitionController smoothTransitionController;
            try {
                if (SmoothTransitionController.sSmoothTransitionController == null) {
                    SmoothTransitionController.sSmoothTransitionController = new SmoothTransitionController(context.getApplicationContext());
                }
                smoothTransitionController = SmoothTransitionController.sSmoothTransitionController;
                smoothTransitionController.getClass();
            } catch (Throwable th) {
                throw th;
            }
            return smoothTransitionController;
        }

        public final List<String> getNOT_SHOW_WALLPAPER_HEIGHT_CLOCK_THEME_NAME_LIST() {
            return SmoothTransitionController.NOT_SHOW_WALLPAPER_HEIGHT_CLOCK_THEME_NAME_LIST;
        }

        public final boolean getPowerBlock() {
            return SmoothTransitionController.powerBlock;
        }

        public final List<String> getSHOW_WALLPAPER_STYLE_CLOCK_THEME_NAME_LIST() {
            return SmoothTransitionController.SHOW_WALLPAPER_STYLE_CLOCK_THEME_NAME_LIST;
        }

        public final boolean getSmtDEBUG() {
            return SmoothTransitionController.smtDEBUG;
        }

        public final boolean isPanoramicAodEnable(Context context) {
            return getInstance(context).isPanoramicAod();
        }

        public final boolean isWorkShopAodEnable(Context context) {
            return getInstance(context).isWorkShopAod();
        }

        public final boolean powerUnblockReasonCaredInSmoothTransition(String str) {
            if (SmoothTransitionController.IGNORED_REASONS.contains(str)) {
                return false;
            }
            return ((Intrinsics.areEqual(str, "BiometricAuthFailed") || Intrinsics.areEqual(str, "BiometricAcquired") || Intrinsics.areEqual(str, OplusPowerBlockController.REASON_BLOCK_TIMEOUT)) && SmoothTransitionController.isScreenON && !SmoothTransitionController.duringSmtProcessing) ? false : true;
        }

        public final void setDreaming(boolean z) {
            SmoothTransitionController.isDreaming = z;
        }

        public final void setGoingToSleep(boolean z) {
            SmoothTransitionController.isGoingToSleep = z;
        }

        public final void setHadBeenScreenOffLastGoingSleep(boolean z) {
            SmoothTransitionController.hadBeenScreenOffLastGoingSleep = z;
        }

        public final void setPowerBlock(boolean z) {
            SmoothTransitionController.powerBlock = z;
        }

        public final void setScreenON(boolean z) {
            SmoothTransitionController.isScreenON = z;
        }

        public final void setSmtDEBUG(boolean z) {
            SmoothTransitionController.smtDEBUG = z;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class SmoothTransitionUiState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SmoothTransitionUiState[] $VALUES;
        public static final SmoothTransitionUiState AOD_OFF;
        public static final SmoothTransitionUiState KEYGUARD;
        public static final SmoothTransitionUiState NORMAL_AOD;
        public static final SmoothTransitionUiState OCCLUDED;
        public static final SmoothTransitionUiState PANORAMIC_AOD;
        public static final SmoothTransitionUiState UNKNOW_STATE;
        public static final SmoothTransitionUiState UNLOCK;
        public static final SmoothTransitionUiState WORKSHOP_AOD;

        static {
            SmoothTransitionUiState smoothTransitionUiState = new SmoothTransitionUiState("UNKNOW_STATE", 0);
            UNKNOW_STATE = smoothTransitionUiState;
            SmoothTransitionUiState smoothTransitionUiState2 = new SmoothTransitionUiState("UNLOCK", 1);
            UNLOCK = smoothTransitionUiState2;
            SmoothTransitionUiState smoothTransitionUiState3 = new SmoothTransitionUiState("KEYGUARD", 2);
            KEYGUARD = smoothTransitionUiState3;
            SmoothTransitionUiState smoothTransitionUiState4 = new SmoothTransitionUiState("WORKSHOP_AOD", 3);
            WORKSHOP_AOD = smoothTransitionUiState4;
            SmoothTransitionUiState smoothTransitionUiState5 = new SmoothTransitionUiState("NORMAL_AOD", 4);
            NORMAL_AOD = smoothTransitionUiState5;
            SmoothTransitionUiState smoothTransitionUiState6 = new SmoothTransitionUiState("PANORAMIC_AOD", 5);
            PANORAMIC_AOD = smoothTransitionUiState6;
            SmoothTransitionUiState smoothTransitionUiState7 = new SmoothTransitionUiState("AOD_OFF", 6);
            AOD_OFF = smoothTransitionUiState7;
            SmoothTransitionUiState smoothTransitionUiState8 = new SmoothTransitionUiState("OCCLUDED", 7);
            OCCLUDED = smoothTransitionUiState8;
            SmoothTransitionUiState[] smoothTransitionUiStateArr = {smoothTransitionUiState, smoothTransitionUiState2, smoothTransitionUiState3, smoothTransitionUiState4, smoothTransitionUiState5, smoothTransitionUiState6, smoothTransitionUiState7, smoothTransitionUiState8};
            $VALUES = smoothTransitionUiStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(smoothTransitionUiStateArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static SmoothTransitionUiState valueOf(String str) {
            return (SmoothTransitionUiState) Enum.valueOf(SmoothTransitionUiState.class, str);
        }

        public static SmoothTransitionUiState[] values() {
            return (SmoothTransitionUiState[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.display.SmoothTransitionController$cleanInvalidateClients$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Predicate {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.function.Predicate
        public final boolean test(Object obj) {
            return ((SmoothTransitionClient) obj).getcallback() == null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.display.SmoothTransitionController$disableAdfrOtiPwAndAutoResume$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ String $reason;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    OplusAdfrRefreshRateController.INSTANCE.enableAdfrOtiPw(this.$reason.concat(" (resume)"));
                    break;
                default:
                    OplusAdfrRefreshRateController.INSTANCE.disableAdfrOtiPw(this.$reason);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.display.SmoothTransitionController$getDisplayPanelFeatureHidl$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class C20051 implements IDisplayPanelFeature.getDisplayPanelFeatureValueCallback {
        public /* synthetic */ PendingResult $pendingResult;

        @Override // vendor.oplus.hardware.displaypanelfeature.V1_0.IDisplayPanelFeature.getDisplayPanelFeatureValueCallback
        public final void onValues(ArrayList arrayList, int i) {
            PendingResult pendingResult = this.$pendingResult;
            if (i < 0 || arrayList == null) {
                pendingResult.setResult(null);
                return;
            }
            int[] iArr = new int[arrayList.size()];
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                iArr[i2] = ((Number) arrayList.get(i2)).intValue();
            }
            pendingResult.setResult(iArr);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.display.SmoothTransitionController$handleSmoothTransitionDisplayWhileUiStateChanged$2, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC20062 implements Runnable {
        public static final RunnableC20062 INSTANCE = new RunnableC20062();

        @Override // java.lang.Runnable
        public final void run() {
            ((OsenseHelperImpl) ((OsenseHelper) DependencyEx.sDependency.getDependency(OsenseHelper.class))).releaseAODSmoothTransitionAnimBoost();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.display.SmoothTransitionController$init$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C20071 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.aod.display.SmoothTransitionController$init$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        public final class C06771 implements FlowCollector {
            public /* synthetic */ SmoothTransitionController this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                SmoothTransitionController.access$notifyKeyguardTransitionRepositoryStatue(this.this$0, (TransitionStep) obj);
                return Unit.INSTANCE;
            }
        }

        public C20071(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SmoothTransitionController.this.new C20071(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20071) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow keyguardTransitionRepositoryTransition = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusAodController().getKeyguardTransitionRepositoryTransition();
                if (keyguardTransitionRepositoryTransition != null) {
                    SmoothTransitionController smoothTransitionController = SmoothTransitionController.this;
                    C06771 c06771 = new C06771();
                    c06771.this$0 = smoothTransitionController;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (keyguardTransitionRepositoryTransition.collect(c06771, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
    /* renamed from: com.oplus.systemui.aod.display.SmoothTransitionController$smoothTransitionRequestScreenState$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC20082 implements Runnable {
        public /* synthetic */ String $reason;
        public /* synthetic */ Ref$IntRef $value;
        public /* synthetic */ SmoothTransitionController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (!AodData.getInstance(this.this$0.getMContext()).mAodIsInShow) {
                LogUtil.w$default(LogUtil.TAG_AOD, SmoothTransitionController.TAG, "smoothTransitionRequestScreenState aod not in show, ignore requestScreenState", null, 8);
                return;
            }
            this.this$0.getAodDisplayUtil().requestScreenState(1, this.$value.element, this.$reason);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.display.SmoothTransitionController$unregisterSmoothTransitionCallback$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class C20091 implements Predicate {
        public /* synthetic */ IOplusKeyguardStyleServiceCallback $callback;

        @Override // java.util.function.Predicate
        public final boolean test(Object obj) {
            return ((SmoothTransitionClient) obj).getcallback() == this.$callback;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.display.SmoothTransitionController$updateCurrentUiState$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC20101 implements Runnable {
        public /* synthetic */ boolean $finalAnim;
        public /* synthetic */ Object $finalUIState;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ SmoothTransitionController this$0;

        public /* synthetic */ RunnableC20101(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    SmoothTransitionUiState smoothTransitionUiState = this.this$0.currentUiState;
                    SmoothTransitionController smoothTransitionController = this.this$0;
                    SmoothTransitionUiState smoothTransitionUiState2 = (SmoothTransitionUiState) this.$finalUIState;
                    boolean z = this.$finalAnim;
                    synchronized (smoothTransitionUiState) {
                        Iterator it = smoothTransitionController.clients.iterator();
                        while (it.hasNext()) {
                            ((SmoothTransitionClient) it.next()).onSameUiStateChanged(smoothTransitionUiState2.ordinal(), z);
                        }
                    }
                    return;
                case 1:
                    SmoothTransitionUiState smoothTransitionUiState3 = this.this$0.currentUiState;
                    SmoothTransitionController smoothTransitionController2 = this.this$0;
                    SmoothTransitionUiState smoothTransitionUiState4 = (SmoothTransitionUiState) this.$finalUIState;
                    boolean z2 = this.$finalAnim;
                    synchronized (smoothTransitionUiState3) {
                        if (smoothTransitionController2.currentUiState == smoothTransitionUiState4) {
                            Iterator it2 = smoothTransitionController2.clients.iterator();
                            while (it2.hasNext()) {
                                ((SmoothTransitionClient) it2.next()).onUiStateChanged(smoothTransitionUiState4.ordinal(), z2);
                            }
                            return;
                        } else {
                            LogUtil.i$default(LogUtil.TAG_AOD, SmoothTransitionController.TAG, "client onUiStateChanged return, currentUiState:" + smoothTransitionController2.currentUiState + ", finalUIState:" + smoothTransitionUiState4, null, 8);
                            return;
                        }
                    }
                default:
                    Companion companion = SmoothTransitionController.Companion;
                    companion.setPowerBlock(this.$finalAnim);
                    LogUtil.i$default(LogUtil.TAG_AOD, SmoothTransitionController.TAG, DozeLogger$$ExternalSyntheticOutline0.m("onPowerBlockCallback, powerBlock=", ", reason=", (String) this.$finalUIState, companion.getPowerBlock()), null, 8);
                    this.this$0.notifyPowerUnblockUiStateOfSmoothTransition((String) this.$finalUIState);
                    return;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.display.SmoothTransitionController$updateUiDeBurnin$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC20111 implements Runnable {
        public /* synthetic */ int $duration;
        public /* synthetic */ int $y;
        public /* synthetic */ SmoothTransitionController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            SmoothTransitionController.access$updateUiDeBurnin(this.this$0, this.$y, this.$duration);
        }
    }

    public SmoothTransitionController(Context context) {
        this.mContext = context;
        SmoothTransitionController$$ExternalSyntheticLambda0 smoothTransitionController$$ExternalSyntheticLambda0 = new SmoothTransitionController$$ExternalSyntheticLambda0();
        smoothTransitionController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.aodDisplayUtil$delegate = LazyKt__LazyJVMKt.lazy(smoothTransitionController$$ExternalSyntheticLambda0);
        this.enableAnimForPanoramicDeBurnIn = true;
        this.gotoDozeWithOff = true;
        SmoothTransitionUiState smoothTransitionUiState = SmoothTransitionUiState.UNKNOW_STATE;
        this.currentUiState = smoothTransitionUiState;
        this.lastUiState = smoothTransitionUiState;
        this.kgClockPkg = "";
        this.panoramicAodStateLock = new Object();
        this.aodTypeForClient = AODType.ON;
        this.mBatteryStatus = new BatteryStatus(this.mContext);
        this.pwmPulseStateValue = -1;
        SmoothTransitionController$screenLifecycleListener$1 smoothTransitionController$screenLifecycleListener$1 = new SmoothTransitionController$screenLifecycleListener$1();
        smoothTransitionController$screenLifecycleListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.screenLifecycleListener = smoothTransitionController$screenLifecycleListener$1;
        SmoothTransitionController$mWakefullnessLifeLifecycle$1 smoothTransitionController$mWakefullnessLifeLifecycle$1 = new SmoothTransitionController$mWakefullnessLifeLifecycle$1();
        smoothTransitionController$mWakefullnessLifeLifecycle$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWakefullnessLifeLifecycle = smoothTransitionController$mWakefullnessLifeLifecycle$1;
        SmoothTransitionController$displayStateListener$1 smoothTransitionController$displayStateListener$1 = new SmoothTransitionController$displayStateListener$1();
        smoothTransitionController$displayStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.displayStateListener = smoothTransitionController$displayStateListener$1;
        SmoothTransitionController$mKeyguardUpdateMonitorCB$1 smoothTransitionController$mKeyguardUpdateMonitorCB$1 = new SmoothTransitionController$mKeyguardUpdateMonitorCB$1();
        smoothTransitionController$mKeyguardUpdateMonitorCB$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardUpdateMonitorCB = smoothTransitionController$mKeyguardUpdateMonitorCB$1;
        SmoothTransitionController$powerBlockListener$1 smoothTransitionController$powerBlockListener$1 = new SmoothTransitionController$powerBlockListener$1();
        smoothTransitionController$powerBlockListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.powerBlockListener = smoothTransitionController$powerBlockListener$1;
        final Handler handler = new Handler(Looper.getMainLooper());
        this.keyguardStyleAodClockMarginTopObserver = new ContentObserver(handler) { // from class: com.oplus.systemui.aod.display.SmoothTransitionController$keyguardStyleAodClockMarginTopObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                super.onChange(z);
                if (this.this$0.getAodDisplayUtil().reshowDreamWhileDreaming && this.this$0.isWorkShopAod() && DeviceStateController.getInstance().isFolding() && SmoothTransitionController.KEYGUARD_MAGAZINE_CLOCK.equals(this.this$0.kgClockPkg)) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "SmoothTransitionController-->oplus_keyguardstyle_aod_clock_margin_top change after reshowDreamWhileDreaming");
                    }
                    SmoothTransitionController smoothTransitionController = this.this$0;
                    Handler mainHandler = SystemUIThreadUtil.getMainHandler();
                    SmoothTransitionController$updateCurrentAODType$2$1 smoothTransitionController$updateCurrentAODType$2$1 = new SmoothTransitionController$updateCurrentAODType$2$1(7);
                    smoothTransitionController$updateCurrentAODType$2$1.this$0 = smoothTransitionController;
                    VarHandle.storeStoreFence();
                    mainHandler.postDelayed(smoothTransitionController$updateCurrentAODType$2$1, 100L);
                }
            }
        };
    }

    public static final void access$notifyKeyguardTransitionRepositoryStatue(SmoothTransitionController smoothTransitionController, TransitionStep transitionStep) {
        smoothTransitionController.getClass();
        if (transitionStep.getTo() == KeyguardState.GONE && transitionStep.getTransitionState() == TransitionState.FINISHED) {
            AODDisplayUtil aodDisplayUtil = smoothTransitionController.getAodDisplayUtil();
            NotificationShadeWindowController notificationShadeWindowController = (NotificationShadeWindowController) Dependency.sDependency.getDependencyInner(NotificationShadeWindowController.class);
            boolean zCheckMaskShow = aodDisplayUtil.mOplusAODMaskAnimController.checkMaskShow(notificationShadeWindowController != null ? notificationShadeWindowController.getWindowRootView() : null);
            if (isScreenON && !isGoingToSleep && !isKeyGuardVisible && zCheckMaskShow) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    KeyguardState from = transitionStep.getFrom();
                    KeyguardState to = transitionStep.getTo();
                    TransitionState transitionState = transitionStep.getTransitionState();
                    boolean z = isScreenON;
                    boolean z2 = isKeyGuardVisible;
                    StringBuilder sb = new StringBuilder("notifyKeyguardTransitionRepositoryStatue, form: ");
                    sb.append(from);
                    sb.append(", to: ");
                    sb.append(to);
                    sb.append(", state: ");
                    sb.append(transitionState);
                    sb.append(", isScreenON:");
                    sb.append(z);
                    sb.append(", isKeyGuardVisible:");
                    Log.d("SystemUi--Aod", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(", +aodMaskVisible:", "SmoothTransitionController-->", sb, z2, zCheckMaskShow));
                }
                smoothTransitionController.getAodDisplayUtil().hideAodBlackView("KeyguardTransitionGONE");
            }
        }
        if (transitionStep.getFrom() == KeyguardState.DOZING && transitionStep.getTo() == KeyguardState.LOCKSCREEN && transitionStep.getTransitionState() == TransitionState.FINISHED) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "SmoothTransitionController-->".concat("notifyKeyguardTransitionRepositoryStatue, form: " + transitionStep.getFrom() + ", to: " + transitionStep.getTo() + ", state: " + transitionStep.getTransitionState()));
            }
            if (isDreaming || isGoingToSleep || !isKeyGuardVisible || ((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mKeyguardGoingAway) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    Log.d("SystemUi--Aod", "SmoothTransitionController-->notifyKeyguardTransitionRepositoryStatue, not suitable");
                    return;
                }
                return;
            }
            SmoothTransitionUiState powerOnUiState = smoothTransitionController.getPowerOnUiState();
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "notifyKeyguardTransitionRepositoryStatue:" + powerOnUiState, null, 8);
            smoothTransitionController.updateCurrentUistateWorkThread(powerOnUiState, smoothTransitionController.isWorkShopAod() || smoothTransitionController.isPanoramicAod());
        }
    }

    public static final void access$notifyKeyguardVisibilityChanged(SmoothTransitionController smoothTransitionController) {
        logSmoothTransitionState();
        NotificationShadeWindowController notificationShadeWindowController = (NotificationShadeWindowController) Dependency.sDependency.getDependencyInner(NotificationShadeWindowController.class);
        if (notificationShadeWindowController == null || !((NotificationShadeWindowControllerImpl) notificationShadeWindowController).mCurrentState.shadeFadingIn) {
            SmoothTransitionUiState powerOffUiState = !isKeyGuardVisible ? (smoothTransitionController.isDreamingAndScreenOFF() || isGoingToSleep) ? smoothTransitionController.getPowerOffUiState() : smoothTransitionController.getPowerOnUiState() : (isDreaming || isGoingToSleep) ? smoothTransitionController.getPowerOffUiState() : SmoothTransitionUiState.KEYGUARD;
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "notifyKeyguardVisibilityChanged:" + powerOffUiState + ", anim:true", null, 8);
            smoothTransitionController.updateCurrentUistateWorkThread(powerOffUiState, true);
        }
    }

    public static final void access$notifyPanoramicAodStateToVRR(SmoothTransitionController smoothTransitionController, boolean z, boolean z2) {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        SmoothTransitionController$notifyPanoramicAodStateToVRR$1 smoothTransitionController$notifyPanoramicAodStateToVRR$1 = new SmoothTransitionController$notifyPanoramicAodStateToVRR$1();
        smoothTransitionController$notifyPanoramicAodStateToVRR$1.this$0 = smoothTransitionController;
        smoothTransitionController$notifyPanoramicAodStateToVRR$1.$forceNotify = z2;
        smoothTransitionController$notifyPanoramicAodStateToVRR$1.$isGoingToSleep = z;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(smoothTransitionController$notifyPanoramicAodStateToVRR$1);
    }

    public static final void access$setDefaultOpenAodStyleAndMode(SmoothTransitionController smoothTransitionController) {
        AodFeatureOption aodFeatureOption = AodFeatureOption.INSTANCE;
        aodFeatureOption.getClass();
        if (!AodFeatureOption.isSupportAod()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "SmoothTransitionController-->setDefaultOpenAodStyleAndMode: not support aod!");
                return;
            }
            return;
        }
        int defaultOpenAodStyleAndMode = aodFeatureOption.getDefaultOpenAodStyleAndMode();
        if (defaultOpenAodStyleAndMode == 0) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "SmoothTransitionController-->setDefaultOpenAodStyleAndMode: no need open!");
                return;
            }
            return;
        }
        if (aodFeatureOption.getSFirstApiLevel() >= 36) {
            try {
            } catch (RemoteException e) {
                LogUtil.e$default(LogUtil.TAG_AOD, TAG, FileProvider$$ExternalSyntheticOutline0.m("isSystemHasNotUpdate: RemoteException", e.getMessage()), null, 8);
            } catch (SecurityException e2) {
                LogUtil.e$default(LogUtil.TAG_AOD, TAG, FileProvider$$ExternalSyntheticOutline0.m("isSystemHasNotUpdate: SecurityException", e2.getMessage()), null, 8);
            }
            boolean z = OplusPackageManager.getOplusPackageManager(smoothTransitionController.mContext).getSystemUpdateInfo().getUpdateType() == 0;
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("isSystemHasNotUpdate: result = ", z), null, 8);
            if (z) {
                SharedPreferences sharedPreferences = smoothTransitionController.mContext.getSharedPreferences(AOD_SMOOTH_TRANSITION_CONTROLLER_PREFERENCE, 0);
                if (sharedPreferences.getInt(AOD_HAS_SET_DEFAULT_AOD_STYLE_AND_MODE, 0) == 1) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "SmoothTransitionController-->setDefaultOpenAodStyleAndMode: has set default style and mode.");
                        return;
                    }
                    return;
                }
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putInt(AOD_HAS_SET_DEFAULT_AOD_STYLE_AND_MODE, 1);
                editorEdit.apply();
                AbsSettingsValueProxy.setSecureIntValue(smoothTransitionController.mContext, "Setting_AodSwitchEnable", 1);
                switch (defaultOpenAodStyleAndMode) {
                    case 1:
                    case 2:
                        AodSettingsValueProxy.setAodType(0, smoothTransitionController.mContext);
                        break;
                    case 3:
                    case 4:
                        AodSettingsValueProxy.setAodType(1, smoothTransitionController.mContext);
                        break;
                    case 5:
                    case 6:
                        AodSettingsValueProxy.setAodType(2, smoothTransitionController.mContext);
                        break;
                }
                switch (defaultOpenAodStyleAndMode) {
                    case 1:
                    case 3:
                    case 5:
                        AbsSettingsValueProxy.setSecureIntValue(smoothTransitionController.mContext, "Setting_AodEnableImmediate", 0);
                        AbsSettingsValueProxy.setSecureIntValue(smoothTransitionController.mContext, "Setting_AodUserSetTime", 0);
                        AbsSettingsValueProxy.setSecureIntValue(smoothTransitionController.mContext, "Setting_AodUserEnergySavingSet", 2);
                        break;
                    case 2:
                    case 4:
                    case 6:
                        AbsSettingsValueProxy.setSecureIntValue(smoothTransitionController.mContext, "Setting_AodEnableImmediate", 1);
                        AbsSettingsValueProxy.setSecureIntValue(smoothTransitionController.mContext, "Setting_AodUserSetTime", 0);
                        AbsSettingsValueProxy.setSecureIntValue(smoothTransitionController.mContext, "Setting_AodUserEnergySavingSet", 0);
                        break;
                }
                LogUtil.i$default(LogUtil.TAG_AOD, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(defaultOpenAodStyleAndMode, "setDefaultOpenAodStyleAndMode: defaultOpenAodStyleAndMode = "), null, 8);
                return;
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "SmoothTransitionController-->setDefaultOpenAodStyleAndMode: under BAKLAVA or system has been updated.");
        }
    }

    public static final void access$updateCurrentAODType(SmoothTransitionController smoothTransitionController) {
        AODType aODType = (!isScreenON || isGoingToSleep) ? smoothTransitionController.getAodDisplayUtil().isClassicProcessType() ? AODType.CLASSIC_AOD : smoothTransitionController.getAodDisplayUtil().isPanoramicProcessType() ? AODType.PANORAMIC_AOD : smoothTransitionController.getAodDisplayUtil().isWorkshopProcessType() ? AODType.WORKSHOP_AOD : AODType.OFF : AODType.ON;
        if (aODType == smoothTransitionController.aodTypeForClient) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "SmoothTransitionController-->".concat("updateCurrentAODType, same aod type, aodTypeForClient:" + smoothTransitionController.aodTypeForClient));
                return;
            }
            return;
        }
        smoothTransitionController.aodTypeForClient = aODType;
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "updateCurrentAODType  new AodType = " + aODType, null, 8);
        synchronized (smoothTransitionController.aodTypeForClient) {
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            SmoothTransitionController$updateCurrentAODType$2$1 smoothTransitionController$updateCurrentAODType$2$1 = new SmoothTransitionController$updateCurrentAODType$2$1(0);
            smoothTransitionController$updateCurrentAODType$2$1.this$0 = smoothTransitionController;
            VarHandle.storeStoreFence();
            companion.postOnMainThreadImmediately(smoothTransitionController$updateCurrentAODType$2$1);
        }
    }

    public static final void access$updateUiDeBurnin(SmoothTransitionController smoothTransitionController, int i, int i2) {
        if (!smoothTransitionController.isWorkShopAod()) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "smooth transition not enable", null, 8);
            return;
        }
        if (AodData.getInstance(smoothTransitionController.mContext).mAodOptionsMgr.isCurrentAodSwitchEnable() && AodData.getInstance(smoothTransitionController.mContext).isAodFullScreenEnable() && OplusSubDisplayUtils.Companion.getInstance(smoothTransitionController.mContext).getSubDisplayShow()) {
            LogUtil.w$default(LogUtil.TAG_AOD, TAG, "sub screen don't need update ui state", null, 8);
        } else {
            if (AodData.getInstance(smoothTransitionController.mContext).getAodType() != 1) {
                return;
            }
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i2, "updateUiDeBurnin ---------> x:0,y:", ",duration:"), null, 8);
            Iterator<SmoothTransitionClient> it = smoothTransitionController.clients.iterator();
            while (it.hasNext()) {
                it.next().requestUiDeBurnin(i, i2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AODDisplayUtil getAodDisplayUtil() {
        return (AODDisplayUtil) this.aodDisplayUtil$delegate.getValue();
    }

    public static int[] getDisplayPanelFeature(int i, int[] iArr) {
        try {
            vendor.oplus.hardware.displaypanelfeature.IDisplayPanelFeature aidlService = KeyguardUtils.Companion.getAidlService();
            if (aidlService == null) {
                return getDisplayPanelFeatureHidl(i);
            }
            aidlService.getDisplayPanelFeatureValue(i, iArr);
            return iArr;
        } catch (Exception e) {
            LogUtil.e$default(LogUtil.TAG_AOD, TAG, FileProvider$$ExternalSyntheticOutline0.m("getDisplayFeature error: ", e.getMessage()), null, 8);
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusAodController().logAodEvent(RowInflaterTask$$ExternalSyntheticOutline0.m("getDisplayFeature error: \n ", e));
            return null;
        }
    }

    public static int[] getDisplayPanelFeatureHidl(int i) throws InterruptedException {
        PendingResult pendingResult = new PendingResult();
        try {
            IDisplayPanelFeature service = IDisplayPanelFeature.getService();
            if (service == null) {
                LogUtil.i$default(LogUtil.TAG_AOD, TAG, "getDisplayFeature achieve displayPanelFeature failed", null, 8);
                return null;
            }
            C20051 c20051 = new C20051();
            c20051.$pendingResult = pendingResult;
            VarHandle.storeStoreFence();
            ((IDisplayPanelFeature.Proxy) service).getDisplayPanelFeatureValue(i, c20051);
            try {
                pendingResult.mLatch.await(1L, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                Log.i("PendingResult", e.getMessage());
            }
            return (int[]) pendingResult.mResult;
        } catch (Exception e2) {
            LogUtil.e$default(LogUtil.TAG_AOD, TAG, FileProvider$$ExternalSyntheticOutline0.m("getDisplayFeature error: ", e2.getMessage()), null, 8);
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusAodController().logAodEvent(RowInflaterTask$$ExternalSyntheticOutline0.m("getDisplayPanelFeatureHidl error: \n ", e2));
            return null;
        }
    }

    public static final synchronized SmoothTransitionController getInstance(Context context) {
        return Companion.getInstance(context);
    }

    public static final boolean isPanoramicAodEnable(Context context) {
        return Companion.isPanoramicAodEnable(context);
    }

    public static boolean isWakingByFingerprint() {
        return ((WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class)).getLastWakeReason() == 98;
    }

    public static final boolean isWorkShopAodEnable(Context context) {
        return Companion.isWorkShopAodEnable(context);
    }

    public static void logSmoothTransitionState() {
        if (smtDEBUG && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            boolean z = isScreenON;
            boolean z2 = isKeyGuardVisible;
            boolean z3 = powerBlock;
            boolean z4 = isGoingToSleep;
            boolean z5 = isOccludedState;
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("------#########smoothState:\n------isScreenOn:", "\n------isKeyguardVisible:", "\n------powerBlock:", z, z2);
            KeyguardLogger$$ExternalSyntheticOutline0.m("\n------isGoingToSleep:", "\n------isOccludedState:", sbM, z3, z4);
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("SmoothTransitionController-->", "SystemUi--Aod", sbM, z5);
        }
    }

    public static void notifyPowerOffUiStateOfSmoothTransition$default(SmoothTransitionController smoothTransitionController) {
        SmoothTransitionUiState powerOffUiState = smoothTransitionController.getPowerOffUiState();
        boolean z = false;
        if ((AodData.getInstance(smoothTransitionController.mContext).mAodOptionsMgr.isCurrentAodSwitchEnable() || ZenAodUtils.shouldShowZenAod(smoothTransitionController.mContext)) && !smoothTransitionController.getAodDisplayUtil().isOffWhileDreaming() && ((smoothTransitionController.isWorkShopAod() || smoothTransitionController.isPanoramicAod()) && isScreenON && !smoothTransitionController.getAodDisplayUtil().isOffWhileDreaming() && (!smoothTransitionController.getAodDisplayUtil().isNoneLocalHbmPanoramicTypeHasMask() || smoothTransitionController.getAodDisplayUtil().mKgShowingWhileGoingToSleep))) {
            z = true;
        }
        smoothTransitionController.disableAdfrOtiPwAndAutoResume("power_off");
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "startSmoothTransitionPowerOffAnim:" + powerOffUiState + "," + z, null, 8);
        smoothTransitionController.updateCurrentUistateWorkThread(powerOffUiState, z);
    }

    private final void setCurrentUiState(SmoothTransitionUiState smoothTransitionUiState) {
        synchronized (this.currentUiState) {
            try {
                if (this.currentUiState != smoothTransitionUiState) {
                    handleSmoothTransitionDisplayWhileUiStateChanged(this.currentUiState, smoothTransitionUiState);
                    this.lastUiState = this.currentUiState;
                    this.currentUiState = smoothTransitionUiState;
                    if (isPowerOnUiState(smoothTransitionUiState)) {
                        setDuringSmtProcessing("setCurrentUiState(powerOn=" + smoothTransitionUiState + ")", false);
                    }
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "SmoothTransitionController-->".concat("setCurrentUiState:" + this.currentUiState + ", lastUiState:" + this.lastUiState));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void setDisplayPanelFeature(ArrayList<Integer> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "setDisplayPanelFeature, empty value", null, 8);
            return;
        }
        try {
            vendor.oplus.hardware.displaypanelfeature.IDisplayPanelFeature aidlService = KeyguardUtils.Companion.getAidlService();
            if (aidlService != null) {
                int[] iArr = {arrayList.get(0).intValue()};
                aidlService.setDisplayPanelFeatureValue(217, iArr);
                LogUtil.i$default(LogUtil.TAG_AOD, TAG, "setDisplayPanelFeature aidl:" + Arrays.toString(iArr), null, 8);
                return;
            }
            IDisplayPanelFeature service = IDisplayPanelFeature.getService();
            if (service != null) {
                ((IDisplayPanelFeature.Proxy) service).setDisplayPanelFeatureValue(arrayList, 217);
            }
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "setDisplayPanelFeature:" + arrayList, null, 8);
        } catch (Exception e) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("hbmControl exception : ", e), null, 8);
        }
    }

    private final void setPanoramicAODBacklightToSF(boolean z) {
        if (AodData.getInstance(this.mContext).mAodOptionsMgr.isCurrentFullScreen()) {
            return;
        }
        OplusOSAodManager.getInstance().setSfPanoramicAodToSF(z);
    }

    private final void setPanoramicStatusForApplication(boolean z) {
        if (AbsSettingsValueProxy.getSecureIntValue(this.mContext, "oplus_keyguard_panoramic_aod_support", 0) == 1) {
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusAodController().logAodEvent(KeyguardLogger$$ExternalSyntheticOutline0.m("setPanoramicAodSupport skip, already ON, enable = ", z));
        } else {
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusAodController().logAodEvent(PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("setPanoramicAodSupport result = ", ", enable = ", AbsSettingsValueProxy.setSecureIntValueWithResult(this.mContext, "oplus_keyguard_panoramic_aod_support", z ? 1 : 0), z));
        }
    }

    private final void setPanoramicSupportAllDayForApplication(boolean z) {
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusAodController().logAodEvent(PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("setPanoramicAodAllDaySupport result = ", ", enable = ", AbsSettingsValueProxy.setSecureIntValueWithResult(this.mContext, "oplus_keyguard_panoramic_aod_all_day_support", z ? 1 : 0), z));
    }

    private final void setWorkshopStatusForApplication(boolean z) {
        if (AbsSettingsValueProxy.getSecureIntValue(this.mContext, "oplus_keyguard_workshop_aod_support", 0) == 1) {
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusAodController().logAodEvent(KeyguardLogger$$ExternalSyntheticOutline0.m("setWorkshopAodSupport skip, already ON, enable = ", z));
        } else {
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusAodController().logAodEvent(PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("setWorkshopAodSupport result = ", ", enable = ", AbsSettingsValueProxy.setSecureIntValueWithResult(this.mContext, "oplus_keyguard_workshop_aod_support", z ? 1 : 0), z));
        }
    }

    public final boolean calculateFinalAnimState(SmoothTransitionUiState smoothTransitionUiState, boolean z) {
        SmoothTransitionUiState smoothTransitionUiState2 = SmoothTransitionUiState.UNLOCK;
        boolean z2 = true;
        if (smoothTransitionUiState == smoothTransitionUiState2) {
            boolean zIsUnlockOrInterruptScene = ((OneShotAnimState) DependencyEx.sDependency.getDependency(OneShotAnimState.class)).isUnlockOrInterruptScene();
            LogUtil.w$default(LogUtil.TAG_AOD, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("isOneShotUnlockOrInterruptScene(), result = ", zIsUnlockOrInterruptScene), null, 8);
            if (zIsUnlockOrInterruptScene) {
                LogUtil.w$default(LogUtil.TAG_AOD, TAG, "change " + this.currentUiState + " to " + smoothTransitionUiState + ", KGD & ONESHOT: set anim to true", null, 8);
                return true;
            }
        }
        if (this.currentUiState == smoothTransitionUiState2 && (smoothTransitionUiState == SmoothTransitionUiState.PANORAMIC_AOD || smoothTransitionUiState == SmoothTransitionUiState.WORKSHOP_AOD)) {
            OneShotState oneShotState = ((OneShotAnimState) DependencyEx.sDependency.getDependency(OneShotAnimState.class)).getOneShotState();
            oneShotState.getClass();
            if (oneShotState != OneShotState.UNLOCK_ANIM_LAUNCHER && oneShotState != OneShotState.LOCK_ANIM_LAUNCHER) {
                z2 = false;
            }
            LogUtil.w$default(LogUtil.TAG_AOD, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("isOneShotLockOrInterruptScene(), result = ", z2), null, 8);
            if (z2) {
                LogUtil.w$default(LogUtil.TAG_AOD, TAG, "change " + this.currentUiState + " to " + smoothTransitionUiState + ", LA & ONESHOT: set anim to false", null, 8);
                return false;
            }
        }
        if (smoothTransitionUiState == SmoothTransitionUiState.WORKSHOP_AOD && getAodDisplayUtil().isOffWhileDreaming()) {
            return false;
        }
        return z;
    }

    public final int changePositionToIndex(int i) {
        int aodBurningTop = AodData.getInstance(this.mContext).getAodBurningTop();
        int aodAreaBottom = ((AodData.getInstance(this.mContext).getAodAreaBottom() - AodData.getInstance(this.mContext).getDefaultClockHeight()) - aodBurningTop) / (AodData.getInstance(this.mContext).getDefaultAreaOrder() - 1);
        if (aodAreaBottom != 0) {
            return (i - aodBurningTop) / aodAreaBottom;
        }
        return 0;
    }

    public final void cleanInvalidateClients() {
        this.clients.removeIf(AnonymousClass1.INSTANCE);
    }

    public final void disableAdfrOtiPwAndAutoResume(String str) {
        Runnable runnable;
        Handler workHandler = KeyguardThreadUtil.Companion.getWorkHandler();
        Runnable runnable2 = this.curEnableAdfrOtiPwRunnable;
        if (runnable2 != null) {
            workHandler.removeCallbacks(runnable2);
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
        anonymousClass2.$reason = str;
        VarHandle.storeStoreFence();
        this.curEnableAdfrOtiPwRunnable = anonymousClass2;
        AnonymousClass2 anonymousClass22 = new AnonymousClass2(1);
        anonymousClass22.$reason = str;
        VarHandle.storeStoreFence();
        workHandler.post(anonymousClass22);
        if (str.equals("power_off") || (runnable = this.curEnableAdfrOtiPwRunnable) == null) {
            return;
        }
        workHandler.postDelayed(runnable, 1500L);
    }

    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "***********dump********", null, 8);
        if (strArr.length == 3 && "smt".equals(strArr[0])) {
            String str = strArr[1];
            if ("delayforscreen".equals(str)) {
                this.delayLeaveAodByDisplay = Integer.parseInt(strArr[2]);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    KeyguardService$$ExternalSyntheticOutline0.m(this.delayLeaveAodByDisplay, "delayLeaveAodByDisplay:", "SmoothTransitionController-->", "SystemUi--Aod");
                }
            } else if ("targetBrightnessOfAod".equals(str)) {
                this.userTargetBrightnessOfAod = Integer.parseInt(strArr[2]);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    KeyguardService$$ExternalSyntheticOutline0.m(this.userTargetBrightnessOfAod, "targetBrightnessOfAod:", "SmoothTransitionController-->", "SystemUi--Aod");
                }
            } else if ("userScrimAnimDuration".equals(str)) {
                this.userScrimAnimDuration = Long.parseLong(strArr[2]);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m(this.userScrimAnimDuration, "userScrimAnimDuration:", "SmoothTransitionController-->", "SystemUi--Aod");
                }
            } else if ("userDleayAfterSmoothTransitionAnimEND".equals(str)) {
                this.userDleayAfterSmoothTransitionAnimEND = Integer.parseInt(strArr[2]);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    KeyguardService$$ExternalSyntheticOutline0.m(this.userDleayAfterSmoothTransitionAnimEND, "userDleayAfterSmoothTransitionAnimEND:", "SmoothTransitionController-->", "SystemUi--Aod");
                }
            } else if ("userBacklightAnimation".equals(str)) {
                this.userBacklightAnimation = Integer.parseInt(strArr[2]);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    KeyguardService$$ExternalSyntheticOutline0.m(this.userBacklightAnimation, "userBacklightAnimation:", "SmoothTransitionController-->", "SystemUi--Aod");
                }
            } else if ("userDurationOfAodMaskSmtAnim".equals(str)) {
                this.userDurationOfAodMaskSmtAnim = Integer.parseInt(strArr[2]);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    KeyguardService$$ExternalSyntheticOutline0.m(this.userDurationOfAodMaskSmtAnim, "userDurationOfAodMaskSmtAnim:", "SmoothTransitionController-->", "SystemUi--Aod");
                }
            } else if ("userSmoothTransitionDuration".equals(str)) {
                this.userSmoothTransitionDuration = Integer.parseInt(strArr[2]);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    KeyguardService$$ExternalSyntheticOutline0.m(this.userSmoothTransitionDuration, "userSmoothTransitionDuration:", "SmoothTransitionController-->", "SystemUi--Aod");
                }
            } else if ("smtDEBUG".equals(str)) {
                smtDEBUG = Boolean.parseBoolean(strArr[2]);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    OplusLockIconView$$ExternalSyntheticOutline0.m("smtDEBUG:", "SmoothTransitionController-->", "SystemUi--Aod", smtDEBUG);
                }
            } else if ("UiState".equals(str)) {
                printWriter.println("SmoothTransitionController: currentUiState:" + this.currentUiState + " ,lastUiState:" + this.lastUiState);
            } else if ("userEnablePanoramic".equals(str)) {
                this.userEnablePanoramic = Boolean.parseBoolean(strArr[2]);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    OplusLockIconView$$ExternalSyntheticOutline0.m("userEnablePanoramic:", "SmoothTransitionController-->", "SystemUi--Aod", this.userEnablePanoramic);
                }
                if (Build.isDebuggable()) {
                    setPanoramicStatusForApplication(this.userEnablePanoramic);
                }
            } else if ("userEnablePanoramicAllDay".equals(str)) {
                this.userEnablePanoramicAllDay = Boolean.parseBoolean(strArr[2]);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    OplusLockIconView$$ExternalSyntheticOutline0.m("userEnablePanoramicAllDay:", "SmoothTransitionController-->", "SystemUi--Aod", this.userEnablePanoramicAllDay);
                }
                if (Build.isDebuggable()) {
                    boolean z = this.userEnablePanoramicAllDay;
                    this.isSupportPanoramicAllDay = z;
                    setPanoramicSupportAllDayForApplication(z);
                }
            } else if ("enableAnimForPanoramicDeBurnIn".equals(str)) {
                this.enableAnimForPanoramicDeBurnIn = Boolean.parseBoolean(strArr[2]);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    OplusLockIconView$$ExternalSyntheticOutline0.m("enableAnimForPanoramicDeBurnIn:", "SmoothTransitionController-->", "SystemUi--Aod", this.enableAnimForPanoramicDeBurnIn);
                }
            }
            printWriter.println("SmoothTransitionController:");
            OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "\tgotoDozeWithOff=", this.gotoDozeWithOff);
            OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "\tisSupportSmoothTransition=", this.isSupportSmoothTransition);
            OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "\tisSupportPanoramic=", this.isSupportPanoramic);
            OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "\tisSupportPanoramicAllDay=", this.isSupportPanoramicAllDay);
            BiometricMessageDeferral$$ExternalSyntheticOutline0.m("\tdefaultOpenAodStyleAndMode=", AodFeatureOption.INSTANCE.getDefaultOpenAodStyleAndMode(), printWriter);
        }
    }

    public final void enterTransitionScreenStateControl() {
        if (!this.isSupportSmoothTransition || !isWorkShopAod() || isScreenON || this.inDisplayAodByDisplayFeature) {
            LogUtil.w$default(LogUtil.TAG_AOD, TAG, "config not support enter aod by display panel feature!", null, 8);
            return;
        }
        this.inDisplayAodByDisplayFeature = true;
        ArrayList<Integer> arrayList = new ArrayList<>();
        if (Intrinsics.areEqual(this.kgClockPkg, KEYGUARD_GALLERY_CLOCK)) {
            arrayList.add(11);
        } else {
            arrayList.add(3);
        }
        setDisplayPanelFeature(arrayList);
    }

    public final void fixOrphanAodShowStateIfNeed(String str) {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isLargeScreenFolding() && !isDreaming && AodData.getInstance(this.mContext).mAodIsInShow) {
            LogUtil.w$default(LogUtil.TAG_AOD, TAG, Bundler$$ExternalSyntheticOutline0.m("fixOrphanAodShowStateIfNeed from=", str, ", reset residue isAodIsInShow and remove Panoramic-Aod-Show client"), null, 8);
            AodData.getInstance(this.mContext).setAodIsInShow(false);
            getAodDisplayUtil().removeScreenStateVirtualClient("Panoramic-Aod-Show");
        }
    }

    public final int getAODType() {
        return this.aodTypeForClient.ordinal();
    }

    public final int getCurrentTargetUiState() {
        SmoothTransitionUiState powerOffUiState = !isKeyGuardVisible ? (isDreamingAndScreenOFF() || isGoingToSleep) ? getPowerOffUiState() : getPowerOnUiState() : (isDreaming || isGoingToSleep) ? getPowerOffUiState() : SmoothTransitionUiState.KEYGUARD;
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "getCurrentTargetUiState(), targetUiState = " + powerOffUiState, null, 8);
        return powerOffUiState.ordinal();
    }

    public final SmoothTransitionUiState getCurrentUiState() {
        return this.currentUiState;
    }

    public final long getDurationOfAodMaskSmtAnim() {
        int i = this.userDurationOfAodMaskSmtAnim;
        if (i > 0) {
            return i;
        }
        return 200L;
    }

    public final int getDurationOfSMT() {
        int i = this.userSmoothTransitionDuration;
        if (i > 0) {
            return i;
        }
        return 1200;
    }

    public final boolean getEnableAnimForPanoramicDeBurnIn() {
        return this.enableAnimForPanoramicDeBurnIn;
    }

    public final boolean getInterceptScreenOnPowerUnblock() {
        return this.interceptScreenOnPowerUnblock;
    }

    public final boolean getLargeFoldDeviceInPanoramicEnergyState() {
        FeatureOption.INSTANCE.getClass();
        return FeatureOption.isLargeScreenFolding() && !DeviceStateController.getInstance().isFolding();
    }

    public final SmoothTransitionUiState getLastUiState() {
        return this.lastUiState;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final OplusPowerBlockController getPowerBlockController() {
        WeakReference<OplusPowerBlockController> weakReference = this.referencePowerBlockController;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final SmoothTransitionUiState getPowerOffUiState() {
        if (getAodDisplayUtil().mIsAodPerformTypeInit) {
            int performAodType = getAodDisplayUtil().getPerformAodType();
            return performAodType != 0 ? performAodType != 1 ? performAodType != 2 ? performAodType != 3 ? SmoothTransitionUiState.AOD_OFF : SmoothTransitionUiState.PANORAMIC_AOD : SmoothTransitionUiState.WORKSHOP_AOD : SmoothTransitionUiState.NORMAL_AOD : SmoothTransitionUiState.AOD_OFF;
        }
        if (!ZenAodUtils.isZenAodSwitchOn(this.mContext)) {
            AodStealthModeManager.INSTANCE.getClass();
            if (!AodStealthModeManager.isStealthSecurityModeEnable()) {
                return (!AodData.getInstance(this.mContext).mAodOptionsMgr.isCurrentAodSwitchEnable() || AodManager.getInstance(this.mContext).isInCall()) ? SmoothTransitionUiState.AOD_OFF : isWorkShopAod() ? SmoothTransitionUiState.WORKSHOP_AOD : isPanoramicAod() ? SmoothTransitionUiState.PANORAMIC_AOD : SmoothTransitionUiState.NORMAL_AOD;
            }
        }
        return SmoothTransitionUiState.NORMAL_AOD;
    }

    public final SmoothTransitionUiState getPowerOnUiState() {
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.keyguardMonitor;
        return ((keyguardUpdateMonitor == null || !keyguardUpdateMonitor.mKeyguardGoingAway) && keyguardUpdateMonitor != null && keyguardUpdateMonitor.mKeyguardShowing) ? keyguardUpdateMonitor.mKeyguardOccluded ? SmoothTransitionUiState.OCCLUDED : SmoothTransitionUiState.KEYGUARD : SmoothTransitionUiState.UNLOCK;
    }

    public final long getScrimAnimDurationWhileSmoothTransition() {
        long j = this.userScrimAnimDuration;
        if (j > 0) {
            return j;
        }
        return 400L;
    }

    public final SmoothTransitionUiState getUiState() {
        return this.currentUiState;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleSmoothTransitionDisplayWhileUiStateChanged(com.oplus.systemui.aod.display.SmoothTransitionController.SmoothTransitionUiState r7, com.oplus.systemui.aod.display.SmoothTransitionController.SmoothTransitionUiState r8) {
        /*
            r6 = this;
            com.oplus.systemui.aod.display.SmoothTransitionController$SmoothTransitionUiState r0 = com.oplus.systemui.aod.display.SmoothTransitionController.SmoothTransitionUiState.WORKSHOP_AOD
            if (r7 != r0) goto L1c
            com.oplusos.keyguard.utils.KeyguardThreadUtil$Companion r0 = com.oplusos.keyguard.utils.KeyguardThreadUtil.Companion
            com.oplus.systemui.aod.display.SmoothTransitionController$updateCurrentAODType$2$1 r1 = new com.oplus.systemui.aod.display.SmoothTransitionController$updateCurrentAODType$2$1
            r2 = 1
            r1.<init>(r2)
            r1.this$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            int r2 = r6.delayLeaveAodByDisplay
            if (r2 <= 0) goto L17
            long r2 = (long) r2
            goto L19
        L17:
            r2 = 10
        L19:
            r0.runOnWorkThreadDelay(r1, r2)
        L1c:
            com.oplus.systemui.aod.display.SmoothTransitionController$SmoothTransitionUiState r0 = com.oplus.systemui.aod.display.SmoothTransitionController.SmoothTransitionUiState.PANORAMIC_AOD
            if (r7 == r0) goto L22
            if (r8 != r0) goto L3c
        L22:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "updatePwmPulseState: "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r7 = "->"
            r0.append(r7)
            r0.append(r8)
            java.lang.String r7 = r0.toString()
            r6.setPwmPulseState(r8, r7)
        L3c:
            com.oplus.systemui.aod.display.SmoothTransitionController$SmoothTransitionUiState r7 = com.oplus.systemui.aod.display.SmoothTransitionController.SmoothTransitionUiState.UNLOCK
            if (r8 == r7) goto L44
            com.oplus.systemui.aod.display.SmoothTransitionController$SmoothTransitionUiState r0 = com.oplus.systemui.aod.display.SmoothTransitionController.SmoothTransitionUiState.KEYGUARD
            if (r8 != r0) goto L4b
        L44:
            com.oplusos.keyguard.utils.KeyguardThreadUtil$Companion r0 = com.oplusos.keyguard.utils.KeyguardThreadUtil.Companion
            com.oplus.systemui.aod.display.SmoothTransitionController$handleSmoothTransitionDisplayWhileUiStateChanged$2 r1 = com.oplus.systemui.aod.display.SmoothTransitionController.RunnableC20062.INSTANCE
            r0.postOnMainThreadImmediately(r1)
        L4b:
            com.oplus.systemui.aod.display.SmoothTransitionController$SmoothTransitionUiState r0 = com.oplus.systemui.aod.display.SmoothTransitionController.SmoothTransitionUiState.KEYGUARD
            r1 = 8
            r2 = 0
            java.lang.String r3 = "SmoothTransitionController"
            java.lang.String r4 = "Aod"
            if (r8 != r0) goto L72
            boolean r5 = isWakingByFingerprint()
            if (r5 == 0) goto L72
            boolean r5 = com.oplus.systemui.aod.display.SmoothTransitionController.isScreenON
            if (r5 == 0) goto L72
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "hideAodBlackView#ScreenOnUIState ignore ui state:"
            r6.<init>(r7)
            r6.append(r8)
            java.lang.String r6 = r6.toString()
            com.oplusos.systemui.common.util.LogUtil.w$default(r4, r3, r6, r2, r1)
            return
        L72:
            if (r8 == r7) goto L76
            if (r8 != r0) goto Lbf
        L76:
            boolean r7 = com.oplus.systemui.aod.display.SmoothTransitionController.isGoingToSleep
            if (r7 != 0) goto Lbf
            com.oplus.systemui.aod.display.AODDisplayUtil r7 = r6.getAodDisplayUtil()
            if (r7 == 0) goto L95
            boolean r7 = r7.mUserUnlocked
            if (r7 != 0) goto L95
            com.oplusos.systemui.common.feature.FeatureOption r7 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r7.getClass()
            boolean r7 = com.oplusos.systemui.common.feature.FeatureOption.isFactoryMode()
            if (r7 != 0) goto L95
            java.lang.String r7 = "ScreenOnUIState defer hideAodBlackView, wait KEYGUARD/FBE ready"
            com.oplusos.systemui.common.util.LogUtil.i$default(r4, r3, r7, r2, r1)
            goto L9e
        L95:
            com.oplus.systemui.aod.display.AODDisplayUtil r7 = r6.getAodDisplayUtil()
            java.lang.String r1 = "ScreenOnUIState"
            r7.hideAodBlackView(r1)
        L9e:
            com.oplus.systemui.aod.display.AODDisplayUtil r7 = r6.getAodDisplayUtil()
            boolean r7 = r7.isWorkshopProcessType()
            if (r7 == 0) goto Lbf
            if (r8 != r0) goto Lbf
            android.content.Context r6 = r6.mContext
            com.oplus.systemui.biometrics.face.FaceSwitchHelper r6 = com.oplus.systemui.biometrics.face.FaceSwitchHelper.getInstance(r6)
            boolean r6 = r6.mFaceUnlockEnable
            if (r6 == 0) goto Lbf
            com.oplus.systemui.aod.common.DreamHelper r6 = com.oplus.systemui.aod.common.DreamHelper.getInstance()
            com.oplus.systemui.aod.common.IDreamPolicy r6 = r6.mDreamPolicy
            if (r6 == 0) goto Lbf
            r6.removeDream()
        Lbf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.display.SmoothTransitionController.handleSmoothTransitionDisplayWhileUiStateChanged(com.oplus.systemui.aod.display.SmoothTransitionController$SmoothTransitionUiState, com.oplus.systemui.aod.display.SmoothTransitionController$SmoothTransitionUiState):void");
    }

    public final void init(KeyguardViewMediator keyguardViewMediator) throws NumberFormatException {
        if (this.isInit) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "has been init already", null, 8);
            return;
        }
        this.isSupportSmoothTransition = true;
        this.isSupportPanoramic = true;
        initSmoothTransitionState();
        this.gotoDozeWithOff = true;
        AodSensorManager aodSensorManager = AodSensorManager.getInstance(this.mContext);
        boolean z = this.isSupportPanoramic;
        AODDisplayUtil.getInstance(aodSensorManager.mContext).registerOplusDisplayStateListener(aodSensorManager.mDisplayStateListener);
        AodPeakRefreshRateObserver.Companion.getInstance().registerForUserSwitch(aodSensorManager.mContext, -1, false);
        OplusAODLightController.Companion.setCurPeakRefreshRate(AbsSettingsValueProxy.getSystemFloatValue(aodSensorManager.mContext, "peak_refresh_rate", 0.0f));
        if (z) {
            String systemStringValue = AbsSettingsValueProxy.getSystemStringValue(aodSensorManager.mContext, "screen_brightness");
            if (!TextUtils.isEmpty(systemStringValue)) {
                try {
                    float f = Float.parseFloat(systemStringValue);
                    OplusPanoramicAODLightController.setSystemLevel(f);
                    new OplusAODLightController(aodSensorManager.mContext);
                    OplusPanoramicAODLightController.setSystemNit(OplusDisplayManager.getInstance().getNitFromBrightness(0, f));
                } catch (NumberFormatException e) {
                    LogUtil.e(LogUtil.TAG_AOD, "AodSensorManager", "Invalid brightness value: " + systemStringValue, e);
                }
            }
        }
        getAodDisplayUtil().registerOplusDisplayStateListener(this.displayStateListener);
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "init.", null, 8);
        AodData.getInstance(this.mContext).initAodRegion();
        KeyguardUpdateMonitor keyguardUpdateMonitor = (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class);
        this.keyguardMonitor = keyguardUpdateMonitor;
        this.keyguardViewMediator = keyguardViewMediator;
        if (keyguardUpdateMonitor != null) {
            keyguardUpdateMonitor.registerCallback(this.mKeyguardUpdateMonitorCB);
        }
        ((WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class)).addObserver(this.mWakefullnessLifeLifecycle);
        ((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).addObserver(this.screenLifecycleListener);
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isLargeScreenFolding()) {
            MultiUserContentHelper.Companion companion = MultiUserContentHelper.Companion;
            companion.registerForUserSwitch(this.mContext, companion.getSystemUri("oplus_keyguardstyle_aod_clock_margin_top"), false, this.keyguardStyleAodClockMarginTopObserver, -1);
        }
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C20071(null), 3);
        this.isInit = true;
    }

    public final void initPwmPulseSupport() {
        Integer orNull;
        int[] displayPanelFeature = getDisplayPanelFeature(264, new int[1]);
        int iIntValue = (displayPanelFeature == null || (orNull = ArraysKt___ArraysKt.getOrNull(displayPanelFeature, 0)) == null) ? 0 : orNull.intValue();
        boolean z = iIntValue == 2;
        this.isPwmPulseSupported = z;
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("initPwmPulseSupport: pulseEnable=", iIntValue, ", supported=", z), null, 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initSmoothTransitionState() {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.display.SmoothTransitionController.initSmoothTransitionState():void");
    }

    public final boolean isClassicAod() {
        return AodData.getInstance(this.mContext).getAodType() == 0 && AodData.getInstance(this.mContext).mAodOptionsMgr.isCurrentAodSwitchEnable();
    }

    public final boolean isDreamingAndScreenOFF() {
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.keyguardMonitor;
        if ((keyguardUpdateMonitor == null || !keyguardUpdateMonitor.mKeyguardGoingAway) && keyguardUpdateMonitor != null && keyguardUpdateMonitor.mKeyguardShowing) {
            return isDreaming;
        }
        if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            return false;
        }
        Log.d("SystemUi--Aod", "SmoothTransitionController-->device is unlocking or unlocked!");
        return false;
    }

    public final boolean isKeyguardOccluded() {
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.keyguardMonitor;
        return keyguardUpdateMonitor != null && keyguardUpdateMonitor.mKeyguardOccluded;
    }

    public final boolean isPanoramicAod() {
        return AodData.getInstance(this.mContext).getAodType() == 2 && AodData.getInstance(this.mContext).mAodOptionsMgr.isCurrentAodSwitchEnable();
    }

    public final boolean isPowerOnUiState(SmoothTransitionUiState smoothTransitionUiState) {
        return smoothTransitionUiState == SmoothTransitionUiState.KEYGUARD || smoothTransitionUiState == SmoothTransitionUiState.UNLOCK || smoothTransitionUiState == SmoothTransitionUiState.OCCLUDED;
    }

    public final boolean isWorkShopAod() {
        Companion.getClass();
        AodFeatureOption.INSTANCE.getClass();
        if (AodFeatureOption.isAodInspirationDisable) {
            return false;
        }
        return (!OplusSubDisplayUtils.Companion.getInstance(this.mContext).getSubDisplayShow() || AodData.getInstance(this.mContext).mAodOptionsMgr.isMainAodSwitchEnable()) && AodData.getInstance(this.mContext).getAodType() == 1 && AodData.getInstance(this.mContext).mAodOptionsMgr.isCurrentAodSwitchEnable();
    }

    public final void leaveTransitionScreenStateControl() {
        if (!this.isSupportSmoothTransition || !isWorkShopAod() || !this.inDisplayAodByDisplayFeature) {
            LogUtil.w$default(LogUtil.TAG_AOD, TAG, "config not support enter aod by display panel feature!", null, 8);
            return;
        }
        this.inDisplayAodByDisplayFeature = false;
        ArrayList<Integer> arrayList = new ArrayList<>();
        if (Intrinsics.areEqual(this.kgClockPkg, KEYGUARD_GALLERY_CLOCK)) {
            arrayList.add(10);
        } else {
            arrayList.add(2);
        }
        setDisplayPanelFeature(arrayList);
    }

    public final boolean notShowWallpaperHeight() {
        return NOT_SHOW_WALLPAPER_HEIGHT_CLOCK_THEME_NAME_LIST.contains(this.kgClockPkg);
    }

    public final void notifyFingerprintAuthenticatedOfSMT() {
        KeyguardUpdateMonitor keyguardUpdateMonitor;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "SmoothTransitionController-->notifyFingerprintAuthenticatedOfSMT");
        }
        int iOrdinal = this.currentUiState.ordinal();
        if (iOrdinal != 3 && iOrdinal != 4) {
            if (iOrdinal == 5) {
                LogUtil.i$default(LogUtil.TAG_AOD, TAG, "Biometric auth in PANORAMIC_AOD state", null, 8);
                OplusAODRefreshRateController oplusAODRefreshRateController = getAodDisplayUtil().mOplusAODRefreshRateController;
                if (oplusAODRefreshRateController != null) {
                    oplusAODRefreshRateController.updateRefreshRateIfNeeded(2, false, OplusAODRefreshRateController.BIOMETRIC_AUTHENTICATED_OF_SMT, true);
                }
                updateCurrentUistateWorkThread(SmoothTransitionUiState.UNLOCK, true);
                return;
            }
            if (iOrdinal != 6) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m("Biometric auth in ", this.currentUiState.name(), " state - no action needed", "SmoothTransitionController-->", "SystemUi--Aod");
                    return;
                }
                return;
            }
        }
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, Bundler$$ExternalSyntheticOutline0.m("Biometric auth in ", this.currentUiState.name(), " state"), null, 8);
        boolean zEquals = KEYGUARD_GRAFFITI_CLOCK.equals(this.kgClockPkg);
        if (this.currentUiState == SmoothTransitionUiState.WORKSHOP_AOD && zEquals && duringSmtProcessing && (keyguardUpdateMonitor = this.keyguardMonitor) != null && keyguardUpdateMonitor.mKeyguardOccluded) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "Biometric auth return in occlude unlocking", null, 8);
        } else {
            updateCurrentUistateWorkThread(SmoothTransitionUiState.UNLOCK, !zEquals);
        }
    }

    public final void notifyPowerUnblockUiStateOfSmoothTransition(String str) {
        if (!powerBlock) {
            disableAdfrOtiPwAndAutoResume("power_unblock");
        }
        if (powerBlock || Companion.powerUnblockReasonCaredInSmoothTransition(str)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("SmoothTransitionController-->", "SystemUi--Aod", AuthenticationResultModel$$ExternalSyntheticOutline0.m("notifyPowerUnblockUiStateOfSmoothTransition, ignore power unblock, powerBlock:", ", reason:", str, powerBlock, ", isScreenON:"), isScreenON);
                return;
            }
            return;
        }
        if (powerBlock && OplusPowerBlockController.REASON_TRUNON.equals(str) && this.interceptScreenOnPowerUnblock && getAodDisplayUtil().isNoneLocalHbmPanoramicTypeHasMask()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "SmoothTransitionController-->notifyPowerUnblockUiStateOfSmoothTransition, none-localhbm, ignore power unblock!");
                return;
            }
            return;
        }
        SmoothTransitionUiState powerOnUiState = getPowerOnUiState();
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "notifyPowerUnblockUiStateOfSmoothTransition:" + powerOnUiState + ", reason:" + str, null, 8);
        updateCurrentUistateWorkThread(powerOnUiState, isWorkShopAod() || isPanoramicAod());
    }

    public final void notifyStartedWakingUpUiStateOfSmoothTransition(boolean z) {
        SmoothTransitionUiState smoothTransitionUiState = SmoothTransitionUiState.UNKNOW_STATE;
        logSmoothTransitionState();
        boolean zIsTouchDownNow = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().isTouchDownNow();
        if ((!z && (powerBlock || zIsTouchDownNow)) || !isScreenON) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(", fpTouchDown:", "SmoothTransitionController-->", TextFieldImplKt$$ExternalSyntheticOutline0.m("ignore StartedWakingUp, ignorePowerBlock:", ", mPowerBlock:", ", isScreenON:", z, powerBlock), isScreenON, zIsTouchDownNow));
                return;
            }
            return;
        }
        SmoothTransitionUiState powerOnUiState = getPowerOnUiState();
        disableAdfrOtiPwAndAutoResume("waking_up");
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "notifyStartedWakingUpUiStateOfSmoothTransition:" + powerOnUiState, null, 8);
        updateCurrentUistateWorkThread(powerOnUiState, isWorkShopAod() || isPanoramicAod());
    }

    public final void onScreenOffFingerprintAuthFinished(String str) {
        if (this.deferredWorkshopKeyguard) {
            SmoothTransitionController$updateInitialUiState$1 smoothTransitionController$updateInitialUiState$1 = new SmoothTransitionController$updateInitialUiState$1(1);
            smoothTransitionController$updateInitialUiState$1.this$0 = this;
            smoothTransitionController$updateInitialUiState$1.$client = str;
            VarHandle.storeStoreFence();
            AodThreadUtil.runOnWorkThread(smoothTransitionController$updateInitialUiState$1);
        }
    }

    public final void prepareSmtWhileGoingToSleepEarly() {
        this.deferredWorkshopKeyguard = false;
        hadBeenScreenOffLastGoingSleep = false;
        if (isScreenON) {
            setDuringSmtProcessing("prepareSmtWhileGoingToSleepEarly", true);
        }
        this.kgClockPkg = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getKeyguardStyleClockController().getConfigName();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("prepareSmtWhileGoingtosleepEaryly kgClockPkg = ", this.kgClockPkg, "SmoothTransitionController-->", "SystemUi--Aod");
        }
        if (isWorkShopAod()) {
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            SmoothTransitionController$updateCurrentAODType$2$1 smoothTransitionController$updateCurrentAODType$2$1 = new SmoothTransitionController$updateCurrentAODType$2$1(2);
            smoothTransitionController$updateCurrentAODType$2$1.this$0 = this;
            VarHandle.storeStoreFence();
            companion.postOnMainThreadImmediately(smoothTransitionController$updateCurrentAODType$2$1);
        }
    }

    public final int registerSmoothTransitionCallback(IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallback, boolean z, boolean z2) {
        if (iOplusKeyguardStyleServiceCallback == null) {
            LogUtil.e$default(LogUtil.TAG_AOD, TAG, "null callback", null, 8);
            return 2;
        }
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "registerSmoothTransitionCallback callback:" + iOplusKeyguardStyleServiceCallback, null, 8);
        Iterator<SmoothTransitionClient> it = this.clients.iterator();
        while (it.hasNext()) {
            if (it.next().getcallback() == iOplusKeyguardStyleServiceCallback) {
                if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    return 1;
                }
                Log.d("SystemUi--Aod", "SmoothTransitionController-->callback has been registered already!");
                return 1;
            }
        }
        SmoothTransitionClient smoothTransitionClient = new SmoothTransitionClient(iOplusKeyguardStyleServiceCallback, this.mContext, z, z2);
        this.clients.add(smoothTransitionClient);
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        SmoothTransitionController$updateInitialUiState$1 smoothTransitionController$updateInitialUiState$1 = new SmoothTransitionController$updateInitialUiState$1(0);
        smoothTransitionController$updateInitialUiState$1.$client = smoothTransitionClient;
        smoothTransitionController$updateInitialUiState$1.this$0 = this;
        VarHandle.storeStoreFence();
        companion.postOnMainThreadImmediately(smoothTransitionController$updateInitialUiState$1);
        return 1;
    }

    public final void requestScreenStateForKeyguardStyleComponent(String str, int i) {
        if (AodData.getInstance(this.mContext).mAodIsInShow) {
            smoothTransitionRequestScreenState(i, "KeyguardStyleComponent#" + str);
        }
    }

    public final void requestScreenStateForSysUiComponent(String str, int i) {
        if (AodData.getInstance(this.mContext).mAodIsInShow) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - this.lastSysUiComponentRequestElapsed < 400) {
                return;
            }
            this.lastSysUiComponentRequestElapsed = jElapsedRealtime;
            smoothTransitionRequestScreenState(i, "SysUIComponent#" + str);
        }
    }

    public final void resetBurnPositionAndUpdateIfNeeded() {
        if (isWorkShopAod()) {
            AodData.getInstance(this.mContext).initAodRegion();
            int i = AodData.getInstance(this.mContext).getmAodAreaTop();
            AodData.getInstance(this.mContext).setAodUpdateIndex(changePositionToIndex(i));
            updateUiDeBurnin(i, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setBackLightFullScreenAOD() {
        /*
            r6 = this;
            android.content.Context r0 = r6.mContext
            boolean r0 = com.oplus.systemui.aod.zenmode.ZenAodUtils.isZenAodSwitchOn(r0)
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L18
            com.oplus.systemui.aod.stealthmode.AodStealthModeManager r0 = com.oplus.systemui.aod.stealthmode.AodStealthModeManager.INSTANCE
            r0.getClass()
            boolean r0 = com.oplus.systemui.aod.stealthmode.AodStealthModeManager.isStealthSecurityModeEnable()
            if (r0 == 0) goto L16
            goto L18
        L16:
            r0 = r2
            goto L19
        L18:
            r0 = r1
        L19:
            com.oplus.systemui.aod.display.SmoothTransitionController$Companion r3 = com.oplus.systemui.aod.display.SmoothTransitionController.Companion
            android.content.Context r4 = r6.mContext
            boolean r4 = r3.isWorkShopAodEnable(r4)
            if (r4 == 0) goto L27
            if (r0 != 0) goto L27
            r4 = r1
            goto L28
        L27:
            r4 = r2
        L28:
            android.content.Context r5 = r6.mContext
            boolean r3 = r3.isPanoramicAodEnable(r5)
            if (r3 == 0) goto L33
            if (r0 != 0) goto L33
            goto L34
        L33:
            r1 = r2
        L34:
            boolean r2 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r2 == 0) goto L54
            java.lang.String r2 = "Aod"
            boolean r2 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r2)
            if (r2 == 0) goto L54
            java.lang.String r2 = "\tfullScreenAodAOD:"
            java.lang.String r3 = "\tpanoramicAod:"
            java.lang.String r5 = "setBackLightFullScreenAOD, \tforceClassicAod:"
            java.lang.StringBuilder r0 = com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0.m(r5, r4, r2, r3, r0)
            java.lang.String r2 = "SmoothTransitionController-->"
            java.lang.String r3 = "SystemUi--Aod"
            com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0.m(r1, r2, r3, r0)
        L54:
            android.content.Context r6 = r6.mContext
            java.lang.String r0 = "full_screen_aod"
            com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy.setSecureIntValue(r6, r0, r4)
            java.lang.String r0 = "panoramic_aod_enable"
            com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy.setSecureIntValue(r6, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.display.SmoothTransitionController.setBackLightFullScreenAOD():void");
    }

    public final void setBiometricAuthenticated(boolean z) {
        this.isBiometricAuthenticated = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setDisplayStateByCurrentAodStyleType() {
        /*
            r6 = this;
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            android.content.Context r3 = r6.mContext
            boolean r3 = com.oplus.systemui.aod.zenmode.ZenAodUtils.isZenAodSwitchOn(r3)
            java.lang.String r4 = "Setting_doze_without_dim_policy"
            if (r3 != 0) goto L5b
            com.oplus.systemui.aod.stealthmode.AodStealthModeManager r3 = com.oplus.systemui.aod.stealthmode.AodStealthModeManager.INSTANCE
            r3.getClass()
            boolean r3 = com.oplus.systemui.aod.stealthmode.AodStealthModeManager.isStealthSecurityModeEnable()
            if (r3 == 0) goto L20
            goto L5b
        L20:
            boolean r3 = r6.isPanoramicAod()
            r5 = 1
            if (r3 == 0) goto L38
            r0 = 4
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.add(r0)
            r6.setPanoramicAODBacklightToSF(r5)
            android.content.Context r0 = r6.mContext
            com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy.setSecureIntValue(r0, r4, r5)
            goto L66
        L38:
            boolean r3 = r6.isWorkShopAod()
            if (r3 == 0) goto L4f
            r1 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2.add(r1)
            r6.setPanoramicAODBacklightToSF(r0)
            android.content.Context r0 = r6.mContext
            com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy.setSecureIntValue(r0, r4, r5)
            goto L66
        L4f:
            r2.add(r1)
            r6.setPanoramicAODBacklightToSF(r0)
            android.content.Context r1 = r6.mContext
            com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy.setSecureIntValue(r1, r4, r0)
            goto L66
        L5b:
            r2.add(r1)
            r6.setPanoramicAODBacklightToSF(r0)
            android.content.Context r1 = r6.mContext
            com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy.setSecureIntValue(r1, r4, r0)
        L66:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "setDisplayStateByCurrentAodStyleType: value = "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r1 = 0
            r3 = 8
            java.lang.String r4 = "Aod"
            java.lang.String r5 = "SmoothTransitionController"
            com.oplusos.systemui.common.util.LogUtil.i$default(r4, r5, r0, r1, r3)
            r6.setDisplayPanelFeature(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.display.SmoothTransitionController.setDisplayStateByCurrentAodStyleType():void");
    }

    public final void setDuringSmtProcessing(String str, boolean z) {
        if (duringSmtProcessing == z) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            boolean z2 = duringSmtProcessing;
            boolean z3 = isScreenON;
            boolean z4 = isGoingToSleep;
            SmoothTransitionUiState smoothTransitionUiState = this.currentUiState;
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("duringSmtProcessing: ", " -> ", ", reason=", z2, z);
            DeviceSettingItem$$ExternalSyntheticOutline0.m(str, ", isScreenON=", ", isGoingToSleep=", sbM, z3);
            sbM.append(z4);
            sbM.append(", currentUiState=");
            sbM.append(smoothTransitionUiState);
            Log.d("SystemUi--Aod", "SmoothTransitionController-->".concat(sbM.toString()));
        }
        duringSmtProcessing = z;
    }

    public final void setEnableAnimForPanoramicDeBurnIn(boolean z) {
        this.enableAnimForPanoramicDeBurnIn = z;
    }

    public final void setEnableSmoothTransitionState(boolean z) {
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("setEnableSmoothTransitionState:", z), null, 8);
        this.gotoDozeWithOff = z;
    }

    public final void setFpIconVisibilityWhileSmt(boolean z) {
        if (isWorkShopAod()) {
            AODDisplayUtil aodDisplayUtil = getAodDisplayUtil();
            if ((aodDisplayUtil.mAODProcessType == 2001 || aodDisplayUtil.mAODProcessType == 2002) && !getAodDisplayUtil().isTimeDisplayModeOpenAndNotInDuration() && isDreaming && !getAodDisplayUtil().reshowDreamWhileDreaming) {
                if (((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().isShowInScreenOff() && ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).isFingerprintDetectionRunning() && !this.hasSwitchDarkModeInSleep) {
                    ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().setFpIconVisibilityInAOD(z ? 1 : 0);
                    return;
                }
                return;
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "SmoothTransitionController-->setFpIconVisibilityWhileSmt, return");
        }
    }

    public final void setInterceptScreenOnPowerUnblock(boolean z) {
        this.interceptScreenOnPowerUnblock = z;
    }

    public final void setMContext(Context context) {
        this.mContext = context;
    }

    public final void setOplusPowerBlockReference(OplusPowerBlockController oplusPowerBlockController) {
        WeakReference<OplusPowerBlockController> weakReference = new WeakReference<>(oplusPowerBlockController);
        this.referencePowerBlockController = weakReference;
        OplusPowerBlockController oplusPowerBlockController2 = weakReference.get();
        if (oplusPowerBlockController2 != null) {
            oplusPowerBlockController2.addPowerBlockListener(this.powerBlockListener);
        }
    }

    public final void setPanoramicSupportedByRemote() {
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "setPanoramicSupportbyRemote", null, 8);
        this.isSupportPanoramicAllDay = true;
        setPanoramicSupportAllDayForApplication(true);
    }

    public final void setPowerOffUiStateFromRemoteTransition() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("setPowerOffUiStateFromRemoteTransition:", "SmoothTransitionController-->", "SystemUi--Aod", isGoingToSleep);
        }
        if (isGoingToSleep) {
            notifyPowerOffUiStateOfSmoothTransition$default(this);
        }
    }

    public final void setPwmPulseState(SmoothTransitionUiState smoothTransitionUiState, String str) {
        if (!this.isPwmPulseSupported) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "SmoothTransitionController-->setPwmPulseState: not supported, skip");
                return;
            }
            return;
        }
        int i = smoothTransitionUiState == SmoothTransitionUiState.PANORAMIC_AOD ? 1 : 0;
        if (this.pwmPulseStateValue == i) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(i, "setPwmPulseState: state=", " unchanged, skip", "SmoothTransitionController-->", "SystemUi--Aod");
                return;
            }
            return;
        }
        this.pwmPulseStateValue = i;
        int[] iArr = {7, i};
        try {
            vendor.oplus.hardware.displaypanelfeature.IDisplayPanelFeature aidlService = KeyguardUtils.Companion.getAidlService();
            if (aidlService != null) {
                aidlService.setDisplayPanelFeatureValue(265, iArr);
                LogUtil.i$default(LogUtil.TAG_AOD, TAG, "setDisplayPanelFeatureValueArray aidl, featureCode=0x" + Integer.toHexString(265) + ", values=" + Arrays.toString(iArr) + ", reason=" + str, null, 8);
                return;
            }
            ArrayList arrayList = new ArrayList(2);
            for (int i2 = 0; i2 < 2; i2++) {
                arrayList.add(Integer.valueOf(iArr[i2]));
            }
            IDisplayPanelFeature service = IDisplayPanelFeature.getService();
            if (service != null) {
                ((IDisplayPanelFeature.Proxy) service).setDisplayPanelFeatureValue(arrayList, 265);
            }
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "setDisplayPanelFeatureValueArray hidl, featureCode=0x" + Integer.toHexString(265) + ", values=" + Arrays.toString(iArr) + ", reason=" + str, null, 8);
        } catch (Exception e) {
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("setDisplayPanelFeatureValueArray exception, featureCode=0x", Integer.toHexString(265), ", values=", Arrays.toString(iArr), ", reason=");
            sbM.append(str);
            sbM.append(", e=");
            sbM.append(e);
            LogUtil.w$default(LogUtil.TAG_AOD, TAG, sbM.toString(), null, 8);
        }
    }

    public final void setSwitchDarkModeInSleep(boolean z) {
        this.hasSwitchDarkModeInSleep = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean shouldWindowBeTransparent() {
        /*
            r4 = this;
            android.content.Context r0 = r4.mContext
            com.oplus.systemui.aod.aodclock.constant.AodData r0 = com.oplus.systemui.aod.aodclock.constant.AodData.getInstance(r0)
            com.oplus.systemui.aod.aodclock.constant.AodOptionsManager r0 = r0.mAodOptionsMgr
            boolean r0 = r0.isCurrentAodSwitchEnable()
            if (r0 == 0) goto L93
            com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver$Companion r0 = com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver.Companion
            com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver r0 = r0.getInstance()
            boolean r0 = r0.isSuperPowerSaveState
            if (r0 != 0) goto L93
            android.content.Context r0 = r4.mContext
            com.oplus.systemui.aod.aodclock.constant.AodData r0 = com.oplus.systemui.aod.aodclock.constant.AodData.getInstance(r0)
            boolean r0 = r0.shouldShowWallpaperInAOD()
            r1 = 2
            if (r0 != 0) goto L31
            android.content.Context r0 = r4.mContext
            com.oplus.systemui.aod.aodclock.constant.AodData r0 = com.oplus.systemui.aod.aodclock.constant.AodData.getInstance(r0)
            int r0 = r0.getAodType()
            if (r0 != r1) goto L93
        L31:
            android.content.Context r0 = r4.mContext
            com.oplus.systemui.aod.aodclock.constant.AodData r0 = com.oplus.systemui.aod.aodclock.constant.AodData.getInstance(r0)
            int r0 = r0.getAodType()
            if (r0 == 0) goto L93
            java.lang.Class<com.android.keyguard.OplusKeyguardDependencyEx> r0 = com.android.keyguard.OplusKeyguardDependencyEx.class
            com.android.systemui.DependencyEx r2 = com.android.systemui.DependencyEx.sDependency
            java.lang.Object r0 = r2.getDependency(r0)
            com.android.keyguard.OplusKeyguardDependencyEx r0 = (com.android.keyguard.OplusKeyguardDependencyEx) r0
            com.android.keyguard.wallpaper.OplusLockScreenWallpaper r0 = r0.getOplusLockScreenWallpaperController()
            int r0 = r0.getWallpaperType()
            r2 = 1
            if (r0 == r2) goto L72
            if (r0 == r1) goto L72
            java.lang.Class<com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator> r0 = com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator.class
            com.android.systemui.DependencyEx r3 = com.android.systemui.DependencyEx.sDependency
            java.lang.Object r0 = r3.getDependency(r0)
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator r0 = (com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator) r0
            boolean r3 = r0.mIsProcessStartWhenReboot
            if (r3 == 0) goto L7e
            boolean r0 = r0.isAutoPlaySwitchOn()
            if (r0 == 0) goto L7e
            java.util.List<java.lang.String> r0 = com.oplus.systemui.aod.display.SmoothTransitionController.SHOW_WALLPAPER_STYLE_CLOCK_THEME_NAME_LIST
            java.lang.String r3 = r4.kgClockPkg
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto L7e
        L72:
            android.content.Context r0 = r4.mContext
            com.oplus.systemui.aod.aodclock.constant.AodData r0 = com.oplus.systemui.aod.aodclock.constant.AodData.getInstance(r0)
            int r0 = r0.getAodType()
            if (r0 != r1) goto L93
        L7e:
            java.util.List<java.lang.String> r0 = com.oplus.systemui.aod.display.SmoothTransitionController.SHOW_WALLPAPER_STYLE_CLOCK_THEME_NAME_LIST
            java.lang.String r1 = r4.kgClockPkg
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L92
            com.oplus.keyguard.utils.KeyguardUtils$Companion r0 = com.oplus.keyguard.utils.KeyguardUtils.Companion
            android.content.Context r4 = r4.mContext
            boolean r4 = r0.isThirdThemeWithSmoothTransition(r4)
            if (r4 == 0) goto L93
        L92:
            return r2
        L93:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.display.SmoothTransitionController.shouldWindowBeTransparent():boolean");
    }

    public final void smoothTransitionRequestScreenState(int i, String str) {
        this.mBatteryStatus.updateInfo();
        if ((getAodDisplayUtil().isPanoramicProcessType() || getAodDisplayUtil().isWorkshopProcessType()) && i > 0) {
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            ref$IntRef.element = i;
            if (i > 5000) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    Log.d("SystemUi--Aod", "SmoothTransitionController-->smoothTransitionRequestScreenState duration exceed the max value!");
                }
                ref$IntRef.element = 5000;
            }
            if (this.currentUiState == SmoothTransitionUiState.WORKSHOP_AOD || this.currentUiState == SmoothTransitionUiState.PANORAMIC_AOD) {
                RunnableC20082 runnableC20082 = new RunnableC20082();
                runnableC20082.this$0 = this;
                runnableC20082.$reason = str;
                runnableC20082.$value = ref$IntRef;
                VarHandle.storeStoreFence();
                SystemUIThreadUtil.runOnUiThread(runnableC20082);
            }
        }
    }

    public final void unregisterSmoothTransitionCallback(IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallback) {
        if (iOplusKeyguardStyleServiceCallback == null) {
            return;
        }
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "unregisterSmoothTransitionCallback callback:" + iOplusKeyguardStyleServiceCallback, null, 8);
        Iterator<SmoothTransitionClient> it = this.clients.iterator();
        while (it.hasNext()) {
            if (it.next().getcallback() == iOplusKeyguardStyleServiceCallback) {
                CopyOnWriteArrayList<SmoothTransitionClient> copyOnWriteArrayList = this.clients;
                C20091 c20091 = new C20091();
                c20091.$callback = iOplusKeyguardStyleServiceCallback;
                VarHandle.storeStoreFence();
                copyOnWriteArrayList.removeIf(c20091);
                return;
            }
        }
    }

    public final void updateCurrentUiState(SmoothTransitionUiState smoothTransitionUiState, boolean z) {
        OplusPowerBlockController powerBlockController;
        int i = 1;
        if (smoothTransitionUiState == SmoothTransitionUiState.KEYGUARD && this.currentUiState == SmoothTransitionUiState.WORKSHOP_AOD && isWorkShopAod() && ScrimUtil.isLowGaussianLevel(this.mContext, KeyguardUtils.Companion.getCLASSIC_ANIM_LEVEL_IS_VALID()) && !isGoingToSleep && !isOccludedState && isWakingByFingerprint() && (powerBlockController = getPowerBlockController()) != null && powerBlockController.mFpAuthInScreenOff) {
            this.deferredWorkshopKeyguard = true;
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "defer WORKSHOP_AOD -> KEYGUARD during screen-off fingerprint auth", null, 8);
            onScreenOffFingerprintAuthFinished("deferKeyguard");
            return;
        }
        int i2 = 0;
        if (smoothTransitionUiState != SmoothTransitionUiState.WORKSHOP_AOD) {
            this.deferredWorkshopKeyguard = false;
        }
        if (smoothTransitionUiState == this.currentUiState) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "updateCurrentUiState, same ui state ignore, " + this.currentUiState + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + smoothTransitionUiState, null, 8);
            boolean zCalculateFinalAnimState = calculateFinalAnimState(smoothTransitionUiState, z);
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            RunnableC20101 runnableC20101 = new RunnableC20101(i2);
            runnableC20101.this$0 = this;
            runnableC20101.$finalUIState = smoothTransitionUiState;
            runnableC20101.$finalAnim = zCalculateFinalAnimState;
            VarHandle.storeStoreFence();
            companion.postOnMainThreadImmediately(runnableC20101);
            return;
        }
        boolean zCalculateFinalAnimState2 = calculateFinalAnimState(smoothTransitionUiState, z);
        setCurrentUiState(smoothTransitionUiState);
        if (smoothTransitionUiState == SmoothTransitionUiState.UNKNOW_STATE) {
            LogUtil.e$default(LogUtil.TAG_AOD, TAG, "updateCurrentUiState, no need update return, statue:" + smoothTransitionUiState, null, 8);
            return;
        }
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "updateCurrentUiState(" + smoothTransitionUiState + ", " + z + "), state:" + smoothTransitionUiState + ", anim:" + zCalculateFinalAnimState2, null, 8);
        KeyguardThreadUtil.Companion companion2 = KeyguardThreadUtil.Companion;
        RunnableC20101 runnableC201012 = new RunnableC20101(i);
        runnableC201012.this$0 = this;
        runnableC201012.$finalUIState = smoothTransitionUiState;
        runnableC201012.$finalAnim = zCalculateFinalAnimState2;
        VarHandle.storeStoreFence();
        companion2.postOnMainThreadImmediately(runnableC201012);
    }

    public final void updateCurrentUistateWorkThread(SmoothTransitionUiState smoothTransitionUiState, boolean z) {
        if (!KeyguardRotationTransitionController.getInstance(this.mContext).mKeyguardScreenRotationAllowed.booleanValue()) {
            updateCurrentUiState(smoothTransitionUiState, z);
            return;
        }
        KeyguardRotationTransitionController keyguardRotationTransitionController = KeyguardRotationTransitionController.getInstance(this.mContext);
        keyguardRotationTransitionController.getClass();
        KeyguardRotationTransitionController.AnonymousClass1 anonymousClass1 = keyguardRotationTransitionController.mUpdateUiStateTask;
        Log.d("KeyguardRotationTransitionController", "updateUiState:uiState=" + smoothTransitionUiState + ", anim=" + z + ", needDelayTask=" + keyguardRotationTransitionController.needDelayTask());
        keyguardRotationTransitionController.mUiState = smoothTransitionUiState;
        keyguardRotationTransitionController.mAnim = z;
        Handler handler = keyguardRotationTransitionController.mHandler;
        handler.removeCallbacks(anonymousClass1);
        if (keyguardRotationTransitionController.needDelayTask()) {
            keyguardRotationTransitionController.mHasDelayState = true;
            keyguardRotationTransitionController.mHasDelayUiStateTask = true;
        } else if (Looper.myLooper() == Looper.getMainLooper()) {
            anonymousClass1.run();
        } else {
            handler.post(anonymousClass1);
        }
    }

    public final void updatePanoramicAodUiState(boolean z) {
        boolean zIsPanoramicAod = !z ? false : this.displayState == 2 ? isPanoramicAod() : getAodDisplayUtil().isPanoramicProcessType();
        if (zIsPanoramicAod == this.panoramicAodUiState) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("updatePanoramicAodUiState, same state ignore, panoramicAodUiState = ", "SmoothTransitionController-->", "SystemUi--Aod", zIsPanoramicAod);
                return;
            }
            return;
        }
        synchronized (this.panoramicAodStateLock) {
            this.panoramicAodUiState = zIsPanoramicAod;
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "updatePanoramicAodUiState  new state = " + zIsPanoramicAod, null, 8);
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            SmoothTransitionController$updateCurrentAODType$2$1 smoothTransitionController$updateCurrentAODType$2$1 = new SmoothTransitionController$updateCurrentAODType$2$1(6);
            smoothTransitionController$updateCurrentAODType$2$1.this$0 = this;
            VarHandle.storeStoreFence();
            companion.postOnMainThreadImmediately(smoothTransitionController$updateCurrentAODType$2$1);
        }
    }

    public final void updateUiDeBurnin(int i, boolean z) {
        if (i == this.currentDeburninPostionY) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "updateUiDeBurnin, same position, ignore!", null, 8);
            return;
        }
        this.currentDeburninPostionY = i;
        int i2 = z ? 50 : 0;
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        RunnableC20111 runnableC20111 = new RunnableC20111();
        runnableC20111.this$0 = this;
        runnableC20111.$y = i;
        runnableC20111.$duration = i2;
        VarHandle.storeStoreFence();
        companion.postOnMainThreadImmediately(runnableC20111);
    }
}
