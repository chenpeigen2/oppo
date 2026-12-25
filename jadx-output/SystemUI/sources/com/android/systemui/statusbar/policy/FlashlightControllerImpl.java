package com.android.systemui.statusbar.policy;

import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.OplusCameraManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.BroadcastSender;
import com.android.systemui.doze.DozeLogger$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticOutline0;
import com.android.systemui.qs.OplusFlashLightControllerEx;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.qs.deprecated.PagedTileLayout$2$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.FlashlightController;
import com.android.systemui.util.settings.SecureSettings;
import com.oplus.os.OplusBuild;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.flashlight.OplusFlashLightLevelHelper;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.util.FlashlightUsageDailyStatisticHelper;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class FlashlightControllerImpl implements FlashlightController {
    public static final AtomicInteger mStrengthMaxLevel = new AtomicInteger(0);
    public boolean mCameraDefaultLevel;
    public final AtomicReference mCameraId;
    public final CameraManager mCameraManager;
    public int mDefaultLevel;
    public final Executor mExecutor;
    public OplusFlashLightControllerEx mExt;
    public boolean mFlashlightEnabled;
    public int mFlashlightLevel;
    public final FlashlightMemoryLevelController mFlashlightMemoryLevelController;
    public final boolean mHasFlashlight;
    public boolean mIsSuperPowerSaveMode;
    public boolean mLevelAdjustSupport;
    public int mMemoryFlashlightLevel;
    public final SecureSettings mSecureSettings;
    public boolean mTorchAvailable;
    public final AnonymousClass2 mTorchCallback;
    public boolean mTorchLimited;
    public int mTorchValue;
    public final UserTracker.Callback mUserCallback;
    public boolean mUserInteraction;
    public boolean useNoLazy;
    public final ArrayList mListeners = new ArrayList(1);
    public final AtomicBoolean mTriggerOffByManual = new AtomicBoolean(false);

    public static void $r8$lambda$Tg52KqU0V7WN8YyLdqR6Wubie2M(FlashlightControllerImpl flashlightControllerImpl) {
        StringBuilder sb = new StringBuilder("tryInitCamera: mCameraId = ");
        sb.append(flashlightControllerImpl.mCameraId);
        sb.append(" mHasFlashlight");
        boolean z = flashlightControllerImpl.mHasFlashlight;
        ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_QS, "FlashlightController", sb, z);
        if (z && flashlightControllerImpl.mCameraId.get() == null) {
            try {
                flashlightControllerImpl.mCameraId.set(flashlightControllerImpl.getCameraId());
                if (flashlightControllerImpl.mCameraId.get() != null) {
                    flashlightControllerImpl.mCameraManager.registerTorchCallback(flashlightControllerImpl.mExecutor, flashlightControllerImpl.mTorchCallback);
                }
            } catch (Throwable th) {
                Log.e("FlashlightController", "Couldn't initialize.", th);
            }
        }
    }

    /* renamed from: -$$Nest$mupdateFlashlightLevel, reason: not valid java name */
    public static void m6850$$Nest$mupdateFlashlightLevel(FlashlightControllerImpl flashlightControllerImpl, int i) {
        EdgeBackGestureHandler$$ExternalSyntheticOutline0.m(flashlightControllerImpl.mFlashlightLevel, LogUtil.TAG_QS, "FlashlightController", ListPopupWindow$$ExternalSyntheticOutline0.m(i, "updateFlashlightLevel newLightLevel=", " mFlashlightLevel= "));
        if (i != 0) {
            FlashlightUsageDailyStatisticHelper.INSTANCE.getClass();
            FlashlightUsageDailyStatisticHelper.recordFlashlightOnLevelIfNeed(i);
        }
        if (flashlightControllerImpl.mFlashlightLevel != i) {
            flashlightControllerImpl.mFlashlightLevel = i;
            flashlightControllerImpl.dispatchIntValueListeners(3, i);
            flashlightControllerImpl.getOplusFlashLightControllerEx().onFlashlightLevelChanged(i);
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [com.android.systemui.statusbar.policy.FlashlightControllerImpl$2] */
    public FlashlightControllerImpl(DumpManager dumpManager, CameraManager cameraManager, Executor executor, SecureSettings secureSettings, BroadcastSender broadcastSender, FlashlightMemoryLevelController flashlightMemoryLevelController, PackageManager packageManager) {
        int i = 0;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.useNoLazy = false;
        this.mFlashlightLevel = 0;
        this.mMemoryFlashlightLevel = 0;
        this.mDefaultLevel = 0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserCallback = anonymousClass1;
        this.mTorchCallback = new CameraManager.TorchCallback() { // from class: com.android.systemui.statusbar.policy.FlashlightControllerImpl.2
            private void setCameraAvailable(boolean z) {
                boolean z2;
                synchronized (FlashlightControllerImpl.this) {
                    FlashlightControllerImpl flashlightControllerImpl = FlashlightControllerImpl.this;
                    z2 = flashlightControllerImpl.mTorchAvailable != z;
                    flashlightControllerImpl.mTorchAvailable = z;
                }
                if (z2) {
                    Log.d("FlashlightController", "dispatchAvailabilityChanged(" + z + ")");
                    FlashlightControllerImpl.this.dispatchListeners(2, z);
                }
            }

            private void setTorchMode(boolean z) {
                boolean z2;
                int defaultLightLevel;
                synchronized (FlashlightControllerImpl.this) {
                    FlashlightControllerImpl flashlightControllerImpl = FlashlightControllerImpl.this;
                    z2 = flashlightControllerImpl.mFlashlightEnabled != z;
                    flashlightControllerImpl.mFlashlightEnabled = z;
                }
                if (z2) {
                    Log.d("FlashlightController", "dispatchModeChanged(" + z + ")");
                    FlashlightControllerImpl flashlightControllerImpl2 = FlashlightControllerImpl.this;
                    if (flashlightControllerImpl2.mFlashlightEnabled) {
                        flashlightControllerImpl2.mTriggerOffByManual.set(false);
                    }
                    FlashlightControllerImpl.this.dispatchListeners(1, z);
                }
                if (z2) {
                    FlashlightControllerImpl flashlightControllerImpl3 = FlashlightControllerImpl.this;
                    if (flashlightControllerImpl3.mLevelAdjustSupport) {
                        flashlightControllerImpl3.getOplusFlashLightControllerEx().collectQsFlashlightStatusEvent(FlashlightControllerImpl.this.mFlashlightLevel, z);
                        FlashlightControllerImpl flashlightControllerImpl4 = FlashlightControllerImpl.this;
                        if (!z) {
                            FlashlightControllerImpl.m6850$$Nest$mupdateFlashlightLevel(flashlightControllerImpl4, 0);
                            return;
                        }
                        if (flashlightControllerImpl4.mTorchLimited && FeatureOption.isSupportMultiModeFlashLight) {
                            int defaultLightLevel2 = OplusFlashLightLevelHelper.getDefaultLightLevel();
                            int defaultLightLevel3 = OplusFlashLightLevelHelper.getDefaultLightLevel();
                            int i2 = FlashlightControllerImpl.this.mTorchValue;
                            int i3 = defaultLightLevel3 - 1;
                            if ((i3 / 5) + 1 > i2 - 1) {
                                defaultLightLevel3 = (i3 % 5) + ((i2 - 2) * 5) + 1;
                            }
                            defaultLightLevel = Math.min(defaultLightLevel2, defaultLightLevel3);
                        } else {
                            defaultLightLevel = OplusFlashLightLevelHelper.getDefaultLightLevel();
                        }
                        FlashlightControllerImpl flashlightControllerImpl5 = FlashlightControllerImpl.this;
                        if (flashlightControllerImpl5.mCameraDefaultLevel) {
                            defaultLightLevel = flashlightControllerImpl5.mDefaultLevel;
                        }
                        int i4 = flashlightControllerImpl5.mMemoryFlashlightLevel;
                        if (i4 == 0 || i4 == defaultLightLevel) {
                            FlashlightControllerImpl.m6850$$Nest$mupdateFlashlightLevel(flashlightControllerImpl5, defaultLightLevel);
                            return;
                        }
                        if ((flashlightControllerImpl5.mTorchLimited || flashlightControllerImpl5.mIsSuperPowerSaveMode) && i4 >= defaultLightLevel) {
                            FlashlightControllerImpl.m6850$$Nest$mupdateFlashlightLevel(flashlightControllerImpl5, defaultLightLevel);
                            return;
                        }
                        String clientPackage = OplusCameraManager.getInstance().getClientPackage();
                        if (LogUtil.getNormalDebug()) {
                            FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("handleWithMemoryLevel clientPackage = ", clientPackage, LogUtil.TAG_QS, "FlashlightController");
                        }
                        if (clientPackage != null && (clientPackage.contains("com.android.server.telecom") || clientPackage.contains("android.camera.c"))) {
                            FlashlightControllerImpl.m6850$$Nest$mupdateFlashlightLevel(FlashlightControllerImpl.this, defaultLightLevel);
                        } else {
                            FlashlightControllerImpl flashlightControllerImpl6 = FlashlightControllerImpl.this;
                            flashlightControllerImpl6.setFlashlightLevel(flashlightControllerImpl6.mMemoryFlashlightLevel, false);
                        }
                    }
                }
            }

            @Override // android.hardware.camera2.CameraManager.TorchCallback
            public final void onTorchModeChanged(String str, boolean z) {
                LogUtil.i(LogUtil.TAG_QS, "FlashlightController", DozeLogger$$ExternalSyntheticOutline0.m("onTorchModeChanged setTorchMode=", " cameraId=", str, z));
                if (TextUtils.equals(str, (CharSequence) FlashlightControllerImpl.this.mCameraId.get())) {
                    setCameraAvailable(true);
                    setTorchMode(z);
                    if (z) {
                        FlashlightControllerImpl.this.mUserInteraction = false;
                    }
                    FlashlightControllerImpl.this.mSecureSettings.putInt("flashlight_available", 1);
                    FlashlightControllerImpl.this.mSecureSettings.putInt("flashlight_enabled", z ? 1 : 0);
                    if (z) {
                        return;
                    }
                    FlashlightUsageDailyStatisticHelper flashlightUsageDailyStatisticHelper = FlashlightUsageDailyStatisticHelper.INSTANCE;
                    boolean z2 = FlashlightControllerImpl.this.mTriggerOffByManual.get();
                    flashlightUsageDailyStatisticHelper.getClass();
                    FlashlightUsageDailyStatisticHelper.trackFlashlightOff(z2);
                }
            }

            @Override // android.hardware.camera2.CameraManager.TorchCallback
            public final void onTorchModeUnavailable(String str) {
                LogUtil.i(LogUtil.TAG_QS, "FlashlightController", "onTorchModeUnavailable cameraId=" + str);
                if (TextUtils.equals(str, (CharSequence) FlashlightControllerImpl.this.mCameraId.get())) {
                    setCameraAvailable(false);
                    FlashlightControllerImpl.this.mSecureSettings.putInt("flashlight_available", 0);
                }
            }

            @Override // android.hardware.camera2.CameraManager.TorchCallback
            public final void onTorchStrengthLevelChanged(String str, int i2) {
                LogUtil.i(LogUtil.TAG_QS, "FlashlightController", KeyguardLogger$$ExternalSyntheticOutline0.m("onTorchStrengthLevelChanged newStrengthLevel=", i2, " cameraId", str));
                if (TextUtils.equals(str, (CharSequence) FlashlightControllerImpl.this.mCameraId.get())) {
                    FlavorOneFeatureOption.INSTANCE.getClass();
                    boolean zIsThreeFlashSupport = FlavorOneFeatureOption.isThreeFlashSupport();
                    FlashlightControllerImpl flashlightControllerImpl = FlashlightControllerImpl.this;
                    if (zIsThreeFlashSupport) {
                        FlashlightControllerImpl.m6850$$Nest$mupdateFlashlightLevel(flashlightControllerImpl, i2 & 7);
                    } else {
                        FlashlightControllerImpl.m6850$$Nest$mupdateFlashlightLevel(flashlightControllerImpl, i2);
                    }
                }
            }
        };
        this.mCameraManager = cameraManager;
        this.mExecutor = executor;
        this.mCameraId = new AtomicReference(null);
        this.mSecureSettings = secureSettings;
        this.mFlashlightMemoryLevelController = flashlightMemoryLevelController;
        this.mHasFlashlight = packageManager.hasSystemFeature("android.hardware.camera.flash");
        FlashlightControllerImpl$$ExternalSyntheticLambda0 flashlightControllerImpl$$ExternalSyntheticLambda0 = new FlashlightControllerImpl$$ExternalSyntheticLambda0(1);
        flashlightControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(flashlightControllerImpl$$ExternalSyntheticLambda0);
        if (atomicBoolean.getAndSet(true)) {
            return;
        }
        dumpManager.registerDumpable(getClass().getSimpleName(), this);
        FlashlightControllerImpl$$ExternalSyntheticLambda0 flashlightControllerImpl$$ExternalSyntheticLambda02 = new FlashlightControllerImpl$$ExternalSyntheticLambda0(i);
        flashlightControllerImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(flashlightControllerImpl$$ExternalSyntheticLambda02);
        flashlightMemoryLevelController.addUserChangedCallback(executor, anonymousClass1);
    }

    private String getCameraId() throws CameraAccessException {
        int iIntValue;
        boolean z;
        String[] cameraIdList = this.mCameraManager.getCameraIdList();
        if (cameraIdList.length == 0 && this.useNoLazy) {
            LogUtil.i(LogUtil.TAG_QS, "FlashlightController", "getCameraId: useNoLazy");
            cameraIdList = this.mCameraManager.getCameraIdListNoLazy();
        }
        LogUtil.i(LogUtil.TAG_QS, "FlashlightController", "getCameraId: ids=" + Arrays.toString(cameraIdList));
        int length = cameraIdList.length;
        for (int i = 0; i < length; i++) {
            String str = cameraIdList[i];
            CameraCharacteristics cameraCharacteristics = this.mCameraManager.getCameraCharacteristics(str);
            Boolean bool = (Boolean) cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
            Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
            LogUtil.i(LogUtil.TAG_QS, "FlashlightController", "getCameraId: check id=" + str + " flash=" + bool + " facing=" + num);
            if (bool != null && bool.booleanValue() && num != null) {
                int iIntValue2 = num.intValue();
                boolean z2 = true;
                if (iIntValue2 == 1) {
                    try {
                        int[] iArr = (int[]) cameraCharacteristics.get(new CameraCharacteristics.Key("com.oplus.flashStrengthEnable", int[].class));
                        Objects.requireNonNull(iArr);
                        iIntValue = iArr[0];
                        z = iIntValue > 1;
                    } catch (Throwable th) {
                        Log.e("FlashlightController", "Couldn't get.", th);
                        iIntValue = 0;
                        z = false;
                    }
                    if (!z && OplusBuild.VERSION.SDK_VERSION > 30) {
                        iIntValue = ((Integer) cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_STRENGTH_MAXIMUM_LEVEL)).intValue();
                        z = iIntValue > 1;
                    }
                    Log.e("FlashlightController", "getCameraId() mLevelAdjustSupport= " + z + " strengthMaxLevel= " + iIntValue);
                    this.mLevelAdjustSupport = z;
                    try {
                        this.mDefaultLevel = ((int[]) cameraCharacteristics.get(new CameraCharacteristics.Key("com.oplus.torchStrengthUIDefaultLevel", int[].class)))[0];
                        LogUtil.i(LogUtil.TAG_QS, "FlashlightController", "get defaultLevel:" + this.mDefaultLevel);
                        if (this.mDefaultLevel <= 1) {
                            z2 = false;
                        }
                        this.mCameraDefaultLevel = z2;
                    } catch (Throwable th2) {
                        this.mCameraDefaultLevel = false;
                        Log.e("FlashlightController", "defaultLevel Couldn't get.", th2);
                    }
                    return str;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public OplusFlashLightControllerEx getOplusFlashLightControllerEx() {
        if (this.mExt == null) {
            this.mExt = ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getOplusFlashLightControllerEx();
        }
        return this.mExt;
    }

    private void setLevel(int i) {
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (FlavorOneFeatureOption.isThreeFlashSupport()) {
            getOplusFlashLightControllerEx().setFlashLightLevel(i);
            return;
        }
        EdgeBackGestureHandler$$ExternalSyntheticOutline0.m(this.mFlashlightLevel, LogUtil.TAG_QS, "FlashlightController", ListPopupWindow$$ExternalSyntheticOutline0.m(i, "setLevel level= ", " mFlashlightLevel= "));
        if (this.mHasFlashlight) {
            int i2 = 0;
            if (this.mCameraId.get() == null) {
                Executor executor = this.mExecutor;
                FlashlightControllerImpl$$ExternalSyntheticLambda0 flashlightControllerImpl$$ExternalSyntheticLambda0 = new FlashlightControllerImpl$$ExternalSyntheticLambda0(i2);
                flashlightControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                executor.execute(flashlightControllerImpl$$ExternalSyntheticLambda0);
            }
            Executor executor2 = this.mExecutor;
            FlashlightControllerImpl$$ExternalSyntheticLambda1 flashlightControllerImpl$$ExternalSyntheticLambda1 = new FlashlightControllerImpl$$ExternalSyntheticLambda1(i2);
            flashlightControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
            flashlightControllerImpl$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            executor2.execute(flashlightControllerImpl$$ExternalSyntheticLambda1);
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        FlashlightController.FlashlightListener flashlightListener = (FlashlightController.FlashlightListener) obj;
        synchronized (this.mListeners) {
            try {
                if (this.mCameraId.get() == null) {
                    Executor executor = this.mExecutor;
                    FlashlightControllerImpl$$ExternalSyntheticLambda0 flashlightControllerImpl$$ExternalSyntheticLambda0 = new FlashlightControllerImpl$$ExternalSyntheticLambda0(2);
                    flashlightControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    executor.execute(flashlightControllerImpl$$ExternalSyntheticLambda0);
                }
                cleanUpListenersLocked(flashlightListener);
                this.mListeners.add(new WeakReference(flashlightListener));
                flashlightListener.onFlashlightAvailabilityChanged(isAvailable());
                flashlightListener.onFlashlightChanged(isEnabled());
                flashlightListener.onFlashlightLevelChanged(getFlashlightLevel());
                flashlightListener.onFlashlightTorchValueChanged(this.mTorchValue);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void cleanUpListenersLocked(FlashlightController.FlashlightListener flashlightListener) {
        for (int size = this.mListeners.size() - 1; size >= 0; size--) {
            FlashlightController.FlashlightListener flashlightListener2 = (FlashlightController.FlashlightListener) ((WeakReference) this.mListeners.get(size)).get();
            if (flashlightListener2 == null || flashlightListener2 == flashlightListener) {
                this.mListeners.remove(size);
            }
        }
    }

    public final void dispatchIntValueListeners(int i, int i2) {
        synchronized (this.mListeners) {
            try {
                ArrayList arrayList = new ArrayList(this.mListeners);
                int size = arrayList.size();
                boolean z = false;
                for (int i3 = 0; i3 < size; i3++) {
                    FlashlightController.FlashlightListener flashlightListener = (FlashlightController.FlashlightListener) ((WeakReference) arrayList.get(i3)).get();
                    if (flashlightListener == null) {
                        z = true;
                    } else if (i == 3) {
                        flashlightListener.onFlashlightLevelChanged(i2);
                    } else if (i == 4) {
                        flashlightListener.onFlashlightTorchValueChanged(i2);
                    }
                }
                if (z) {
                    cleanUpListenersLocked(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void dispatchListeners(int i, boolean z) {
        synchronized (this.mListeners) {
            try {
                ArrayList arrayList = new ArrayList(this.mListeners);
                int size = arrayList.size();
                boolean z2 = false;
                for (int i2 = 0; i2 < size; i2++) {
                    FlashlightController.FlashlightListener flashlightListener = (FlashlightController.FlashlightListener) ((WeakReference) arrayList.get(i2)).get();
                    if (flashlightListener == null) {
                        z2 = true;
                    } else if (i == 0) {
                        flashlightListener.onFlashlightError();
                    } else if (i == 1) {
                        flashlightListener.onFlashlightChanged(z);
                    } else if (i == 2) {
                        flashlightListener.onFlashlightAvailabilityChanged(z);
                    } else if (i != 5 && i == 6) {
                        flashlightListener.onNightLightStateChanged(z);
                    }
                }
                if (z2) {
                    cleanUpListenersLocked(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("FlashlightController state:");
        printWriter.print("  mCameraId=");
        printWriter.println(this.mCameraId);
        printWriter.print("  mFlashlightEnabled=");
        printWriter.println(this.mFlashlightEnabled);
        printWriter.print("  mTorchAvailable=");
        printWriter.println(this.mTorchAvailable);
        printWriter.print("  mFlashlightLevel=");
        printWriter.println(this.mFlashlightLevel);
        printWriter.print(" mAdjustLevelSupport=");
        printWriter.println(this.mLevelAdjustSupport);
        printWriter.print(" memoryFlashLightLevel=");
        printWriter.println(this.mMemoryFlashlightLevel);
    }

    @Override // com.android.systemui.statusbar.policy.FlashlightController
    public int getFlashlightLevel() {
        if (this.mFlashlightEnabled) {
            return this.mFlashlightLevel;
        }
        return 0;
    }

    public final synchronized boolean isAvailable() {
        return this.mTorchAvailable;
    }

    public final synchronized boolean isEnabled() {
        return this.mFlashlightEnabled;
    }

    public final void notifyNightLightStateChanged(boolean z) {
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (FlavorOneFeatureOption.isThreeFlashSupport()) {
            if (z) {
                this.mMemoryFlashlightLevel = 0;
            }
            dispatchListeners(6, z);
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        FlashlightController.FlashlightListener flashlightListener = (FlashlightController.FlashlightListener) obj;
        synchronized (this.mListeners) {
            cleanUpListenersLocked(flashlightListener);
        }
    }

    public final void setFlashlight(boolean z, boolean z2) {
        if (this.mHasFlashlight) {
            if (this.mCameraId.get() == null) {
                Executor executor = this.mExecutor;
                FlashlightControllerImpl$$ExternalSyntheticLambda0 flashlightControllerImpl$$ExternalSyntheticLambda0 = new FlashlightControllerImpl$$ExternalSyntheticLambda0(0);
                flashlightControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                executor.execute(flashlightControllerImpl$$ExternalSyntheticLambda0);
            }
            if (!z2) {
                FlavorOneFeatureOption.INSTANCE.getClass();
                if (FlavorOneFeatureOption.isThreeFlashSupport()) {
                    getOplusFlashLightControllerEx().setFlashLightEnabled(z);
                    return;
                }
            }
            Executor executor2 = this.mExecutor;
            FlashlightControllerImpl$$ExternalSyntheticLambda4 flashlightControllerImpl$$ExternalSyntheticLambda4 = new FlashlightControllerImpl$$ExternalSyntheticLambda4();
            flashlightControllerImpl$$ExternalSyntheticLambda4.f$0 = this;
            flashlightControllerImpl$$ExternalSyntheticLambda4.f$1 = z;
            VarHandle.storeStoreFence();
            executor2.execute(flashlightControllerImpl$$ExternalSyntheticLambda4);
        }
    }

    @Override // com.android.systemui.statusbar.policy.FlashlightController
    public void setFlashlightColorTemperature(int i) {
        int i2;
        int i3 = this.mFlashlightLevel;
        if (i3 < 0 || i3 > 4) {
            EdgeBackGestureHandler$$ExternalSyntheticOutline0.m(this.mFlashlightLevel, LogUtil.TAG_QS, "FlashlightController", new StringBuilder("setFlashlightColorTemperature, wrong value!!!! level:"));
        }
        if ((i & 7) == 0) {
            i2 = this.mFlashlightLevel + i;
            Executor executor = this.mExecutor;
            FlashlightControllerImpl$$ExternalSyntheticLambda0 flashlightControllerImpl$$ExternalSyntheticLambda0 = new FlashlightControllerImpl$$ExternalSyntheticLambda0(3);
            flashlightControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(flashlightControllerImpl$$ExternalSyntheticLambda0);
        } else {
            i2 = i;
        }
        LogUtil.i(LogUtil.TAG_QS, "FlashlightController", Fragment$5$$ExternalSyntheticOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "setFlashlightColorTemperature, value:", " level:"), this.mFlashlightLevel, i2, " finalValue:"));
        if (this.mHasFlashlight) {
            if (this.mCameraId.get() == null) {
                Executor executor2 = this.mExecutor;
                FlashlightControllerImpl$$ExternalSyntheticLambda0 flashlightControllerImpl$$ExternalSyntheticLambda02 = new FlashlightControllerImpl$$ExternalSyntheticLambda0(0);
                flashlightControllerImpl$$ExternalSyntheticLambda02.f$0 = this;
                VarHandle.storeStoreFence();
                executor2.execute(flashlightControllerImpl$$ExternalSyntheticLambda02);
            }
            Executor executor3 = this.mExecutor;
            FlashlightControllerImpl$$ExternalSyntheticLambda1 flashlightControllerImpl$$ExternalSyntheticLambda1 = new FlashlightControllerImpl$$ExternalSyntheticLambda1(1);
            flashlightControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
            flashlightControllerImpl$$ExternalSyntheticLambda1.f$1 = i2;
            VarHandle.storeStoreFence();
            executor3.execute(flashlightControllerImpl$$ExternalSyntheticLambda1);
        }
    }

    @Override // com.android.systemui.statusbar.policy.FlashlightController
    public void setFlashlightFromUser(boolean z) {
        this.mUserInteraction = z;
        setFlashlight(z);
    }

    public final void setFlashlightLevel(int i, boolean z) {
        if (!this.mLevelAdjustSupport || i < 1) {
            return;
        }
        this.mMemoryFlashlightLevel = i;
        this.mFlashlightMemoryLevelController.saveMemoryFlashlightLevel(i);
        if (!isEnabled()) {
            setFlashlightFromUser(true);
            if (z) {
                FlashlightUsageDailyStatisticHelper.INSTANCE.getClass();
                FlashlightUsageDailyStatisticHelper.trackFlashlightOn();
                return;
            }
            return;
        }
        this.mUserInteraction = true;
        if (!z) {
            setLevel(i);
            return;
        }
        setLevel(i);
        FlashlightUsageDailyStatisticHelper.INSTANCE.getClass();
        FlashlightUsageDailyStatisticHelper.trackAdjustFlashlightLevel(i, 1);
    }

    @Override // com.android.systemui.statusbar.policy.FlashlightController
    public void setFlashlightTorchValue(int i) {
        PagedTileLayout$2$$ExternalSyntheticOutline0.m(i, "setFlashlightTorchValue torchValue=", LogUtil.TAG_QS, "FlashlightController");
        this.mTorchLimited = false;
        this.mTorchValue = i;
        if (FeatureOption.isSupportMultiModeFlashLight) {
            if (i > 1 && i <= 11) {
                this.mTorchLimited = true;
                int i2 = this.mFlashlightLevel;
                int i3 = i2 - 1;
                if ((i3 / 5) + 1 > i - 1) {
                    i2 = (i3 % 5) + ((i - 2) * 5) + 1;
                }
                setLevel(i2);
            }
            dispatchIntValueListeners(4, i);
            return;
        }
        if (i == 1 || i == 2 || i == 3) {
            this.mTorchLimited = true;
            if (this.mFlashlightEnabled && this.mFlashlightLevel > 2) {
                setLevel(2);
                FlashlightUsageDailyStatisticHelper.INSTANCE.getClass();
                FlashlightUsageDailyStatisticHelper.trackAdjustFlashlightLevel(2, 2);
            }
        }
        dispatchIntValueListeners(4, i);
    }

    @Override // com.android.systemui.statusbar.policy.FlashlightController
    public void setFlashlightWithUsageTrack(boolean z) {
        if (!z) {
            this.mTriggerOffByManual.set(true);
        }
        setFlashlightFromUser(z);
        if (z) {
            FlashlightUsageDailyStatisticHelper.INSTANCE.getClass();
            FlashlightUsageDailyStatisticHelper.trackFlashlightOn();
        }
    }

    @Override // com.android.systemui.statusbar.policy.FlashlightController
    public void setMemoryFlashLevel(int i) {
        this.mMemoryFlashlightLevel = i;
    }

    public final void updateSuperPowerSaveMode(boolean z) {
        this.mIsSuperPowerSaveMode = z;
        if (z && this.mFlashlightLevel > OplusFlashLightLevelHelper.getSuperSaveLightLevel()) {
            setLevel(OplusFlashLightLevelHelper.getSuperSaveLightLevel());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.FlashlightControllerImpl$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements UserTracker.Callback {
        public /* synthetic */ FlashlightControllerImpl this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            FlashlightControllerImpl flashlightControllerImpl = this.this$0;
            flashlightControllerImpl.setMemoryFlashLevel(flashlightControllerImpl.mFlashlightMemoryLevelController.queryMemoryFlashlightLevel());
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }
    }

    @Override // com.android.systemui.statusbar.policy.FlashlightController
    public void setFlashlight(boolean z) {
        setFlashlight(z, false);
    }
}
