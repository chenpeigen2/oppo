package com.android.systemui.statusbar;

import android.content.Context;
import android.view.MotionEvent;
import com.android.systemui.OplusScreenDecorHwcLayerEx;
import com.android.systemui.display.OplusConnectingDisplayEx;
import com.android.systemui.locationbutton.OplusLocationButtonStatisticUtil;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.notification.OplusNotificationIconStatusBarHelper;
import com.android.systemui.privacy.OplusPrivacyConfigEx;
import com.android.systemui.sensorprivacy.OplusSensorUseStartedActivityEx;
import com.android.systemui.statusbar.data.repository.HomeStatusBarComponentsRepository;
import com.android.systemui.statusbar.demomode.OplusDemoStatusIconsEx;
import com.android.systemui.statusbar.event.OplusSystemEventChipAnimationControllerEx;
import com.android.systemui.statusbar.location.OplusLocationControllerEx;
import com.android.systemui.statusbar.phone.KeyguardStatusBarViewEx;
import com.android.systemui.statusbar.phone.OplusPhoneStatusBarPolicyEx;
import com.android.systemui.statusbar.phone.OplusStatusBarInfoControllerEx;
import com.android.systemui.statusbar.phone.StatusBarIconControllerEx;
import com.android.systemui.statusbar.phone.networkspeed.OplusNetworkSpeedControllerEx;
import com.android.systemui.statusbar.pipeline.OplusMobileSignalEx;
import com.android.systemui.statusbar.pipeline.OplusWifiSignalEx;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconsInteractorEx;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.OplusMobileIconsViewModelEx;
import com.android.systemui.statusbar.pipeline.shared.ui.composable.OplusStackedMobileIconLayoutStrategyFactory;
import com.android.systemui.statusbar.pipeline.shared.ui.view.OplusSingleBindableStatusBarComposeIconEx;
import com.android.systemui.statusbar.pipeline.ui.viewmodel.OplusStackedMobileIconViewModel;
import com.android.systemui.statusbar.policy.BatteryControllerLogger;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.PolicyObserver;
import com.android.systemui.statusbar.seedling.OplusSeedingCardControllerEx;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OplusStatusBarDependencyEx {
    private final Lazy configController$delegate;
    private final Context context;
    private final HomeStatusBarComponentsRepository homeStatusBarComponentsRepository;
    private final LogBuffer logBuffer;
    private final Lazy oplusBatteryControllerLogger$delegate;
    private final Lazy oplusConnectingDisplayEx$delegate;
    private final Lazy oplusDemoStatusIconsEx$delegate;
    private final Lazy oplusKeyguardStatusBarViewEx$delegate;
    private final Lazy oplusLocationButtonStatisticUtil$delegate;
    private final Lazy oplusLocationControllerEx$delegate;
    private final Lazy oplusMobileIconsInteractorEx$delegate;
    private final Lazy oplusMobileIconsViewModelEx$delegate;
    private final Lazy oplusMobileSignalEx$delegate;
    private final Lazy oplusNetworkSpeedControllerEx$delegate;
    private final Lazy oplusNotificationIconStatusBarHelper$delegate;
    private final Lazy oplusPhoneStatusBarPolicyEx$delegate;
    private final Lazy oplusScreenDecorationsEx$delegate;
    private final Lazy oplusSeedingCardControllerEx$delegate;
    private final Lazy oplusSensorUseStartedActivityEx$delegate;
    private final Lazy oplusSingleBindableStatusBarComposeIconEx$delegate;
    private final Lazy oplusStackedMobileIconLayoutStrategyFactory$delegate;
    private final Lazy oplusStackedMobileIconViewModelFactory$delegate;
    private final Lazy oplusStatusBarIconControllerEx$delegate;
    private final Lazy oplusStatusBarInfoControllerEx$delegate;
    private final Lazy oplusWifiSignalEx$delegate;
    private final Lazy policyObserver$delegate;

    /* renamed from: $r8$lambda$XusRv4NX5-z1SwwWryCid37B7Lc, reason: not valid java name */
    public static OplusSeedingCardControllerEx m6706$r8$lambda$XusRv4NX5z1SwwWryCid37B7Lc(OplusStatusBarDependencyEx oplusStatusBarDependencyEx) {
        return new OplusSeedingCardControllerEx(oplusStatusBarDependencyEx.context);
    }

    public static BatteryControllerLogger $r8$lambda$e3BZjCpxeBpyWrk1BVKoz7t575Q(OplusStatusBarDependencyEx oplusStatusBarDependencyEx) {
        return new BatteryControllerLogger(oplusStatusBarDependencyEx.logBuffer);
    }

    /* renamed from: $r8$lambda$htOB-O1hdJ5qxoidHN472Pmv55w, reason: not valid java name */
    public static OplusWifiSignalEx m6707$r8$lambda$htOBO1hdJ5qxoidHN472Pmv55w(OplusStatusBarDependencyEx oplusStatusBarDependencyEx) {
        return new OplusWifiSignalEx(oplusStatusBarDependencyEx.context);
    }

    public static ScreenDecorationsEx $r8$lambda$mUYupBKH8gROALdQgmfn1CrSLuU(OplusStatusBarDependencyEx oplusStatusBarDependencyEx) {
        return new ScreenDecorationsEx(oplusStatusBarDependencyEx.context);
    }

    public OplusStatusBarDependencyEx(Context context, LogBuffer logBuffer) {
        this.context = context;
        this.logBuffer = logBuffer;
        final int i = 0;
        OplusStatusBarDependencyEx$$ExternalSyntheticLambda0 oplusStatusBarDependencyEx$$ExternalSyntheticLambda0 = new OplusStatusBarDependencyEx$$ExternalSyntheticLambda0(i);
        oplusStatusBarDependencyEx$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusSeedingCardControllerEx$delegate = LazyKt__LazyJVMKt.lazy(oplusStatusBarDependencyEx$$ExternalSyntheticLambda0);
        final int i2 = 2;
        this.oplusStatusBarIconControllerEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.statusbar.OplusStatusBarDependencyEx$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return new OplusStatusBarInfoControllerEx();
                    case 1:
                        return new OplusSingleBindableStatusBarComposeIconEx();
                    case 2:
                        return new StatusBarIconControllerEx();
                    case 3:
                        return OplusStatusBarDependencyEx$oplusStackedMobileIconViewModelFactory$2$1.INSTANCE;
                    case 4:
                        return new OplusStackedMobileIconLayoutStrategyFactory();
                    case 5:
                        return new OplusLocationButtonStatisticUtil();
                    case 6:
                        return new OplusPhoneStatusBarPolicyEx();
                    case 7:
                        return new PolicyObserver();
                    case 8:
                        return new OplusMobileSignalEx();
                    case 9:
                        return new OplusNetworkSpeedControllerEx();
                    case 10:
                        return new KeyguardStatusBarViewEx();
                    case 11:
                        return new OplusLocationControllerEx();
                    case 12:
                        return null;
                    case 13:
                        return new OplusSensorUseStartedActivityEx();
                    case 14:
                        return new OplusConnectingDisplayEx();
                    case 15:
                        return new OplusDemoStatusIconsEx();
                    case 16:
                        return new OplusNotificationIconStatusBarHelper();
                    case 17:
                        return new OplusMobileIconsInteractorEx();
                    default:
                        return new OplusMobileIconsViewModelEx();
                }
            }
        });
        final int i3 = 6;
        this.oplusPhoneStatusBarPolicyEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.statusbar.OplusStatusBarDependencyEx$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return new OplusStatusBarInfoControllerEx();
                    case 1:
                        return new OplusSingleBindableStatusBarComposeIconEx();
                    case 2:
                        return new StatusBarIconControllerEx();
                    case 3:
                        return OplusStatusBarDependencyEx$oplusStackedMobileIconViewModelFactory$2$1.INSTANCE;
                    case 4:
                        return new OplusStackedMobileIconLayoutStrategyFactory();
                    case 5:
                        return new OplusLocationButtonStatisticUtil();
                    case 6:
                        return new OplusPhoneStatusBarPolicyEx();
                    case 7:
                        return new PolicyObserver();
                    case 8:
                        return new OplusMobileSignalEx();
                    case 9:
                        return new OplusNetworkSpeedControllerEx();
                    case 10:
                        return new KeyguardStatusBarViewEx();
                    case 11:
                        return new OplusLocationControllerEx();
                    case 12:
                        return null;
                    case 13:
                        return new OplusSensorUseStartedActivityEx();
                    case 14:
                        return new OplusConnectingDisplayEx();
                    case 15:
                        return new OplusDemoStatusIconsEx();
                    case 16:
                        return new OplusNotificationIconStatusBarHelper();
                    case 17:
                        return new OplusMobileIconsInteractorEx();
                    default:
                        return new OplusMobileIconsViewModelEx();
                }
            }
        });
        final int i4 = 7;
        this.policyObserver$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.statusbar.OplusStatusBarDependencyEx$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        return new OplusStatusBarInfoControllerEx();
                    case 1:
                        return new OplusSingleBindableStatusBarComposeIconEx();
                    case 2:
                        return new StatusBarIconControllerEx();
                    case 3:
                        return OplusStatusBarDependencyEx$oplusStackedMobileIconViewModelFactory$2$1.INSTANCE;
                    case 4:
                        return new OplusStackedMobileIconLayoutStrategyFactory();
                    case 5:
                        return new OplusLocationButtonStatisticUtil();
                    case 6:
                        return new OplusPhoneStatusBarPolicyEx();
                    case 7:
                        return new PolicyObserver();
                    case 8:
                        return new OplusMobileSignalEx();
                    case 9:
                        return new OplusNetworkSpeedControllerEx();
                    case 10:
                        return new KeyguardStatusBarViewEx();
                    case 11:
                        return new OplusLocationControllerEx();
                    case 12:
                        return null;
                    case 13:
                        return new OplusSensorUseStartedActivityEx();
                    case 14:
                        return new OplusConnectingDisplayEx();
                    case 15:
                        return new OplusDemoStatusIconsEx();
                    case 16:
                        return new OplusNotificationIconStatusBarHelper();
                    case 17:
                        return new OplusMobileIconsInteractorEx();
                    default:
                        return new OplusMobileIconsViewModelEx();
                }
            }
        });
        final int i5 = 1;
        OplusStatusBarDependencyEx$$ExternalSyntheticLambda0 oplusStatusBarDependencyEx$$ExternalSyntheticLambda02 = new OplusStatusBarDependencyEx$$ExternalSyntheticLambda0(i5);
        oplusStatusBarDependencyEx$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusWifiSignalEx$delegate = LazyKt__LazyJVMKt.lazy(oplusStatusBarDependencyEx$$ExternalSyntheticLambda02);
        final int i6 = 8;
        this.oplusMobileSignalEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.statusbar.OplusStatusBarDependencyEx$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i6) {
                    case 0:
                        return new OplusStatusBarInfoControllerEx();
                    case 1:
                        return new OplusSingleBindableStatusBarComposeIconEx();
                    case 2:
                        return new StatusBarIconControllerEx();
                    case 3:
                        return OplusStatusBarDependencyEx$oplusStackedMobileIconViewModelFactory$2$1.INSTANCE;
                    case 4:
                        return new OplusStackedMobileIconLayoutStrategyFactory();
                    case 5:
                        return new OplusLocationButtonStatisticUtil();
                    case 6:
                        return new OplusPhoneStatusBarPolicyEx();
                    case 7:
                        return new PolicyObserver();
                    case 8:
                        return new OplusMobileSignalEx();
                    case 9:
                        return new OplusNetworkSpeedControllerEx();
                    case 10:
                        return new KeyguardStatusBarViewEx();
                    case 11:
                        return new OplusLocationControllerEx();
                    case 12:
                        return null;
                    case 13:
                        return new OplusSensorUseStartedActivityEx();
                    case 14:
                        return new OplusConnectingDisplayEx();
                    case 15:
                        return new OplusDemoStatusIconsEx();
                    case 16:
                        return new OplusNotificationIconStatusBarHelper();
                    case 17:
                        return new OplusMobileIconsInteractorEx();
                    default:
                        return new OplusMobileIconsViewModelEx();
                }
            }
        });
        final int i7 = 9;
        this.oplusNetworkSpeedControllerEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.statusbar.OplusStatusBarDependencyEx$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i7) {
                    case 0:
                        return new OplusStatusBarInfoControllerEx();
                    case 1:
                        return new OplusSingleBindableStatusBarComposeIconEx();
                    case 2:
                        return new StatusBarIconControllerEx();
                    case 3:
                        return OplusStatusBarDependencyEx$oplusStackedMobileIconViewModelFactory$2$1.INSTANCE;
                    case 4:
                        return new OplusStackedMobileIconLayoutStrategyFactory();
                    case 5:
                        return new OplusLocationButtonStatisticUtil();
                    case 6:
                        return new OplusPhoneStatusBarPolicyEx();
                    case 7:
                        return new PolicyObserver();
                    case 8:
                        return new OplusMobileSignalEx();
                    case 9:
                        return new OplusNetworkSpeedControllerEx();
                    case 10:
                        return new KeyguardStatusBarViewEx();
                    case 11:
                        return new OplusLocationControllerEx();
                    case 12:
                        return null;
                    case 13:
                        return new OplusSensorUseStartedActivityEx();
                    case 14:
                        return new OplusConnectingDisplayEx();
                    case 15:
                        return new OplusDemoStatusIconsEx();
                    case 16:
                        return new OplusNotificationIconStatusBarHelper();
                    case 17:
                        return new OplusMobileIconsInteractorEx();
                    default:
                        return new OplusMobileIconsViewModelEx();
                }
            }
        });
        final int i8 = 10;
        this.oplusKeyguardStatusBarViewEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.statusbar.OplusStatusBarDependencyEx$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i8) {
                    case 0:
                        return new OplusStatusBarInfoControllerEx();
                    case 1:
                        return new OplusSingleBindableStatusBarComposeIconEx();
                    case 2:
                        return new StatusBarIconControllerEx();
                    case 3:
                        return OplusStatusBarDependencyEx$oplusStackedMobileIconViewModelFactory$2$1.INSTANCE;
                    case 4:
                        return new OplusStackedMobileIconLayoutStrategyFactory();
                    case 5:
                        return new OplusLocationButtonStatisticUtil();
                    case 6:
                        return new OplusPhoneStatusBarPolicyEx();
                    case 7:
                        return new PolicyObserver();
                    case 8:
                        return new OplusMobileSignalEx();
                    case 9:
                        return new OplusNetworkSpeedControllerEx();
                    case 10:
                        return new KeyguardStatusBarViewEx();
                    case 11:
                        return new OplusLocationControllerEx();
                    case 12:
                        return null;
                    case 13:
                        return new OplusSensorUseStartedActivityEx();
                    case 14:
                        return new OplusConnectingDisplayEx();
                    case 15:
                        return new OplusDemoStatusIconsEx();
                    case 16:
                        return new OplusNotificationIconStatusBarHelper();
                    case 17:
                        return new OplusMobileIconsInteractorEx();
                    default:
                        return new OplusMobileIconsViewModelEx();
                }
            }
        });
        OplusStatusBarDependencyEx$$ExternalSyntheticLambda0 oplusStatusBarDependencyEx$$ExternalSyntheticLambda03 = new OplusStatusBarDependencyEx$$ExternalSyntheticLambda0(i2);
        oplusStatusBarDependencyEx$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusScreenDecorationsEx$delegate = LazyKt__LazyJVMKt.lazy(oplusStatusBarDependencyEx$$ExternalSyntheticLambda03);
        final int i9 = 11;
        this.oplusLocationControllerEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.statusbar.OplusStatusBarDependencyEx$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i9) {
                    case 0:
                        return new OplusStatusBarInfoControllerEx();
                    case 1:
                        return new OplusSingleBindableStatusBarComposeIconEx();
                    case 2:
                        return new StatusBarIconControllerEx();
                    case 3:
                        return OplusStatusBarDependencyEx$oplusStackedMobileIconViewModelFactory$2$1.INSTANCE;
                    case 4:
                        return new OplusStackedMobileIconLayoutStrategyFactory();
                    case 5:
                        return new OplusLocationButtonStatisticUtil();
                    case 6:
                        return new OplusPhoneStatusBarPolicyEx();
                    case 7:
                        return new PolicyObserver();
                    case 8:
                        return new OplusMobileSignalEx();
                    case 9:
                        return new OplusNetworkSpeedControllerEx();
                    case 10:
                        return new KeyguardStatusBarViewEx();
                    case 11:
                        return new OplusLocationControllerEx();
                    case 12:
                        return null;
                    case 13:
                        return new OplusSensorUseStartedActivityEx();
                    case 14:
                        return new OplusConnectingDisplayEx();
                    case 15:
                        return new OplusDemoStatusIconsEx();
                    case 16:
                        return new OplusNotificationIconStatusBarHelper();
                    case 17:
                        return new OplusMobileIconsInteractorEx();
                    default:
                        return new OplusMobileIconsViewModelEx();
                }
            }
        });
        this.oplusStatusBarInfoControllerEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.statusbar.OplusStatusBarDependencyEx$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return new OplusStatusBarInfoControllerEx();
                    case 1:
                        return new OplusSingleBindableStatusBarComposeIconEx();
                    case 2:
                        return new StatusBarIconControllerEx();
                    case 3:
                        return OplusStatusBarDependencyEx$oplusStackedMobileIconViewModelFactory$2$1.INSTANCE;
                    case 4:
                        return new OplusStackedMobileIconLayoutStrategyFactory();
                    case 5:
                        return new OplusLocationButtonStatisticUtil();
                    case 6:
                        return new OplusPhoneStatusBarPolicyEx();
                    case 7:
                        return new PolicyObserver();
                    case 8:
                        return new OplusMobileSignalEx();
                    case 9:
                        return new OplusNetworkSpeedControllerEx();
                    case 10:
                        return new KeyguardStatusBarViewEx();
                    case 11:
                        return new OplusLocationControllerEx();
                    case 12:
                        return null;
                    case 13:
                        return new OplusSensorUseStartedActivityEx();
                    case 14:
                        return new OplusConnectingDisplayEx();
                    case 15:
                        return new OplusDemoStatusIconsEx();
                    case 16:
                        return new OplusNotificationIconStatusBarHelper();
                    case 17:
                        return new OplusMobileIconsInteractorEx();
                    default:
                        return new OplusMobileIconsViewModelEx();
                }
            }
        });
        final int i10 = 12;
        this.configController$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.statusbar.OplusStatusBarDependencyEx$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        return new OplusStatusBarInfoControllerEx();
                    case 1:
                        return new OplusSingleBindableStatusBarComposeIconEx();
                    case 2:
                        return new StatusBarIconControllerEx();
                    case 3:
                        return OplusStatusBarDependencyEx$oplusStackedMobileIconViewModelFactory$2$1.INSTANCE;
                    case 4:
                        return new OplusStackedMobileIconLayoutStrategyFactory();
                    case 5:
                        return new OplusLocationButtonStatisticUtil();
                    case 6:
                        return new OplusPhoneStatusBarPolicyEx();
                    case 7:
                        return new PolicyObserver();
                    case 8:
                        return new OplusMobileSignalEx();
                    case 9:
                        return new OplusNetworkSpeedControllerEx();
                    case 10:
                        return new KeyguardStatusBarViewEx();
                    case 11:
                        return new OplusLocationControllerEx();
                    case 12:
                        return null;
                    case 13:
                        return new OplusSensorUseStartedActivityEx();
                    case 14:
                        return new OplusConnectingDisplayEx();
                    case 15:
                        return new OplusDemoStatusIconsEx();
                    case 16:
                        return new OplusNotificationIconStatusBarHelper();
                    case 17:
                        return new OplusMobileIconsInteractorEx();
                    default:
                        return new OplusMobileIconsViewModelEx();
                }
            }
        });
        final int i11 = 13;
        this.oplusSensorUseStartedActivityEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.statusbar.OplusStatusBarDependencyEx$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        return new OplusStatusBarInfoControllerEx();
                    case 1:
                        return new OplusSingleBindableStatusBarComposeIconEx();
                    case 2:
                        return new StatusBarIconControllerEx();
                    case 3:
                        return OplusStatusBarDependencyEx$oplusStackedMobileIconViewModelFactory$2$1.INSTANCE;
                    case 4:
                        return new OplusStackedMobileIconLayoutStrategyFactory();
                    case 5:
                        return new OplusLocationButtonStatisticUtil();
                    case 6:
                        return new OplusPhoneStatusBarPolicyEx();
                    case 7:
                        return new PolicyObserver();
                    case 8:
                        return new OplusMobileSignalEx();
                    case 9:
                        return new OplusNetworkSpeedControllerEx();
                    case 10:
                        return new KeyguardStatusBarViewEx();
                    case 11:
                        return new OplusLocationControllerEx();
                    case 12:
                        return null;
                    case 13:
                        return new OplusSensorUseStartedActivityEx();
                    case 14:
                        return new OplusConnectingDisplayEx();
                    case 15:
                        return new OplusDemoStatusIconsEx();
                    case 16:
                        return new OplusNotificationIconStatusBarHelper();
                    case 17:
                        return new OplusMobileIconsInteractorEx();
                    default:
                        return new OplusMobileIconsViewModelEx();
                }
            }
        });
        final int i12 = 14;
        this.oplusConnectingDisplayEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.statusbar.OplusStatusBarDependencyEx$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i12) {
                    case 0:
                        return new OplusStatusBarInfoControllerEx();
                    case 1:
                        return new OplusSingleBindableStatusBarComposeIconEx();
                    case 2:
                        return new StatusBarIconControllerEx();
                    case 3:
                        return OplusStatusBarDependencyEx$oplusStackedMobileIconViewModelFactory$2$1.INSTANCE;
                    case 4:
                        return new OplusStackedMobileIconLayoutStrategyFactory();
                    case 5:
                        return new OplusLocationButtonStatisticUtil();
                    case 6:
                        return new OplusPhoneStatusBarPolicyEx();
                    case 7:
                        return new PolicyObserver();
                    case 8:
                        return new OplusMobileSignalEx();
                    case 9:
                        return new OplusNetworkSpeedControllerEx();
                    case 10:
                        return new KeyguardStatusBarViewEx();
                    case 11:
                        return new OplusLocationControllerEx();
                    case 12:
                        return null;
                    case 13:
                        return new OplusSensorUseStartedActivityEx();
                    case 14:
                        return new OplusConnectingDisplayEx();
                    case 15:
                        return new OplusDemoStatusIconsEx();
                    case 16:
                        return new OplusNotificationIconStatusBarHelper();
                    case 17:
                        return new OplusMobileIconsInteractorEx();
                    default:
                        return new OplusMobileIconsViewModelEx();
                }
            }
        });
        final int i13 = 15;
        this.oplusDemoStatusIconsEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.statusbar.OplusStatusBarDependencyEx$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i13) {
                    case 0:
                        return new OplusStatusBarInfoControllerEx();
                    case 1:
                        return new OplusSingleBindableStatusBarComposeIconEx();
                    case 2:
                        return new StatusBarIconControllerEx();
                    case 3:
                        return OplusStatusBarDependencyEx$oplusStackedMobileIconViewModelFactory$2$1.INSTANCE;
                    case 4:
                        return new OplusStackedMobileIconLayoutStrategyFactory();
                    case 5:
                        return new OplusLocationButtonStatisticUtil();
                    case 6:
                        return new OplusPhoneStatusBarPolicyEx();
                    case 7:
                        return new PolicyObserver();
                    case 8:
                        return new OplusMobileSignalEx();
                    case 9:
                        return new OplusNetworkSpeedControllerEx();
                    case 10:
                        return new KeyguardStatusBarViewEx();
                    case 11:
                        return new OplusLocationControllerEx();
                    case 12:
                        return null;
                    case 13:
                        return new OplusSensorUseStartedActivityEx();
                    case 14:
                        return new OplusConnectingDisplayEx();
                    case 15:
                        return new OplusDemoStatusIconsEx();
                    case 16:
                        return new OplusNotificationIconStatusBarHelper();
                    case 17:
                        return new OplusMobileIconsInteractorEx();
                    default:
                        return new OplusMobileIconsViewModelEx();
                }
            }
        });
        final int i14 = 16;
        this.oplusNotificationIconStatusBarHelper$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.statusbar.OplusStatusBarDependencyEx$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i14) {
                    case 0:
                        return new OplusStatusBarInfoControllerEx();
                    case 1:
                        return new OplusSingleBindableStatusBarComposeIconEx();
                    case 2:
                        return new StatusBarIconControllerEx();
                    case 3:
                        return OplusStatusBarDependencyEx$oplusStackedMobileIconViewModelFactory$2$1.INSTANCE;
                    case 4:
                        return new OplusStackedMobileIconLayoutStrategyFactory();
                    case 5:
                        return new OplusLocationButtonStatisticUtil();
                    case 6:
                        return new OplusPhoneStatusBarPolicyEx();
                    case 7:
                        return new PolicyObserver();
                    case 8:
                        return new OplusMobileSignalEx();
                    case 9:
                        return new OplusNetworkSpeedControllerEx();
                    case 10:
                        return new KeyguardStatusBarViewEx();
                    case 11:
                        return new OplusLocationControllerEx();
                    case 12:
                        return null;
                    case 13:
                        return new OplusSensorUseStartedActivityEx();
                    case 14:
                        return new OplusConnectingDisplayEx();
                    case 15:
                        return new OplusDemoStatusIconsEx();
                    case 16:
                        return new OplusNotificationIconStatusBarHelper();
                    case 17:
                        return new OplusMobileIconsInteractorEx();
                    default:
                        return new OplusMobileIconsViewModelEx();
                }
            }
        });
        final int i15 = 3;
        OplusStatusBarDependencyEx$$ExternalSyntheticLambda0 oplusStatusBarDependencyEx$$ExternalSyntheticLambda04 = new OplusStatusBarDependencyEx$$ExternalSyntheticLambda0(i15);
        oplusStatusBarDependencyEx$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusBatteryControllerLogger$delegate = LazyKt__LazyJVMKt.lazy(oplusStatusBarDependencyEx$$ExternalSyntheticLambda04);
        final int i16 = 17;
        this.oplusMobileIconsInteractorEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.statusbar.OplusStatusBarDependencyEx$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i16) {
                    case 0:
                        return new OplusStatusBarInfoControllerEx();
                    case 1:
                        return new OplusSingleBindableStatusBarComposeIconEx();
                    case 2:
                        return new StatusBarIconControllerEx();
                    case 3:
                        return OplusStatusBarDependencyEx$oplusStackedMobileIconViewModelFactory$2$1.INSTANCE;
                    case 4:
                        return new OplusStackedMobileIconLayoutStrategyFactory();
                    case 5:
                        return new OplusLocationButtonStatisticUtil();
                    case 6:
                        return new OplusPhoneStatusBarPolicyEx();
                    case 7:
                        return new PolicyObserver();
                    case 8:
                        return new OplusMobileSignalEx();
                    case 9:
                        return new OplusNetworkSpeedControllerEx();
                    case 10:
                        return new KeyguardStatusBarViewEx();
                    case 11:
                        return new OplusLocationControllerEx();
                    case 12:
                        return null;
                    case 13:
                        return new OplusSensorUseStartedActivityEx();
                    case 14:
                        return new OplusConnectingDisplayEx();
                    case 15:
                        return new OplusDemoStatusIconsEx();
                    case 16:
                        return new OplusNotificationIconStatusBarHelper();
                    case 17:
                        return new OplusMobileIconsInteractorEx();
                    default:
                        return new OplusMobileIconsViewModelEx();
                }
            }
        });
        final int i17 = 18;
        this.oplusMobileIconsViewModelEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.statusbar.OplusStatusBarDependencyEx$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i17) {
                    case 0:
                        return new OplusStatusBarInfoControllerEx();
                    case 1:
                        return new OplusSingleBindableStatusBarComposeIconEx();
                    case 2:
                        return new StatusBarIconControllerEx();
                    case 3:
                        return OplusStatusBarDependencyEx$oplusStackedMobileIconViewModelFactory$2$1.INSTANCE;
                    case 4:
                        return new OplusStackedMobileIconLayoutStrategyFactory();
                    case 5:
                        return new OplusLocationButtonStatisticUtil();
                    case 6:
                        return new OplusPhoneStatusBarPolicyEx();
                    case 7:
                        return new PolicyObserver();
                    case 8:
                        return new OplusMobileSignalEx();
                    case 9:
                        return new OplusNetworkSpeedControllerEx();
                    case 10:
                        return new KeyguardStatusBarViewEx();
                    case 11:
                        return new OplusLocationControllerEx();
                    case 12:
                        return null;
                    case 13:
                        return new OplusSensorUseStartedActivityEx();
                    case 14:
                        return new OplusConnectingDisplayEx();
                    case 15:
                        return new OplusDemoStatusIconsEx();
                    case 16:
                        return new OplusNotificationIconStatusBarHelper();
                    case 17:
                        return new OplusMobileIconsInteractorEx();
                    default:
                        return new OplusMobileIconsViewModelEx();
                }
            }
        });
        this.oplusSingleBindableStatusBarComposeIconEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.statusbar.OplusStatusBarDependencyEx$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i5) {
                    case 0:
                        return new OplusStatusBarInfoControllerEx();
                    case 1:
                        return new OplusSingleBindableStatusBarComposeIconEx();
                    case 2:
                        return new StatusBarIconControllerEx();
                    case 3:
                        return OplusStatusBarDependencyEx$oplusStackedMobileIconViewModelFactory$2$1.INSTANCE;
                    case 4:
                        return new OplusStackedMobileIconLayoutStrategyFactory();
                    case 5:
                        return new OplusLocationButtonStatisticUtil();
                    case 6:
                        return new OplusPhoneStatusBarPolicyEx();
                    case 7:
                        return new PolicyObserver();
                    case 8:
                        return new OplusMobileSignalEx();
                    case 9:
                        return new OplusNetworkSpeedControllerEx();
                    case 10:
                        return new KeyguardStatusBarViewEx();
                    case 11:
                        return new OplusLocationControllerEx();
                    case 12:
                        return null;
                    case 13:
                        return new OplusSensorUseStartedActivityEx();
                    case 14:
                        return new OplusConnectingDisplayEx();
                    case 15:
                        return new OplusDemoStatusIconsEx();
                    case 16:
                        return new OplusNotificationIconStatusBarHelper();
                    case 17:
                        return new OplusMobileIconsInteractorEx();
                    default:
                        return new OplusMobileIconsViewModelEx();
                }
            }
        });
        this.oplusStackedMobileIconViewModelFactory$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.statusbar.OplusStatusBarDependencyEx$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i15) {
                    case 0:
                        return new OplusStatusBarInfoControllerEx();
                    case 1:
                        return new OplusSingleBindableStatusBarComposeIconEx();
                    case 2:
                        return new StatusBarIconControllerEx();
                    case 3:
                        return OplusStatusBarDependencyEx$oplusStackedMobileIconViewModelFactory$2$1.INSTANCE;
                    case 4:
                        return new OplusStackedMobileIconLayoutStrategyFactory();
                    case 5:
                        return new OplusLocationButtonStatisticUtil();
                    case 6:
                        return new OplusPhoneStatusBarPolicyEx();
                    case 7:
                        return new PolicyObserver();
                    case 8:
                        return new OplusMobileSignalEx();
                    case 9:
                        return new OplusNetworkSpeedControllerEx();
                    case 10:
                        return new KeyguardStatusBarViewEx();
                    case 11:
                        return new OplusLocationControllerEx();
                    case 12:
                        return null;
                    case 13:
                        return new OplusSensorUseStartedActivityEx();
                    case 14:
                        return new OplusConnectingDisplayEx();
                    case 15:
                        return new OplusDemoStatusIconsEx();
                    case 16:
                        return new OplusNotificationIconStatusBarHelper();
                    case 17:
                        return new OplusMobileIconsInteractorEx();
                    default:
                        return new OplusMobileIconsViewModelEx();
                }
            }
        });
        final int i18 = 4;
        this.oplusStackedMobileIconLayoutStrategyFactory$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.statusbar.OplusStatusBarDependencyEx$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i18) {
                    case 0:
                        return new OplusStatusBarInfoControllerEx();
                    case 1:
                        return new OplusSingleBindableStatusBarComposeIconEx();
                    case 2:
                        return new StatusBarIconControllerEx();
                    case 3:
                        return OplusStatusBarDependencyEx$oplusStackedMobileIconViewModelFactory$2$1.INSTANCE;
                    case 4:
                        return new OplusStackedMobileIconLayoutStrategyFactory();
                    case 5:
                        return new OplusLocationButtonStatisticUtil();
                    case 6:
                        return new OplusPhoneStatusBarPolicyEx();
                    case 7:
                        return new PolicyObserver();
                    case 8:
                        return new OplusMobileSignalEx();
                    case 9:
                        return new OplusNetworkSpeedControllerEx();
                    case 10:
                        return new KeyguardStatusBarViewEx();
                    case 11:
                        return new OplusLocationControllerEx();
                    case 12:
                        return null;
                    case 13:
                        return new OplusSensorUseStartedActivityEx();
                    case 14:
                        return new OplusConnectingDisplayEx();
                    case 15:
                        return new OplusDemoStatusIconsEx();
                    case 16:
                        return new OplusNotificationIconStatusBarHelper();
                    case 17:
                        return new OplusMobileIconsInteractorEx();
                    default:
                        return new OplusMobileIconsViewModelEx();
                }
            }
        });
        final int i19 = 5;
        this.oplusLocationButtonStatisticUtil$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.statusbar.OplusStatusBarDependencyEx$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i19) {
                    case 0:
                        return new OplusStatusBarInfoControllerEx();
                    case 1:
                        return new OplusSingleBindableStatusBarComposeIconEx();
                    case 2:
                        return new StatusBarIconControllerEx();
                    case 3:
                        return OplusStatusBarDependencyEx$oplusStackedMobileIconViewModelFactory$2$1.INSTANCE;
                    case 4:
                        return new OplusStackedMobileIconLayoutStrategyFactory();
                    case 5:
                        return new OplusLocationButtonStatisticUtil();
                    case 6:
                        return new OplusPhoneStatusBarPolicyEx();
                    case 7:
                        return new PolicyObserver();
                    case 8:
                        return new OplusMobileSignalEx();
                    case 9:
                        return new OplusNetworkSpeedControllerEx();
                    case 10:
                        return new KeyguardStatusBarViewEx();
                    case 11:
                        return new OplusLocationControllerEx();
                    case 12:
                        return null;
                    case 13:
                        return new OplusSensorUseStartedActivityEx();
                    case 14:
                        return new OplusConnectingDisplayEx();
                    case 15:
                        return new OplusDemoStatusIconsEx();
                    case 16:
                        return new OplusNotificationIconStatusBarHelper();
                    case 17:
                        return new OplusMobileIconsInteractorEx();
                    default:
                        return new OplusMobileIconsViewModelEx();
                }
            }
        });
    }

    public OplusPrivacyConfigEx createOplusPrivacyConfigEx() {
        return new OplusPrivacyConfigEx();
    }

    public OplusScreenDecorHwcLayerEx createScreenDecorHwcLayerEx() {
        return new OplusScreenDecorHwcLayerEx();
    }

    public OplusSystemEventChipAnimationControllerEx createSystemEventChipAnimationControllerEx(Context context, StatusBarWindowController statusBarWindowController) {
        return new OplusSystemEventChipAnimationControllerEx(context, statusBarWindowController);
    }

    public ConfigurationController getConfigController() {
        return (ConfigurationController) this.configController$delegate.getValue();
    }

    public final Context getContext() {
        return this.context;
    }

    public HomeStatusBarComponentsRepository getHomeStatusBarComponentsRepository() {
        return this.homeStatusBarComponentsRepository;
    }

    public final LogBuffer getLogBuffer() {
        return this.logBuffer;
    }

    public BatteryControllerLogger getOplusBatteryControllerLogger() {
        return (BatteryControllerLogger) this.oplusBatteryControllerLogger$delegate.getValue();
    }

    public OplusConnectingDisplayEx getOplusConnectingDisplayEx() {
        return (OplusConnectingDisplayEx) this.oplusConnectingDisplayEx$delegate.getValue();
    }

    public OplusDemoStatusIconsEx getOplusDemoStatusIconsEx() {
        return (OplusDemoStatusIconsEx) this.oplusDemoStatusIconsEx$delegate.getValue();
    }

    public KeyguardStatusBarViewEx getOplusKeyguardStatusBarViewEx() {
        return (KeyguardStatusBarViewEx) this.oplusKeyguardStatusBarViewEx$delegate.getValue();
    }

    public OplusLocationButtonStatisticUtil getOplusLocationButtonStatisticUtil() {
        return (OplusLocationButtonStatisticUtil) this.oplusLocationButtonStatisticUtil$delegate.getValue();
    }

    public OplusLocationControllerEx getOplusLocationControllerEx() {
        return (OplusLocationControllerEx) this.oplusLocationControllerEx$delegate.getValue();
    }

    public OplusMobileIconsInteractorEx getOplusMobileIconsInteractorEx() {
        return (OplusMobileIconsInteractorEx) this.oplusMobileIconsInteractorEx$delegate.getValue();
    }

    public OplusMobileIconsViewModelEx getOplusMobileIconsViewModelEx() {
        return (OplusMobileIconsViewModelEx) this.oplusMobileIconsViewModelEx$delegate.getValue();
    }

    public OplusMobileSignalEx getOplusMobileSignalEx() {
        return (OplusMobileSignalEx) this.oplusMobileSignalEx$delegate.getValue();
    }

    public OplusNetworkSpeedControllerEx getOplusNetworkSpeedControllerEx() {
        return (OplusNetworkSpeedControllerEx) this.oplusNetworkSpeedControllerEx$delegate.getValue();
    }

    public OplusNotificationIconStatusBarHelper getOplusNotificationIconStatusBarHelper() {
        return (OplusNotificationIconStatusBarHelper) this.oplusNotificationIconStatusBarHelper$delegate.getValue();
    }

    public OplusPhoneStatusBarPolicyEx getOplusPhoneStatusBarPolicyEx() {
        return (OplusPhoneStatusBarPolicyEx) this.oplusPhoneStatusBarPolicyEx$delegate.getValue();
    }

    public ScreenDecorationsEx getOplusScreenDecorationsEx() {
        return (ScreenDecorationsEx) this.oplusScreenDecorationsEx$delegate.getValue();
    }

    public OplusSeedingCardControllerEx getOplusSeedingCardControllerEx() {
        return (OplusSeedingCardControllerEx) this.oplusSeedingCardControllerEx$delegate.getValue();
    }

    public OplusSensorUseStartedActivityEx getOplusSensorUseStartedActivityEx() {
        return (OplusSensorUseStartedActivityEx) this.oplusSensorUseStartedActivityEx$delegate.getValue();
    }

    public OplusSingleBindableStatusBarComposeIconEx getOplusSingleBindableStatusBarComposeIconEx() {
        return (OplusSingleBindableStatusBarComposeIconEx) this.oplusSingleBindableStatusBarComposeIconEx$delegate.getValue();
    }

    public OplusStackedMobileIconLayoutStrategyFactory getOplusStackedMobileIconLayoutStrategyFactory() {
        return (OplusStackedMobileIconLayoutStrategyFactory) this.oplusStackedMobileIconLayoutStrategyFactory$delegate.getValue();
    }

    public OplusStackedMobileIconViewModel.Factory getOplusStackedMobileIconViewModelFactory() {
        return (OplusStackedMobileIconViewModel.Factory) this.oplusStackedMobileIconViewModelFactory$delegate.getValue();
    }

    public StatusBarIconControllerEx getOplusStatusBarIconControllerEx() {
        return (StatusBarIconControllerEx) this.oplusStatusBarIconControllerEx$delegate.getValue();
    }

    public OplusStatusBarInfoControllerEx getOplusStatusBarInfoControllerEx() {
        return (OplusStatusBarInfoControllerEx) this.oplusStatusBarInfoControllerEx$delegate.getValue();
    }

    public OplusWifiSignalEx getOplusWifiSignalEx() {
        return (OplusWifiSignalEx) this.oplusWifiSignalEx$delegate.getValue();
    }

    public PolicyObserver getPolicyObserver() {
        return (PolicyObserver) this.policyObserver$delegate.getValue();
    }

    public boolean isFullscreen() {
        return false;
    }

    public void modifyStatusBarWindowDownEvent(MotionEvent motionEvent, int i) {
    }
}
