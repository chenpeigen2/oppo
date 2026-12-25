package com.oplus.systemui.keyguard;

import android.content.Context;
import android.content.res.Resources;
import android.hardware.display.OplusDisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.util.Log;
import android.util.PrintWriterPrinter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowManagerGlobal;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.OplusKeyguardServiceEx;
import com.android.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationController;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.android.systemui.qs.composefragment.FrameLayoutTouchPassthrough;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor;
import com.android.systemui.settings.UserFileManager;
import com.android.systemui.shade.OplusNotificationShadeWindowControllerEx;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.phone.KeyguardNearbyUnlockController;
import com.oplus.keyguard.KeyguardVFXController;
import com.oplus.keyguard.utils.AODNotificationDebugUtil;
import com.oplus.onehanded.OneHandedConstant;
import com.oplus.systemui.KeyguardRotationTransitionController;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.aod.sensor.backlight.OplusPanoramicAODLightController;
import com.oplus.systemui.aod.stat.controller.OplusPanoramicAodStatControllerImpl;
import com.oplus.systemui.common.util.CoreComponentUtil;
import com.oplus.systemui.common.util.MemoryUtil;
import com.oplus.systemui.common.util.ViewUtil;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplus.systemui.keyguard.clockstyle.OplusKeyguardStyleBaseUIControllerImpl;
import com.oplus.systemui.keyguard.gradientmask.OplusKeyguardGradientMaskController;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.notification.aon.AonAuthManager;
import com.oplus.systemui.preventmode.OplusPreventModeData;
import com.oplus.systemui.util.SettingsStyleDataUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.blurability.screenshot.OplusScreenshotHelper;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.memory.ThreadUtil;
import dagger.Lazy;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKeyguardServiceExImpl extends OplusKeyguardServiceEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusKeyguardServiceExI";
    private final Context context;
    private final Lazy gradientMaskController;
    private final Lazy keyguardNearbyUnlockController;
    private final Lazy keyguardStyleClockController;
    private final Lazy oplusKeyguardStyleBaseUIController;
    private final Lazy oplusKgdTransitionAnimationController;
    private final Lazy oplusNotificationShadeWindowControllerEx;
    private final Lazy oplusPanoramicAodStatControllerEx;
    private final Lazy userFileManagerImpl;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardServiceExImpl$dumpPhaseTwo$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ int $luxRank;
        public /* synthetic */ OplusKeyguardServiceExImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ((OplusPanoramicAodStatControllerImpl) this.this$0.oplusPanoramicAodStatControllerEx.get()).onBrightnessLevelChanged(this.$luxRank);
        }
    }

    public OplusKeyguardServiceExImpl(Context context, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, Lazy lazy7, Lazy lazy8) {
        this.context = context;
        this.keyguardNearbyUnlockController = lazy;
        this.oplusKgdTransitionAnimationController = lazy2;
        this.oplusNotificationShadeWindowControllerEx = lazy3;
        this.oplusKeyguardStyleBaseUIController = lazy4;
        this.keyguardStyleClockController = lazy5;
        this.userFileManagerImpl = lazy6;
        this.oplusPanoramicAodStatControllerEx = lazy7;
        this.gradientMaskController = lazy8;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardServiceEx
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(fileDescriptor, printWriter, strArr);
        if (strArr != null) {
            try {
            } catch (IOException e) {
                Log.e(TAG, "dump error IOException: " + e.getMessage());
            } catch (Exception e2) {
                Log.e(TAG, "dump error Exception: " + e2.getMessage());
            }
            if (strArr.length == 0) {
                return;
            }
            if (strArr.length == 1) {
                dumpPhaseOne(strArr, printWriter, fileDescriptor);
                return;
            }
            if (strArr.length == 2) {
                dumpPhaseTwo(printWriter, strArr);
                return;
            }
            if (strArr.length == 3) {
                dumpPhaseThree(strArr, printWriter, fileDescriptor);
                return;
            }
            ((KeyguardNearbyUnlockController) this.keyguardNearbyUnlockController.get()).dump(strArr, printWriter, fileDescriptor);
        }
    }

    public final void dumpPhaseOne(String[] strArr, PrintWriter printWriter, FileDescriptor fileDescriptor) throws NoSuchFieldException {
        int i = 0;
        if ("tracing_all_thread".equals(strArr[0])) {
            ArrayList arrayList = new ArrayList();
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ThreadUtil.enableThreadTracing(printWriter, ((HandlerThread) obj).getLooper());
            }
            return;
        }
        if ("pictorial".equals(strArr[0])) {
            ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).dump(printWriter, strArr);
            return;
        }
        if ("aon_rule".equals(strArr[0])) {
            ((AonAuthManager) DependencyEx.sDependency.getDependency(AonAuthManager.class)).dump(fileDescriptor, printWriter);
            return;
        }
        if ("memory".equals(strArr[0])) {
            Context context = this.context;
            try {
                SystemClock.elapsedRealtime();
                MemoryUtil.dumpNotification(context, printWriter);
                try {
                    printWriter.println("\nDump QSPanel");
                    ArrayList arrayList2 = new ArrayList();
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        ((CurrentTilesInteractor) obj2).dump(printWriter, null);
                    }
                } catch (Exception e) {
                    Log.e("BaseUtil", "dumpQSPanel: Exception ", e);
                }
                MemoryUtil.dumpKeyguard(context, printWriter);
                Runtime.getRuntime().gc();
                CoreComponentUtil.dump(printWriter);
                Runtime.getRuntime().gc();
                ViewUtil.dumpCoreViewObjects(printWriter);
                return;
            } catch (Exception e2) {
                Log.e("BaseUtil", "dump: Exception ", e2);
                return;
            }
        }
        if ("prevent_mode_data".equals(strArr[0])) {
            OplusPreventModeData.Companion.getInstance(this.context).dump(fileDescriptor, printWriter);
        }
        if ("debug_info".equals(strArr[0])) {
            printWriter.println("KeyguardService----DebugInfo：");
            printWriter.println("\tdeviceName: " + Build.BRAND + "--" + Build.MODEL);
            KeyguardFeatureOption.INSTANCE.getClass();
            boolean zIsSupportOpticalFps = KeyguardFeatureOption.isSupportOpticalFps();
            boolean zIsSupportUltrasonicFps = KeyguardFeatureOption.isSupportUltrasonicFps();
            boolean zIsSupportSidefps = KeyguardFeatureOption.isSupportSidefps();
            boolean zIsSupportBackTouchFingerprint = KeyguardFeatureOption.isSupportBackTouchFingerprint();
            boolean zIsLocalHBM = KeyguardFeatureOption.isLocalHBM();
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("\tfingerprintSupport: \n\t\tisSupportOpticalFps: ", "\n\t\tisSupportUltrasonicFps: ", "\n\t\tisSupportSidefps: ", zIsSupportOpticalFps, zIsSupportUltrasonicFps);
            KeyguardLogger$$ExternalSyntheticOutline0.m("\n\t\tisSupportBackTouchFingerprint: ", "\n\t\tisLocalHBM: ", sbM, zIsSupportSidefps, zIsSupportBackTouchFingerprint);
            OplusLockIconView$$ExternalSyntheticOutline0.m(sbM, zIsLocalHBM, printWriter);
            FeatureOption.INSTANCE.getClass();
            OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "\tisLightOs: ", FeatureOption.isLightOs());
            SmoothTransitionController.Companion companion = SmoothTransitionController.Companion;
            OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "\tisSupportPanoramicByPanelFeature: ", companion.getInstance(this.context).isSupportPanoramicByPanelFeature);
            OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "\tisSupportPanoramicAod: ", companion.getInstance(this.context).isSupportPanoramic);
            AodFeatureOption.INSTANCE.getClass();
            printWriter.println("\tisSupportRamLessAod: " + AodFeatureOption.isSupportRamLessAod());
            printWriter.println("\tisSupportLTPO1HzAOD: " + AodFeatureOption.isSupportLTPO1HzAOD());
            OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "\tisVideoModeAodSupport: ", AodFeatureOption.isVideoModeAodSupport());
        }
        if ("aod_display".equals(strArr[0])) {
            AODDisplayUtil.getInstance(this.context).dump(printWriter);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final void dumpPhaseThree(String[] strArr, PrintWriter printWriter, FileDescriptor fileDescriptor) throws NumberFormatException {
        final int i = 0;
        String str = strArr[0];
        if (!Intrinsics.areEqual(str, "debug")) {
            if (Intrinsics.areEqual(str, "smt")) {
                SmoothTransitionController.Companion.getInstance(this.context).dump(fileDescriptor, printWriter, strArr);
                return;
            }
            return;
        }
        final int i2 = 1;
        String str2 = strArr[1];
        switch (str2.hashCode()) {
            case -1597407777:
                if (str2.equals("touch_home")) {
                    int i3 = Integer.parseInt(strArr[2]);
                    KgdLogUtil.i("OplusAffordanceDebug", "simulate_home_key");
                    Handler handler = new Handler(Looper.getMainLooper());
                    Runnable runnable = new Runnable() { // from class: com.oplus.systemui.keyguard.OplusAffordanceDebug$simulateHomeKey$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            Object objM10817constructorimpl;
                            Object objM10817constructorimpl2;
                            switch (i) {
                                case 0:
                                    KgdLogUtil.i("OplusAffordanceDebug", "command: input keyevent 3");
                                    try {
                                        objM10817constructorimpl = Result.m10817constructorimpl(new ProcessBuilder("sh", "-c", "input keyevent 3").start());
                                    } catch (Throwable th) {
                                        objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                                    }
                                    Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                                    if (thM10818exceptionOrNullimpl != null) {
                                        OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("simulate_home_key failed: ", thM10818exceptionOrNullimpl.getMessage(), "OplusAffordanceDebug");
                                        break;
                                    }
                                    break;
                                default:
                                    int i4 = SystemProperties.getInt("debug_kgd_touch_start_x", OneHandedConstant.DEFAULT_SCREEN_WIDTH);
                                    int i5 = SystemProperties.getInt("debug_kgd_touch_start_y", 2560);
                                    int i6 = SystemProperties.getInt("debug_kgd_touch_end_x", OneHandedConstant.DEFAULT_SCREEN_WIDTH);
                                    int i7 = SystemProperties.getInt("debug_kgd_touch_end_y", 1960);
                                    int i8 = SystemProperties.getInt("debug_kgd_touch_duration", 400);
                                    StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("input swipe ", i4, i5, " ", " ");
                                    RectList$$ExternalSyntheticOutline0.m(i6, i7, " ", " ", sbM);
                                    sbM.append(i8);
                                    String string = sbM.toString();
                                    KgdLogUtil.i("OplusAffordanceDebug", "command: ".concat(string));
                                    try {
                                        objM10817constructorimpl2 = Result.m10817constructorimpl(new ProcessBuilder("sh", "-c", string).start());
                                    } catch (Throwable th2) {
                                        objM10817constructorimpl2 = Result.m10817constructorimpl(ResultKt.createFailure(th2));
                                    }
                                    Throwable thM10818exceptionOrNullimpl2 = Result.m10818exceptionOrNullimpl(objM10817constructorimpl2);
                                    if (thM10818exceptionOrNullimpl2 != null) {
                                        OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("quick_launch_start input swipe failed: ", thM10818exceptionOrNullimpl2.getMessage(), "OplusAffordanceDebug");
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    VarHandle.storeStoreFence();
                    handler.postDelayed(runnable, i3 * 1000);
                    break;
                }
                break;
            case -615190846:
                if (str2.equals("keep_aod_on")) {
                    AODDisplayUtil.getInstance(this.context).setKeepAodOn(Integer.parseInt(strArr[2]));
                    break;
                }
                break;
            case -485870056:
                if (str2.equals("aod_notification_delay")) {
                    try {
                        AODNotificationDebugUtil.sendNotificationDelay(Long.parseLong(strArr[2]));
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case -336287504:
                if (str2.equals("keep_kgd_on")) {
                    ((OplusNotificationShadeWindowControllerEx) this.oplusNotificationShadeWindowControllerEx.get()).setKeepKeyguardOn(Integer.parseInt(strArr[2]));
                    break;
                }
                break;
            case 668829160:
                if (str2.equals("quick_launch_start")) {
                    int i4 = Integer.parseInt(strArr[2]);
                    KgdLogUtil.i("OplusAffordanceDebug", "quick_launch_start");
                    Handler handler2 = new Handler(Looper.getMainLooper());
                    Runnable runnable2 = new Runnable() { // from class: com.oplus.systemui.keyguard.OplusAffordanceDebug$simulateHomeKey$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            Object objM10817constructorimpl;
                            Object objM10817constructorimpl2;
                            switch (i2) {
                                case 0:
                                    KgdLogUtil.i("OplusAffordanceDebug", "command: input keyevent 3");
                                    try {
                                        objM10817constructorimpl = Result.m10817constructorimpl(new ProcessBuilder("sh", "-c", "input keyevent 3").start());
                                    } catch (Throwable th) {
                                        objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                                    }
                                    Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                                    if (thM10818exceptionOrNullimpl != null) {
                                        OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("simulate_home_key failed: ", thM10818exceptionOrNullimpl.getMessage(), "OplusAffordanceDebug");
                                        break;
                                    }
                                    break;
                                default:
                                    int i42 = SystemProperties.getInt("debug_kgd_touch_start_x", OneHandedConstant.DEFAULT_SCREEN_WIDTH);
                                    int i5 = SystemProperties.getInt("debug_kgd_touch_start_y", 2560);
                                    int i6 = SystemProperties.getInt("debug_kgd_touch_end_x", OneHandedConstant.DEFAULT_SCREEN_WIDTH);
                                    int i7 = SystemProperties.getInt("debug_kgd_touch_end_y", 1960);
                                    int i8 = SystemProperties.getInt("debug_kgd_touch_duration", 400);
                                    StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("input swipe ", i42, i5, " ", " ");
                                    RectList$$ExternalSyntheticOutline0.m(i6, i7, " ", " ", sbM);
                                    sbM.append(i8);
                                    String string = sbM.toString();
                                    KgdLogUtil.i("OplusAffordanceDebug", "command: ".concat(string));
                                    try {
                                        objM10817constructorimpl2 = Result.m10817constructorimpl(new ProcessBuilder("sh", "-c", string).start());
                                    } catch (Throwable th2) {
                                        objM10817constructorimpl2 = Result.m10817constructorimpl(ResultKt.createFailure(th2));
                                    }
                                    Throwable thM10818exceptionOrNullimpl2 = Result.m10818exceptionOrNullimpl(objM10817constructorimpl2);
                                    if (thM10818exceptionOrNullimpl2 != null) {
                                        OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("quick_launch_start input swipe failed: ", thM10818exceptionOrNullimpl2.getMessage(), "OplusAffordanceDebug");
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    VarHandle.storeStoreFence();
                    handler2.postDelayed(runnable2, i4 * 1000);
                    break;
                }
                break;
        }
    }

    public final void dumpPhaseTwo(PrintWriter printWriter, String[] strArr) throws NoSuchFieldException, Resources.NotFoundException, NumberFormatException {
        int i = 0;
        if (Intrinsics.areEqual(strArr[0], "dynamicMixColorBlurRadius")) {
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strArr[1]);
            if (intOrNull == null || intOrNull.intValue() < 0) {
                printWriter.println("Usage: dynamicMixColorBlurRadius <non-negative integer>");
                return;
            }
            ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockController.get()).setLiveWallpaperBlurRadius(intOrNull.intValue());
            printWriter.println("live wallpaper blur radius: " + intOrNull);
            return;
        }
        if ("aod_brightness_debug".equals(strArr[0])) {
            int i2 = Integer.parseInt(strArr[1]);
            float maxScreenBrightness = OplusPanoramicAODLightController.Companion.getMaxScreenBrightness();
            new OplusPanoramicAODLightController(this.context);
            AODDisplayUtil.getInstance(((CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class)).getNotificationShadeWindowView().getContext()).setDozeScreenBrightnessForDebug(OplusDisplayManager.getInstance().getNitFromBrightness(0, (i2 * maxScreenBrightness) / 255.0f), i2);
            return;
        }
        if ("aod_lux_debug".equals(strArr[0])) {
            int i3 = Integer.parseInt(strArr[1]);
            int iAodLuxToLevel = new OplusPanoramicAODLightController(this.context).aodLuxToLevel(i3);
            float fAodLuxToNit = new OplusPanoramicAODLightController(this.context).aodLuxToNit(i3);
            if (iAodLuxToLevel == -1) {
                return;
            }
            AODDisplayUtil.getInstance(((CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class)).getNotificationShadeWindowView().getContext()).setDozeScreenBrightnessForDebug(fAodLuxToNit, iAodLuxToLevel);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.$luxRank = i3;
            VarHandle.storeStoreFence();
            AodThreadUtil.runOnWorkThread(anonymousClass1);
            return;
        }
        if ("dump_thread".equals(strArr[0])) {
            ThreadUtil threadUtil = new ThreadUtil();
            String str = strArr[1];
            if ("main".equals(str)) {
                printWriter.println("Dump SystemUI UI-Thread");
                Looper.getMainLooper().dump(new PrintWriterPrinter(printWriter), "");
                return;
            }
            Thread threadByName = threadUtil.getThreadByName(str);
            if (threadByName != null) {
                printWriter.println("Dump thread for " + str);
                printWriter.println(ThreadUtil.threadToString(threadByName));
                if (threadByName instanceof HandlerThread) {
                    ((HandlerThread) threadByName).getLooper().dump(new PrintWriterPrinter(printWriter), "");
                    return;
                }
            }
            printWriter.println("");
            ArrayList arrayList = new ArrayList();
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                printWriter.println(ThreadUtil.threadToString((HandlerThread) obj));
            }
            return;
        }
        View view = null;
        Looper looper = null;
        if ("tracing_thread".equals(strArr[0])) {
            ThreadUtil threadUtil2 = new ThreadUtil();
            String str2 = strArr[1];
            if ("main".equals(str2)) {
                looper = Looper.getMainLooper();
            } else {
                Thread threadByName2 = threadUtil2.getThreadByName(str2);
                if (threadByName2 == null) {
                    printWriter.println("Can not find out thread");
                    return;
                } else if (!threadByName2.isAlive()) {
                    printWriter.println("Thread has died");
                    return;
                } else if (threadByName2 instanceof HandlerThread) {
                    looper = ((HandlerThread) threadByName2).getLooper();
                }
            }
            ThreadUtil.enableThreadTracing(printWriter, looper);
            return;
        }
        if ("internal_switch".equals(strArr[0])) {
            LogUtil.updateInternal(strArr[1]);
            return;
        }
        if (!"window".equals(strArr[0])) {
            if ("vfx".equals(strArr[0])) {
                KeyguardVFXController.Companion.getInstance(this.context).dump(printWriter, strArr);
            }
            if ("backgesturelog".equals(strArr[0])) {
                ((OplusNotificationShadeWindowControllerEx) this.oplusNotificationShadeWindowControllerEx.get()).dump(printWriter, strArr);
            }
            if ("affordancelog".equals(strArr[0])) {
                ((OplusKeyguardStyleBaseUIControllerImpl) this.oplusKeyguardStyleBaseUIController.get()).dump(printWriter, strArr);
            }
            if ("getPersonalityData".equals(strArr[0])) {
                SettingsStyleDataUtil.dump(printWriter, "secondary".equals(strArr[1]), (UserFileManager) this.userFileManagerImpl.get());
            }
            if ("gradientMask".equals(strArr[0])) {
                boolean zAreEqual = Intrinsics.areEqual(strArr[1], "disable");
                Lazy lazy = this.gradientMaskController;
                if (zAreEqual) {
                    ((OplusKeyguardGradientMaskController) lazy.get()).disableMask();
                } else {
                    ((OplusKeyguardGradientMaskController) lazy.get()).enableMask();
                }
            }
            if ("debugSettingsStyleDataLog".equals(strArr[0])) {
                boolean z = Boolean.parseBoolean(strArr[1]);
                SettingsStyleDataUtil.setDebugLog(z);
                printWriter.println("SettingsStyleDataUtil debug log: ".concat(z ? FrameLayoutTouchPassthrough.COL_CLIP_ENABLED : "disabled"));
                return;
            }
            return;
        }
        ViewUtil viewUtil = new ViewUtil();
        String str3 = strArr[1];
        ArrayList windowViews = WindowManagerGlobal.getInstance().getWindowViews();
        int size2 = windowViews.size();
        while (true) {
            if (i >= size2) {
                break;
            }
            Object obj2 = windowViews.get(i);
            i++;
            View view2 = (View) obj2;
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (layoutParams != null && (layoutParams instanceof WindowManager.LayoutParams) && str3.equals(((WindowManager.LayoutParams) layoutParams).getTitle().toString())) {
                view = view2;
                break;
            }
        }
        if (view == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) view.getLayoutParams();
        printWriter.println("\nDump Winow : " + ((Object) layoutParams2.getTitle()));
        printWriter.println(layoutParams2.toString());
        printWriter.println("-------------------------------------------------------------------------------------");
        viewUtil.dumpViewHierarchy("", printWriter, view, arrayList2);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardServiceEx
    public OplusKgdTransitionAnimationController getOplusKgdTransitionAnimationController() {
        return (OplusKgdTransitionAnimationController) this.oplusKgdTransitionAnimationController.get();
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardServiceEx
    public final void onScreenTurnedOn() {
        KgdLogUtil.i(TAG, "[onScreenTurnedOn] needCheckPureBlack");
        OplusScreenshotHelper.INSTANCE.needCheckPureBlack(2000L);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardServiceEx
    public final void onStartedGoingToSleep(int i) {
        AODDisplayUtil.getInstance(this.context).setOriginalSleepReason(i);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardServiceEx
    public void onTransitionConsumed(IBinder iBinder, boolean z) {
        KeyguardRotationTransitionController keyguardRotationTransitionController = KeyguardRotationTransitionController.getInstance(this.context);
        Boolean bool = keyguardRotationTransitionController.mKeyguardScreenRotationAllowed;
        KeyguardRotationTransitionController.AnonymousClass1 anonymousClass1 = keyguardRotationTransitionController.mUpdateUiStateTask;
        if (bool.booleanValue()) {
            if (LogUtil.getNormalDebug()) {
                StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("onTransitionConsumed: ", " hasDelayState: ", z);
                sbM.append(keyguardRotationTransitionController.mHasDelayState);
                sbM.append(" hasDelayUiStateTask: ");
                sbM.append(keyguardRotationTransitionController.mHasDelayUiStateTask);
                sbM.append(" hasDelayLockScreenStateTask: ");
                sbM.append(keyguardRotationTransitionController.mHasDelayLockScreenStateTask);
                KgdLogUtil.d("KeyguardRotationTransitionController", sbM.toString());
            }
            keyguardRotationTransitionController.mPlayingChangeTransition = Boolean.valueOf(!z);
            if (z && keyguardRotationTransitionController.mHasDelayState) {
                keyguardRotationTransitionController.mHasDelayState = false;
                Handler handler = keyguardRotationTransitionController.mHandler;
                if (handler.hasCallbacks(anonymousClass1)) {
                    handler.removeCallbacks(anonymousClass1);
                    handler.post(anonymousClass1);
                } else if (keyguardRotationTransitionController.mHasDelayUiStateTask) {
                    handler.post(anonymousClass1);
                }
                keyguardRotationTransitionController.mHasDelayUiStateTask = false;
                keyguardRotationTransitionController.triggerUpdateLockScreenStateTask();
            }
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardServiceEx
    public void performNearbyUnlockKeyguard(long j, byte[] bArr) {
        ((KeyguardNearbyUnlockController) this.keyguardNearbyUnlockController.get()).performNearbyUnlockKeyguard(j, bArr);
    }
}
