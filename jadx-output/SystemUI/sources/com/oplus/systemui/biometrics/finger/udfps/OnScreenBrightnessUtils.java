package com.oplus.systemui.biometrics.finger.udfps;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.OplusPowerManager;
import android.os.Parcel;
import android.os.ServiceManager;
import android.provider.Settings;
import android.util.Log;
import com.android.systemui.Dependency;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ReflectionUtils;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OnScreenBrightnessUtils {
    private static final String ACTUAL_SCREEN_BRIGHTNESS = "actual_screen_brightness";
    private static final String TAG = "OnScreenBrightnessUtils";
    private final ContentObserver actualBrightnessObserver;
    private AodData aodData;
    private Handler bgHandler;
    private Context context;
    public int currentUid;
    private IBinder flinger;
    private HandlerThread handlerThread;
    public int lastBrightness;
    private OnScreenFingerprintIcon onScreenFingerprintIcon;
    private OnScreenFingerprintUiMech onScreenFingerprintUiMech;
    private final ContentObserver screenBrightnessObserver;
    public static final Companion Companion = new Companion();
    private static final OnScreenBrightnessUtils instance = new OnScreenBrightnessUtils();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final OnScreenBrightnessUtils getInstance(Context context) {
            OnScreenBrightnessUtils.instance.context = context;
            OnScreenBrightnessUtils.instance.aodData = AodData.getInstance(context);
            return OnScreenBrightnessUtils.instance;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.OnScreenBrightnessUtils$updateFingerprintIconAlpha$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ float $alpha;
        public /* synthetic */ OnScreenBrightnessUtils this$0;

        @Override // java.lang.Runnable
        public final void run() {
            OnScreenFingerprintIcon onScreenFingerprintIcon;
            int screenState = ((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).getScreenState();
            OnScreenFingerprintUiMech onScreenFingerprintUiMech = OnScreenBrightnessUtils.instance.onScreenFingerprintUiMech;
            boolean z = (onScreenFingerprintUiMech == null || !onScreenFingerprintUiMech.getOnDreamingStart() || screenState == 2) ? false : true;
            OnScreenFingerprintUiMech onScreenFingerprintUiMech2 = OnScreenBrightnessUtils.instance.onScreenFingerprintUiMech;
            float f = (onScreenFingerprintUiMech2 != null && onScreenFingerprintUiMech2.getOnDreamingStart() && screenState == 2) ? 0.2f : z ? 0.8f : this.$alpha;
            OnScreenFingerprintIcon onScreenFingerprintIcon2 = this.this$0.onScreenFingerprintIcon;
            if (Intrinsics.areEqual(f, onScreenFingerprintIcon2 != null ? Float.valueOf(onScreenFingerprintIcon2.getAlpha()) : null) || (onScreenFingerprintIcon = this.this$0.onScreenFingerprintIcon) == null) {
                return;
            }
            onScreenFingerprintIcon.setMaxBrightnessToAlpha(f);
        }
    }

    public OnScreenBrightnessUtils() {
        final Handler handler = new Handler();
        final int i = 0;
        this.actualBrightnessObserver = new ContentObserver(this, handler) { // from class: com.oplus.systemui.biometrics.finger.udfps.OnScreenBrightnessUtils$actualBrightnessObserver$1
            public final /* synthetic */ OnScreenBrightnessUtils this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i) {
                    case 0:
                        super.onChange(z);
                        if (!z) {
                            KeyguardFeatureOption.INSTANCE.getClass();
                            if (KeyguardFeatureOption.isDisableAppDimLayer()) {
                                OnScreenBrightnessUtils.access$forceRefreshInBG(this.this$0);
                                break;
                            }
                        }
                        break;
                    default:
                        super.onChange(z);
                        if (!z) {
                            OnScreenBrightnessUtils.access$updateDimAlpha(this.this$0);
                            break;
                        }
                        break;
                }
            }
        };
        final Handler workerHandler = KeyguardFingerprintUtils.getWorkerHandler();
        final int i2 = 1;
        this.screenBrightnessObserver = new ContentObserver(this, workerHandler) { // from class: com.oplus.systemui.biometrics.finger.udfps.OnScreenBrightnessUtils$actualBrightnessObserver$1
            public final /* synthetic */ OnScreenBrightnessUtils this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i2) {
                    case 0:
                        super.onChange(z);
                        if (!z) {
                            KeyguardFeatureOption.INSTANCE.getClass();
                            if (KeyguardFeatureOption.isDisableAppDimLayer()) {
                                OnScreenBrightnessUtils.access$forceRefreshInBG(this.this$0);
                                break;
                            }
                        }
                        break;
                    default:
                        super.onChange(z);
                        if (!z) {
                            OnScreenBrightnessUtils.access$updateDimAlpha(this.this$0);
                            break;
                        }
                        break;
                }
            }
        };
    }

    public static final void access$forceRefresh(OnScreenBrightnessUtils onScreenBrightnessUtils) {
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isDisableAppDimLayer()) {
            OnScreenFingerprintUiMech onScreenFingerprintUiMech = onScreenBrightnessUtils.onScreenFingerprintUiMech;
            if (onScreenFingerprintUiMech == null) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OnScreenBrightnessUtils-->mOnScreenFingerprintUiMech not set:");
                    return;
                }
                return;
            }
            if (onScreenFingerprintUiMech.isHighlightEnable()) {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken("android.ui.ISurfaceComposer");
                try {
                    try {
                        if (onScreenBrightnessUtils.flinger == null) {
                            onScreenBrightnessUtils.flinger = ServiceManager.getService("SurfaceFlinger");
                        }
                        IBinder iBinder = onScreenBrightnessUtils.flinger;
                        if (iBinder != null) {
                            iBinder.transact(1004, parcelObtain, null, 0);
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                Log.d("SystemUi--Keyguard", "OnScreenBrightnessUtils-->".concat("sendCmdToSf1004"));
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    parcelObtain.recycle();
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        OnScreenFingerprintUiMech onScreenFingerprintUiMech2 = onScreenBrightnessUtils.onScreenFingerprintUiMech;
                        Log.d("SystemUi--Keyguard", "OnScreenBrightnessUtils-->".concat("forceRefresh,isHighlightEnable:" + (onScreenFingerprintUiMech2 != null ? Boolean.valueOf(onScreenFingerprintUiMech2.isHighlightEnable()) : null)));
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }
    }

    public static final void access$forceRefreshInBG(OnScreenBrightnessUtils onScreenBrightnessUtils) {
        HandlerThread handlerThread;
        if (onScreenBrightnessUtils.handlerThread == null) {
            HandlerThread handlerThread2 = new HandlerThread("RefreshSurface");
            onScreenBrightnessUtils.handlerThread = handlerThread2;
            handlerThread2.start();
        }
        if (onScreenBrightnessUtils.bgHandler == null && (handlerThread = onScreenBrightnessUtils.handlerThread) != null) {
            onScreenBrightnessUtils.bgHandler = new Handler(handlerThread.getLooper());
        }
        Handler handler = onScreenBrightnessUtils.bgHandler;
        if (handler != null) {
            OnScreenBrightnessUtils$forceRefreshInBG$2 onScreenBrightnessUtils$forceRefreshInBG$2 = new OnScreenBrightnessUtils$forceRefreshInBG$2(0);
            onScreenBrightnessUtils$forceRefreshInBG$2.this$0 = onScreenBrightnessUtils;
            VarHandle.storeStoreFence();
            handler.post(onScreenBrightnessUtils$forceRefreshInBG$2);
        }
    }

    public static final void access$updateDimAlpha(OnScreenBrightnessUtils onScreenBrightnessUtils) {
        int intForUser;
        Context context = onScreenBrightnessUtils.context;
        if (context == null || (intForUser = Settings.System.getIntForUser(context.getContentResolver(), "screen_brightness", 0, onScreenBrightnessUtils.currentUid)) < 0) {
            return;
        }
        onScreenBrightnessUtils.lastBrightness = intForUser;
        onScreenBrightnessUtils.updateFingerprintIconAlpha();
    }

    public final int getBrightnessByNit(OplusPowerManager oplusPowerManager, float f) {
        try {
            Method methodWithParams = ReflectionUtils.getMethodWithParams(OplusPowerManager.class, Float.TYPE);
            methodWithParams.setAccessible(true);
            return (int) ((float[]) methodWithParams.invoke(oplusPowerManager, Float.valueOf(f)))[0];
        } catch (IllegalAccessException e) {
            KgdLogUtil.e(TAG, "getBrightnessByNit IllegalAccessException = " + e);
            return -1;
        } catch (InvocationTargetException e2) {
            KgdLogUtil.e(TAG, "getBrightnessByNit InvocationTargetException = " + e2);
            return -1;
        }
    }

    public final float getCurrentBrightnessPercentage() {
        return (this.context != null ? Settings.System.getIntForUser(r0.getContentResolver(), "screen_brightness", 0, this.currentUid) : 255) / 255.0f;
    }

    public final void registerObserver(int i) {
        try {
            this.currentUid = i;
            Context context = this.context;
            ContentResolver contentResolver = context != null ? context.getContentResolver() : null;
            KeyguardFeatureOption keyguardFeatureOption = KeyguardFeatureOption.INSTANCE;
            keyguardFeatureOption.getClass();
            int i2 = 1;
            if (KeyguardFeatureOption.isSupportOpticalFps() && !KeyguardFeatureOption.isLocalHBM()) {
                if (contentResolver != null) {
                    contentResolver.unregisterContentObserver(this.screenBrightnessObserver);
                }
                if (contentResolver != null) {
                    contentResolver.registerContentObserver(Settings.System.getUriFor("screen_brightness"), false, this.screenBrightnessObserver, i);
                }
            }
            keyguardFeatureOption.getClass();
            if (KeyguardFeatureOption.isDisableAppDimLayer()) {
                if (contentResolver != null) {
                    contentResolver.unregisterContentObserver(this.actualBrightnessObserver);
                }
                if (contentResolver != null) {
                    contentResolver.registerContentObserver(Settings.System.getUriFor(ACTUAL_SCREEN_BRIGHTNESS), false, this.actualBrightnessObserver, i);
                }
            }
            Handler workerHandler = KeyguardFingerprintUtils.getWorkerHandler();
            if (workerHandler != null) {
                OnScreenBrightnessUtils$forceRefreshInBG$2 onScreenBrightnessUtils$forceRefreshInBG$2 = new OnScreenBrightnessUtils$forceRefreshInBG$2(i2);
                onScreenBrightnessUtils$forceRefreshInBG$2.this$0 = this;
                VarHandle.storeStoreFence();
                workerHandler.post(onScreenBrightnessUtils$forceRefreshInBG$2);
            }
        } catch (Exception unused) {
            KgdLogUtil.w(TAG, "register mBrightnessObserver error!");
        }
    }

    public final void setOnScreenFingerprintIcon(OnScreenFingerprintIcon onScreenFingerprintIcon) {
        this.onScreenFingerprintIcon = onScreenFingerprintIcon;
        updateFingerprintIconAlpha();
    }

    public final void setOnScreenFingerprintUiMech(OnScreenFingerprintUiMech onScreenFingerprintUiMech) {
        this.onScreenFingerprintUiMech = onScreenFingerprintUiMech;
    }

    public final void stopPressedAnimation() {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech != null) {
            onScreenFingerprintUiMech.stopPressedAnimation();
        }
    }

    public final void updateFingerprintIconAlpha() {
        if (this.onScreenFingerprintIcon == null) {
            return;
        }
        KeyguardFeatureOption.INSTANCE.getClass();
        if (!KeyguardFeatureOption.isSupportOpticalFps() || KeyguardFeatureOption.isLocalHBM()) {
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$alpha = ((this.lastBrightness / 255.0f) * 0.9f) + 0.1f;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        KeyguardFingerprintUtils.updateOpticalUI(anonymousClass1);
    }
}
