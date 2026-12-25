package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.graphics.Rect;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.InsetsFlags;
import android.view.ViewDebug;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.internal.colorextraction.ColorExtractor;
import com.android.internal.view.AppearanceRegion;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.navigationbar.NavigationBarController;
import com.android.systemui.navigationbar.NavigationBarControllerImpl;
import com.android.systemui.navigationbar.NavigationBarDependencyEx;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.navigationbar.UtilsStaticToolsEx;
import com.android.systemui.navigationbar.views.NavigationBar;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.shared.system.QuickStepContract;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository;
import com.android.systemui.statusbar.layout.BoundsPair;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.util.OpUtils;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LightBarControllerImpl implements BatteryController.BatteryStateChangeCallback, LightBarController, NavigationModeController.ModeChangedListener {
    public int mAppearance;
    public final BatteryController mBatteryController;
    public final BiometricUnlockController mBiometricUnlockController;
    public boolean mBouncerVisible;
    public final Context mContext;
    public final CoroutineScope mCoroutineScope;
    public boolean mDirectReplying;
    public final DumpManager mDumpManager;
    public final String mDumpableName;
    public boolean mForceDarkForScrim;
    public boolean mForceLightForScrim;
    public boolean mGlobalActionsVisible;
    public boolean mHasLightNavigationBar;
    public boolean mIsCustomizingForBackNav;
    public boolean mLastWatched;
    public final CoroutineContext mMainContext;
    public final Lazy mNavBarControllerLazy;
    public final NavigationModeController mNavModeController;
    public boolean mNavbarColorManagedByIme;
    public LightBarTransitionsController mNavigationBarController;
    public int mNavigationBarMode;
    public boolean mNavigationLight;
    public int mNavigationMode;
    public boolean mQsCustomizing;
    public boolean mQsExpanded;
    public final SysuiDarkIconDispatcher mStatusBarIconController;
    public int mStatusBarMode;
    public final StatusBarModePerDisplayRepository mStatusBarModeRepository;
    public UtilsStaticToolsEx mUtilsStaticToolsEx;
    public AppearanceRegion[] mAppearanceRegions = new AppearanceRegion[0];
    public BoundsPair mStatusBarBounds = new BoundsPair(new Rect(), new Rect());
    public StringBuilder mLogStringBuilder = null;
    public boolean mDisableStatusBarAppearanceAnimate = false;
    public String mDisableTag = "";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        LightBarControllerImpl create(int i, CoroutineScope coroutineScope, DarkIconDispatcher darkIconDispatcher, StatusBarModePerDisplayRepository statusBarModePerDisplayRepository);
    }

    public LightBarControllerImpl(int i, CoroutineScope coroutineScope, DarkIconDispatcher darkIconDispatcher, BatteryController batteryController, NavigationModeController navigationModeController, StatusBarModePerDisplayRepository statusBarModePerDisplayRepository, DumpManager dumpManager, CoroutineContext coroutineContext, Context context, Lazy lazy, BiometricUnlockController biometricUnlockController) {
        this.mContext = context;
        this.mNavBarControllerLazy = lazy;
        this.mCoroutineScope = coroutineScope;
        this.mStatusBarIconController = (SysuiDarkIconDispatcher) darkIconDispatcher;
        this.mBatteryController = batteryController;
        this.mNavModeController = navigationModeController;
        this.mDumpManager = dumpManager;
        this.mStatusBarModeRepository = statusBarModePerDisplayRepository;
        this.mMainContext = coroutineContext;
        this.mBiometricUnlockController = biometricUnlockController;
        this.mDumpableName = FileProvider$$ExternalSyntheticOutline0.m("LightBarControllerImpl", i != 0 ? String.valueOf(i) : "");
    }

    private StringBuilder getLogStringBuilder() {
        if (this.mLogStringBuilder == null) {
            this.mLogStringBuilder = new StringBuilder();
        }
        this.mLogStringBuilder.setLength(0);
        return this.mLogStringBuilder;
    }

    private UtilsStaticToolsEx getUtilsStaticToolsEx() {
        if (this.mUtilsStaticToolsEx == null) {
            this.mUtilsStaticToolsEx = ((NavigationBarDependencyEx) DependencyEx.sDependency.getDependency(NavigationBarDependencyEx.class)).getUtilsStaticToolsExImpl();
        }
        return this.mUtilsStaticToolsEx;
    }

    public static boolean isLight(int i, int i2, int i3) {
        return (i2 == 0 || i2 == 6) && ((i & i3) != 0);
    }

    public static boolean isOpaqueNavigationBarMode(int i) {
        return i == 4 || i == 7 || i == 9;
    }

    public final boolean animateChange() {
        int mode = this.mBiometricUnlockController.getMode();
        return (mode == 2 || mode == 1) ? false : true;
    }

    @Override // com.android.systemui.statusbar.phone.LightBarController
    public final void customizeStatusBarAppearance(AppearanceRegion appearanceRegion) {
        int i = 0;
        if (appearanceRegion == null) {
            this.mIsCustomizingForBackNav = false;
            updateStatus(this.mAppearanceRegions);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(appearanceRegion);
        while (true) {
            AppearanceRegion[] appearanceRegionArr = this.mAppearanceRegions;
            if (i >= appearanceRegionArr.length) {
                updateStatus((AppearanceRegion[]) arrayList.toArray(new AppearanceRegion[arrayList.size()]));
                this.mIsCustomizingForBackNav = true;
                return;
            } else {
                AppearanceRegion appearanceRegion2 = appearanceRegionArr[i];
                if (!appearanceRegion.getBounds().contains(appearanceRegion2.getBounds())) {
                    arrayList.add(appearanceRegion2);
                }
                i++;
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("LightBarController: ");
        printWriter.print(" mAppearance=");
        printWriter.println(ViewDebug.flagsToString(InsetsFlags.class, "appearance", this.mAppearance));
        int length = this.mAppearanceRegions.length;
        for (int i = 0; i < length; i++) {
            boolean zIsLight = isLight(this.mAppearanceRegions[i].getAppearance(), this.mStatusBarMode, 8);
            printWriter.print(" stack #");
            printWriter.print(i);
            printWriter.print(IssueRecordingState.TAG_TITLE_DELIMITER);
            printWriter.print(this.mAppearanceRegions[i].toString());
            printWriter.print(" isLight=");
            printWriter.println(zIsLight);
        }
        printWriter.print(" mNavigationLight=");
        printWriter.println(this.mNavigationLight);
        printWriter.print(" mHasLightNavigationBar=");
        printWriter.println(this.mHasLightNavigationBar);
        printWriter.println();
        printWriter.print(" mStatusBarMode=");
        printWriter.print(this.mStatusBarMode);
        printWriter.print(" mNavigationBarMode=");
        printWriter.println(this.mNavigationBarMode);
        printWriter.println();
        printWriter.print(" mForceDarkForScrim=");
        printWriter.println(this.mForceDarkForScrim);
        printWriter.print(" mForceLightForScrim=");
        printWriter.println(this.mForceLightForScrim);
        printWriter.println();
        printWriter.print(" mQsCustomizing=");
        printWriter.println(this.mQsCustomizing);
        printWriter.print(" mQsExpanded=");
        printWriter.println(this.mQsExpanded);
        printWriter.print(" mBouncerVisible=");
        printWriter.println(this.mBouncerVisible);
        printWriter.print(" mGlobalActionsVisible=");
        printWriter.println(this.mGlobalActionsVisible);
        printWriter.print(" mDirectReplying=");
        printWriter.println(this.mDirectReplying);
        printWriter.print(" mNavbarColorManagedByIme=");
        printWriter.println(this.mNavbarColorManagedByIme);
        printWriter.println();
        printWriter.println(" Recent Calculation Logs:");
        printWriter.print("   ");
        printWriter.println((String) null);
        printWriter.print("   ");
        printWriter.println((String) null);
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder(" mDisableStatusBarAppearanceAnimate:"), this.mDisableStatusBarAppearanceAnimate, printWriter, " mDisableTag:");
        sbM.append(this.mDisableTag);
        printWriter.println(sbM.toString());
        printWriter.println();
        LightBarTransitionsController transitionsController = this.mStatusBarIconController.getTransitionsController();
        if (transitionsController != null) {
            printWriter.println(" StatusBarTransitionsController:");
            transitionsController.dump(printWriter, strArr);
            printWriter.println();
        }
        if (this.mNavigationBarController != null) {
            printWriter.println(" NavigationBarTransitionsController:");
            this.mNavigationBarController.dump(printWriter, strArr);
            printWriter.println();
        }
    }

    public final void onNavigationBarAppearanceChanged(int i, int i2, boolean z, boolean z2) {
        if (((this.mAppearance ^ i) & 16) != 0 || z) {
            boolean z3 = this.mNavigationLight;
            boolean zIsLight = isLight(i, i2, 16);
            this.mHasLightNavigationBar = zIsLight;
            boolean z4 = false;
            boolean z5 = this.mDirectReplying && this.mNavbarColorManagedByIme;
            boolean z6 = this.mForceDarkForScrim && !z5;
            boolean z7 = this.mForceLightForScrim && !z5;
            boolean z8 = ((this.mQsCustomizing || this.mQsExpanded) && !this.mBouncerVisible) || this.mGlobalActionsVisible;
            if (((zIsLight && !z6) || z7) && !z8) {
                z4 = true;
            }
            this.mNavigationLight = z4;
            if (!isOpaqueNavigationBarMode(i2) && this.mNavigationLight != z3 && (OpUtils.sIsClosedSuperFirewall || getUtilsStaticToolsEx().isNavColorReversalEnable())) {
                updateNavigation();
            }
        }
        if (isOpaqueNavigationBarMode(i2) && getUtilsStaticToolsEx().isVirtualKeyMode()) {
            this.mNavigationLight = !OplusDarkModeUtil.isNightMode(this.mContext);
            updateNavigation();
        }
        this.mAppearance = i;
        this.mNavigationBarMode = i2;
        this.mNavbarColorManagedByIme = z2;
    }

    @Override // com.android.systemui.navigationbar.NavigationModeController.ModeChangedListener
    public final void onNavigationModeChanged(int i) {
        this.mNavigationMode = i;
        updateNavigation();
    }

    @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
    public final void onPowerSaveChanged(boolean z) {
        reevaluate();
    }

    public final void onStatusBarAppearanceChanged(AppearanceRegion[] appearanceRegionArr, boolean z, boolean z2, boolean z3) {
        int length = appearanceRegionArr.length;
        boolean z4 = this.mAppearanceRegions.length != length;
        for (int i = 0; i < length && !z4; i++) {
            z4 |= !appearanceRegionArr[i].equals(this.mAppearanceRegions[i]);
        }
        if (z4 || z || z2 || this.mIsCustomizingForBackNav) {
            this.mAppearanceRegions = appearanceRegionArr;
            updateStatus(appearanceRegionArr);
            this.mIsCustomizingForBackNav = false;
        }
        this.mNavbarColorManagedByIme = z3;
    }

    public final void reevaluate() {
        if (this.mContext.getDisplayId() == 0) {
            onStatusBarAppearanceChanged(this.mAppearanceRegions, true, true, this.mNavbarColorManagedByIme);
        }
        onNavigationBarAppearanceChanged(this.mAppearance, this.mNavigationBarMode, true, this.mNavbarColorManagedByIme);
    }

    public final void refreshNavBarIcons(int i) {
        NavigationBar navigationBar = ((NavigationBarControllerImpl) ((NavigationBarController) this.mNavBarControllerLazy.get())).getNavigationBar(this.mContext.getDisplayId());
        boolean z = (i & 32768) != 0;
        if (z == this.mLastWatched || navigationBar == null) {
            return;
        }
        this.mLastWatched = z;
        if (getUtilsStaticToolsEx().canSamplingRegionMode(this.mNavigationBarMode)) {
            navigationBar.setNavigationBarLumaSamplingEnabled(!z);
        }
        if (!z || isOpaqueNavigationBarMode(this.mNavigationBarMode)) {
            return;
        }
        updateNavigation();
    }

    @Override // com.android.systemui.statusbar.phone.LightBarController
    public void setDirectReplying(boolean z) {
        if (this.mDirectReplying == z) {
            return;
        }
        this.mDirectReplying = z;
        reevaluate();
    }

    @Override // com.android.systemui.statusbar.phone.LightBarController
    public void setGlobalActionsVisible(boolean z) {
        if (this.mGlobalActionsVisible == z) {
            return;
        }
        this.mGlobalActionsVisible = z;
        reevaluate();
    }

    @Override // com.android.systemui.statusbar.phone.LightBarController
    public void setNavigationBar(LightBarTransitionsController lightBarTransitionsController) {
        this.mNavigationBarController = lightBarTransitionsController;
        updateNavigation();
    }

    @Override // com.android.systemui.statusbar.phone.LightBarController
    public void setQsCustomizing(boolean z) {
        if (this.mQsCustomizing == z) {
            return;
        }
        this.mQsCustomizing = z;
        reevaluate();
    }

    @Override // com.android.systemui.statusbar.phone.LightBarController
    public void setQsExpanded(boolean z) {
        if (this.mQsExpanded == z) {
            return;
        }
        this.mQsExpanded = z;
        reevaluate();
    }

    @Override // com.android.systemui.statusbar.phone.LightBarController
    public final void setScrimState(ScrimState scrimState, float f, ColorExtractor.GradientColors gradientColors) {
        boolean z = this.mBouncerVisible;
        boolean z2 = this.mForceDarkForScrim;
        boolean z3 = this.mForceLightForScrim;
        boolean z4 = scrimState == ScrimState.BOUNCER || scrimState == ScrimState.BOUNCER_SCRIMMED;
        this.mBouncerVisible = z4;
        boolean z5 = z4 || f >= 0.1f;
        boolean zSupportsDarkText = gradientColors.supportsDarkText();
        boolean z6 = z5 && !zSupportsDarkText;
        this.mForceDarkForScrim = z6;
        boolean z7 = z5 && zSupportsDarkText;
        this.mForceLightForScrim = z7;
        if (this.mBouncerVisible != z) {
            reevaluate();
            return;
        }
        if (this.mHasLightNavigationBar) {
            if (z6 != z2) {
                reevaluate();
            }
        } else if (z7 != z3) {
            reevaluate();
        }
    }

    @Override // com.android.systemui.statusbar.phone.LightBarController
    public final void setStatusBarAnimateChangeDisabled(boolean z, String str) {
        this.mDisableStatusBarAppearanceAnimate = z;
        this.mDisableTag = str;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.mDumpManager.registerCriticalDumpable(this.mDumpableName, this);
        ((BatteryControllerImpl) this.mBatteryController).addCallback(this);
        this.mNavigationMode = this.mNavModeController.addListener(this);
        StateFlow statusBarAppearance = this.mStatusBarModeRepository.getStatusBarAppearance();
        LightBarControllerImpl$$ExternalSyntheticLambda0 lightBarControllerImpl$$ExternalSyntheticLambda0 = new LightBarControllerImpl$$ExternalSyntheticLambda0();
        lightBarControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(this.mCoroutineScope, this.mMainContext, statusBarAppearance, lightBarControllerImpl$$ExternalSyntheticLambda0);
    }

    public final void updateNavigation() {
        LightBarTransitionsController lightBarTransitionsController = this.mNavigationBarController;
        if (lightBarTransitionsController != null) {
            if (!QuickStepContract.isGesturalMode(this.mNavigationMode) || lightBarTransitionsController.mNavigationButtonsForcedVisible || getUtilsStaticToolsEx().isNavColorReversalEnable()) {
                this.mNavigationBarController.setIconsDark(this.mNavigationLight, animateChange());
            }
        }
    }

    public final void updateStatus(AppearanceRegion[] appearanceRegionArr) {
        int length = appearanceRegionArr.length;
        ArrayList<Rect> arrayList = new ArrayList<>();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            AppearanceRegion appearanceRegion = appearanceRegionArr[i];
            if (appearanceRegion == null) {
                ExifInterface$$ExternalSyntheticOutline1.m(i, "AppearanceRegion object is empty: ", "LightBarController");
            } else if (isLight(appearanceRegion.getAppearance(), this.mStatusBarMode, 8)) {
                arrayList.add(appearanceRegion.getBounds());
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        SysuiDarkIconDispatcher sysuiDarkIconDispatcher = this.mStatusBarIconController;
        if (zIsEmpty) {
            sysuiDarkIconDispatcher.setIconsDarkArea(null);
            sysuiDarkIconDispatcher.getTransitionsController().setIconsDark(false, animateChange() && !this.mDisableStatusBarAppearanceAnimate);
            return;
        }
        if (arrayList.size() == length) {
            sysuiDarkIconDispatcher.setIconsDarkArea(null);
            LightBarTransitionsController transitionsController = sysuiDarkIconDispatcher.getTransitionsController();
            if (animateChange() && !this.mDisableStatusBarAppearanceAnimate) {
                z = true;
            }
            transitionsController.setIconsDark(true, z);
            return;
        }
        sysuiDarkIconDispatcher.setIconsDarkArea(arrayList);
        LightBarTransitionsController transitionsController2 = sysuiDarkIconDispatcher.getTransitionsController();
        if (animateChange() && !this.mDisableStatusBarAppearanceAnimate) {
            z = true;
        }
        transitionsController2.setIconsDark(true, z);
    }
}
