package com.android.systemui.qs;

import android.app.FragmentController;
import android.content.Context;
import android.content.res.Configuration;
import com.android.settingslib.applications.InterestingConfigChanges;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.connectivity.OplusQSNetworkControllerEx;
import com.android.systemui.qs.external.TileLifecycleManagerEx;
import com.android.systemui.qs.personality.PersonalityManagerEx;
import com.android.systemui.qs.pipeline.data.repository.SuperPowerSaveRepository;
import com.android.systemui.qs.pipeline.data.repository.SuperPowerSaveRepositoryEmptyImpl;
import com.android.systemui.qs.tile.OplusTileServiceRequestControllerEx;
import com.android.systemui.qs.tile.QSTileHostHelperEx;
import com.android.systemui.qs.user.UserSwitcherControllerHelperEx;
import com.android.systemui.statusbar.policy.BrightnessMirrorControllerEx;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusQuickSettingsEx {
    private final Lazy accessPointControllerEx$delegate;
    private final Lazy brightnessControllerEx$delegate;
    private final Lazy brightnessMirrorControllerEx$delegate;
    private final Lazy oplusFlashLightControllerEx$delegate;
    private final Lazy oplusQSContainerEx$delegate;
    private final Lazy oplusQsBackUpEx$delegate;
    private final Lazy oplusQsColorManagerEx$delegate;
    private final Lazy personalityManagerEx$delegate;
    private final Lazy qsNetworkControllerEx$delegate;
    private final Lazy qsTileHostHelperEx$delegate;
    private final Lazy superPowerSaveRepository$delegate;
    private final Lazy tileLifecycleManagerEx$delegate;
    private final Lazy tileServiceRequestControllerEx$delegate;
    private final Lazy userSwitcherControllerHelperEx$delegate;

    public OplusQuickSettingsEx(Context context, ActivityStarter activityStarter) {
        final int i = 0;
        this.accessPointControllerEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.qs.OplusQuickSettingsEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return new OplusAccessPointControllerEx();
                    case 1:
                        return new UserSwitcherControllerHelperEx();
                    case 2:
                        return new OplusQSContainerEx();
                    case 3:
                        return new OplusQsColorManagerEx();
                    case 4:
                        return new BrightnessMirrorControllerEx();
                    case 5:
                        return new OplusQsBackUpEx();
                    case 6:
                        return new OplusTileServiceRequestControllerEx();
                    case 7:
                        return new OplusQSNetworkControllerEx();
                    case 8:
                        return new SuperPowerSaveRepositoryEmptyImpl();
                    case 9:
                        return new QSTileHostHelperEx();
                    default:
                        return new TileLifecycleManagerEx();
                }
            }
        });
        final int i2 = 8;
        this.superPowerSaveRepository$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.qs.OplusQuickSettingsEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return new OplusAccessPointControllerEx();
                    case 1:
                        return new UserSwitcherControllerHelperEx();
                    case 2:
                        return new OplusQSContainerEx();
                    case 3:
                        return new OplusQsColorManagerEx();
                    case 4:
                        return new BrightnessMirrorControllerEx();
                    case 5:
                        return new OplusQsBackUpEx();
                    case 6:
                        return new OplusTileServiceRequestControllerEx();
                    case 7:
                        return new OplusQSNetworkControllerEx();
                    case 8:
                        return new SuperPowerSaveRepositoryEmptyImpl();
                    case 9:
                        return new QSTileHostHelperEx();
                    default:
                        return new TileLifecycleManagerEx();
                }
            }
        });
        final int i3 = 9;
        this.qsTileHostHelperEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.qs.OplusQuickSettingsEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return new OplusAccessPointControllerEx();
                    case 1:
                        return new UserSwitcherControllerHelperEx();
                    case 2:
                        return new OplusQSContainerEx();
                    case 3:
                        return new OplusQsColorManagerEx();
                    case 4:
                        return new BrightnessMirrorControllerEx();
                    case 5:
                        return new OplusQsBackUpEx();
                    case 6:
                        return new OplusTileServiceRequestControllerEx();
                    case 7:
                        return new OplusQSNetworkControllerEx();
                    case 8:
                        return new SuperPowerSaveRepositoryEmptyImpl();
                    case 9:
                        return new QSTileHostHelperEx();
                    default:
                        return new TileLifecycleManagerEx();
                }
            }
        });
        final int i4 = 10;
        this.tileLifecycleManagerEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.qs.OplusQuickSettingsEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        return new OplusAccessPointControllerEx();
                    case 1:
                        return new UserSwitcherControllerHelperEx();
                    case 2:
                        return new OplusQSContainerEx();
                    case 3:
                        return new OplusQsColorManagerEx();
                    case 4:
                        return new BrightnessMirrorControllerEx();
                    case 5:
                        return new OplusQsBackUpEx();
                    case 6:
                        return new OplusTileServiceRequestControllerEx();
                    case 7:
                        return new OplusQSNetworkControllerEx();
                    case 8:
                        return new SuperPowerSaveRepositoryEmptyImpl();
                    case 9:
                        return new QSTileHostHelperEx();
                    default:
                        return new TileLifecycleManagerEx();
                }
            }
        });
        OplusQuickSettingsEx$$ExternalSyntheticLambda8 oplusQuickSettingsEx$$ExternalSyntheticLambda8 = new OplusQuickSettingsEx$$ExternalSyntheticLambda8(0);
        oplusQuickSettingsEx$$ExternalSyntheticLambda8.f$0 = context;
        VarHandle.storeStoreFence();
        this.brightnessControllerEx$delegate = LazyKt__LazyJVMKt.lazy(oplusQuickSettingsEx$$ExternalSyntheticLambda8);
        OplusQuickSettingsEx$$ExternalSyntheticLambda9 oplusQuickSettingsEx$$ExternalSyntheticLambda9 = new OplusQuickSettingsEx$$ExternalSyntheticLambda9();
        oplusQuickSettingsEx$$ExternalSyntheticLambda9.f$0 = context;
        oplusQuickSettingsEx$$ExternalSyntheticLambda9.f$1 = activityStarter;
        VarHandle.storeStoreFence();
        this.oplusFlashLightControllerEx$delegate = LazyKt__LazyJVMKt.lazy(oplusQuickSettingsEx$$ExternalSyntheticLambda9);
        final int i5 = 1;
        this.userSwitcherControllerHelperEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.qs.OplusQuickSettingsEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i5) {
                    case 0:
                        return new OplusAccessPointControllerEx();
                    case 1:
                        return new UserSwitcherControllerHelperEx();
                    case 2:
                        return new OplusQSContainerEx();
                    case 3:
                        return new OplusQsColorManagerEx();
                    case 4:
                        return new BrightnessMirrorControllerEx();
                    case 5:
                        return new OplusQsBackUpEx();
                    case 6:
                        return new OplusTileServiceRequestControllerEx();
                    case 7:
                        return new OplusQSNetworkControllerEx();
                    case 8:
                        return new SuperPowerSaveRepositoryEmptyImpl();
                    case 9:
                        return new QSTileHostHelperEx();
                    default:
                        return new TileLifecycleManagerEx();
                }
            }
        });
        OplusQuickSettingsEx$$ExternalSyntheticLambda8 oplusQuickSettingsEx$$ExternalSyntheticLambda82 = new OplusQuickSettingsEx$$ExternalSyntheticLambda8(1);
        oplusQuickSettingsEx$$ExternalSyntheticLambda82.f$0 = context;
        VarHandle.storeStoreFence();
        this.personalityManagerEx$delegate = LazyKt__LazyJVMKt.lazy(oplusQuickSettingsEx$$ExternalSyntheticLambda82);
        final int i6 = 2;
        this.oplusQSContainerEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.qs.OplusQuickSettingsEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i6) {
                    case 0:
                        return new OplusAccessPointControllerEx();
                    case 1:
                        return new UserSwitcherControllerHelperEx();
                    case 2:
                        return new OplusQSContainerEx();
                    case 3:
                        return new OplusQsColorManagerEx();
                    case 4:
                        return new BrightnessMirrorControllerEx();
                    case 5:
                        return new OplusQsBackUpEx();
                    case 6:
                        return new OplusTileServiceRequestControllerEx();
                    case 7:
                        return new OplusQSNetworkControllerEx();
                    case 8:
                        return new SuperPowerSaveRepositoryEmptyImpl();
                    case 9:
                        return new QSTileHostHelperEx();
                    default:
                        return new TileLifecycleManagerEx();
                }
            }
        });
        final int i7 = 3;
        this.oplusQsColorManagerEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.qs.OplusQuickSettingsEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i7) {
                    case 0:
                        return new OplusAccessPointControllerEx();
                    case 1:
                        return new UserSwitcherControllerHelperEx();
                    case 2:
                        return new OplusQSContainerEx();
                    case 3:
                        return new OplusQsColorManagerEx();
                    case 4:
                        return new BrightnessMirrorControllerEx();
                    case 5:
                        return new OplusQsBackUpEx();
                    case 6:
                        return new OplusTileServiceRequestControllerEx();
                    case 7:
                        return new OplusQSNetworkControllerEx();
                    case 8:
                        return new SuperPowerSaveRepositoryEmptyImpl();
                    case 9:
                        return new QSTileHostHelperEx();
                    default:
                        return new TileLifecycleManagerEx();
                }
            }
        });
        final int i8 = 4;
        this.brightnessMirrorControllerEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.qs.OplusQuickSettingsEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i8) {
                    case 0:
                        return new OplusAccessPointControllerEx();
                    case 1:
                        return new UserSwitcherControllerHelperEx();
                    case 2:
                        return new OplusQSContainerEx();
                    case 3:
                        return new OplusQsColorManagerEx();
                    case 4:
                        return new BrightnessMirrorControllerEx();
                    case 5:
                        return new OplusQsBackUpEx();
                    case 6:
                        return new OplusTileServiceRequestControllerEx();
                    case 7:
                        return new OplusQSNetworkControllerEx();
                    case 8:
                        return new SuperPowerSaveRepositoryEmptyImpl();
                    case 9:
                        return new QSTileHostHelperEx();
                    default:
                        return new TileLifecycleManagerEx();
                }
            }
        });
        final int i9 = 5;
        this.oplusQsBackUpEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.qs.OplusQuickSettingsEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i9) {
                    case 0:
                        return new OplusAccessPointControllerEx();
                    case 1:
                        return new UserSwitcherControllerHelperEx();
                    case 2:
                        return new OplusQSContainerEx();
                    case 3:
                        return new OplusQsColorManagerEx();
                    case 4:
                        return new BrightnessMirrorControllerEx();
                    case 5:
                        return new OplusQsBackUpEx();
                    case 6:
                        return new OplusTileServiceRequestControllerEx();
                    case 7:
                        return new OplusQSNetworkControllerEx();
                    case 8:
                        return new SuperPowerSaveRepositoryEmptyImpl();
                    case 9:
                        return new QSTileHostHelperEx();
                    default:
                        return new TileLifecycleManagerEx();
                }
            }
        });
        final int i10 = 6;
        this.tileServiceRequestControllerEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.qs.OplusQuickSettingsEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        return new OplusAccessPointControllerEx();
                    case 1:
                        return new UserSwitcherControllerHelperEx();
                    case 2:
                        return new OplusQSContainerEx();
                    case 3:
                        return new OplusQsColorManagerEx();
                    case 4:
                        return new BrightnessMirrorControllerEx();
                    case 5:
                        return new OplusQsBackUpEx();
                    case 6:
                        return new OplusTileServiceRequestControllerEx();
                    case 7:
                        return new OplusQSNetworkControllerEx();
                    case 8:
                        return new SuperPowerSaveRepositoryEmptyImpl();
                    case 9:
                        return new QSTileHostHelperEx();
                    default:
                        return new TileLifecycleManagerEx();
                }
            }
        });
        final int i11 = 7;
        this.qsNetworkControllerEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.qs.OplusQuickSettingsEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        return new OplusAccessPointControllerEx();
                    case 1:
                        return new UserSwitcherControllerHelperEx();
                    case 2:
                        return new OplusQSContainerEx();
                    case 3:
                        return new OplusQsColorManagerEx();
                    case 4:
                        return new BrightnessMirrorControllerEx();
                    case 5:
                        return new OplusQsBackUpEx();
                    case 6:
                        return new OplusTileServiceRequestControllerEx();
                    case 7:
                        return new OplusQSNetworkControllerEx();
                    case 8:
                        return new SuperPowerSaveRepositoryEmptyImpl();
                    case 9:
                        return new QSTileHostHelperEx();
                    default:
                        return new TileLifecycleManagerEx();
                }
            }
        });
    }

    @Deprecated
    public static /* synthetic */ void getSuperPowerSaveRepository$annotations() {
    }

    public OplusAccessPointControllerEx getAccessPointControllerEx() {
        return (OplusAccessPointControllerEx) this.accessPointControllerEx$delegate.getValue();
    }

    public OplusBrightnessControllerEx getBrightnessControllerEx() {
        return (OplusBrightnessControllerEx) this.brightnessControllerEx$delegate.getValue();
    }

    public BrightnessMirrorControllerEx getBrightnessMirrorControllerEx() {
        return (BrightnessMirrorControllerEx) this.brightnessMirrorControllerEx$delegate.getValue();
    }

    public OplusFlashLightControllerEx getOplusFlashLightControllerEx() {
        return (OplusFlashLightControllerEx) this.oplusFlashLightControllerEx$delegate.getValue();
    }

    public OplusQSContainerEx getOplusQSContainerEx() {
        return (OplusQSContainerEx) this.oplusQSContainerEx$delegate.getValue();
    }

    public OplusQsBackUpEx getOplusQsBackUpEx() {
        return (OplusQsBackUpEx) this.oplusQsBackUpEx$delegate.getValue();
    }

    public OplusQsColorManagerEx getOplusQsColorManagerEx() {
        return (OplusQsColorManagerEx) this.oplusQsColorManagerEx$delegate.getValue();
    }

    public PersonalityManagerEx getPersonalityManagerEx() {
        return (PersonalityManagerEx) this.personalityManagerEx$delegate.getValue();
    }

    public OplusQSNetworkControllerEx getQsNetworkControllerEx() {
        return (OplusQSNetworkControllerEx) this.qsNetworkControllerEx$delegate.getValue();
    }

    public QSHost getQsTileHost() {
        return null;
    }

    public QSTileHostHelperEx getQsTileHostHelperEx() {
        return (QSTileHostHelperEx) this.qsTileHostHelperEx$delegate.getValue();
    }

    public Flow getSeparateNtfAndQSFlow() {
        return FlowKt.flowOf(Boolean.FALSE);
    }

    public SuperPowerSaveRepository getSuperPowerSaveRepository() {
        return (SuperPowerSaveRepository) this.superPowerSaveRepository$delegate.getValue();
    }

    public TileLifecycleManagerEx getTileLifecycleManagerEx() {
        return (TileLifecycleManagerEx) this.tileLifecycleManagerEx$delegate.getValue();
    }

    public OplusTileServiceRequestControllerEx getTileServiceRequestControllerEx() {
        return (OplusTileServiceRequestControllerEx) this.tileServiceRequestControllerEx$delegate.getValue();
    }

    public UserSwitcherControllerHelperEx getUserSwitcherControllerHelperEx() {
        return (UserSwitcherControllerHelperEx) this.userSwitcherControllerHelperEx$delegate.getValue();
    }

    public boolean isCustomTileCnTips(String str) {
        return false;
    }

    public boolean isDeviceInteractive() {
        return false;
    }

    public boolean isSeparateMode() {
        return false;
    }

    public boolean isSeparateQSFullCollapse() {
        return false;
    }

    public boolean shouldReloadFragments(FragmentController fragmentController, Configuration configuration, InterestingConfigChanges interestingConfigChanges, Context context) {
        return interestingConfigChanges.applyNewConfig(context.getResources());
    }

    public boolean shouldReloadImmediately() {
        return false;
    }

    public void updateConfigs() {
    }
}
