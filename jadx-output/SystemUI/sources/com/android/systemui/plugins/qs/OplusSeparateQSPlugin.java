package com.android.systemui.plugins.qs;

import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.database.ContentObserver;
import android.graphics.PointF;
import android.graphics.Rect;
import android.net.Uri;
import android.os.IBinder;
import android.os.UserHandle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.ToastPlugin;
import com.android.systemui.plugins.annotations.ProtectedReturn;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import com.android.systemui.plugins.qs.IHostAbility;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.scenario.QSScenarioAnimListener;
import java.io.PrintWriter;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.Function;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProvidesInterface(action = "com.android.systemui.action.SEPARATE_QS_PLUGIN", version = 1)
/* loaded from: classes3.dex */
public interface OplusSeparateQSPlugin extends Plugin {
    public static final String ACTION = "com.android.systemui.action.SEPARATE_QS_PLUGIN";
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String DEFAULT_STATICS_TARGET = "";
    public static final int VERSION = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String ACTION = "com.android.systemui.action.SEPARATE_QS_PLUGIN";
        public static final String DEFAULT_STATICS_TARGET = "";
        public static final int VERSION = 1;

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
        @Deprecated
        public static void forceSyncBlurFraction(OplusSeparateQSPlugin oplusSeparateQSPlugin, float f) {
            OplusSeparateQSPlugin.super.forceSyncBlurFraction(f);
        }

        @ProtectedReturn(statement = "return -1;")
        @Deprecated
        public static int getVersion(OplusSeparateQSPlugin oplusSeparateQSPlugin) {
            return OplusSeparateQSPlugin.super.getVersion();
        }

        @Deprecated
        public static boolean isBlurFractionAnimationRunning(OplusSeparateQSPlugin oplusSeparateQSPlugin) {
            return OplusSeparateQSPlugin.super.isBlurFractionAnimationRunning();
        }

        @Deprecated
        public static boolean isFractionAnimationRunning(OplusSeparateQSPlugin oplusSeparateQSPlugin) {
            return OplusSeparateQSPlugin.super.isFractionAnimationRunning();
        }

        @Deprecated
        public static void onCreate(OplusSeparateQSPlugin oplusSeparateQSPlugin, Context context, Context context2) {
            OplusSeparateQSPlugin.super.onCreate(context, context2);
        }

        @Deprecated
        public static void onDestroy(OplusSeparateQSPlugin oplusSeparateQSPlugin) {
            OplusSeparateQSPlugin.super.onDestroy();
        }

        @Deprecated
        public static boolean syncBlurFractionFromExternal(OplusSeparateQSPlugin oplusSeparateQSPlugin, float f) {
            return OplusSeparateQSPlugin.super.syncBlurFractionFromExternal(f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface IStub {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class DefaultImpls {
            @Deprecated
            public static void cancelBrightnessMirrorFadeAnimation(IStub iStub) {
                IStub.super.cancelBrightnessMirrorFadeAnimation();
            }

            @Deprecated
            public static void startWaitAction(IStub iStub) {
                IStub.super.startWaitAction();
            }

            @Deprecated
            public static void stopHorizontalSlideSwitchOnCollapse(IStub iStub) {
                IStub.super.stopHorizontalSlideSwitchOnCollapse();
            }

            @Deprecated
            public static void stopWaitAction(IStub iStub) {
                IStub.super.stopWaitAction();
            }
        }

        static /* synthetic */ void registerReceiver$default(IStub iStub, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Executor executor, UserHandle userHandle, int i, String str, int i2, Object obj) {
            if (obj != null) {
                Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: registerReceiver");
                return;
            }
            if ((i2 & 4) != 0) {
                executor = null;
            }
            if ((i2 & 8) != 0) {
                userHandle = null;
            }
            if ((i2 & 16) != 0) {
                i = 2;
            }
            if ((i2 & 32) != 0) {
                str = null;
            }
            iStub.registerReceiver(broadcastReceiver, intentFilter, executor, userHandle, i, str);
        }

        static /* synthetic */ void showBrightnessDialog$default(IStub iStub, QSBrightness qSBrightness, View view, boolean z, int i, Object obj) {
            if (obj != null) {
                Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: showBrightnessDialog");
                return;
            }
            if ((i & 4) != 0) {
                z = false;
            }
            iStub.showBrightnessDialog(qSBrightness, view, z);
        }

        static /* synthetic */ Function showDialog$default(IStub iStub, Context context, View view, boolean z, DetailAdapter detailAdapter, String str, int i, Object obj) {
            if (obj != null) {
                Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: showDialog");
                return null;
            }
            if ((i & 16) != 0) {
                str = "";
            }
            return iStub.showDialog(context, view, z, detailAdapter, str);
        }

        static /* synthetic */ void showVolumeDialog$default(IStub iStub, QSVolume qSVolume, Object obj, boolean z, int i, Object obj2) {
            if (obj2 != null) {
                Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: showVolumeDialog");
                return;
            }
            if ((i & 4) != 0) {
                z = false;
            }
            iStub.showVolumeDialog(qSVolume, obj, z);
        }

        void addFullScreenChangedCallback(ISysUiStateListener iSysUiStateListener);

        void addKeyguardShowingChangedCallback(Function0 function0);

        QSFgs bindFgs();

        QSGuide bindGuideProvider();

        QSPrivary bindPrivary();

        QSBrightness bindQSBrightness(ViewGroup viewGroup, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener);

        QSElement bindQSElement(String str, Context context);

        QSFakeStatusElement bindQSFakeElement(String str, Context context);

        QSHostWrapper bindQSHost();

        IQSPanelPluginScanner bindQSPanelPluginScanner();

        QSTileQueryHelper bindQSTileQueryHelper();

        QSVolume bindQSVolume();

        QSQuickEntrance bindQuickEntrance();

        void bindScenarioView(ViewGroup viewGroup);

        SepQSTileQueryHelper bindSepQSTileQueryHelper();

        ToastPlugin.Toast bindSystemUIToast(Context context, CharSequence charSequence);

        boolean canSlideHToQSOnStatusBar(PointF pointF);

        default void cancelBrightnessMirrorFadeAnimation() {
        }

        LogBuffer createLogBuffer(String str, int i);

        void forceStopMotionBlur(boolean z);

        Context getCurrentUserContext(Context context);

        List<String> getInitQsSettingsState(int i);

        int getInitialDisplayDensity();

        String getMediaSwitchItemText(Context context);

        boolean getNtIsFullCollapsed();

        boolean getOneHandedEnable();

        float getQSPanelViewTranslationX();

        Boolean getScenarioPreviewState(String str);

        Rect getScreenHoleRect(Context context);

        SharedPreferences getSharedPreferences(String str, int i, int i2);

        boolean getUseMotionBlur();

        void gpuBoomForTouchEvent(MotionEvent motionEvent);

        boolean hasScenario();

        boolean isCenterHole();

        boolean isDeviceProvisioned();

        boolean isDraggingX();

        boolean isInXOverscroll();

        boolean isKeyguardOccluded();

        boolean isKeyguardShowing();

        boolean isLeftHole();

        boolean isRightHole();

        void notifyEnableShowTileNameChange(boolean z);

        void notifyScenarioGuideState(String str);

        void notifySeparateQSEndMotionEvent(float f, boolean z);

        void notifyStatusbarState(boolean z);

        void onAZoneHeightChanged(int i);

        void onQsClosingBegin();

        void onQsClosingEnd();

        void onReloadQSRootView();

        void performHapticFeedback(boolean z);

        void postQSRunnableDismissingKeyguard(Runnable runnable);

        void registerDialogDismissListener(Dialog dialog, Runnable runnable);

        void registerForUserSwitch(Context context, Uri uri, boolean z, ContentObserver contentObserver);

        void registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Executor executor, UserHandle userHandle, int i, String str);

        void registerScenarioAnimationCallback();

        void removeFullScreenChangedCallback(ISysUiStateListener iSysUiStateListener);

        void removeKeyguardShowingChangedCallback();

        void requestQsScrollBoost(boolean z);

        void restrainNavigationBarInvertColor(boolean z);

        void setScenarioPreviewState(String str, boolean z);

        void showBrightnessDialog(QSBrightness qSBrightness, View view, boolean z);

        Function<Boolean, Boolean> showDialog(Context context, View view, boolean z, DetailAdapter detailAdapter, String str);

        void showMediaSwitchDialog(Context context, View view);

        void showVolumeDialog(QSVolume qSVolume, Object obj, boolean z);

        default void startWaitAction() {
        }

        default void stopHorizontalSlideSwitchOnCollapse() {
        }

        default void stopWaitAction() {
        }

        void trackingStart(View view);

        void unregister(Context context, ContentObserver contentObserver);

        void unregisterReceiver(BroadcastReceiver broadcastReceiver);

        void updateEditMode(boolean z);

        void updateSeparateBlurExpansion(float f, boolean z, boolean z2, float f2);

        void updateSeparateQSExpandState(boolean z);

        void updateSeparateQSExpansion(float f, boolean z, boolean z2, float f2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ISysUiStateListener {
        void onFullscreenStateChanged(boolean z);
    }

    static /* synthetic */ void collapseQSPanel$default(OplusSeparateQSPlugin oplusSeparateQSPlugin, boolean z, boolean z2, boolean z3, Function0 function0, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: collapseQSPanel");
            return;
        }
        if ((i & 8) != 0) {
            function0 = null;
        }
        oplusSeparateQSPlugin.collapseQSPanel(z, z2, z3, function0);
    }

    void addScenarioAnimatorCallback(QSScenarioAnimListener qSScenarioAnimListener);

    String backupTiles();

    void bindStub(IStub iStub);

    void clickTile(ComponentName componentName);

    void closeCustomize(boolean z);

    void collapseQSPanel(boolean z, boolean z2, boolean z3, Function0 function0);

    void disable(int i, int i2, int i3, boolean z);

    boolean dispatchTouchEvent(MotionEvent motionEvent);

    void dump(PrintWriter printWriter, String[] strArr);

    void endPagerFlingAnimation();

    void expandQSPanel(boolean z, boolean z2);

    void flingToScenario(boolean z);

    default void forceSyncBlurFraction(float f) {
    }

    Float getBlurFraction();

    int getBrightnessMirrorLayout();

    IBinder getExcludeWindowTokens();

    Triple<List<View>, List<View>, List<View>> getExtraAnimationViews();

    Float getFirstElementShowDistance();

    IHostAbility.LayoutConstraint getLayoutConstraint(Context context, SpanSize spanSize, boolean z);

    List<ViewGroup> getQSContainers();

    Rect getQSPageViewArea();

    Pair<List<Rect>, List<Rect>> getQSScrollXHotZone();

    SepTileSpecRepository getSepTileSpecRepository();

    View getSeparateQsFakeView();

    View getStatusBarContainer();

    Integer getStatusBarTopSpacing();

    void handleIgnoreParentBoundsForScroll(boolean z);

    boolean isAnimationRunningInSeqEvent();

    default boolean isBlurFractionAnimationRunning() {
        return false;
    }

    boolean isClosing();

    boolean isCustomizing();

    default boolean isFractionAnimationRunning() {
        return false;
    }

    boolean isFullyCollapsed();

    boolean isFullyExpanded();

    boolean isQsAnimationRunning();

    boolean isQsVisible();

    void notifyScenarioGuideState(String str);

    boolean onBackPressed();

    View onCreateQSPanelView(ViewGroup viewGroup);

    void onInputFocusTransfer(boolean z, boolean z2, float f);

    void onSeparateModeChange(boolean z);

    void onSystemIconScaleChanged(float f);

    void onUserRemoved(int i);

    void releaseAllSpring();

    void removeScenarioAnimatorCallback(QSScenarioAnimListener qSScenarioAnimListener);

    void restoreTiles();

    void setClipToPaddingForScroll(boolean z);

    void setScreenShotClick();

    void setTouchAndAnimationDisabled(boolean z);

    void showQSTip();

    default boolean syncBlurFractionFromExternal(float f) {
        return true;
    }
}
