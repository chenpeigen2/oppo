package com.oplus.systemui.keyguard.anim;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.WallpaperInfo;
import android.app.WallpaperManager;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import android.util.MathUtils;
import android.view.IWindowSession;
import android.view.OplusWindowManager;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManagerGlobal;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.OplusKeyguardViewMediatorEx;
import com.android.systemui.keyguard.anim.IOplusWallpaperAnimController;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.shared.model.ClockSize;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.app.OplusWindowInfo;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.keyguard.anim.OplusKgdAnimParams;
import com.oplus.systemui.keyguard.anim.transition.WallpaperAnimController;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$oplusLockscreenWallpaperScaleListener$2$1;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel;
import com.oplus.systemui.keyguard.wallpaper.OplusLockScreenWallpaperController;
import com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager;
import com.oplus.systemui.keyguard.watcher.WallpaperChangeWatcher;
import com.oplus.systemui.statusbar.observer.LauncherAnimSpeedObserver;
import com.oplus.uifirst.OplusUIFirstManager;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.olivelink.Spring;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusWallpaperAnimControllerImpl implements IOplusWallpaperAnimController {
    private static final String ACTION_COMMAND_REMOTE_WALLPAPER = "oplus.wallpaper.animation";
    private static final String ANIMATION_ACTION = "action";
    private static final String ANIMATION_ACTION_MOVE_ANIMATION = "move_animation";
    private static final String ANIMATION_ACTION_PLAY_ANIMATION = "play_animation";
    private static final String ANIMATION_TYPE = "animation_type";
    public static final String COLORFULENGINE_PKG_NAME = "com.heytap.colorfulengine";
    private static final String DURATION = "duration";
    private static final String INTERPOLATOR_TYPE = "interpolator_type";
    public static final String KEY_LOCKSCREEN_WALLPAPER_SCALE_SETTING_ENABLE = "keyguard_wallpaper_scale_state";
    public static final String LIVEPICKER_PKG_NAME = "com.android.wallpaper.livepicker";
    private static final String NO_START_SCALE = "noStartScale";
    public static final String OPLUS_PKG_NAME_PREFIX = "com.oplus.";
    private static final String SCALE_FROM_X = "scale_from_x";
    private static final String SCALE_FROM_Y = "scale_from_y";
    private static final String SCALE_TO_X = "scale_to_x";
    private static final String SCALE_TO_Y = "scale_to_y";
    private static final String SPRING_CUTRATIO = "spring_cutRatio";
    private static final String SPRING_DAMPINGRATTIO = "spring_dampingRatio";
    private static final String SPRING_INTERPOLATOR = "spring_interpolator";
    private static final String SPRING_STIFFNESS = "spring_stiffness";
    private static final String SPRING_VELOCITY = "spring_velocity";
    private static final String TAG = "OplusWallpaperAnimControllerImpl";
    private static final String TARGET_ZOOM = "targetZoom";
    public static final String THIRD_COLORFULENGINE_ONESHOT = "com.heytap.colorfulengine.wallpaper.services.OneshotWallpaperService";
    public static final String THIRD_COLORFULENGINE_ONESHOT_2 = "com.heytap.colorfulengine.wallpaper.services.OneshotWallpaperService2";
    public static final String THIRD_LIVE_WALLPAPER_COMPONENT_NAME = "com.heytap.colorfulengine.wallpaper.CwpService";
    public static final String THIRD_LIVE_WALLPAPER_COMPONENT_NAME_2 = "com.heytap.colorfulengine.wallpaper.CwpService2";
    private static final String TYPE_SCALE_ANIMATION = "scale";
    private static Method getWallpaperWindowInfoMethod;
    private static volatile Field oplusWindowMframeField;
    public static volatile boolean oplusWindowMframeFieldResolved;
    private MutableStateFlow _lockScreenWallpaperWindowInfoFlow;
    public volatile boolean checkWallpaperVisibleAfterConfigChanged;
    private final Lazy configChangeListener$delegate;
    private final dagger.Lazy configurationController;
    private final dagger.Lazy context;
    private SmoothTransitionController.SmoothTransitionUiState curUiState;
    private volatile WallpaperAnimController curWallpaperAnimController;
    public int curWallpaperType;
    private final Lazy desktopWallpaperAnimController$delegate;
    private final OplusWallpaperAnimControllerImpl$deviceProvisionedListener$1 deviceProvisionedListener;
    public volatile boolean foldStateChange;
    private final Lazy foldStateListener$delegate;
    public volatile boolean hasInitScaleSetting;
    public boolean isCurLockscreenWppScaleSettingEnable;
    public boolean isLiveWallpaperShowForDesktop;
    public boolean isLiveWallpaperShownForLockscreen;
    public boolean isProcessStartWhenReboot;
    private final Lazy isScreenAnimDisable$delegate;
    public boolean isSingleLayerStaticWallpaperShowForLockScreen;
    private final Lazy isWallpaperAnimFeatureEnable$delegate;
    public volatile boolean isWallpaperUserSwitching;
    private final dagger.Lazy keyguardClockViewModel;
    private final dagger.Lazy keyguardUpdateMonitor;
    private final Lazy keyguardUpdateMonitorListener$delegate;
    private final dagger.Lazy keyguardViewMediator;
    private final Lazy kgdIoScope$delegate;
    private final dagger.Lazy kgdStateControl;
    private SmoothTransitionController.SmoothTransitionUiState lastUiState;
    private Pair<Long, Integer> lastUnlockWallpaperAnimTime;
    public float lockScreenShownWallpaperAlpha;
    private final Lazy lockScreenWallpaperAnimController$delegate;
    private final StateFlow lockScreenWallpaperWindowInfoFlow;
    private final DeviceProvisionedController mDeviceProvisionedController;
    public volatile boolean needResendScreenOnEvent;
    private final dagger.Lazy notificationShadeWindowControllerImpl;
    private final dagger.Lazy nswc;
    private final dagger.Lazy oneShotAnimController;
    private final dagger.Lazy oplusKeyguardViewMediatorEx;
    private final dagger.Lazy oplusLockScreenWallpaperController;
    private final Lazy oplusWindowManager$delegate;
    private NotificationPanelViewController panelViewCtl;
    private final Lazy reScaleAndMainSyncFeature$delegate;
    private final Object screenOnEventLock;
    private final Lazy smoothTransitionCallback$delegate;
    private final Lazy wallpaperAnimScope$delegate;
    private final Lazy wallpaperManager$delegate;
    private final Lazy wallpaperSystemChangeListener$delegate;
    public static final Companion Companion = new Companion();
    private static final Matrix matrix = new Matrix();
    private static final float[] tmpFloat = new float[9];
    private static final Lazy sendWallpaperCommandMethodId$delegate = LazyKt__LazyJVMKt.lazy(new OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda0(0));
    public boolean wallpaperVisiable = true;
    public boolean refreshOnWallpaperVisiable = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class CheckStates {
            public boolean isLiveWallpaper;
            public boolean isSystemLiveWallpaper;
            public boolean isThirdPartyOneshot;

            public CheckStates(boolean z, boolean z2, boolean z3) {
                this.isLiveWallpaper = z;
                this.isSystemLiveWallpaper = z2;
                this.isThirdPartyOneshot = z3;
            }

            public final CheckStates copy(boolean z, boolean z2, boolean z3) {
                return new CheckStates(z, z2, z3);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof CheckStates)) {
                    return false;
                }
                CheckStates checkStates = (CheckStates) obj;
                return this.isLiveWallpaper == checkStates.isLiveWallpaper && this.isSystemLiveWallpaper == checkStates.isSystemLiveWallpaper && this.isThirdPartyOneshot == checkStates.isThirdPartyOneshot;
            }

            public final int hashCode() {
                return Boolean.hashCode(this.isThirdPartyOneshot) + ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isLiveWallpaper) * 31, 31, this.isSystemLiveWallpaper);
            }

            public final void setLiveWallpaper(boolean z) {
                this.isLiveWallpaper = z;
            }

            public final void setSystemLiveWallpaper(boolean z) {
                this.isSystemLiveWallpaper = z;
            }

            public final void setThirdPartyOneshot(boolean z) {
                this.isThirdPartyOneshot = z;
            }

            public String toString() {
                boolean z = this.isLiveWallpaper;
                boolean z2 = this.isSystemLiveWallpaper;
                return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", TextFieldImplKt$$ExternalSyntheticOutline0.m("CheckStates(isLiveWallpaper=", ", isSystemLiveWallpaper=", ", isThirdPartyOneshot=", z, z2), this.isThirdPartyOneshot);
            }
        }

        public static final Bundle access$createRemoteWallpaperSetScaleBundle(Companion companion, float f) {
            companion.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("animation_type", "scale");
            bundle.putString("action", OplusWallpaperAnimControllerImpl.ANIMATION_ACTION_MOVE_ANIMATION);
            bundle.putFloat(OplusWallpaperAnimControllerImpl.SCALE_FROM_X, f);
            bundle.putFloat(OplusWallpaperAnimControllerImpl.SCALE_TO_X, f);
            OplusWallpaperAnimControllerImpl.Companion.getClass();
            bundle.putFloat(OplusWallpaperAnimControllerImpl.TARGET_ZOOM, convertZoomOutByScale(f));
            return bundle;
        }

        public static final void access$sendRemoteWallpaperCommand(Companion companion, Context context, IBinder iBinder, Bundle bundle, String str) {
            companion.getClass();
            try {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusWallpaperAnimControllerImpl-->".concat("sendWallpaperCommand reason=" + str + " token=" + iBinder + " bundle=" + bundle));
                }
                try {
                    OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 1);
                    WallpaperManager.getInstance(context).sendWallpaperCommand(iBinder, OplusWallpaperAnimControllerImpl.ACTION_COMMAND_REMOTE_WALLPAPER, 0, 0, 0, bundle);
                } finally {
                    OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 0);
                }
            } catch (Throwable th) {
                OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("sendWallpaperCommand e=", th.getMessage(), OplusWallpaperAnimControllerImpl.TAG);
            }
        }

        public static float convertZoomOutByScale(float f) {
            return MathUtils.constrain(MathUtils.lerp(0, 1, (1.1f - f) * 10.0f), 0.0f, 1.0f);
        }

        public static Bundle createRemoteWallpaperZoomAnimBundle(Context context, int i, float f, float f2) {
            Bundle bundle = new Bundle();
            OplusWallpaperAnimControllerImpl.Companion.getClass();
            OplusKgdAnimParams.SpringData wallpaperSpringData = getWallpaperSpringData(0, context);
            bundle.putString("animation_type", "scale");
            bundle.putString("action", OplusWallpaperAnimControllerImpl.ANIMATION_ACTION_PLAY_ANIMATION);
            bundle.putString(OplusWallpaperAnimControllerImpl.INTERPOLATOR_TYPE, OplusWallpaperAnimControllerImpl.SPRING_INTERPOLATOR);
            bundle.putDouble(OplusWallpaperAnimControllerImpl.SPRING_STIFFNESS, wallpaperSpringData.getStiffness());
            bundle.putDouble(OplusWallpaperAnimControllerImpl.SPRING_DAMPINGRATTIO, wallpaperSpringData.getDampingRatio());
            if (f == 0.0f) {
                bundle.putBoolean(OplusWallpaperAnimControllerImpl.NO_START_SCALE, true);
            } else {
                bundle.putFloat(OplusWallpaperAnimControllerImpl.SCALE_FROM_X, f);
                bundle.putFloat(OplusWallpaperAnimControllerImpl.SCALE_FROM_Y, f);
            }
            bundle.putFloat(OplusWallpaperAnimControllerImpl.SCALE_TO_X, f2);
            bundle.putFloat(OplusWallpaperAnimControllerImpl.SCALE_TO_Y, f2);
            bundle.putFloat(OplusWallpaperAnimControllerImpl.TARGET_ZOOM, convertZoomOutByScale(f2));
            bundle.putInt(OplusWallpaperAnimControllerImpl.DURATION, i);
            return bundle;
        }

        private final int getSendWallpaperCommandMethodId() {
            return ((Number) OplusWallpaperAnimControllerImpl.sendWallpaperCommandMethodId$delegate.getValue()).intValue();
        }

        public static OplusKgdAnimParams.SpringData getWallpaperSpringData(int i, Context context) {
            if (!SmoothTransitionController.Companion.isPanoramicAodEnable(context)) {
                return new OplusKgdAnimParams.SpringData(100.0f, 1.0f);
            }
            Spring panoramic_wallpaper_scale_ospring_data_screen_off = i == 2 ? OplusKgdAnimParams.PanelPanoramic.INSTANCE.getPANORAMIC_WALLPAPER_SCALE_OSPRING_DATA_SCREEN_OFF() : OplusKgdAnimParams.PanelPanoramic.INSTANCE.getPANORAMIC_WALLPAPER_SCALE_OSPRING_DATA_SCREEN_ON();
            return new OplusKgdAnimParams.SpringData(panoramic_wallpaper_scale_ospring_data_screen_off.stiffness(), panoramic_wallpaper_scale_ospring_data_screen_off.dampingRatio());
        }

        public static void setRemoteWindowMatrix(SurfaceControl surfaceControl, Matrix matrix) {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            try {
                transaction.setMatrix(surfaceControl, matrix, OplusWallpaperAnimControllerImpl.tmpFloat);
                transaction.apply();
                CloseableKt.closeFinally(transaction, null);
            } finally {
            }
        }

        public static /* synthetic */ void setRemoteWindowScale$default(Companion companion, OplusWindowInfo oplusWindowInfo, float f, float f2, CoroutineScope coroutineScope, OplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$$ExternalSyntheticLambda0 oplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$$ExternalSyntheticLambda0, View view, String str, int i) {
            String str2;
            View view2;
            boolean z = (i & 16) == 0;
            if ((i & 32) != 0) {
                oplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$$ExternalSyntheticLambda0 = null;
            }
            if ((i & 64) != 0) {
                str2 = str;
                view2 = null;
            } else {
                str2 = str;
                view2 = view;
            }
            companion.setRemoteWindowScale(oplusWindowInfo, f, f2, coroutineScope, z, oplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$$ExternalSyntheticLambda0, view2, str2);
        }

        public final OplusWindowInfo getLockScreenWallpaperWindowInfo(OplusWindowManager oplusWindowManager) {
            List<OplusWindowInfo> wallpaperWindowInfoList = getWallpaperWindowInfoList(oplusWindowManager);
            OplusWindowInfo oplusWindowInfo = (wallpaperWindowInfoList == null || wallpaperWindowInfoList.size() != 2) ? null : (OplusWindowInfo) CollectionsKt___CollectionsKt.firstOrNull((List) wallpaperWindowInfoList);
            if (oplusWindowInfo == null) {
                KgdLogUtil.w(OplusWallpaperAnimControllerImpl.TAG, "getLockScreenWallpaperWindowInfo size: " + (wallpaperWindowInfoList != null ? Integer.valueOf(wallpaperWindowInfoList.size()) : null));
            }
            return oplusWindowInfo;
        }

        public final List<OplusWindowInfo> getWallpaperWindowInfoList(OplusWindowManager oplusWindowManager) {
            try {
                if (OplusWallpaperAnimControllerImpl.getWallpaperWindowInfoMethod == null) {
                    Class[] clsArr = new Class[0];
                    OplusWallpaperAnimControllerImpl.getWallpaperWindowInfoMethod = oplusWindowManager.getClass().getDeclaredMethod("getWallpaperWindowInfo", null);
                }
                Method method = OplusWallpaperAnimControllerImpl.getWallpaperWindowInfoMethod;
                return (List) (method != null ? method.invoke(oplusWindowManager, null) : null);
            } catch (Throwable th) {
                OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("getWpWindowIfo error: ", th.getMessage(), OplusWallpaperAnimControllerImpl.TAG);
                return null;
            }
        }

        public final CheckStates isLiveWallpaperShowForDesktopV2(WallpaperManager wallpaperManager, int i) {
            WallpaperInfo wallpaperInfo = wallpaperManager.getWallpaperInfo(1, i);
            if (wallpaperInfo == null) {
                return new CheckStates(false, false, false);
            }
            boolean zIsUsingThirdPartyOneshotService = isUsingThirdPartyOneshotService(wallpaperInfo);
            return (Intrinsics.areEqual(wallpaperInfo.getPackageName(), OplusWallpaperAnimControllerImpl.LIVEPICKER_PKG_NAME) || isWorkShopSystemLiveWallpaper(wallpaperInfo)) ? new CheckStates(true, true, zIsUsingThirdPartyOneshotService) : new CheckStates(true, false, zIsUsingThirdPartyOneshotService);
        }

        public final CheckStates isLiveWallpaperShowForLockScreen(Context context) {
            WallpaperManager wallpaperManager = WallpaperManager.getInstance(context);
            int currentUser = KeyguardUpdateMonitor.getCurrentUser();
            wallpaperManager.getClass();
            if (wallpaperManager.getWallpaperIdForUser(2, currentUser) == -1) {
                return isLiveWallpaperShowForDesktopV2(wallpaperManager, currentUser);
            }
            WallpaperInfo wallpaperInfo = wallpaperManager.getWallpaperInfo(2, currentUser);
            if (wallpaperInfo == null) {
                return new CheckStates(false, false, false);
            }
            boolean zIsUsingThirdPartyOneshotService = isUsingThirdPartyOneshotService(wallpaperInfo);
            return (Intrinsics.areEqual(wallpaperInfo.getPackageName(), OplusWallpaperAnimControllerImpl.LIVEPICKER_PKG_NAME) || isWorkShopSystemLiveWallpaper(wallpaperInfo)) ? new CheckStates(true, true, zIsUsingThirdPartyOneshotService) : new CheckStates(true, false, zIsUsingThirdPartyOneshotService);
        }

        public final boolean isSystemOrOplusLiveWallpaper(WallpaperInfo wallpaperInfo) {
            String packageName;
            return Intrinsics.areEqual(wallpaperInfo.getPackageName(), OplusWallpaperAnimControllerImpl.LIVEPICKER_PKG_NAME) || ((packageName = wallpaperInfo.getPackageName()) != null && StringsKt__StringsJVMKt.startsWith(packageName, OplusWallpaperAnimControllerImpl.OPLUS_PKG_NAME_PREFIX, false)) || isWorkShopSystemLiveWallpaper(wallpaperInfo);
        }

        public final boolean isUsingThirdPartyOneshotService(WallpaperInfo wallpaperInfo) {
            String packageName = wallpaperInfo.getPackageName();
            String className = wallpaperInfo.getComponent().getClassName();
            if (Intrinsics.areEqual(packageName, OplusWallpaperAnimControllerImpl.COLORFULENGINE_PKG_NAME)) {
                return Intrinsics.areEqual(className, OplusWallpaperAnimControllerImpl.THIRD_COLORFULENGINE_ONESHOT) || Intrinsics.areEqual(className, OplusWallpaperAnimControllerImpl.THIRD_COLORFULENGINE_ONESHOT_2);
            }
            return false;
        }

        public final boolean isWorkShopSystemLiveWallpaper(WallpaperInfo wallpaperInfo) {
            return (!Intrinsics.areEqual(wallpaperInfo.getPackageName(), OplusWallpaperAnimControllerImpl.COLORFULENGINE_PKG_NAME) || Intrinsics.areEqual(wallpaperInfo.getComponent().getClassName(), OplusWallpaperAnimControllerImpl.THIRD_LIVE_WALLPAPER_COMPONENT_NAME) || Intrinsics.areEqual(wallpaperInfo.getComponent().getClassName(), OplusWallpaperAnimControllerImpl.THIRD_LIVE_WALLPAPER_COMPONENT_NAME_2)) ? false : true;
        }

        public final void sendWallpaperCommandSync(IWindowSession iWindowSession, IBinder iBinder, String str, int i, int i2, int i3, Bundle bundle, boolean z) {
            Object objM10817constructorimpl;
            IBinder iBinderAsBinder = iWindowSession.asBinder();
            Parcel parcelObtain = Parcel.obtain(iBinderAsBinder);
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                objM10817constructorimpl = Result.m10817constructorimpl(Integer.valueOf(OplusWallpaperAnimControllerImpl.Companion.getSendWallpaperCommandMethodId()));
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null && LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("sendWallpaperCommandSync err=", thM10818exceptionOrNullimpl.getMessage(), "OplusWallpaperAnimControllerImpl-->", "SystemUi--Keyguard");
            }
            if (objM10817constructorimpl instanceof Result.Failure) {
                objM10817constructorimpl = null;
            }
            if (objM10817constructorimpl == null) {
                objM10817constructorimpl = 24;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusWallpaperAnimControllerImpl-->".concat("sendWallpaperCommandSync id=" + objM10817constructorimpl + " act=" + str));
            }
            try {
                parcelObtain.writeInterfaceToken("android.view.IWindowSession");
                parcelObtain.writeStrongBinder(iBinder);
                parcelObtain.writeString(str);
                parcelObtain.writeInt(i);
                parcelObtain.writeInt(i2);
                parcelObtain.writeInt(i3);
                parcelObtain.writeTypedObject(bundle, 0);
                parcelObtain.writeBoolean(z);
                iBinderAsBinder.transact(((Number) objM10817constructorimpl).intValue(), parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        public final void setRemoteWindowScale(OplusWindowInfo oplusWindowInfo, float f, float f2, CoroutineScope coroutineScope, boolean z, Function1 function1, View view, String str) {
            if (oplusWindowInfo == null) {
                KgdLogUtil.w(OplusWallpaperAnimControllerImpl.TAG, "setRemoteWindowScale window is null");
                return;
            }
            SurfaceControl surfaceControl = oplusWindowInfo.mSurfaceControl;
            if (surfaceControl == null) {
                KgdLogUtil.w(OplusWallpaperAnimControllerImpl.TAG, "setRemoteWindowScale surfaceControl is null");
                return;
            }
            if (!surfaceControl.isValid()) {
                KgdLogUtil.w(OplusWallpaperAnimControllerImpl.TAG, "setRemoteWindowScale surfaceControl invalid");
                return;
            }
            int iHeight = oplusWindowInfo.mBounds.height();
            int iWidth = oplusWindowInfo.mBounds.width();
            OplusWallpaperAnimControllerImpl.matrix.reset();
            Bundle bundle = oplusWindowInfo.extension;
            float f3 = bundle != null ? bundle.getFloat("HScale", 1.0f) : 1.0f;
            Bundle bundle2 = oplusWindowInfo.extension;
            float f4 = bundle2 != null ? bundle2.getFloat("VScale", 1.0f) : 1.0f;
            Bundle bundle3 = oplusWindowInfo.extension;
            Point point = bundle3 != null ? (Point) bundle3.getParcelable("offset", Point.class) : null;
            if (point != null) {
                OplusWallpaperAnimControllerImpl.matrix.preTranslate(point.x, point.y);
            }
            OplusWallpaperAnimControllerImpl.matrix.preScale(f3, f4);
            OplusWallpaperAnimControllerImpl.matrix.postScale(f, f, iWidth / 2.0f, iHeight / 2.0f);
            SurfaceControl surfaceControl2 = oplusWindowInfo.mSurfaceControl;
            boolean z2 = !z || (f != f2 && (f == 1.0f || f == 1.1f));
            if (function1 != null) {
                Matrix matrix = new Matrix(OplusWallpaperAnimControllerImpl.matrix);
                if (coroutineScope != null) {
                    BuildersKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new OplusWallpaperAnimControllerImpl$Companion$setRemoteWindowScale$3(function1, f, view, z2, surfaceControl2, matrix, iWidth, iHeight, f3, f4, point, null), 2);
                    return;
                }
                return;
            }
            OplusWallpaperAnimControllerImpl$Companion$$ExternalSyntheticLambda0 oplusWallpaperAnimControllerImpl$Companion$$ExternalSyntheticLambda0 = new OplusWallpaperAnimControllerImpl$Companion$$ExternalSyntheticLambda0();
            oplusWallpaperAnimControllerImpl$Companion$$ExternalSyntheticLambda0.f$0 = iWidth;
            oplusWallpaperAnimControllerImpl$Companion$$ExternalSyntheticLambda0.f$1 = iHeight;
            oplusWallpaperAnimControllerImpl$Companion$$ExternalSyntheticLambda0.f$2 = f3;
            oplusWallpaperAnimControllerImpl$Companion$$ExternalSyntheticLambda0.f$3 = f4;
            oplusWallpaperAnimControllerImpl$Companion$$ExternalSyntheticLambda0.f$4 = point;
            oplusWallpaperAnimControllerImpl$Companion$$ExternalSyntheticLambda0.f$5 = f;
            oplusWallpaperAnimControllerImpl$Companion$$ExternalSyntheticLambda0.f$6 = str;
            VarHandle.storeStoreFence();
            KgdLogUtil.i$default(OplusWallpaperAnimControllerImpl.TAG, "wallpaper_anim", 0, z2, oplusWallpaperAnimControllerImpl$Companion$$ExternalSyntheticLambda0, 4);
            surfaceControl2.getClass();
            setRemoteWindowMatrix(surfaceControl2, OplusWallpaperAnimControllerImpl.matrix);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class DesktopWallpaperAnimController implements WallpaperAnimController {
        public /* synthetic */ OplusWallpaperAnimControllerImpl this$0;

        @Override // com.oplus.systemui.keyguard.anim.transition.WallpaperAnimController
        public void onSystemWallpaperChange(int i, String str) {
            OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl = this.this$0;
            if (((KeyguardStateControllerImpl) oplusWallpaperAnimControllerImpl.kgdStateControl.get()).mShowing) {
                Companion companion = OplusWallpaperAnimControllerImpl.Companion;
                Context context = (Context) oplusWallpaperAnimControllerImpl.context.get();
                ViewGroup windowRootView = ((NotificationShadeWindowController) oplusWallpaperAnimControllerImpl.nswc.get()).getWindowRootView();
                IBinder windowToken = windowRootView != null ? windowRootView.getWindowToken() : null;
                Context context2 = (Context) oplusWallpaperAnimControllerImpl.context.get();
                int wallpaperScreenOnAnimDuration = OplusKgdAnimParams.INSTANCE.getWallpaperScreenOnAnimDuration((Context) oplusWallpaperAnimControllerImpl.context.get());
                companion.getClass();
                Companion.access$sendRemoteWallpaperCommand(companion, context, windowToken, Companion.createRemoteWallpaperZoomAnimBundle(context2, wallpaperScreenOnAnimDuration, 1.0f, 1.1f), str);
            }
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.WallpaperAnimController
        public /* bridge */ /* synthetic */ void onWallpaperSurfaceChanged(int i, String str) {
            super.onWallpaperSurfaceChanged(i, str);
        }

        public final void reScaleRemoteWallpaperSize(float f, boolean z, String str) {
            OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl = this.this$0;
            boolean z2 = ((KeyguardStateControllerImpl) oplusWallpaperAnimControllerImpl.kgdStateControl.get()).mShowing;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                StringBuilder sb = new StringBuilder("reScaleRemoteWallpaperSize[desktop] scale:");
                sb.append(f);
                sb.append(" r=");
                sb.append(str);
                sb.append(" ks=");
                KeyguardLogger$$ExternalSyntheticOutline0.m(" f=", " reason=", sb, z2, z);
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(str, "OplusWallpaperAnimControllerImpl-->", "SystemUi--Keyguard", sb);
            }
            if (z2 || z) {
                Companion companion = OplusWallpaperAnimControllerImpl.Companion;
                Context context = (Context) oplusWallpaperAnimControllerImpl.context.get();
                ViewGroup windowRootView = ((NotificationShadeWindowController) oplusWallpaperAnimControllerImpl.nswc.get()).getWindowRootView();
                Companion.access$sendRemoteWallpaperCommand(companion, context, windowRootView != null ? windowRootView.getWindowToken() : null, Companion.access$createRemoteWallpaperSetScaleBundle(companion, f), "re_scale");
            }
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.WallpaperAnimController
        public final void screenOffEvent() {
            OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl = this.this$0;
            if (oplusWallpaperAnimControllerImpl.lastUiState == SmoothTransitionController.SmoothTransitionUiState.UNLOCK && oplusWallpaperAnimControllerImpl.curUiState == SmoothTransitionController.SmoothTransitionUiState.PANORAMIC_AOD) {
                return;
            }
            Companion companion = OplusWallpaperAnimControllerImpl.Companion;
            Context context = (Context) oplusWallpaperAnimControllerImpl.context.get();
            ViewGroup windowRootView = ((NotificationShadeWindowController) oplusWallpaperAnimControllerImpl.nswc.get()).getWindowRootView();
            IBinder windowToken = windowRootView != null ? windowRootView.getWindowToken() : null;
            Context context2 = (Context) oplusWallpaperAnimControllerImpl.context.get();
            int wallpaperScreenOffAnimDuration = OplusKgdAnimParams.INSTANCE.getWallpaperScreenOffAnimDuration((Context) oplusWallpaperAnimControllerImpl.context.get());
            companion.getClass();
            Companion.access$sendRemoteWallpaperCommand(companion, context, windowToken, Companion.createRemoteWallpaperZoomAnimBundle(context2, wallpaperScreenOffAnimDuration, 1.1f, 1.0f), "screenOff");
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.WallpaperAnimController
        public final void screenOnEvent() {
            if (!this.this$0.foldStateChange) {
                int wallpaperScreenOnAnimDuration = (this.this$0.curUiState == SmoothTransitionController.SmoothTransitionUiState.KEYGUARD && this.this$0.lastUiState == SmoothTransitionController.SmoothTransitionUiState.AOD_OFF) ? 500 : OplusKgdAnimParams.INSTANCE.getWallpaperScreenOnAnimDuration((Context) this.this$0.context.get());
                Companion companion = OplusWallpaperAnimControllerImpl.Companion;
                Context context = (Context) this.this$0.context.get();
                ViewGroup windowRootView = ((NotificationShadeWindowController) this.this$0.nswc.get()).getWindowRootView();
                windowToken = windowRootView != null ? windowRootView.getWindowToken() : null;
                Context context2 = (Context) this.this$0.context.get();
                companion.getClass();
                Companion.access$sendRemoteWallpaperCommand(companion, context, windowToken, Companion.createRemoteWallpaperZoomAnimBundle(context2, wallpaperScreenOnAnimDuration, 1.0f, 1.1f), "screenOn");
                return;
            }
            KgdLogUtil.i(OplusWallpaperAnimControllerImpl.TAG, "skip screenOn scale anim for foldStateChange[desktop]");
            List<OplusWindowInfo> wallpaperWindowInfoList = OplusWallpaperAnimControllerImpl.Companion.getWallpaperWindowInfoList(this.this$0.getOplusWindowManager());
            if (wallpaperWindowInfoList != null) {
                if (wallpaperWindowInfoList.size() >= 2) {
                    windowToken = (OplusWindowInfo) CollectionsKt___CollectionsKt.getOrNull(wallpaperWindowInfoList, 1);
                } else if (wallpaperWindowInfoList.size() == 1) {
                    windowToken = (OplusWindowInfo) CollectionsKt___CollectionsKt.firstOrNull((List) wallpaperWindowInfoList);
                }
            }
            if (windowToken == null || this.this$0.getLockScreenWallpaperAnimController().isRemoteWindowMatrixStable(windowToken)) {
                reScaleRemoteWallpaperSize(1.1f, true, "screenOn_skip_anim_for_fold");
            } else {
                KgdLogUtil.i(OplusWallpaperAnimControllerImpl.TAG, "skip reScale for unstable desktop wallpaper window, r=screenOn_skip_anim_for_fold");
            }
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.WallpaperAnimController
        public final void unlockEventEnd() {
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.WallpaperAnimController
        public final void unlockEventStart() {
            OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl = this.this$0;
            SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState = oplusWallpaperAnimControllerImpl.curUiState;
            SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState2 = SmoothTransitionController.SmoothTransitionUiState.PANORAMIC_AOD;
            if (smoothTransitionUiState == smoothTransitionUiState2 || (oplusWallpaperAnimControllerImpl.lastUiState == smoothTransitionUiState2 && oplusWallpaperAnimControllerImpl.curUiState == SmoothTransitionController.SmoothTransitionUiState.UNLOCK)) {
                Companion companion = OplusWallpaperAnimControllerImpl.Companion;
                Context context = (Context) oplusWallpaperAnimControllerImpl.context.get();
                ViewGroup windowRootView = ((NotificationShadeWindowController) oplusWallpaperAnimControllerImpl.nswc.get()).getWindowRootView();
                Companion.access$sendRemoteWallpaperCommand(companion, context, windowRootView != null ? windowRootView.getWindowToken() : null, Companion.access$createRemoteWallpaperSetScaleBundle(companion, 1.0f), "unlock");
                return;
            }
            int wallpaperUnlockAnimDuration = OplusKgdAnimParams.INSTANCE.getWallpaperUnlockAnimDuration((Context) oplusWallpaperAnimControllerImpl.context.get());
            oplusWallpaperAnimControllerImpl.setLastUnlockWallpaperAnimTime(new Pair<>(Long.valueOf(SystemClock.elapsedRealtime()), Integer.valueOf(wallpaperUnlockAnimDuration)));
            Companion companion2 = OplusWallpaperAnimControllerImpl.Companion;
            Context context2 = (Context) oplusWallpaperAnimControllerImpl.context.get();
            ViewGroup windowRootView2 = ((NotificationShadeWindowController) oplusWallpaperAnimControllerImpl.nswc.get()).getWindowRootView();
            IBinder windowToken = windowRootView2 != null ? windowRootView2.getWindowToken() : null;
            Context context3 = (Context) oplusWallpaperAnimControllerImpl.context.get();
            companion2.getClass();
            Companion.access$sendRemoteWallpaperCommand(companion2, context2, windowToken, Companion.createRemoteWallpaperZoomAnimBundle(context3, wallpaperUnlockAnimDuration, 1.1f, 1.0f), "unlock");
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.WallpaperAnimController
        public final void unlockNoAnimEvent() {
            reScaleRemoteWallpaperSize(1.0f, true, "unlockNoAnimEvent");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LockScreenWallpaperAnimController implements WallpaperAnimController {
        private volatile OplusWindowInfo curLockScreenWallpaperWindow;
        private Animator scaleAnimator;
        public float curScale = 1.0f;
        private List<IOplusWallpaperAnimController.WallpaperScaleListener> scaleListeners = new ArrayList();

        public LockScreenWallpaperAnimController() {
        }

        public static /* synthetic */ void reScaleRemoteWallpaperSize$default(LockScreenWallpaperAnimController lockScreenWallpaperAnimController, float f, String str, boolean z, boolean z2, int i) {
            lockScreenWallpaperAnimController.reScaleRemoteWallpaperSize(f, str, (i & 4) != 0 ? f : 1.0f, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2, (i & 32) != 0);
        }

        public final void cancelAnimation() {
            Animator animator = this.scaleAnimator;
            if (animator == null || !animator.isRunning()) {
                return;
            }
            Animator animator2 = this.scaleAnimator;
            if (animator2 != null) {
                animator2.cancel();
            }
            Animator animator3 = this.scaleAnimator;
            if (animator3 != null) {
                animator3.removeAllListeners();
            }
            this.scaleAnimator = null;
        }

        public final float getCurScale() {
            return this.curScale;
        }

        public final OplusWindowInfo getCurrentLockScreenWallpaperWindow(boolean z) {
            SurfaceControl surfaceControl;
            OplusWindowInfo oplusWindowInfo = this.curLockScreenWallpaperWindow;
            if (oplusWindowInfo == null || (surfaceControl = oplusWindowInfo.mSurfaceControl) == null || !surfaceControl.isValid() || z) {
                this.curLockScreenWallpaperWindow = OplusWallpaperAnimControllerImpl.Companion.getLockScreenWallpaperWindowInfo(OplusWallpaperAnimControllerImpl.this.getOplusWindowManager());
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusWallpaperAnimControllerImpl-->".concat("lockScreenWallpaper invalid, reObtain=" + this.curLockScreenWallpaperWindow));
                }
            }
            return this.curLockScreenWallpaperWindow;
        }

        public final void handleWallpaperChange(String str, boolean z) {
            if (OplusWallpaperAnimControllerImpl.this.isWallpaperUserSwitching) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("skip wallpaper matrix update while user switching, r=", str, "OplusWallpaperAnimControllerImpl-->", "SystemUi--Keyguard");
                    return;
                }
                return;
            }
            Animator animator = this.scaleAnimator;
            boolean z2 = false;
            if (animator != null && animator.isRunning()) {
                z2 = true;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusWallpaperAnimControllerImpl-->".concat(str + " isAnimRun=" + z2));
            }
            reObtainLockScreenWallpaper(str, true);
            if (z2) {
                return;
            }
            if (!OplusWallpaperAnimControllerImpl.this.foldStateChange || isRemoteWindowMatrixStable(this.curLockScreenWallpaperWindow)) {
                reScaleRemoteWallpaperSize$default(this, this.curScale, str, z, false, 52);
            }
        }

        public final boolean isAnimating() {
            Animator animator = this.scaleAnimator;
            return animator != null && animator.isRunning();
        }

        public final boolean isRemoteWindowMatrixStable(OplusWindowInfo oplusWindowInfo) throws NoSuchFieldException {
            Point point;
            Field declaredField;
            if (oplusWindowInfo == null) {
                return false;
            }
            Bundle bundle = oplusWindowInfo.extension;
            if (bundle == null || (point = (Point) bundle.getParcelable("offset", Point.class)) == null) {
                point = new Point(0, 0);
            }
            boolean z = (point.x == 0 && point.y == 0) ? false : true;
            Bundle bundle2 = oplusWindowInfo.extension;
            float f = bundle2 != null ? bundle2.getFloat("HScale", 1.0f) : 1.0f;
            Bundle bundle3 = oplusWindowInfo.extension;
            boolean z2 = Math.abs(f - 1.0f) > 0.001f || Math.abs((bundle3 != null ? bundle3.getFloat("VScale", 1.0f) : 1.0f) - 1.0f) > 0.001f;
            Rect rect = null;
            if (!OplusWallpaperAnimControllerImpl.oplusWindowMframeFieldResolved) {
                for (Class<?> superclass = oplusWindowInfo.getClass(); superclass != null && !superclass.equals(Object.class); superclass = superclass.getSuperclass()) {
                    try {
                        try {
                            declaredField = superclass.getDeclaredField("mframe");
                        } catch (NoSuchFieldException unused) {
                            declaredField = superclass.getDeclaredField("mFrame");
                        }
                    } catch (NoSuchFieldException unused2) {
                        declaredField = null;
                    }
                    if (declaredField != null) {
                        declaredField.setAccessible(true);
                        break;
                    }
                }
                declaredField = null;
                OplusWallpaperAnimControllerImpl.oplusWindowMframeField = declaredField;
                OplusWallpaperAnimControllerImpl.oplusWindowMframeFieldResolved = true;
                if (OplusWallpaperAnimControllerImpl.oplusWindowMframeField == null) {
                    KgdLogUtil.w(OplusWallpaperAnimControllerImpl.TAG, "resolveOplusWindowMframeField failed, sizeDirty disabled");
                }
            }
            try {
                Field field = OplusWallpaperAnimControllerImpl.oplusWindowMframeField;
                Object obj = field != null ? field.get(oplusWindowInfo) : null;
                if (obj instanceof Rect) {
                    rect = (Rect) obj;
                }
            } catch (Throwable th) {
                KgdLogUtil.w(OplusWallpaperAnimControllerImpl.TAG, "getOplusWindowMframe err=" + th.getMessage());
            }
            Rect rect2 = oplusWindowInfo.mBounds;
            return (z || z2 || (rect != null && (rect2.width() != rect.width() || rect2.height() != rect.height()))) ? false : true;
        }

        public final void notifyLockScreenWallpaperScale(float f) {
            synchronized (this.scaleListeners) {
                Iterator<T> it = this.scaleListeners.iterator();
                while (it.hasNext()) {
                    ((KeyguardStyleClockControllerImpl$oplusLockscreenWallpaperScaleListener$2$1) ((IOplusWallpaperAnimController.WallpaperScaleListener) it.next())).this$0.setKeyguardStyleForegroundScale(f);
                }
            }
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.WallpaperAnimController
        public final void onConfigChanged() {
            handleWallpaperChange("onConfigChanged", false);
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.WallpaperAnimController
        public void onSystemWallpaperChange(int i, String str) {
            reObtainLockScreenWallpaper(str, true);
            if (!((KeyguardStateControllerImpl) OplusWallpaperAnimControllerImpl.this.kgdStateControl.get()).mShowing) {
                reScaleRemoteWallpaperSize$default(this, 1.0f, str, true, false, 52);
                KgdLogUtil.i(OplusWallpaperAnimControllerImpl.TAG, "onSystemWallpaperChange curScale = " + this.curScale);
                return;
            }
            float f = ((KeyguardViewMediator) OplusWallpaperAnimControllerImpl.this.keyguardViewMediator.get()).mDeviceInteractive ? 1.1f : 1.0f;
            float f2 = f != 1.1f ? 1.1f : 1.0f;
            cancelAnimation();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, f);
            valueAnimatorOfFloat.setDuration(500L);
            valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            OplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$onSystemWallpaperChange$1$1 oplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$onSystemWallpaperChange$1$1 = new OplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$onSystemWallpaperChange$1$1();
            oplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$onSystemWallpaperChange$1$1.this$0 = this;
            oplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$onSystemWallpaperChange$1$1.$reason = str;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(oplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$onSystemWallpaperChange$1$1);
            this.scaleAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.WallpaperAnimController
        public final void onVisibilityChanged() {
            handleWallpaperChange("onVisibilityChanged", false);
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.WallpaperAnimController
        public void onWallpaperSurfaceChanged(int i, String str) {
            handleWallpaperChange(str, true);
        }

        public final void reObtainLockScreenWallpaper(String str, boolean z) {
            Bundle bundle;
            Bundle bundle2;
            Bundle bundle3;
            this.curLockScreenWallpaperWindow = OplusWallpaperAnimControllerImpl.Companion.getLockScreenWallpaperWindowInfo(OplusWallpaperAnimControllerImpl.this.getOplusWindowManager());
            if (z) {
                OplusWindowInfo oplusWindowInfo = this.curLockScreenWallpaperWindow;
                float f = 1.0f;
                float f2 = (oplusWindowInfo == null || (bundle3 = oplusWindowInfo.extension) == null) ? 1.0f : bundle3.getFloat("HScale", 1.0f);
                OplusWindowInfo oplusWindowInfo2 = this.curLockScreenWallpaperWindow;
                if (oplusWindowInfo2 != null && (bundle2 = oplusWindowInfo2.extension) != null) {
                    f = bundle2.getFloat("VScale", 1.0f);
                }
                OplusWindowInfo oplusWindowInfo3 = this.curLockScreenWallpaperWindow;
                Point point = (oplusWindowInfo3 == null || (bundle = oplusWindowInfo3.extension) == null) ? null : (Point) bundle.getParcelable("offset", Point.class);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    OplusWindowInfo oplusWindowInfo4 = this.curLockScreenWallpaperWindow;
                    StringBuilder sb = new StringBuilder("re obtain new wp [");
                    sb.append(str);
                    sb.append("], new info: ");
                    sb.append(oplusWindowInfo4);
                    sb.append(" hS=");
                    VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sb, f2, " vS=", f, " offset=");
                    sb.append(point);
                    Log.d("SystemUi--Keyguard", "OplusWallpaperAnimControllerImpl-->".concat(sb.toString()));
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x000d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void reScaleRemoteWallpaperSize(float r14, java.lang.String r15, float r16, boolean r17, boolean r18, boolean r19) {
            /*
                r13 = this;
                android.animation.Animator r0 = r13.scaleAnimator
                r1 = 0
                if (r0 == 0) goto Ld
                boolean r0 = r0.isRunning()
                r2 = 1
                if (r0 != r2) goto Ld
                goto Le
            Ld:
                r2 = r1
            Le:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r3 = "reScaleRemoteWallpaperSize scale:"
                r0.<init>(r3)
                r0.append(r14)
                java.lang.String r3 = " r="
                r0.append(r3)
                r0.append(r15)
                java.lang.String r3 = " animRunning="
                r0.append(r3)
                java.lang.String r3 = "OplusWallpaperAnimControllerImpl"
                com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0.m(r3, r0, r2)
                if (r19 == 0) goto L30
                r13.cancelAnimation()
            L30:
                float r7 = r13.curScale
                r13.curScale = r14
                com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl r0 = com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl.this
                boolean r2 = r0.isEnableZoomOutWallpaper()
                if (r2 == 0) goto L3e
                if (r17 == 0) goto L96
            L3e:
                com.oplus.app.OplusWindowInfo r5 = r13.getCurrentLockScreenWallpaperWindow(r1)
                if (r5 == 0) goto L96
                boolean r3 = com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl.access$getReScaleAndMainSyncFeature(r0)
                java.lang.String r4 = "reScaleRemoteWallpaperSize_"
                if (r3 == 0) goto L83
                java.util.List<com.android.systemui.keyguard.anim.IOplusWallpaperAnimController$WallpaperScaleListener> r3 = r13.scaleListeners
                java.util.Collection r3 = (java.util.Collection) r3
                boolean r3 = r3.isEmpty()
                if (r3 != 0) goto L83
                if (r17 == 0) goto L83
                com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$Companion r3 = com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl.Companion
                kotlinx.coroutines.CoroutineScope r8 = com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl.access$getWallpaperAnimScope(r0)
                com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$$ExternalSyntheticLambda0 r9 = new com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$$ExternalSyntheticLambda0
                r9.<init>(r1)
                r9.f$0 = r13
                java.lang.invoke.VarHandle.storeStoreFence()
                dagger.Lazy r1 = com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl.access$getNswc$p(r0)
                java.lang.Object r1 = r1.get()
                com.android.systemui.statusbar.NotificationShadeWindowController r1 = (com.android.systemui.statusbar.NotificationShadeWindowController) r1
                android.view.ViewGroup r10 = r1.getWindowRootView()
                java.lang.String r11 = android.support.v4.content.FileProvider$$ExternalSyntheticOutline0.m(r4, r15)
                r12 = 16
                r6 = r14
                r4 = r3
                com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl.Companion.setRemoteWindowScale$default(r4, r5, r6, r7, r8, r9, r10, r11, r12)
                goto L96
            L83:
                com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$Companion r1 = com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl.Companion
                kotlinx.coroutines.CoroutineScope r8 = com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl.access$getWallpaperAnimScope(r0)
                java.lang.String r11 = android.support.v4.content.FileProvider$$ExternalSyntheticOutline0.m(r4, r15)
                r12 = 112(0x70, float:1.57E-43)
                r9 = 0
                r10 = 0
                r6 = r14
                r4 = r1
                com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl.Companion.setRemoteWindowScale$default(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            L96:
                if (r2 == 0) goto Lc7
                dagger.Lazy r14 = com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl.access$getKgdStateControl$p(r0)
                java.lang.Object r14 = r14.get()
                com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r14 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r14
                boolean r14 = r14.mShowing
                if (r14 != 0) goto La8
                if (r18 == 0) goto Lab
            La8:
                r14 = r16
                goto Lc4
            Lab:
                boolean r14 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
                if (r14 == 0) goto Lc7
                java.lang.String r14 = "Keyguard"
                boolean r14 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r14)
                if (r14 == 0) goto Lc7
                java.lang.String r14 = "reScaleRemoteWallpaperSize: not update zoomOut when kgd not show, r="
                java.lang.String r1 = "OplusWallpaperAnimControllerImpl-->"
                java.lang.String r2 = "SystemUi--Keyguard"
                com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(r14, r15, r1, r2)
                goto Lc7
            Lc4:
                r0.updateWallpaperWindowZoomOut(r14, r15)
            Lc7:
                java.util.List<com.android.systemui.keyguard.anim.IOplusWallpaperAnimController$WallpaperScaleListener> r14 = r13.scaleListeners
                java.util.Collection r14 = (java.util.Collection) r14
                boolean r14 = r14.isEmpty()
                if (r14 != 0) goto Le3
                kotlinx.coroutines.CoroutineScope r14 = com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl.access$getWallpaperAnimScope(r0)
                kotlinx.coroutines.MainCoroutineDispatcher r15 = kotlinx.coroutines.Dispatchers.getMain()
                com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$reScaleRemoteWallpaperSize$3 r0 = new com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$reScaleRemoteWallpaperSize$3
                r1 = 0
                r0.<init>(r13, r1)
                r13 = 2
                kotlinx.coroutines.BuildersKt.launch$default(r14, r15, r1, r0, r13)
            Le3:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl.LockScreenWallpaperAnimController.reScaleRemoteWallpaperSize(float, java.lang.String, float, boolean, boolean, boolean):void");
        }

        public final void registerLockScreenWallpaperScaleListener(IOplusWallpaperAnimController.WallpaperScaleListener wallpaperScaleListener) {
            synchronized (this.scaleListeners) {
                if (!this.scaleListeners.contains(wallpaperScaleListener)) {
                    this.scaleListeners.add(wallpaperScaleListener);
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "OplusWallpaperAnimControllerImpl-->".concat("add listener=" + wallpaperScaleListener));
                    }
                }
            }
            BuildersKt.launch$default(OplusWallpaperAnimControllerImpl.this.getWallpaperAnimScope(), Dispatchers.getMain(), null, new OplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$registerLockScreenWallpaperScaleListener$2(OplusWallpaperAnimControllerImpl.this, wallpaperScaleListener, this, null), 2);
        }

        public final void removeLockScreenWallpaperScaleListener(IOplusWallpaperAnimController.WallpaperScaleListener wallpaperScaleListener) {
            synchronized (this.scaleListeners) {
                this.scaleListeners.remove(wallpaperScaleListener);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusWallpaperAnimControllerImpl-->".concat("remove listener=" + wallpaperScaleListener));
                }
            }
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.WallpaperAnimController
        public final void screenOffEvent() {
            startLockScreenWallpaperScaleAnimation(1.0f, OplusKgdAnimParams.INSTANCE.getWallpaperScreenOffAnimDuration((Context) OplusWallpaperAnimControllerImpl.this.context.get()), 2);
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.WallpaperAnimController
        public final void screenOnEvent() {
            if (!OplusWallpaperAnimControllerImpl.this.foldStateChange) {
                startLockScreenWallpaperScaleAnimation(1.1f, (OplusWallpaperAnimControllerImpl.this.curUiState == SmoothTransitionController.SmoothTransitionUiState.KEYGUARD && OplusWallpaperAnimControllerImpl.this.lastUiState == SmoothTransitionController.SmoothTransitionUiState.AOD_OFF) ? 500 : OplusKgdAnimParams.INSTANCE.getWallpaperScreenOnAnimDuration((Context) OplusWallpaperAnimControllerImpl.this.context.get()), 1);
                return;
            }
            KgdLogUtil.i(OplusWallpaperAnimControllerImpl.TAG, "skip screenOn scale anim for foldStateChange");
            this.curScale = 1.1f;
            reObtainLockScreenWallpaper("screenOn_skip_anim_for_fold", true);
            if (isRemoteWindowMatrixStable(this.curLockScreenWallpaperWindow)) {
                reScaleRemoteWallpaperSize$default(this, 1.1f, "screenOn_skip_anim_for_fold", true, false, 52);
            } else {
                KgdLogUtil.i(OplusWallpaperAnimControllerImpl.TAG, "skip reScale for unstable wallpaper window, r=screenOn_skip_anim_for_fold");
            }
        }

        public final void setCurScale(float f) {
            this.curScale = f;
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x006e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void startLockScreenWallpaperScaleAnimation(float r10, int r11, int r12) {
            /*
                Method dump skipped, instructions count: 251
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl.LockScreenWallpaperAnimController.startLockScreenWallpaperScaleAnimation(float, int, int):void");
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.WallpaperAnimController
        public final void unlockEventEnd() {
            cancelAnimation();
            Companion companion = OplusWallpaperAnimControllerImpl.Companion;
            float f = OplusWallpaperAnimControllerImpl.this.isScreenAnimDisable() ? 1.1f : 1.0f;
            this.curScale = f;
            reScaleRemoteWallpaperSize$default(this, f, "unlockEventEnd", false, false, 40);
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.WallpaperAnimController
        public final void unlockEventStart() {
            OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl = OplusWallpaperAnimControllerImpl.this;
            if (!oplusWallpaperAnimControllerImpl.isLiveWallpaperShowForDesktop) {
                DesktopWallpaperAnimController desktopWallpaperAnimController = oplusWallpaperAnimControllerImpl.getDesktopWallpaperAnimController();
                desktopWallpaperAnimController.getClass();
                Companion companion = OplusWallpaperAnimControllerImpl.Companion;
                OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl2 = desktopWallpaperAnimController.this$0;
                Context context = (Context) oplusWallpaperAnimControllerImpl2.context.get();
                ViewGroup windowRootView = ((NotificationShadeWindowController) oplusWallpaperAnimControllerImpl2.nswc.get()).getWindowRootView();
                IBinder windowToken = windowRootView != null ? windowRootView.getWindowToken() : null;
                Context context2 = (Context) oplusWallpaperAnimControllerImpl2.context.get();
                float curScale = oplusWallpaperAnimControllerImpl2.getLockScreenWallpaperAnimController().getCurScale();
                int wallpaperUnlockAnimDuration = OplusKgdAnimParams.INSTANCE.getWallpaperUnlockAnimDuration((Context) oplusWallpaperAnimControllerImpl2.context.get());
                companion.getClass();
                Companion.access$sendRemoteWallpaperCommand(companion, context, windowToken, Companion.createRemoteWallpaperZoomAnimBundle(context2, wallpaperUnlockAnimDuration, curScale, 1.0f), "unlock_from_lockscreen");
            }
            int wallpaperUnlockAnimDuration2 = OplusKgdAnimParams.INSTANCE.getWallpaperUnlockAnimDuration((Context) oplusWallpaperAnimControllerImpl.context.get());
            oplusWallpaperAnimControllerImpl.setLastUnlockWallpaperAnimTime(new Pair<>(Long.valueOf(SystemClock.elapsedRealtime()), Integer.valueOf(wallpaperUnlockAnimDuration2)));
            startLockScreenWallpaperScaleAnimation(1.0f, wallpaperUnlockAnimDuration2, 0);
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.WallpaperAnimController
        public final void unlockNoAnimEvent() {
            OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl = OplusWallpaperAnimControllerImpl.this;
            if (!oplusWallpaperAnimControllerImpl.isLiveWallpaperShowForDesktop) {
                oplusWallpaperAnimControllerImpl.getDesktopWallpaperAnimController().unlockNoAnimEvent();
            }
            float f = oplusWallpaperAnimControllerImpl.isScreenAnimDisable() ? 1.1f : 1.0f;
            this.curScale = f;
            reScaleRemoteWallpaperSize$default(this, f, "unlockNoAnimEvent", false, true, 40);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$checkIsWallpaperMatrixChanged$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusWallpaperAnimControllerImpl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Point point;
            Point point2;
            Bundle bundle;
            Bundle bundle2;
            Bundle bundle3;
            Bundle bundle4;
            Bundle bundle5;
            Bundle bundle6;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            List<OplusWindowInfo> wallpaperWindowInfoList = OplusWallpaperAnimControllerImpl.Companion.getWallpaperWindowInfoList(OplusWallpaperAnimControllerImpl.this.getOplusWindowManager());
            OplusWindowInfo oplusWindowInfo = wallpaperWindowInfoList != null ? (OplusWindowInfo) CollectionsKt___CollectionsKt.firstOrNull((List) wallpaperWindowInfoList) : null;
            float f = 1.0f;
            float f2 = (oplusWindowInfo == null || (bundle6 = oplusWindowInfo.extension) == null) ? 1.0f : bundle6.getFloat("HScale", 1.0f);
            float f3 = (oplusWindowInfo == null || (bundle5 = oplusWindowInfo.extension) == null) ? 1.0f : bundle5.getFloat("VScale", 1.0f);
            if (oplusWindowInfo == null || (bundle4 = oplusWindowInfo.extension) == null || (point = (Point) bundle4.getParcelable("offset", Point.class)) == null) {
                point = new Point(0, 0);
            }
            OplusWindowInfo oplusWindowInfo2 = (OplusWindowInfo) OplusWallpaperAnimControllerImpl.this._lockScreenWallpaperWindowInfoFlow.getValue();
            float f4 = (oplusWindowInfo2 == null || (bundle3 = oplusWindowInfo2.extension) == null) ? 1.0f : bundle3.getFloat("HScale", 1.0f);
            OplusWindowInfo oplusWindowInfo3 = (OplusWindowInfo) OplusWallpaperAnimControllerImpl.this._lockScreenWallpaperWindowInfoFlow.getValue();
            if (oplusWindowInfo3 != null && (bundle2 = oplusWindowInfo3.extension) != null) {
                f = bundle2.getFloat("VScale", 1.0f);
            }
            OplusWindowInfo oplusWindowInfo4 = (OplusWindowInfo) OplusWallpaperAnimControllerImpl.this._lockScreenWallpaperWindowInfoFlow.getValue();
            if (oplusWindowInfo4 == null || (bundle = oplusWindowInfo4.extension) == null || (point2 = (Point) bundle.getParcelable("offset", Point.class)) == null) {
                point2 = new Point(0, 0);
            }
            if (f2 != f4 || f3 != f || !point.equals(point2)) {
                KgdLogUtil.i(OplusWallpaperAnimControllerImpl.TAG, "wallpaper matrix changed:" + point);
                OplusWallpaperAnimControllerImpl.this._lockScreenWallpaperWindowInfoFlow.setValue(oplusWindowInfo);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$init$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    public final class C20461 implements WallpaperChangeWatcher.Observer {
        public /* synthetic */ OplusWallpaperAnimControllerImpl this$0;

        @Override // com.oplus.systemui.keyguard.watcher.WallpaperChangeWatcher.Observer
        public final void onWallpaperTypeChange(int i) {
            OplusWallpaperAnimControllerImpl.access$onLockScreenWallpaperTypeChange(this.this$0, i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$init$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = OplusWallpaperAnimControllerImpl.this.new AnonymousClass2(continuation);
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
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl = OplusWallpaperAnimControllerImpl.this;
                Companion companion = OplusWallpaperAnimControllerImpl.Companion;
                oplusWallpaperAnimControllerImpl.refreshWppScaleSettingEnable();
                Object obj2 = OplusWallpaperAnimControllerImpl.this.screenOnEventLock;
                OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl2 = OplusWallpaperAnimControllerImpl.this;
                synchronized (obj2) {
                    oplusWallpaperAnimControllerImpl2.hasInitScaleSetting = true;
                    if (oplusWallpaperAnimControllerImpl2.needResendScreenOnEvent) {
                        oplusWallpaperAnimControllerImpl2.needResendScreenOnEvent = false;
                        BuildersKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new OplusWallpaperAnimControllerImpl$init$2$1$1(oplusWallpaperAnimControllerImpl2, null), 2);
                    }
                }
                MutableStateFlow mutableStateFlow = OplusWallpaperAnimControllerImpl.this._lockScreenWallpaperWindowInfoFlow;
                List<OplusWindowInfo> wallpaperWindowInfoList = OplusWallpaperAnimControllerImpl.Companion.getWallpaperWindowInfoList(OplusWallpaperAnimControllerImpl.this.getOplusWindowManager());
                mutableStateFlow.setValue(wallpaperWindowInfoList != null ? (OplusWindowInfo) CollectionsKt___CollectionsKt.firstOrNull((List) wallpaperWindowInfoList) : null);
                if (OplusWallpaperAnimControllerImpl.this._lockScreenWallpaperWindowInfoFlow.getValue() == null) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.label = 1;
                    if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            MutableStateFlow mutableStateFlow2 = OplusWallpaperAnimControllerImpl.this._lockScreenWallpaperWindowInfoFlow;
            List<OplusWindowInfo> wallpaperWindowInfoList2 = OplusWallpaperAnimControllerImpl.Companion.getWallpaperWindowInfoList(OplusWallpaperAnimControllerImpl.this.getOplusWindowManager());
            mutableStateFlow2.setValue(wallpaperWindowInfoList2 != null ? (OplusWindowInfo) CollectionsKt___CollectionsKt.firstOrNull((List) wallpaperWindowInfoList2) : null);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$onPictorialWallpaperSurfaceChanged$2, reason: invalid class name and case insensitive filesystem */
    final class C20472 extends SuspendLambda implements Function2 {
        int label;

        public C20472(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusWallpaperAnimControllerImpl.this.new C20472(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20472) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            MutableStateFlow mutableStateFlow = OplusWallpaperAnimControllerImpl.this._lockScreenWallpaperWindowInfoFlow;
            List<OplusWindowInfo> wallpaperWindowInfoList = OplusWallpaperAnimControllerImpl.Companion.getWallpaperWindowInfoList(OplusWallpaperAnimControllerImpl.this.getOplusWindowManager());
            mutableStateFlow.setValue(wallpaperWindowInfoList != null ? (OplusWindowInfo) CollectionsKt___CollectionsKt.firstOrNull((List) wallpaperWindowInfoList) : null);
            if (!OplusWallpaperAnimControllerImpl.this.isWallpaperAnimEnable()) {
                return Unit.INSTANCE;
            }
            OplusWallpaperAnimControllerImpl.this.getLockScreenWallpaperAnimController().reObtainLockScreenWallpaper("onPictorialWallpaperSurfaceChanged", true);
            LockScreenWallpaperAnimController.reScaleRemoteWallpaperSize$default(OplusWallpaperAnimControllerImpl.this.getLockScreenWallpaperAnimController(), 1.0f, "onPictorialWallpaperSurfaceChanged", false, true, 44);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$onResetOneshotHandleUnlockProgress$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C20481 extends SuspendLambda implements Function2 {
        int label;

        public C20481(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusWallpaperAnimControllerImpl.this.new C20481(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20481) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl = OplusWallpaperAnimControllerImpl.this;
                this.label = 1;
                obj = OplusWallpaperAnimControllerImpl.access$selectCurrentWallpaperAnimController(oplusWallpaperAnimControllerImpl, this);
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
            WallpaperAnimController wallpaperAnimController = (WallpaperAnimController) obj;
            if (wallpaperAnimController != null) {
                wallpaperAnimController.screenOnEvent();
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$onStartedGoingToSleep$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C20492 extends SuspendLambda implements Function2 {
        int label;

        public C20492(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusWallpaperAnimControllerImpl.this.new C20492(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20492) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (OplusWallpaperAnimControllerImpl.this.curWallpaperAnimController == null) {
                    OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl = OplusWallpaperAnimControllerImpl.this;
                    this.label = 1;
                    if (OplusWallpaperAnimControllerImpl.refreshCurrentWallpaperAnimController$default(oplusWallpaperAnimControllerImpl, this) == coroutine_suspended) {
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
            boolean z = OplusWallpaperAnimControllerImpl.this.curUiState == SmoothTransitionController.SmoothTransitionUiState.UNLOCK;
            boolean z2 = OplusWallpaperAnimControllerImpl.this.curWallpaperAnimController == null && OplusWallpaperAnimControllerImpl.this.isLiveWallpaperShownForLockscreen;
            boolean z3 = OplusWallpaperAnimControllerImpl.this.curWallpaperAnimController != null && OplusWallpaperAnimControllerImpl.this.isSingleLayerStaticWallpaperShowForLockScreen;
            if (z && (z2 || z3)) {
                Companion companion = OplusWallpaperAnimControllerImpl.Companion;
                Context context = (Context) OplusWallpaperAnimControllerImpl.this.context.get();
                ViewGroup windowRootView = ((NotificationShadeWindowController) OplusWallpaperAnimControllerImpl.this.nswc.get()).getWindowRootView();
                IBinder windowToken = windowRootView != null ? windowRootView.getWindowToken() : null;
                Context context2 = (Context) OplusWallpaperAnimControllerImpl.this.context.get();
                companion.getClass();
                Companion.access$sendRemoteWallpaperCommand(companion, context, windowToken, Companion.createRemoteWallpaperZoomAnimBundle(context2, 400, 0.0f, 1.0f), "screenOff_in_app");
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$onSwipeUpUnlockProgressChanged$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C20501 extends SuspendLambda implements Function2 {
        final /* synthetic */ float $targetScale;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20501(float f, Continuation continuation) {
            super(2, continuation);
            this.$targetScale = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusWallpaperAnimControllerImpl.this.new C20501(this.$targetScale, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20501) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            LockScreenWallpaperAnimController.reScaleRemoteWallpaperSize$default(OplusWallpaperAnimControllerImpl.this.getLockScreenWallpaperAnimController(), this.$targetScale, "swipe_up_progress", false, false, 60);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$onSystemWallpaperChange$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C20512 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $which;
        int label;
        final /* synthetic */ OplusWallpaperAnimControllerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20512(int i, OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl, Continuation continuation) {
            super(2, continuation);
            this.this$0 = oplusWallpaperAnimControllerImpl;
            this.$which = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C20512(this.$which, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20512) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl = this.this$0;
                this.label = 1;
                Companion companion = OplusWallpaperAnimControllerImpl.Companion;
                oplusWallpaperAnimControllerImpl.getClass();
                obj = BuildersKt.withContext(KeyguardThreadUtil.Companion.getIOCoroutineDispatcher(), new OplusWallpaperAnimControllerImpl$refreshCurrentWallpaperAnimController$2(oplusWallpaperAnimControllerImpl, true, null), this);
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
            WallpaperAnimController wallpaperAnimController = (WallpaperAnimController) obj;
            if (this.this$0.foldStateChange) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusWallpaperAnimControllerImpl-->skip onSystemWallpaperChange anim for foldStateChange");
                }
                return Unit.INSTANCE;
            }
            if (this.this$0.getLockScreenWallpaperAnimController().getCurScale() != 1.1f) {
                if (wallpaperAnimController != null) {
                    wallpaperAnimController.onSystemWallpaperChange(this.$which, "wallpaper_change");
                }
                return Unit.INSTANCE;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusWallpaperAnimControllerImpl-->curScale already is 1.1f");
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$onVisibilityChanged$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C20522 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $visible;
        final /* synthetic */ int $wallpaperFlags;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20522(int i, boolean z, Continuation continuation) {
            super(2, continuation);
            this.$wallpaperFlags = i;
            this.$visible = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusWallpaperAnimControllerImpl.this.new C20522(this.$wallpaperFlags, this.$visible, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20522) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl = OplusWallpaperAnimControllerImpl.this;
                this.label = 1;
                obj = OplusWallpaperAnimControllerImpl.access$selectCurrentWallpaperAnimController(oplusWallpaperAnimControllerImpl, this);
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
            WallpaperAnimController wallpaperAnimController = (WallpaperAnimController) obj;
            if (wallpaperAnimController != null) {
                wallpaperAnimController.onVisibilityChanged();
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$onWallpaperSurfaceChanged$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C20532 extends SuspendLambda implements Function2 {
        int label;

        public C20532(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusWallpaperAnimControllerImpl.this.new C20532(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20532) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl = OplusWallpaperAnimControllerImpl.this;
            Companion companion = OplusWallpaperAnimControllerImpl.Companion;
            oplusWallpaperAnimControllerImpl.refreshWppScaleSettingEnable();
            OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl2 = OplusWallpaperAnimControllerImpl.this;
            if (!oplusWallpaperAnimControllerImpl2.isCurLockscreenWppScaleSettingEnable) {
                oplusWallpaperAnimControllerImpl2.getLockScreenWallpaperAnimController().setCurScale(1.0f);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$onWallpaperSurfaceChanged$3, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $reason;
        final /* synthetic */ int $which;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(int i, String str, Continuation continuation) {
            super(2, continuation);
            this.$which = i;
            this.$reason = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusWallpaperAnimControllerImpl.this.new AnonymousClass3(this.$which, this.$reason, continuation);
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
                MutableStateFlow mutableStateFlow = OplusWallpaperAnimControllerImpl.this._lockScreenWallpaperWindowInfoFlow;
                List<OplusWindowInfo> wallpaperWindowInfoList = OplusWallpaperAnimControllerImpl.Companion.getWallpaperWindowInfoList(OplusWallpaperAnimControllerImpl.this.getOplusWindowManager());
                mutableStateFlow.setValue(wallpaperWindowInfoList != null ? (OplusWindowInfo) CollectionsKt___CollectionsKt.firstOrNull((List) wallpaperWindowInfoList) : null);
                OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl = OplusWallpaperAnimControllerImpl.this;
                this.label = 1;
                obj = OplusWallpaperAnimControllerImpl.access$selectCurrentWallpaperAnimController(oplusWallpaperAnimControllerImpl, this);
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
            WallpaperAnimController wallpaperAnimController = (WallpaperAnimController) obj;
            if (wallpaperAnimController != null) {
                wallpaperAnimController.onWallpaperSurfaceChanged(this.$which, "surface_" + this.$reason);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$refreshWallpaperInfoWhenSettingDisable$1, reason: invalid class name and case insensitive filesystem */
    final class C20541 extends SuspendLambda implements Function2 {
        int label;

        public C20541(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusWallpaperAnimControllerImpl.this.new C20541(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20541) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl = OplusWallpaperAnimControllerImpl.this;
                this.label = 1;
                if (OplusWallpaperAnimControllerImpl.refreshCurrentWallpaperAnimController$default(oplusWallpaperAnimControllerImpl, this) == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$screenOnEvent$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C20552 extends SuspendLambda implements Function2 {
        int label;

        public C20552(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusWallpaperAnimControllerImpl.this.new C20552(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20552) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl = OplusWallpaperAnimControllerImpl.this;
                this.label = 1;
                obj = OplusWallpaperAnimControllerImpl.access$selectCurrentWallpaperAnimController(oplusWallpaperAnimControllerImpl, this);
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
            WallpaperAnimController wallpaperAnimController = (WallpaperAnimController) obj;
            if (wallpaperAnimController != null) {
                wallpaperAnimController.screenOnEvent();
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$selectWalllpaperUnlockStart$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C20561 extends SuspendLambda implements Function2 {
        int label;

        public C20561(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusWallpaperAnimControllerImpl.this.new C20561(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20561) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl = OplusWallpaperAnimControllerImpl.this;
                this.label = 1;
                obj = OplusWallpaperAnimControllerImpl.access$selectCurrentWallpaperAnimController(oplusWallpaperAnimControllerImpl, this);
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
            WallpaperAnimController wallpaperAnimController = (WallpaperAnimController) obj;
            if (wallpaperAnimController != null) {
                wallpaperAnimController.unlockEventStart();
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$triggerKeyguardUnlockByNoAnimEvent$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C20571 extends SuspendLambda implements Function2 {
        int label;

        public C20571(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusWallpaperAnimControllerImpl.this.new C20571(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20571) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusWallpaperAnimControllerImpl-->unlockByNoAnimEvent");
                }
                OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl = OplusWallpaperAnimControllerImpl.this;
                this.label = 1;
                obj = OplusWallpaperAnimControllerImpl.access$selectCurrentWallpaperAnimController(oplusWallpaperAnimControllerImpl, this);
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
            WallpaperAnimController wallpaperAnimController = (WallpaperAnimController) obj;
            if (wallpaperAnimController != null) {
                wallpaperAnimController.unlockNoAnimEvent();
            }
            return Unit.INSTANCE;
        }
    }

    public OplusWallpaperAnimControllerImpl(dagger.Lazy lazy, dagger.Lazy lazy2, dagger.Lazy lazy3, dagger.Lazy lazy4, dagger.Lazy lazy5, dagger.Lazy lazy6, dagger.Lazy lazy7, dagger.Lazy lazy8, dagger.Lazy lazy9, dagger.Lazy lazy10, dagger.Lazy lazy11) {
        this.context = lazy;
        this.kgdStateControl = lazy2;
        this.nswc = lazy3;
        this.oplusLockScreenWallpaperController = lazy4;
        this.oplusKeyguardViewMediatorEx = lazy5;
        this.keyguardUpdateMonitor = lazy6;
        this.configurationController = lazy7;
        this.keyguardViewMediator = lazy8;
        this.notificationShadeWindowControllerImpl = lazy9;
        this.keyguardClockViewModel = lazy10;
        this.oneShotAnimController = lazy11;
        int i = 1;
        int i2 = 2;
        this.isWallpaperAnimFeatureEnable$delegate = LazyKt__LazyJVMKt.lazy(new OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda0(i2));
        OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda2 oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda2 = new OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda2(8);
        oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.isScreenAnimDisable$delegate = LazyKt__LazyJVMKt.lazy(oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda2);
        OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda2 oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda22 = new OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda2(9);
        oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        this.reScaleAndMainSyncFeature$delegate = LazyKt__LazyJVMKt.lazy(oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda22);
        int i3 = 3;
        this.wallpaperAnimScope$delegate = LazyKt__LazyJVMKt.lazy(new OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda0(i3));
        int i4 = 4;
        this.kgdIoScope$delegate = LazyKt__LazyJVMKt.lazy(new OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda0(i4));
        OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda2 oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda23 = new OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda2(i);
        oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda23.f$0 = this;
        VarHandle.storeStoreFence();
        this.wallpaperManager$delegate = LazyKt__LazyJVMKt.lazy(oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda23);
        this.oplusWindowManager$delegate = LazyKt__LazyJVMKt.lazy(new OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda0(i));
        this.mDeviceProvisionedController = (DeviceProvisionedController) Dependency.sDependency.getDependencyInner(DeviceProvisionedController.class);
        OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda2 oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda24 = new OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda2(i2);
        oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda24.f$0 = this;
        VarHandle.storeStoreFence();
        this.lockScreenWallpaperAnimController$delegate = LazyKt__LazyJVMKt.lazy(oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda24);
        OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda2 oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda25 = new OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda2(i3);
        oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda25.f$0 = this;
        VarHandle.storeStoreFence();
        this.desktopWallpaperAnimController$delegate = LazyKt__LazyJVMKt.lazy(oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda25);
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._lockScreenWallpaperWindowInfoFlow = MutableStateFlow;
        this.lockScreenWallpaperWindowInfoFlow = FlowKt.asStateFlow(MutableStateFlow);
        this.lockScreenShownWallpaperAlpha = 1.0f;
        SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState = SmoothTransitionController.SmoothTransitionUiState.UNKNOW_STATE;
        this.lastUiState = smoothTransitionUiState;
        this.curUiState = smoothTransitionUiState;
        this.screenOnEventLock = new Object();
        OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda2 oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda26 = new OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda2(i4);
        oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda26.f$0 = this;
        VarHandle.storeStoreFence();
        this.foldStateListener$delegate = LazyKt__LazyJVMKt.lazy(oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda26);
        OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda2 oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda27 = new OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda2(0);
        oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda27.f$0 = this;
        VarHandle.storeStoreFence();
        this.smoothTransitionCallback$delegate = LazyKt__LazyJVMKt.lazy(oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda27);
        OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda2 oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda28 = new OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda2(5);
        oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda28.f$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardUpdateMonitorListener$delegate = LazyKt__LazyJVMKt.lazy(oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda28);
        OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda2 oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda29 = new OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda2(6);
        oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda29.f$0 = this;
        VarHandle.storeStoreFence();
        this.wallpaperSystemChangeListener$delegate = LazyKt__LazyJVMKt.lazy(oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda29);
        OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda2 oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda210 = new OplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda2(7);
        oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda210.f$0 = this;
        VarHandle.storeStoreFence();
        this.configChangeListener$delegate = LazyKt__LazyJVMKt.lazy(oplusWallpaperAnimControllerImpl$$ExternalSyntheticLambda210);
        OplusWallpaperAnimControllerImpl$deviceProvisionedListener$1 oplusWallpaperAnimControllerImpl$deviceProvisionedListener$1 = new OplusWallpaperAnimControllerImpl$deviceProvisionedListener$1();
        oplusWallpaperAnimControllerImpl$deviceProvisionedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.deviceProvisionedListener = oplusWallpaperAnimControllerImpl$deviceProvisionedListener$1;
    }

    public static final void access$onConfigChanged(OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl) {
        oplusWallpaperAnimControllerImpl.checkWallpaperVisibleAfterConfigChanged = true;
        if (oplusWallpaperAnimControllerImpl.isWallpaperAnimEnable()) {
            BuildersKt.launch$default(oplusWallpaperAnimControllerImpl.getWallpaperAnimScope(), null, null, new OplusWallpaperAnimControllerImpl$onConfigChanged$1(oplusWallpaperAnimControllerImpl, null), 3);
        } else if (oplusWallpaperAnimControllerImpl.isCurLockscreenWppScaleSettingEnable) {
            oplusWallpaperAnimControllerImpl.checkIsWallpaperMatrixChanged();
        } else {
            oplusWallpaperAnimControllerImpl.refreshWallpaperInfoWhenSettingDisable();
        }
    }

    public static final void access$onLockScreenWallpaperTypeChange(OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl, int i) {
        if (oplusWallpaperAnimControllerImpl.isWallpaperAnimEnable()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("onLockScreenWallpaperTypeChange type:", i, oplusWallpaperAnimControllerImpl.curWallpaperType, " last=", "OplusWallpaperAnimControllerImpl-->"));
            }
            if (oplusWallpaperAnimControllerImpl.curWallpaperType == i) {
                return;
            }
            oplusWallpaperAnimControllerImpl.foldStateChange = false;
            oplusWallpaperAnimControllerImpl.curWallpaperType = i;
            BuildersKt.launch$default(oplusWallpaperAnimControllerImpl.getWallpaperAnimScope(), null, null, new OplusWallpaperAnimControllerImpl$onLockScreenWallpaperTypeChange$2(i, oplusWallpaperAnimControllerImpl, null), 3);
        }
    }

    public static final void access$screenOffEvent(OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl) {
        oplusWallpaperAnimControllerImpl.foldStateChange = false;
        boolean z = ((KeyguardStateControllerImpl) oplusWallpaperAnimControllerImpl.kgdStateControl.get()).mShowing;
        if (!oplusWallpaperAnimControllerImpl.isWallpaperAnimEnable()) {
            BuildersKt.launch$default(oplusWallpaperAnimControllerImpl.getKgdIoScope(), null, null, new OplusWallpaperAnimControllerImpl$screenOffEvent$1(oplusWallpaperAnimControllerImpl, null), 3);
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("screenOffEvent isKeyguardShowing=", "OplusWallpaperAnimControllerImpl-->", "SystemUi--Keyguard", z);
        }
        if (z) {
            BuildersKt.launch$default(oplusWallpaperAnimControllerImpl.getWallpaperAnimScope(), null, null, new OplusWallpaperAnimControllerImpl$screenOffEvent$3(oplusWallpaperAnimControllerImpl, null), 3);
        } else {
            BuildersKt.launch$default(oplusWallpaperAnimControllerImpl.getWallpaperAnimScope(), null, null, new OplusWallpaperAnimControllerImpl$screenOffEvent$4(oplusWallpaperAnimControllerImpl, null), 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$selectCurrentWallpaperAnimController(com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl r4, kotlin.coroutines.jvm.internal.ContinuationImpl r5) {
        /*
            r4.getClass()
            boolean r0 = r5 instanceof com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$selectCurrentWallpaperAnimController$1
            if (r0 == 0) goto L16
            r0 = r5
            com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$selectCurrentWallpaperAnimController$1 r0 = (com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$selectCurrentWallpaperAnimController$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$selectCurrentWallpaperAnimController$1 r0 = new com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$selectCurrentWallpaperAnimController$1
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r5)
            goto L43
        L2c:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L33:
            kotlin.ResultKt.throwOnFailure(r5)
            com.oplus.systemui.keyguard.anim.transition.WallpaperAnimController r5 = r4.curWallpaperAnimController
            if (r5 != 0) goto L43
            r0.label = r3
            java.lang.Object r5 = refreshCurrentWallpaperAnimController$default(r4, r0)
            if (r5 != r1) goto L43
            return r1
        L43:
            boolean r5 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r5 == 0) goto L72
            java.lang.String r5 = "Keyguard"
            boolean r5 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r5)
            if (r5 == 0) goto L72
            com.oplus.systemui.keyguard.anim.transition.WallpaperAnimController r5 = r4.curWallpaperAnimController
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "select cur: "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = " "
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            java.lang.String r0 = "OplusWallpaperAnimControllerImpl-->"
            java.lang.String r5 = r0.concat(r5)
            java.lang.String r0 = "SystemUi--Keyguard"
            android.util.Log.d(r0, r5)
        L72:
            com.oplus.systemui.keyguard.anim.transition.WallpaperAnimController r4 = r4.curWallpaperAnimController
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl.access$selectCurrentWallpaperAnimController(com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final void access$tryResetWhenControllerChanged(OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl, WallpaperAnimController wallpaperAnimController, boolean z) {
        if (oplusWallpaperAnimControllerImpl.curWallpaperAnimController == null) {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isLargeScreenFolding() && z) {
                if (wallpaperAnimController instanceof LockScreenWallpaperAnimController) {
                    LockScreenWallpaperAnimController lockScreenWallpaperAnimController = (LockScreenWallpaperAnimController) wallpaperAnimController;
                    if (lockScreenWallpaperAnimController.isAnimating()) {
                        lockScreenWallpaperAnimController.cancelAnimation();
                    }
                }
                oplusWallpaperAnimControllerImpl.getDesktopWallpaperAnimController().reScaleRemoteWallpaperSize(1.0f, true, "switch_controller");
            }
        }
    }

    private final ConfigurationController.ConfigurationListener getConfigChangeListener() {
        return (ConfigurationController.ConfigurationListener) this.configChangeListener$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DesktopWallpaperAnimController getDesktopWallpaperAnimController() {
        return (DesktopWallpaperAnimController) this.desktopWallpaperAnimController$delegate.getValue();
    }

    private final OplusWallpaperAnimControllerImpl$foldStateListener$2$1 getFoldStateListener() {
        return (OplusWallpaperAnimControllerImpl$foldStateListener$2$1) this.foldStateListener$delegate.getValue();
    }

    private final OplusWallpaperAnimControllerImpl$keyguardUpdateMonitorListener$2$1 getKeyguardUpdateMonitorListener() {
        return (OplusWallpaperAnimControllerImpl$keyguardUpdateMonitorListener$2$1) this.keyguardUpdateMonitorListener$delegate.getValue();
    }

    private final CoroutineScope getKgdIoScope() {
        return (CoroutineScope) this.kgdIoScope$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LockScreenWallpaperAnimController getLockScreenWallpaperAnimController() {
        return (LockScreenWallpaperAnimController) this.lockScreenWallpaperAnimController$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OplusWindowManager getOplusWindowManager() {
        return (OplusWindowManager) this.oplusWindowManager$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getReScaleAndMainSyncFeature() {
        return ((Boolean) this.reScaleAndMainSyncFeature$delegate.getValue()).booleanValue();
    }

    private final boolean getShouldRunAnim() {
        if (!((OplusKeyguardViewMediatorEx) this.oplusKeyguardViewMediatorEx.get()).isFirstTimeInKeyguard()) {
            return true;
        }
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isTablet() || ((OplusKeyguardViewMediatorEx) this.oplusKeyguardViewMediatorEx.get()).isFlashReboot) {
            return true;
        }
        return this.isProcessStartWhenReboot;
    }

    private final OplusWallpaperAnimControllerImpl$smoothTransitionCallback$2$1 getSmoothTransitionCallback() {
        return (OplusWallpaperAnimControllerImpl$smoothTransitionCallback$2$1) this.smoothTransitionCallback$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CoroutineScope getWallpaperAnimScope() {
        return (CoroutineScope) this.wallpaperAnimScope$delegate.getValue();
    }

    private final WallpaperManager getWallpaperManager() {
        return (WallpaperManager) this.wallpaperManager$delegate.getValue();
    }

    private final OplusWallpaperAnimControllerImpl$wallpaperSystemChangeListener$2$1 getWallpaperSystemChangeListener() {
        return (OplusWallpaperAnimControllerImpl$wallpaperSystemChangeListener$2$1) this.wallpaperSystemChangeListener$delegate.getValue();
    }

    public static Object refreshCurrentWallpaperAnimController$default(OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl, ContinuationImpl continuationImpl) {
        oplusWallpaperAnimControllerImpl.getClass();
        return BuildersKt.withContext(KeyguardThreadUtil.Companion.getIOCoroutineDispatcher(), new OplusWallpaperAnimControllerImpl$refreshCurrentWallpaperAnimController$2(oplusWallpaperAnimControllerImpl, false, null), continuationImpl);
    }

    public final void checkIsWallpaperMatrixChanged() {
        KgdLogUtil.i(TAG, "checkIsWallpaperMatrixChanged");
        BuildersKt.launch$default(getWallpaperAnimScope(), null, null, new AnonymousClass1(null), 3);
    }

    public final Pair<Long, Integer> getLastUnlockWallpaperAnimTime() {
        return this.lastUnlockWallpaperAnimTime;
    }

    public final StateFlow getLockScreenWallpaperWindowInfoFlow() {
        return this.lockScreenWallpaperWindowInfoFlow;
    }

    public final boolean getRefreshOnWallpaperVisiable() {
        return this.refreshOnWallpaperVisiable;
    }

    public final boolean getWallpaperVisiable() {
        return this.wallpaperVisiable;
    }

    @Override // com.android.systemui.keyguard.anim.IOplusWallpaperAnimController
    public void init(NotificationPanelViewController notificationPanelViewController) {
        if (isWallpaperAnimFeatureEnable()) {
            this.panelViewCtl = notificationPanelViewController;
            SmoothTransitionController.Companion.getInstance((Context) this.context.get()).registerSmoothTransitionCallback(getSmoothTransitionCallback(), false, true);
            getWallpaperManager().addOnColorsChangedListener(getWallpaperSystemChangeListener(), KeyguardThreadUtil.Companion.getAnimHandler(), -1);
            WallpaperChangeWatcher wallpaperChangeWatcher = WallpaperChangeWatcher.getInstance();
            C20461 c20461 = new C20461();
            c20461.this$0 = this;
            VarHandle.storeStoreFence();
            wallpaperChangeWatcher.addCallback((WallpaperChangeWatcher.Observer) c20461);
            ((ConfigurationController) this.configurationController.get()).addCallback(getConfigChangeListener());
            ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).registerCallback(getKeyguardUpdateMonitorListener());
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isLargeScreenFolding()) {
                DeviceStateController.getInstance().addCallback(getFoldStateListener());
            }
            DeviceProvisionedController deviceProvisionedController = this.mDeviceProvisionedController;
            OplusWallpaperAnimControllerImpl$deviceProvisionedListener$1 oplusWallpaperAnimControllerImpl$deviceProvisionedListener$1 = this.deviceProvisionedListener;
            DeviceProvisionedControllerImpl deviceProvisionedControllerImpl = (DeviceProvisionedControllerImpl) deviceProvisionedController;
            deviceProvisionedControllerImpl.getClass();
            deviceProvisionedControllerImpl.addCallback((DeviceProvisionedController.DeviceProvisionedListener) oplusWallpaperAnimControllerImpl$deviceProvisionedListener$1);
            LauncherAnimSpeedObserver.Companion.getInstance().register((Context) this.context.get(), false);
            BuildersKt.launch$default(getKgdIoScope(), null, null, new AnonymousClass2(null), 3);
        }
    }

    public final boolean isEnableZoomOutWallpaper() {
        if (!isWallpaperAnimFeatureEnable() || ((OplusKeyguardClockViewModel.ClockSizeState) ((OplusKeyguardClockViewModel) this.keyguardClockViewModel.get()).getClockSizeStateFlow().getValue()).getClockSize() == ClockSize.IMMERSED) {
            return false;
        }
        FeatureOption.INSTANCE.getClass();
        return FeatureOption.isLargeScreenFolding() || FeatureOption.isTablet();
    }

    public final boolean isScreenAnimDisable() {
        return ((Boolean) this.isScreenAnimDisable$delegate.getValue()).booleanValue();
    }

    public final boolean isUserSwitching() {
        return ((NotificationShadeWindowControllerImpl) this.notificationShadeWindowControllerImpl.get()).getCurrentShadeWindowState().isSwitchingUsers;
    }

    public final boolean isWallpaperAnimEnable() {
        return isWallpaperAnimFeatureEnable() && !ScrimUtil.isBAnimLevel(false) && getShouldRunAnim() && this.isCurLockscreenWppScaleSettingEnable;
    }

    public final boolean isWallpaperAnimFeatureEnable() {
        return ((Boolean) this.isWallpaperAnimFeatureEnable$delegate.getValue()).booleanValue();
    }

    public final void onPictorialWallpaperSurfaceChanged() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(this.curWallpaperType, "onPictorialWallpaperSurfaceChanged type=", "OplusWallpaperAnimControllerImpl-->", "SystemUi--Keyguard");
        }
        if (((OplusLockScreenWallpaperController) this.oplusLockScreenWallpaperController.get()).isPictorialType()) {
            BuildersKt.launch$default(getWallpaperAnimScope(), null, null, new C20472(null), 3);
        }
    }

    public final void onResetOneshotHandleUnlockProgress() {
        if (isWallpaperAnimEnable() && ((KeyguardStateControllerImpl) this.kgdStateControl.get()).mShowing && !this.isLiveWallpaperShownForLockscreen) {
            BuildersKt.launch$default(getWallpaperAnimScope(), null, null, new C20481(null), 3);
        }
    }

    public final void onStartedGoingToSleep() {
        boolean z = ((KeyguardStateControllerImpl) this.kgdStateControl.get()).mShowing;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("onStartedGoingToSleep isKeyguardShowing=", "OplusWallpaperAnimControllerImpl-->", "SystemUi--Keyguard", z);
        }
        if (z || !SmoothTransitionController.Companion.isPanoramicAodEnable((Context) this.context.get()) || LauncherMessenger.Companion.getInstance((Context) this.context.get()).version > 1) {
            return;
        }
        BuildersKt.launch$default(getWallpaperAnimScope(), null, null, new C20492(null), 3);
    }

    public final void onSwipeUpUnlockProgressChanged(float f) {
        if (isWallpaperAnimEnable() && ((KeyguardStateControllerImpl) this.kgdStateControl.get()).mShowing && this.curWallpaperAnimController != null) {
            BuildersKt.launch$default(getWallpaperAnimScope(), null, null, new C20501(MathUtils.lerp(1.1f, 1.0f, RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f)), null), 3);
        }
    }

    public final void onSystemWallpaperChange(int i, boolean z) {
        if (z) {
            this.foldStateChange = false;
        }
        refreshWppScaleSettingEnable();
        if (isScreenAnimDisable()) {
            refreshCurScale();
        }
        if ((i & 2) != 0) {
            if (this.wallpaperVisiable) {
                MutableStateFlow mutableStateFlow = this._lockScreenWallpaperWindowInfoFlow;
                List<OplusWindowInfo> wallpaperWindowInfoList = Companion.getWallpaperWindowInfoList(getOplusWindowManager());
                mutableStateFlow.setValue(wallpaperWindowInfoList != null ? (OplusWindowInfo) CollectionsKt___CollectionsKt.firstOrNull((List) wallpaperWindowInfoList) : null);
                KgdLogUtil.i(TAG, "onSystemWallpaperChange = " + this._lockScreenWallpaperWindowInfoFlow.getValue());
            } else {
                this.refreshOnWallpaperVisiable = true;
            }
        }
        if (!isWallpaperAnimEnable()) {
            if (this.isCurLockscreenWppScaleSettingEnable) {
                return;
            }
            refreshWallpaperInfoWhenSettingDisable();
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("onSystemWallpaperChange userSwitching=", " userSwitchComplete=", "OplusWallpaperAnimControllerImpl-->", isUserSwitching(), z));
        }
        if (!isUserSwitching() || z) {
            BuildersKt.launch$default(getWallpaperAnimScope(), null, null, new C20512(i, this, null), 3);
        }
    }

    public final void onVisibilityChanged(int i, boolean z) {
        this.wallpaperVisiable = z;
        if (this.checkWallpaperVisibleAfterConfigChanged && (i & 2) != 0 && z) {
            this.checkWallpaperVisibleAfterConfigChanged = false;
            checkIsWallpaperMatrixChanged();
        }
        if (this.refreshOnWallpaperVisiable) {
            MutableStateFlow mutableStateFlow = this._lockScreenWallpaperWindowInfoFlow;
            List<OplusWindowInfo> wallpaperWindowInfoList = Companion.getWallpaperWindowInfoList(getOplusWindowManager());
            mutableStateFlow.setValue(wallpaperWindowInfoList != null ? (OplusWindowInfo) CollectionsKt___CollectionsKt.firstOrNull((List) wallpaperWindowInfoList) : null);
            KgdLogUtil.i(TAG, "onVisibilityChanged = " + this._lockScreenWallpaperWindowInfoFlow.getValue());
            this.refreshOnWallpaperVisiable = false;
        }
        if (isWallpaperAnimEnable()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", MobileInputLogger$$ExternalSyntheticOutline0.m("onVisibilityChanged: wallpaperFlags=", i, " visible=", "OplusWallpaperAnimControllerImpl-->", z));
            }
            if (isScreenAnimDisable()) {
                refreshWppScaleSettingEnable();
                refreshCurScale();
            }
            if ((i & 2) == 0 || !z) {
                return;
            }
            BuildersKt.launch$default(getWallpaperAnimScope(), null, null, new C20522(i, z, null), 3);
        }
    }

    public final void onWallpaperSurfaceChanged(int i, String str) {
        checkIsWallpaperMatrixChanged();
        if (isWallpaperAnimEnable()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusWallpaperAnimControllerImpl-->".concat("onWallpaperSurfaceChanged which=" + i + " r=" + str));
            }
            if ((i & 2) != 0) {
                if (isScreenAnimDisable() && this.isCurLockscreenWppScaleSettingEnable && Intrinsics.areEqual(this.curWallpaperAnimController, getLockScreenWallpaperAnimController())) {
                    BuildersKt.launch$default(getKgdIoScope(), null, null, new C20532(null), 3);
                }
                BuildersKt.launch$default(getWallpaperAnimScope(), null, null, new AnonymousClass3(i, str, null), 3);
            }
        }
    }

    public final void refreshCurScale() {
        getLockScreenWallpaperAnimController().setCurScale((!this.isCurLockscreenWppScaleSettingEnable || this.isLiveWallpaperShownForLockscreen) ? 1.0f : 1.1f);
        KgdLogUtil.i(TAG, "refreshCurScale scale =" + getLockScreenWallpaperAnimController().getCurScale());
    }

    public final void refreshWallpaperInfoWhenSettingDisable() {
        BuildersKt.launch$default(getKgdIoScope(), null, null, new C20541(null), 3);
    }

    public final void refreshWppScaleSettingEnable() {
        Object objM10817constructorimpl;
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(Settings.Secure.getIntForUser(((Context) this.context.get()).getContentResolver(), KEY_LOCKSCREEN_WALLPAPER_SCALE_SETTING_ENABLE, 0, -2) == 1));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = bool;
        }
        boolean zBooleanValue = ((Boolean) objM10817constructorimpl).booleanValue();
        this.isCurLockscreenWppScaleSettingEnable = zBooleanValue;
        OplusWallpaperColorManager.INSTANCE.setLockscreenWppScaleSettingEnable(zBooleanValue);
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("refresh scale enable=", TAG, this.isCurLockscreenWppScaleSettingEnable);
    }

    @Override // com.android.systemui.keyguard.anim.IOplusWallpaperAnimController
    public void registerLockScreenWallpaperScaleListener(IOplusWallpaperAnimController.WallpaperScaleListener wallpaperScaleListener) {
        getLockScreenWallpaperAnimController().registerLockScreenWallpaperScaleListener(wallpaperScaleListener);
    }

    @Override // com.android.systemui.keyguard.anim.IOplusWallpaperAnimController
    public void removeLockScreenWallpaperScaleListener(IOplusWallpaperAnimController.WallpaperScaleListener wallpaperScaleListener) {
        getLockScreenWallpaperAnimController().removeLockScreenWallpaperScaleListener(wallpaperScaleListener);
    }

    public final void screenOnEvent() {
        if (isWallpaperAnimEnable()) {
            boolean z = ((KeyguardStateControllerImpl) this.kgdStateControl.get()).mShowing;
            boolean z2 = ((KeyguardStateControllerImpl) this.kgdStateControl.get()).mKeyguardGoingAway;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("OplusWallpaperAnimControllerImpl-->", "SystemUi--Keyguard", TextFieldImplKt$$ExternalSyntheticOutline0.m("screenOnEvent isKeyguardShowing=", " goingAway=", " isUserSwitching=", z, z2), isUserSwitching());
            }
            if (isUserSwitching() || !z || z2) {
                return;
            }
            BuildersKt.launch$default(getWallpaperAnimScope(), null, null, new C20552(null), 3);
        }
    }

    public final void selectWalllpaperUnlockStart() {
        if (isWallpaperAnimEnable()) {
            BuildersKt.launch$default(getWallpaperAnimScope(), null, null, new C20561(null), 3);
        }
    }

    public final void setLastUnlockWallpaperAnimTime(Pair<Long, Integer> pair) {
        this.lastUnlockWallpaperAnimTime = pair;
    }

    public final void setProcessStartWhenReboot(boolean z) {
        this.isProcessStartWhenReboot = z;
    }

    public final void setRefreshOnWallpaperVisiable(boolean z) {
        this.refreshOnWallpaperVisiable = z;
    }

    public final void setWallpaperVisiable(boolean z) {
        this.wallpaperVisiable = z;
    }

    public final void triggerKeyguardUnlockAnimEventEnd() {
        if (isWallpaperAnimEnable()) {
            BuildersKt.launch$default(getWallpaperAnimScope(), null, null, new OplusWallpaperAnimControllerImpl$unlockEventEnd$2(this, null), 3);
            return;
        }
        if (this.hasInitScaleSetting) {
            return;
        }
        synchronized (this.screenOnEventLock) {
            try {
                if (this.hasInitScaleSetting) {
                    screenOnEvent();
                } else {
                    this.needResendScreenOnEvent = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void triggerKeyguardUnlockAnimEventStart() {
        if (isWallpaperAnimEnable()) {
            DeviceProvisionedController deviceProvisionedController = this.mDeviceProvisionedController;
            OplusWallpaperAnimControllerImpl$deviceProvisionedListener$1 oplusWallpaperAnimControllerImpl$deviceProvisionedListener$1 = this.deviceProvisionedListener;
            DeviceProvisionedControllerImpl deviceProvisionedControllerImpl = (DeviceProvisionedControllerImpl) deviceProvisionedController;
            deviceProvisionedControllerImpl.getClass();
            deviceProvisionedControllerImpl.removeCallback((DeviceProvisionedController.DeviceProvisionedListener) oplusWallpaperAnimControllerImpl$deviceProvisionedListener$1);
            if (this.lastUiState == SmoothTransitionController.SmoothTransitionUiState.PANORAMIC_AOD && this.curUiState == SmoothTransitionController.SmoothTransitionUiState.UNLOCK) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusWallpaperAnimControllerImpl-->panoramic aod to unlock, not anim");
                }
                BuildersKt.launch$default(getWallpaperAnimScope(), null, null, new OplusWallpaperAnimControllerImpl$unlockEventStart$2(this, null), 3);
                return;
            }
            boolean z = ((KeyguardStateControllerImpl) this.kgdStateControl.get()).mShowing;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("unlockEventStart isKgdShowing=", "OplusWallpaperAnimControllerImpl-->", "SystemUi--Keyguard", z);
            }
            if (z) {
                BuildersKt.launch$default(getWallpaperAnimScope(), null, null, new OplusWallpaperAnimControllerImpl$unlockEventStart$4(this, null), 3);
            }
        }
    }

    public final void triggerKeyguardUnlockByNoAnimEvent() {
        if (isWallpaperAnimEnable()) {
            BuildersKt.launch$default(getWallpaperAnimScope(), null, null, new C20571(null), 3);
        }
    }

    public final void tryHideLockScreenWallpaperAnimLayer() {
        Object objM10817constructorimpl;
        try {
            Companion companion = Companion;
            IWindowSession windowSession = WindowManagerGlobal.getWindowSession();
            ViewGroup windowRootView = ((NotificationShadeWindowController) this.nswc.get()).getWindowRootView();
            companion.sendWallpaperCommandSync(windowSession, windowRootView != null ? windowRootView.getWindowToken() : null, "oplus.wallpaper.hide", 0, 0, 0, null, false);
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("tryHideLockScreenWallpaperAnimLayer err=", thM10818exceptionOrNullimpl.getMessage(), TAG);
        }
    }

    public final void updateLockscreenShownWallpaperAlpha(float f) {
        Unit unit;
        SurfaceControl surfaceControl;
        if (this.lockScreenShownWallpaperAlpha != f && SmoothTransitionController.Companion.isPanoramicAodEnable((Context) this.context.get()) && ((OplusLockScreenWallpaperController) this.oplusLockScreenWallpaperController.get()).isThirdLiveWallpaperForLockscreenScene()) {
            try {
                OplusWindowInfo oplusWindowInfo = (OplusWindowInfo) this._lockScreenWallpaperWindowInfoFlow.getValue();
                if (oplusWindowInfo == null || (surfaceControl = oplusWindowInfo.mSurfaceControl) == null) {
                    unit = null;
                } else {
                    if (surfaceControl.isValid()) {
                        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                        transaction.setAlpha(surfaceControl, f);
                        transaction.applyAsyncUnsafe();
                        this.lockScreenShownWallpaperAlpha = f;
                        if (f == 0.0f || f == 1.0f) {
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                Log.d("SystemUi--Keyguard", "OplusWallpaperAnimControllerImpl-->".concat("updateLockscreenShownWallpaperAlpha newAlpha=" + f));
                            }
                        }
                    }
                    unit = Unit.INSTANCE;
                }
                Result.m10817constructorimpl(unit);
            } catch (Throwable th) {
                Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final void updateWallpaperWindowZoomOut(float f, String str) {
        ViewGroup windowRootView = ((NotificationShadeWindowController) this.nswc.get()).getWindowRootView();
        IBinder windowToken = windowRootView != null ? windowRootView.getWindowToken() : null;
        Companion.getClass();
        float fConvertZoomOutByScale = Companion.convertZoomOutByScale(f);
        if (windowToken != null) {
            getWallpaperManager().setWallpaperZoomOut(windowToken, fConvertZoomOutByScale);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            boolean z = windowToken != null;
            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("updateWallpaperWindowZoomOut: scaleTo=", f, " zoomOut=", fConvertZoomOutByScale, " hasToken=");
            sbM.append(z);
            sbM.append(" reason=");
            sbM.append(str);
            Log.d("SystemUi--Keyguard", "OplusWallpaperAnimControllerImpl-->".concat(sbM.toString()));
        }
    }
}
