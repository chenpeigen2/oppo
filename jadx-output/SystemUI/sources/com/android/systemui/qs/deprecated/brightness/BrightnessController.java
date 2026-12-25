package com.android.systemui.qs.deprecated.brightness;

import android.content.Context;
import android.database.ContentObserver;
import android.hardware.display.BrightnessInfo;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.os.Trace;
import android.provider.Settings;
import android.service.vr.IVrManager;
import android.service.vr.IVrStateCallbacks;
import android.util.Log;
import android.util.MathUtils;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.display.BrightnessSynchronizer;
import com.android.internal.logging.MetricsLogger;
import com.android.settingslib.RestrictedLockUtils;
import com.android.settingslib.RestrictedLockUtilsInternal;
import com.android.settingslib.display.BrightnessUtils;
import com.android.systemui.DependencyEx;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticOutline0;
import com.android.systemui.qs.OplusBrightnessControllerEx;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.qs.brightness.IBrightnessSliderController;
import com.android.systemui.qs.brightness.MirrorController;
import com.android.systemui.qs.brightness.MirroredBrightnessController;
import com.android.systemui.qs.brightness.ToggleSlider;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.settings.SecureSettings;
import com.oplus.systemui.qs.impl.OplusBrightnessControllerExImpl;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BrightnessController implements ToggleSlider.Listener, MirroredBrightnessController {
    public boolean mAllowRefreshSliderWhenListening;
    public volatile boolean mAutomatic;
    public final Handler mBackgroundHandler;
    public final DisplayTracker.Callback mBrightnessListener;
    public float mBrightnessMax;
    public float mBrightnessMin;
    public final BrightnessObserver mBrightnessObserver;
    public final Context mContext;
    public final IBrightnessSliderController mControl;
    public final int mDisplayId;
    public final DisplayManager mDisplayManager;
    public final DisplayTracker mDisplayTracker;
    public OplusBrightnessControllerEx mExt;
    public boolean mExternalChange;
    public final AnonymousClass9 mHandlerCallback;
    public boolean mIsBrightnessOverriddenByWindow;
    public boolean mIsChangedByUser;
    public final boolean mIsScreenBrightnessAnimationSupport;
    public volatile boolean mIsVrModeEnabled;
    public boolean mListening;
    public final Executor mMainExecutor;
    public final Handler mMainHandler;
    public final SecureSettings mSecureSettings;
    public final AnonymousClass2 mStartListeningRunnable;
    public final AnonymousClass2 mStopListeningRunnable;
    public boolean mTrackingTouch;
    public final AnonymousClass2 mUpdateBrightnessRangeRunnable;
    public final AnonymousClass2 mUpdateModeRunnable;
    public final AnonymousClass2 mUpdateSliderAnimationRunnable;
    public final AnonymousClass2 mUpdateSliderRunnable;
    public final UserTracker.Callback mUserChangedCallback;
    public final UserTracker mUserTracker;
    public final IVrManager mVrManager;
    public final IVrStateCallbacks mVrStateCallbacks;
    public static final Uri BRIGHTNESS_MODE_URI = Settings.System.getUriFor(QsSettingsValueProxy.KEY_BRIGHTNESS_MODE);
    public static final Uri SCREEN_BRIGHTNESS_DURATION_URI = Settings.System.getUriFor("screen_brightness_duration");
    public static final Uri SCREEN_BRIGHTNESS_RANGE_URI = Settings.System.getUriFor(OplusBrightnessControllerExImpl.SCREEN_BRIGHTNESS_RANGE);
    public static final Uri BRIGHTNESS_URI = Settings.System.getUriFor("screen_brightness");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.deprecated.brightness.BrightnessController$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements DisplayTracker.Callback {
        public /* synthetic */ BrightnessController this$0;

        @Override // com.android.systemui.settings.DisplayTracker.Callback
        public final void onDisplayChanged(int i) {
            BrightnessController brightnessController = this.this$0;
            brightnessController.mBackgroundHandler.post(brightnessController.mUpdateSliderRunnable);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.deprecated.brightness.BrightnessController$11, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass11 implements Runnable {
        public /* synthetic */ int val$brightnessValue;
        public /* synthetic */ OplusBrightnessControllerEx val$controllerEx;

        @Override // java.lang.Runnable
        public final void run() {
            EdgeBackGestureHandler$$ExternalSyntheticOutline0.m(this.val$brightnessValue, LogUtil.TAG_QS, "CentralSurfaces.BrightnessController", new StringBuilder("onChangedWithAnimation value "));
            this.val$controllerEx.setBrightness(this.val$brightnessValue);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.deprecated.brightness.BrightnessController$12, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass12 implements Runnable {
        public /* synthetic */ BrightnessController this$0;
        public /* synthetic */ float val$valFloat;

        @Override // java.lang.Runnable
        public final void run() {
            BrightnessController brightnessController = this.this$0;
            brightnessController.mDisplayManager.setBrightness(brightnessController.mDisplayId, this.val$valFloat);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.deprecated.brightness.BrightnessController$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ BrightnessController this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = 2;
            switch (this.$r8$classId) {
                case 0:
                    BrightnessController brightnessController = this.this$0;
                    if (!brightnessController.mListening) {
                        brightnessController.mListening = true;
                        IVrManager iVrManager = brightnessController.mVrManager;
                        if (iVrManager != null) {
                            try {
                                iVrManager.registerListener(brightnessController.mVrStateCallbacks);
                                BrightnessController brightnessController2 = this.this$0;
                                brightnessController2.mIsVrModeEnabled = brightnessController2.mVrManager.getVrModeState();
                            } catch (RemoteException e) {
                                Log.e("CentralSurfaces.BrightnessController", "Failed to register VR mode state listener: ", e);
                            }
                        }
                        BrightnessController brightnessController3 = this.this$0;
                        brightnessController3.mUserTracker.addCallback(brightnessController3.mUserChangedCallback, brightnessController3.mMainExecutor);
                        this.this$0.mUpdateModeRunnable.run();
                        BrightnessController brightnessController4 = this.this$0;
                        if (!brightnessController4.mIsChangedByUser && brightnessController4.mAllowRefreshSliderWhenListening) {
                            brightnessController4.mUpdateSliderRunnable.run();
                            break;
                        }
                    }
                    break;
                case 1:
                    int userId = this.this$0.mUserTracker.getUserId();
                    RestrictedLockUtils.EnforcedAdmin enforcedAdminCheckIfRestrictionEnforced = RestrictedLockUtilsInternal.checkIfRestrictionEnforced(this.this$0.mContext, "no_config_brightness", userId);
                    if (enforcedAdminCheckIfRestrictionEnforced == null && RestrictedLockUtilsInternal.hasBaseUserRestriction(this.this$0.mContext, "no_config_brightness", userId)) {
                        enforcedAdminCheckIfRestrictionEnforced = new RestrictedLockUtils.EnforcedAdmin();
                    }
                    this.this$0.mControl.setEnforcedAdmin(enforcedAdminCheckIfRestrictionEnforced);
                    break;
                case 2:
                    BrightnessController brightnessController5 = this.this$0;
                    if (brightnessController5.mListening) {
                        brightnessController5.mListening = false;
                        IVrManager iVrManager2 = brightnessController5.mVrManager;
                        if (iVrManager2 != null) {
                            try {
                                iVrManager2.unregisterListener(brightnessController5.mVrStateCallbacks);
                            } catch (RemoteException e2) {
                                Log.e("CentralSurfaces.BrightnessController", "Failed to unregister VR mode state listener: ", e2);
                            }
                        }
                        BrightnessController brightnessController6 = this.this$0;
                        brightnessController6.mUserTracker.removeCallback(brightnessController6.mUserChangedCallback);
                        break;
                    }
                    break;
                case 3:
                    this.this$0.mAutomatic = Settings.System.getIntForUser(this.this$0.mContext.getContentResolver(), QsSettingsValueProxy.KEY_BRIGHTNESS_MODE, 0, this.this$0.mUserTracker.getUserId()) != 0;
                    Handler main = Handler.getMain();
                    BrightnessController$$ExternalSyntheticLambda1 brightnessController$$ExternalSyntheticLambda1 = new BrightnessController$$ExternalSyntheticLambda1(i);
                    brightnessController$$ExternalSyntheticLambda1.f$0 = this;
                    VarHandle.storeStoreFence();
                    main.post(brightnessController$$ExternalSyntheticLambda1);
                    this.this$0.getOplusBrightnessControllerEx().setAutomatic(this.this$0.mAutomatic);
                    break;
                case 4:
                    OplusBrightnessControllerEx oplusBrightnessControllerEx = this.this$0.getOplusBrightnessControllerEx();
                    if (!oplusBrightnessControllerEx.isMultiBits()) {
                        boolean z = this.this$0.mIsVrModeEnabled;
                        BrightnessInfo brightnessInfo = this.this$0.getBrightnessInfo();
                        if (brightnessInfo != null) {
                            BrightnessController brightnessController7 = this.this$0;
                            brightnessController7.mBrightnessMax = brightnessInfo.brightnessMaximum;
                            brightnessController7.mBrightnessMin = brightnessInfo.brightnessMinimum;
                            brightnessController7.mIsBrightnessOverriddenByWindow = brightnessInfo.isBrightnessOverrideByWindow;
                            int iFloatToIntBits = Float.floatToIntBits(brightnessInfo.brightness);
                            if (LogUtil.getNormalDebug()) {
                                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(iFloatToIntBits, "setBrightness: ", LogUtil.TAG_QS, "CentralSurfaces.BrightnessController");
                            }
                            this.this$0.mMainHandler.obtainMessage(1, iFloatToIntBits, z ? 1 : 0).sendToTarget();
                            break;
                        }
                    } else {
                        int brightness = oplusBrightnessControllerEx.getBrightness() - oplusBrightnessControllerEx.getBrightnessMin();
                        if (LogUtil.getNormalDebug()) {
                            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(brightness, "mUpdateSliderRunnable multi bits setBrightness: ", LogUtil.TAG_QS, "CentralSurfaces.BrightnessController");
                        }
                        this.this$0.mMainHandler.obtainMessage(1, brightness, 0).sendToTarget();
                        break;
                    }
                    break;
                case 5:
                    this.this$0.getOplusBrightnessControllerEx().updateMinMaxBrightness();
                    this.this$0.mMainHandler.obtainMessage(6).sendToTarget();
                    break;
                default:
                    OplusBrightnessControllerEx oplusBrightnessControllerEx2 = this.this$0.getOplusBrightnessControllerEx();
                    if (!oplusBrightnessControllerEx2.isMultiBits()) {
                        boolean z2 = this.this$0.mIsVrModeEnabled;
                        BrightnessInfo brightnessInfo2 = this.this$0.mContext.getDisplay().getBrightnessInfo();
                        if (brightnessInfo2 != null) {
                            BrightnessController brightnessController8 = this.this$0;
                            brightnessController8.mBrightnessMax = brightnessInfo2.brightnessMaximum;
                            brightnessController8.mBrightnessMin = brightnessInfo2.brightnessMinimum;
                            int iFloatToIntBits2 = Float.floatToIntBits(brightnessInfo2.brightness);
                            if (LogUtil.getNormalDebug()) {
                                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(iFloatToIntBits2, "setBrightness: ", LogUtil.TAG_QS, "CentralSurfaces.BrightnessController");
                            }
                            this.this$0.mMainHandler.obtainMessage(1, iFloatToIntBits2, z2 ? 1 : 0).sendToTarget();
                            break;
                        }
                    } else {
                        int brightness2 = oplusBrightnessControllerEx2.getBrightness() - oplusBrightnessControllerEx2.getBrightnessMin();
                        double[] screenBrightnessArray = this.this$0.getScreenBrightnessArray();
                        double d = screenBrightnessArray[0];
                        double d2 = screenBrightnessArray[1];
                        double d3 = screenBrightnessArray[2];
                        LogUtil.i(LogUtil.TAG_QS, "CentralSurfaces.BrightnessController", "mUpdateSliderAnimationRunnable sliderValue: " + brightness2 + " screenBrightnessDuration: " + d + " startValue: " + d2 + " startTime: " + d3);
                        this.this$0.mMainHandler.obtainMessage(5, new double[]{(double) brightness2, d, d2, d3}).sendToTarget();
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.deprecated.brightness.BrightnessController$9, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass9 implements Handler.Callback {
        public /* synthetic */ BrightnessController this$0;

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            BrightnessController brightnessController = this.this$0;
            brightnessController.mExternalChange = true;
            try {
                switch (message.what) {
                    case 1:
                        brightnessController.mExternalChange = true;
                        boolean zIsMultiBits = brightnessController.getOplusBrightnessControllerEx().isMultiBits();
                        BrightnessController brightnessController2 = this.this$0;
                        int i = message.arg1;
                        if (zIsMultiBits) {
                            brightnessController2.updateSlider(i);
                        } else {
                            float fIntBitsToFloat = Float.intBitsToFloat(i);
                            float f = brightnessController2.mBrightnessMin;
                            float f2 = brightnessController2.mBrightnessMax;
                            IBrightnessSliderController iBrightnessSliderController = brightnessController2.mControl;
                            if (!BrightnessSynchronizer.floatEquals(fIntBitsToFloat, BrightnessUtils.convertGammaToLinearFloat(f, f2, iBrightnessSliderController.getValue()))) {
                                iBrightnessSliderController.setValue(BrightnessUtils.convertLinearToGammaFloat(fIntBitsToFloat, f, f2));
                            }
                        }
                        this.this$0.mExternalChange = false;
                        break;
                    case 2:
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_QS, "CentralSurfaces.BrightnessController", "MSG_ATTACH_LISTENER mControl: " + this.this$0.mControl);
                        }
                        BrightnessController brightnessController3 = this.this$0;
                        brightnessController3.mControl.setOnChangedListener(brightnessController3);
                        break;
                    case 3:
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_QS, "CentralSurfaces.BrightnessController", "MSG_DETACH_LISTENER");
                        }
                        BrightnessController brightnessController4 = this.this$0;
                        brightnessController4.mExternalChange = false;
                        brightnessController4.mControl.setOnChangedListener(null);
                        break;
                    case 4:
                        boolean z = message.arg1 != 0;
                        if (brightnessController.mIsVrModeEnabled != z) {
                            brightnessController.mIsVrModeEnabled = z;
                            brightnessController.mBackgroundHandler.post(brightnessController.mUpdateSliderRunnable);
                        }
                        this.this$0.mExternalChange = false;
                        break;
                    case 5:
                        brightnessController.mExternalChange = true;
                        if (brightnessController.getOplusBrightnessControllerEx().isMultiBits()) {
                            double[] dArr = (double[]) message.obj;
                            int i2 = (int) dArr[0];
                            float f3 = (float) dArr[1];
                            int i3 = (int) dArr[2];
                            long j = (long) dArr[3];
                            BrightnessController brightnessController5 = this.this$0;
                            IBrightnessSliderController iBrightnessSliderController2 = brightnessController5.mControl;
                            if (i2 == iBrightnessSliderController2.getValue() && LogUtil.getNormalDebug()) {
                                StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "updateSliderAnimation sliderValue= ", " getValue= ");
                                sbM.append(iBrightnessSliderController2.getValue());
                                LogUtil.d(LogUtil.TAG_QS, "CentralSurfaces.BrightnessController", sbM.toString());
                            }
                            brightnessController5.mControl.setValue(i2, f3, i3, j);
                        } else {
                            BrightnessController brightnessController6 = this.this$0;
                            float fIntBitsToFloat2 = Float.intBitsToFloat(message.arg1);
                            float f4 = brightnessController6.mBrightnessMin;
                            float f5 = brightnessController6.mBrightnessMax;
                            IBrightnessSliderController iBrightnessSliderController3 = brightnessController6.mControl;
                            if (!BrightnessSynchronizer.floatEquals(fIntBitsToFloat2, BrightnessUtils.convertGammaToLinearFloat(f4, f5, iBrightnessSliderController3.getValue()))) {
                                iBrightnessSliderController3.setValue(BrightnessUtils.convertLinearToGammaFloat(fIntBitsToFloat2, f4, f5));
                            }
                        }
                        this.this$0.mExternalChange = false;
                        break;
                    case 6:
                        OplusBrightnessControllerEx oplusBrightnessControllerEx = brightnessController.getOplusBrightnessControllerEx();
                        if (oplusBrightnessControllerEx.isMultiBits()) {
                            this.this$0.mControl.setMax(oplusBrightnessControllerEx.getMaxBrightness() - oplusBrightnessControllerEx.getBrightnessMin());
                            break;
                        }
                        break;
                    default:
                        brightnessController.mExternalChange = false;
                        return false;
                }
                this.this$0.mExternalChange = false;
                return true;
            } catch (Throwable th) {
                this.this$0.mExternalChange = false;
                throw th;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BrightnessObserver extends ContentObserver {
        public boolean mObserving;

        public BrightnessObserver(Handler handler) {
            super(handler);
            this.mObserving = false;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            if (z) {
                return;
            }
            if (BrightnessController.BRIGHTNESS_MODE_URI.equals(uri)) {
                BrightnessController brightnessController = BrightnessController.this;
                brightnessController.mBackgroundHandler.post(brightnessController.mUpdateModeRunnable);
            } else {
                boolean zEquals = BrightnessController.SCREEN_BRIGHTNESS_RANGE_URI.equals(uri);
                BrightnessController brightnessController2 = BrightnessController.this;
                Handler handler = brightnessController2.mBackgroundHandler;
                if (zEquals) {
                    handler.post(brightnessController2.mUpdateBrightnessRangeRunnable);
                } else {
                    BrightnessController$$ExternalSyntheticLambda5 brightnessController$$ExternalSyntheticLambda5 = new BrightnessController$$ExternalSyntheticLambda5();
                    brightnessController$$ExternalSyntheticLambda5.f$0 = brightnessController2;
                    brightnessController$$ExternalSyntheticLambda5.f$1 = uri;
                    VarHandle.storeStoreFence();
                    handler.post(brightnessController$$ExternalSyntheticLambda5);
                }
            }
            if (BrightnessController.this.mIsScreenBrightnessAnimationSupport) {
                StringBuilder sb = new StringBuilder("onChange uri: ");
                sb.append(uri.toString());
                sb.append(" mAutomatic: ");
                ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_QS, "CentralSurfaces.BrightnessController", sb, BrightnessController.this.mAutomatic);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        BrightnessController create(IBrightnessSliderController iBrightnessSliderController);
    }

    /* renamed from: -$$Nest$mupdateBrightnessRangeIfNeed, reason: not valid java name */
    public static void m6410$$Nest$mupdateBrightnessRangeIfNeed(BrightnessController brightnessController) {
        OplusBrightnessControllerEx oplusBrightnessControllerEx = brightnessController.getOplusBrightnessControllerEx();
        if (oplusBrightnessControllerEx.getNeedUpdateWhenFirstListen()) {
            brightnessController.mBackgroundHandler.post(brightnessController.mUpdateBrightnessRangeRunnable);
            oplusBrightnessControllerEx.setNeedUpdateWhenFirstListen(false);
        }
    }

    public BrightnessController(Context context, IBrightnessSliderController iBrightnessSliderController, UserTracker userTracker, DisplayTracker displayTracker, DisplayManager displayManager, SecureSettings secureSettings, IVrManager iVrManager, Executor executor, Looper looper, Handler handler) {
        int i = 0;
        this.mIsScreenBrightnessAnimationSupport = 1 == SystemProperties.getInt("ro.display.brightness.new.animation", 0);
        this.mIsChangedByUser = false;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBrightnessListener = anonymousClass1;
        this.mTrackingTouch = false;
        this.mBrightnessMin = 0.0f;
        this.mBrightnessMax = 1.0f;
        this.mIsBrightnessOverriddenByWindow = false;
        this.mAllowRefreshSliderWhenListening = true;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(i);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStartListeningRunnable = anonymousClass2;
        AnonymousClass2 anonymousClass22 = new AnonymousClass2(2);
        anonymousClass22.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStopListeningRunnable = anonymousClass22;
        AnonymousClass2 anonymousClass23 = new AnonymousClass2(3);
        anonymousClass23.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateModeRunnable = anonymousClass23;
        AnonymousClass2 anonymousClass24 = new AnonymousClass2(4);
        anonymousClass24.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateSliderRunnable = anonymousClass24;
        AnonymousClass2 anonymousClass25 = new AnonymousClass2(5);
        anonymousClass25.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateBrightnessRangeRunnable = anonymousClass25;
        AnonymousClass2 anonymousClass26 = new AnonymousClass2(6);
        anonymousClass26.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateSliderAnimationRunnable = anonymousClass26;
        this.mVrStateCallbacks = new IVrStateCallbacks.Stub() { // from class: com.android.systemui.qs.deprecated.brightness.BrightnessController.8
            public void onVrStateChanged(boolean z) {
                BrightnessController.this.mMainHandler.obtainMessage(4, z ? 1 : 0, 0).sendToTarget();
            }
        };
        AnonymousClass9 anonymousClass9 = new AnonymousClass9();
        anonymousClass9.this$0 = this;
        VarHandle.storeStoreFence();
        AnonymousClass10 anonymousClass10 = new AnonymousClass10();
        anonymousClass10.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass10;
        this.mContext = context;
        this.mControl = iBrightnessSliderController;
        iBrightnessSliderController.setMax(65535);
        this.mMainExecutor = executor;
        this.mBackgroundHandler = handler;
        this.mUserTracker = userTracker;
        this.mDisplayTracker = displayTracker;
        this.mSecureSettings = secureSettings;
        this.mDisplayId = context.getDisplayId();
        this.mDisplayManager = displayManager;
        this.mVrManager = iVrManager;
        OplusBrightnessControllerEx oplusBrightnessControllerEx = getOplusBrightnessControllerEx();
        if (oplusBrightnessControllerEx.isMultiBits()) {
            iBrightnessSliderController.setMax(oplusBrightnessControllerEx.getMaxBrightness() - oplusBrightnessControllerEx.getBrightnessMin());
            updateSlider(oplusBrightnessControllerEx.getBrightness() - oplusBrightnessControllerEx.getBrightnessMin());
            oplusBrightnessControllerEx.initControl(iBrightnessSliderController);
        }
        Handler handler2 = new Handler(looper, anonymousClass9);
        this.mMainHandler = handler2;
        this.mBrightnessObserver = new BrightnessObserver(handler2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public OplusBrightnessControllerEx getOplusBrightnessControllerEx() {
        if (this.mExt == null) {
            OplusBrightnessControllerEx brightnessControllerEx = ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getBrightnessControllerEx();
            this.mExt = brightnessControllerEx;
            brightnessControllerEx.init(this.mDisplayManager);
        }
        return this.mExt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public double[] getScreenBrightnessArray() {
        /*
            r15 = this;
            android.content.Context r15 = r15.mContext
            android.content.ContentResolver r15 = r15.getContentResolver()
            java.lang.String r0 = "screen_brightness_duration"
            r1 = -2
            java.lang.String r15 = android.provider.Settings.System.getStringForUser(r15, r0, r1)
            boolean r0 = android.text.TextUtils.isEmpty(r15)
            r1 = 3
            r2 = 0
            r3 = 2
            r4 = 1
            java.lang.String r5 = "CentralSurfaces.BrightnessController"
            if (r0 != 0) goto L63
            java.lang.String r0 = ""
            java.lang.String r6 = "["
            java.lang.String r15 = r15.replace(r6, r0)     // Catch: java.lang.Exception -> L46 java.lang.NumberFormatException -> L48
            java.lang.String r6 = "]"
            java.lang.String r15 = r15.replace(r6, r0)     // Catch: java.lang.Exception -> L46 java.lang.NumberFormatException -> L48
            java.lang.String r6 = " "
            java.lang.String r15 = r15.replace(r6, r0)     // Catch: java.lang.Exception -> L46 java.lang.NumberFormatException -> L48
            java.lang.String r0 = ","
            java.lang.String[] r15 = r15.split(r0)     // Catch: java.lang.Exception -> L46 java.lang.NumberFormatException -> L48
            int r0 = r15.length     // Catch: java.lang.Exception -> L46 java.lang.NumberFormatException -> L48
            double[] r0 = new double[r0]     // Catch: java.lang.Exception -> L46 java.lang.NumberFormatException -> L48
            r6 = r2
        L38:
            int r7 = r15.length     // Catch: java.lang.Exception -> L46 java.lang.NumberFormatException -> L48
            if (r6 >= r7) goto L59
            r7 = r15[r6]     // Catch: java.lang.Exception -> L46 java.lang.NumberFormatException -> L48
            double r7 = java.lang.Double.parseDouble(r7)     // Catch: java.lang.Exception -> L46 java.lang.NumberFormatException -> L48
            r0[r6] = r7     // Catch: java.lang.Exception -> L46 java.lang.NumberFormatException -> L48
            int r6 = r6 + 1
            goto L38
        L46:
            r15 = move-exception
            goto L4a
        L48:
            r15 = move-exception
            goto L52
        L4a:
            java.lang.String r0 = "Failed of other exception: "
            android.util.Log.e(r5, r0, r15)
            double[] r0 = new double[r2]
            goto L59
        L52:
            java.lang.String r0 = "Failed of NumberFormatException: "
            android.util.Log.e(r5, r0, r15)
            double[] r0 = new double[r2]
        L59:
            int r15 = r0.length
            if (r15 <= r3) goto L63
            r6 = r0[r4]
            r8 = r0[r3]
            r10 = r0[r1]
            goto L68
        L63:
            r6 = 4641240890982006784(0x4069000000000000, double:200.0)
            r8 = 0
            r10 = r8
        L68:
            r12 = 4678479150791524352(0x40ed4c0000000000, double:60000.0)
            int r15 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            java.lang.String r0 = "QuickSettings"
            if (r15 <= 0) goto L85
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r14 = "getScreenBrightnessDuration screen_brightness_duration error: "
            r15.<init>(r14)
            r15.append(r6)
            java.lang.String r15 = r15.toString()
            com.oplusos.systemui.common.util.LogUtil.w(r0, r5, r15)
            r6 = r12
        L85:
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r12 = "getScreenBrightnessDuration screen_brightness_duration: "
            r15.<init>(r12)
            r15.append(r6)
            java.lang.String r12 = " screenBrightnessStartValue: "
            r15.append(r12)
            r15.append(r10)
            java.lang.String r12 = " animationStartTime: "
            r15.append(r12)
            r15.append(r8)
            java.lang.String r15 = r15.toString()
            com.oplusos.systemui.common.util.LogUtil.i(r0, r5, r15)
            double[] r15 = new double[r1]
            r15[r2] = r6
            r15[r4] = r10
            r15[r3] = r8
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.deprecated.brightness.BrightnessController.getScreenBrightnessArray():double[]");
    }

    private void setBrightness(float f) {
        this.mDisplayManager.setTemporaryBrightness(this.mDisplayId, f);
    }

    public final void checkRestrictionAndSetEnabled() {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(1);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBackgroundHandler.post(anonymousClass2);
    }

    @VisibleForTesting
    public BrightnessInfo getBrightnessInfo() {
        return this.mContext.getDisplay().getBrightnessInfo();
    }

    public final void onAutoChanged(boolean z) {
        LogUtil.i(LogUtil.TAG_QS, "CentralSurfaces.BrightnessController", "onAutoChanged() called with: automatic = [" + z + "]");
        BrightnessController$$ExternalSyntheticLambda0 brightnessController$$ExternalSyntheticLambda0 = new BrightnessController$$ExternalSyntheticLambda0();
        brightnessController$$ExternalSyntheticLambda0.f$0 = this;
        brightnessController$$ExternalSyntheticLambda0.f$1 = z;
        VarHandle.storeStoreFence();
        this.mBackgroundHandler.post(brightnessController$$ExternalSyntheticLambda0);
    }

    public final void onChanged(int i, boolean z, boolean z2) {
        boolean z3 = !this.mTrackingTouch && z;
        this.mTrackingTouch = z;
        if (z3 && this.mIsBrightnessOverriddenByWindow) {
            this.mControl.showToast();
        }
        if (this.mExternalChange || this.mIsBrightnessOverriddenByWindow) {
            if (LogUtil.getNormalDebug()) {
                ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_QS, "CentralSurfaces.BrightnessController", new StringBuilder("onChanged: ignore, mExternalChange="), this.mExternalChange);
                return;
            }
            return;
        }
        Trace.traceBegin(8L, "BrightnessController#onChanged");
        OplusBrightnessControllerEx oplusBrightnessControllerEx = getOplusBrightnessControllerEx();
        if (oplusBrightnessControllerEx.isMultiBits()) {
            this.mIsChangedByUser = true;
            int brightnessMin = oplusBrightnessControllerEx.getBrightnessMin() + i;
            oplusBrightnessControllerEx.setTemporaryBrightness(this.mDisplayId, brightnessMin, z);
            if (z) {
                return;
            }
            Handler handler = this.mBackgroundHandler;
            AnonymousClass11 anonymousClass11 = new AnonymousClass11();
            anonymousClass11.val$brightnessValue = brightnessMin;
            anonymousClass11.val$controllerEx = oplusBrightnessControllerEx;
            VarHandle.storeStoreFence();
            handler.post(anonymousClass11);
            return;
        }
        int i2 = this.mAutomatic ? 219 : 218;
        float f = this.mBrightnessMin;
        float f2 = this.mBrightnessMax;
        float fMin = MathUtils.min(BrightnessUtils.convertGammaToLinearFloat(f, f2, i), f2);
        if (z2) {
            MetricsLogger.action(this.mContext, i2, BrightnessSynchronizer.brightnessFloatToInt(fMin));
        }
        setBrightness(fMin);
        if (!z) {
            AnonymousClass12 anonymousClass12 = new AnonymousClass12();
            anonymousClass12.this$0 = this;
            anonymousClass12.val$valFloat = fMin;
            VarHandle.storeStoreFence();
            AsyncTask.execute(anonymousClass12);
        }
        Trace.traceEnd(8L);
    }

    public final void registerBrightnessObserver() {
        BrightnessObserver brightnessObserver = this.mBrightnessObserver;
        Objects.requireNonNull(brightnessObserver);
        int i = 1;
        BrightnessController$$ExternalSyntheticLambda1 brightnessController$$ExternalSyntheticLambda1 = new BrightnessController$$ExternalSyntheticLambda1(i);
        brightnessController$$ExternalSyntheticLambda1.f$0 = brightnessObserver;
        VarHandle.storeStoreFence();
        Handler handler = this.mBackgroundHandler;
        handler.post(brightnessController$$ExternalSyntheticLambda1);
        BrightnessController$$ExternalSyntheticLambda2 brightnessController$$ExternalSyntheticLambda2 = new BrightnessController$$ExternalSyntheticLambda2(i);
        brightnessController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        handler.post(brightnessController$$ExternalSyntheticLambda2);
    }

    public final void registerCallbacks() {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_QS, "CentralSurfaces.BrightnessController", "registerCallbacks mControl: " + this.mControl);
        }
        Handler handler = this.mBackgroundHandler;
        AnonymousClass2 anonymousClass2 = this.mStartListeningRunnable;
        handler.removeCallbacks(anonymousClass2);
        handler.post(anonymousClass2);
        this.mIsChangedByUser = false;
        Handler handler2 = this.mMainHandler;
        handler2.removeMessages(2);
        handler2.sendEmptyMessage(2);
    }

    public void setAllowRefreshSliderWhenListening(boolean z) {
        this.mAllowRefreshSliderWhenListening = z;
    }

    @Override // com.android.systemui.qs.brightness.MirroredBrightnessController
    public void setMirror(MirrorController mirrorController) {
        this.mControl.setMirrorControllerAndMirror(mirrorController);
    }

    public final void unregisterBrightnessObserver() {
        BrightnessObserver brightnessObserver = this.mBrightnessObserver;
        Objects.requireNonNull(brightnessObserver);
        int i = 0;
        BrightnessController$$ExternalSyntheticLambda1 brightnessController$$ExternalSyntheticLambda1 = new BrightnessController$$ExternalSyntheticLambda1(i);
        brightnessController$$ExternalSyntheticLambda1.f$0 = brightnessObserver;
        VarHandle.storeStoreFence();
        Handler handler = this.mBackgroundHandler;
        handler.post(brightnessController$$ExternalSyntheticLambda1);
        BrightnessController$$ExternalSyntheticLambda2 brightnessController$$ExternalSyntheticLambda2 = new BrightnessController$$ExternalSyntheticLambda2(i);
        brightnessController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        handler.post(brightnessController$$ExternalSyntheticLambda2);
    }

    public final void unregisterCallbacks() {
        Handler handler = this.mBackgroundHandler;
        AnonymousClass2 anonymousClass2 = this.mStopListeningRunnable;
        handler.removeCallbacks(anonymousClass2);
        handler.post(anonymousClass2);
        this.mIsChangedByUser = false;
        Handler handler2 = this.mMainHandler;
        handler2.removeMessages(3);
        handler2.sendEmptyMessage(3);
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_QS, "CentralSurfaces.BrightnessController", "UnregisterCallbacks");
        }
    }

    public final void updateSlider(int i) {
        IBrightnessSliderController iBrightnessSliderController = this.mControl;
        if (i == iBrightnessSliderController.getValue() && LogUtil.getNormalDebug()) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "updateSlider sliderValue= ", " getValue= ");
            sbM.append(iBrightnessSliderController.getValue());
            LogUtil.d(LogUtil.TAG_QS, "CentralSurfaces.BrightnessController", sbM.toString());
        }
        iBrightnessSliderController.setValue(i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.deprecated.brightness.BrightnessController$10, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass10 implements UserTracker.Callback {
        public /* synthetic */ BrightnessController this$0;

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
            BrightnessController brightnessController = this.this$0;
            Handler handler = brightnessController.mBackgroundHandler;
            handler.post(brightnessController.mUpdateModeRunnable);
            handler.post(brightnessController.mUpdateSliderRunnable);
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
}
