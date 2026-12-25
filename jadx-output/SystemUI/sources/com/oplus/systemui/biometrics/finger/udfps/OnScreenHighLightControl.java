package com.oplus.systemui.biometrics.finger.udfps;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.NativeHandle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.provider.Settings;
import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.heytap.accessory.BaseSocket;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import com.oplusos.systemui.common.util.PendingResult;
import com.pixelworks.hardware.IrisHal;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import vendor.display.config.V2_0.IDisplayConfig;
import vendor.oplus.hardware.displaypanelfeature.IDisplayPanelFeature;
import vendor.oplus.hardware.displaypanelfeature.V1_0.IDisplayPanelFeature;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OnScreenHighLightControl {
    public static final Companion Companion = new Companion();
    private static final String KEY_OPLUS_CUSTOMIZE_COLOR_MODE = "oplus_customize_color_mode";
    private static final String PREFERENCE_ONSCREEN_FINGERPRINT = "prefs_onscreen_fingerprint";
    private static final String TAG = "OnScreenHighLightControl";
    public int colorMode;
    private final Context context;
    private Runnable highlightVisibilityRunnable;
    public volatile boolean isDisplayColorEnable;
    public volatile boolean isHighlightEnable;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final Handler opticalUIUpdateHandler = KeyguardFingerprintUtils.INSTANCE.getOpticalUiUpdateHandler();
    private IBinder surfaceFlinger = ServiceManager.getService("SurfaceFlinger");
    private final OnScreenFingerprintUiMech uiMech;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public static final void access$enableDisplayIRIS(Companion companion, boolean z) {
            companion.getClass();
            try {
                IrisHal irisHal = new IrisHal();
                int[] iArr = new int[1];
                if (z) {
                    iArr[0] = 1;
                } else {
                    iArr[0] = 0;
                }
                if (irisHal.mHasIris) {
                    try {
                        if (irisHal.mUseAidl) {
                            irisHal.mAidlImpl.irisConfigureSet(iArr);
                        } else {
                            irisHal.mHidlImpl.irisConfigureSet(iArr);
                        }
                    } catch (RemoteException e) {
                        Log.e("IrisHal", "Access IIris failed", e);
                    }
                }
                KgdLogUtil.i(OnScreenHighLightControl.TAG, "enableDisplayIRIS enable=" + z);
            } catch (Exception unused) {
                KgdLogUtil.e(OnScreenHighLightControl.TAG, "enableDisplayIRIS fail");
            }
        }

        public final boolean donotHighlightWhileFadingIn(Context context) {
            NotificationShadeWindowController notificationShadeWindowController;
            KeyguardFeatureOption.INSTANCE.getClass();
            if (!KeyguardFeatureOption.isSupportOpticalFps() || (notificationShadeWindowController = (NotificationShadeWindowController) Dependency.sDependency.getDependencyInner(NotificationShadeWindowController.class)) == null || !((NotificationShadeWindowControllerImpl) notificationShadeWindowController).mCurrentState.shadeFadingIn) {
                return false;
            }
            if (!KeyguardFeatureOption.isFingerprintDelayAuth() && !isEyeProtectModeOn(context) && !AODDisplayUtil.getInstance(context).mFPDelayAuth) {
                if (!isEnableIrisSwitch()) {
                    return false;
                }
                if (!AODDisplayUtil.getInstance(context).isWorkshopProcessType() && !AODDisplayUtil.getInstance(context).isPanoramicProcessType()) {
                    return false;
                }
            }
            return true;
        }

        public final int[] getDisplayPanelFeature(int i, int[] iArr) throws InterruptedException {
            PendingResult pendingResult = new PendingResult();
            try {
                IDisplayPanelFeature aidlService = KeyguardUtils.Companion.getAidlService();
                if (aidlService != null) {
                    aidlService.getDisplayPanelFeatureValue(i, iArr);
                    return iArr;
                }
                vendor.oplus.hardware.displaypanelfeature.V1_0.IDisplayPanelFeature service = vendor.oplus.hardware.displaypanelfeature.V1_0.IDisplayPanelFeature.getService();
                if (service == null) {
                    KgdLogUtil.w(OnScreenHighLightControl.TAG, "achieve displayPanelFeature failed");
                    return null;
                }
                OnScreenHighLightControl$Companion$getDisplayPanelFeature$1 onScreenHighLightControl$Companion$getDisplayPanelFeature$1 = new OnScreenHighLightControl$Companion$getDisplayPanelFeature$1();
                onScreenHighLightControl$Companion$getDisplayPanelFeature$1.$pendingResult = pendingResult;
                VarHandle.storeStoreFence();
                ((IDisplayPanelFeature.Proxy) service).getDisplayPanelFeatureValue(i, onScreenHighLightControl$Companion$getDisplayPanelFeature$1);
                try {
                    pendingResult.mLatch.await(1L, TimeUnit.SECONDS);
                } catch (InterruptedException e) {
                    Log.i("PendingResult", e.getMessage());
                }
                return (int[]) pendingResult.mResult;
            } catch (Exception e2) {
                OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("getDisplayFeature error: ", e2.getMessage(), OnScreenHighLightControl.TAG);
                return null;
            }
        }

        public final boolean isDisplayColorModeCalibrateSupport() throws InterruptedException {
            int[] displayPanelFeature = getDisplayPanelFeature(179, new int[10]);
            KeyguardVFXController$$ExternalSyntheticOutline0.m("isDisplayColorModeCalibrateSupport=", displayPanelFeature != null ? Arrays.toString(displayPanelFeature) : "null", OnScreenHighLightControl.TAG);
            return displayPanelFeature != null && displayPanelFeature.length > 0 && displayPanelFeature[0] == 1;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean isEnableIrisSwitch() throws java.lang.InterruptedException {
            /*
                r4 = this;
                r0 = 32
                int[] r0 = new int[r0]
                r1 = 211(0xd3, float:2.96E-43)
                int[] r4 = r4.getDisplayPanelFeature(r1, r0)
                if (r4 == 0) goto L11
                java.lang.String r0 = java.util.Arrays.toString(r4)
                goto L14
            L11:
                java.lang.String r0 = "null"
            L14:
                java.lang.String r1 = "isDisplayFodColorSupport ---, feature = "
                java.lang.String r2 = "OnScreenHighLightControl"
                com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0.m(r1, r0, r2)
                r0 = 0
                if (r4 == 0) goto L32
                int r1 = r4.length
                if (r1 != 0) goto L22
                goto L32
            L22:
                r1 = r4[r0]
                r1 = r1 & 256(0x100, float:3.59E-43)
                java.lang.String r3 = "isDisplayFodColorSupport ---, isDisplayFodColorSupport = "
                com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0.m(r1, r3, r2)
                r4 = r4[r0]
                r4 = r4 & 256(0x100, float:3.59E-43)
                if (r4 == 0) goto L32
                goto L3f
            L32:
                com.oplusos.systemui.common.feature.KeyguardFeatureOption r4 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.INSTANCE
                r4.getClass()
                boolean r4 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.isDisableIrisSwitch()
                if (r4 != 0) goto L3f
                r4 = 1
                return r4
            L3f:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.OnScreenHighLightControl.Companion.isEnableIrisSwitch():boolean");
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean isEyeProtectModeOn(android.content.Context r3) throws java.lang.InterruptedException {
            /*
                r2 = this;
                r0 = 32
                int[] r0 = new int[r0]
                r1 = 211(0xd3, float:2.96E-43)
                int[] r2 = r2.getDisplayPanelFeature(r1, r0)
                r0 = 0
                if (r2 == 0) goto L1b
                int r1 = r2.length
                if (r1 == 0) goto L1b
                r2 = r2[r0]
                r1 = r2 & 256(0x100, float:3.59E-43)
                if (r1 != 0) goto L28
                r2 = r2 & 16
                if (r2 == 0) goto L1b
                goto L28
            L1b:
                android.os.customize.OplusCustomizeSettingsManager r2 = android.os.customize.OplusCustomizeSettingsManager.getInstance(r3)
                r3 = 0
                boolean r2 = r2.isProtectEyesOn(r3)
                if (r2 == 0) goto L28
                r2 = 1
                return r2
            L28:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.OnScreenHighLightControl.Companion.isEyeProtectModeOn(android.content.Context):boolean");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.OnScreenHighLightControl$highlightControl$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ boolean $enable;
        public /* synthetic */ OnScreenHighLightControl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.uiMech.notifyHighlightVisibleUpdate(this.$enable);
        }
    }

    public OnScreenHighLightControl(Context context, KeyguardUpdateMonitor keyguardUpdateMonitor, OnScreenFingerprintUiMech onScreenFingerprintUiMech) {
        this.context = context;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.uiMech = onScreenFingerprintUiMech;
        this.colorMode = -1;
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isSupportColorMode() && !Companion.isDisplayColorModeCalibrateSupport()) {
            int i = context.getSharedPreferences(PREFERENCE_ONSCREEN_FINGERPRINT, 0).getInt(KEY_OPLUS_CUSTOMIZE_COLOR_MODE, -1);
            this.colorMode = i;
            if (i != -1) {
                Settings.Secure.putInt(context.getContentResolver(), KEY_OPLUS_CUSTOMIZE_COLOR_MODE, this.colorMode);
            }
        }
    }

    public static void controlPartialUpdate(boolean z) {
        try {
            IDisplayConfig service = IDisplayConfig.getService();
            if (service == null) {
                KgdLogUtil.w(TAG, "controlPartialUpdate return,iDisplayConfig is null");
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add((byte) 1);
            arrayList.add((byte) 0);
            arrayList.add((byte) 0);
            arrayList.add((byte) 0);
            arrayList.add(Byte.valueOf(z ? (byte) 1 : (byte) 0));
            arrayList.add((byte) 0);
            arrayList.add((byte) 0);
            arrayList.add((byte) 0);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new NativeHandle());
            ((IDisplayConfig.Proxy) service).perform(arrayList, arrayList2);
            KgdLogUtil.i(TAG, "controlPartialUpdate enable:" + z);
        } catch (Exception | NoClassDefFoundError unused) {
        }
    }

    public static void hbmControl(boolean z) {
        if (z) {
            try {
                controlPartialUpdate(false);
            } catch (Exception e) {
                KgdLogUtil.e(TAG, "hbmControl exception : " + e);
                return;
            }
        }
        vendor.oplus.hardware.displaypanelfeature.IDisplayPanelFeature aidlService = KeyguardUtils.Companion.getAidlService();
        if (aidlService != null) {
            aidlService.setDisplayPanelFeatureValue(22, new int[]{z ? 1 : 0});
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(z ? 1 : 0));
            vendor.oplus.hardware.displaypanelfeature.V1_0.IDisplayPanelFeature service = vendor.oplus.hardware.displaypanelfeature.V1_0.IDisplayPanelFeature.getService();
            if (service != null) {
                ((IDisplayPanelFeature.Proxy) service).setDisplayPanelFeatureValue(arrayList, 22);
            }
        }
        KgdLogUtil.i(TAG, "hbmControl enable:" + z);
        if (z) {
            return;
        }
        controlPartialUpdate(true);
    }

    public final void colorModeControl(Context context, boolean z) throws Settings.SettingNotFoundException {
        try {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isSupportColorMode() && !Companion.isDisplayColorModeCalibrateSupport() && !KeyguardFeatureOption.isDisableColorModeSwitch()) {
                FlavorOneFeatureOption.INSTANCE.getClass();
                if (FlavorOneFeatureOption.isFlavorOneDevice() && KeyguardFeatureOption.isLocalHBM()) {
                    return;
                }
                int i = -1;
                if (!z) {
                    if (this.colorMode != -1) {
                        Settings.Secure.putInt(context.getContentResolver(), KEY_OPLUS_CUSTOMIZE_COLOR_MODE, this.colorMode);
                    }
                    context.getSharedPreferences(PREFERENCE_ONSCREEN_FINGERPRINT, 0).edit().putInt(KEY_OPLUS_CUSTOMIZE_COLOR_MODE, -1).apply();
                } else {
                    try {
                        i = Settings.Secure.getInt(context.getContentResolver(), KEY_OPLUS_CUSTOMIZE_COLOR_MODE);
                    } catch (Exception unused) {
                    }
                    this.colorMode = i;
                    context.getSharedPreferences(PREFERENCE_ONSCREEN_FINGERPRINT, 0).edit().putInt(KEY_OPLUS_CUSTOMIZE_COLOR_MODE, this.colorMode).apply();
                    if (this.colorMode != 0) {
                        Settings.Secure.putInt(context.getContentResolver(), KEY_OPLUS_CUSTOMIZE_COLOR_MODE, 0);
                    }
                }
            }
        } catch (Exception unused2) {
        }
    }

    public final synchronized void highlightControl(Context context, boolean z, String str) {
        Handler handler;
        Handler handler2;
        Handler handler3;
        if (context != null) {
            try {
                if (this.isHighlightEnable != z) {
                    if (Companion.donotHighlightWhileFadingIn(context)) {
                        return;
                    }
                    this.isHighlightEnable = z;
                    KgdLogUtil.i(TAG, "highlightControl, enable=" + z + ",reason=" + str + ",isKeyguardVisible=" + this.keyguardUpdateMonitor.isKeyguardVisible$1() + ",sKeyguardComposed=,isServiceRequest=" + this.uiMech.isServiceRequest);
                    Runnable runnable = this.highlightVisibilityRunnable;
                    if (runnable != null && (handler3 = this.opticalUIUpdateHandler) != null) {
                        handler3.removeCallbacks(runnable);
                    }
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                    anonymousClass2.this$0 = this;
                    anonymousClass2.$enable = z;
                    VarHandle.storeStoreFence();
                    this.highlightVisibilityRunnable = anonymousClass2;
                    if (z) {
                        OplusSysUiSchedMgr.Companion.getInstance().requestSysResource(OplusSysUiSchedMgr.UafSceneEvent.SYSTEMUI_SHOW_DIMLAYER);
                        Runnable runnable2 = this.highlightVisibilityRunnable;
                        if (runnable2 != null && (handler = this.opticalUIUpdateHandler) != null) {
                            handler.post(runnable2);
                        }
                    } else {
                        OplusSysUiSchedMgr.Companion.getInstance().releaseSysResource(OplusSysUiSchedMgr.UafSceneEvent.SYSTEMUI_SHOW_DIMLAYER);
                        Runnable runnable3 = this.highlightVisibilityRunnable;
                        if (runnable3 != null && (handler2 = this.opticalUIUpdateHandler) != null) {
                            handler2.postDelayed(runnable3, this.uiMech.getWindowHideDelayDuration());
                        }
                    }
                    talkToSurfaceFlingerForHighlight(z);
                    hbmControl(z);
                    updateDisplayIRISAndColorMode(context, z, str);
                }
            } finally {
            }
        }
    }

    public final void setDisplayColorEnable(boolean z) {
        this.isDisplayColorEnable = z;
    }

    public final void setHighlightEnable(boolean z) {
        this.isHighlightEnable = z;
    }

    public final void talkToSurfaceFlingerForHighlight(boolean z) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("android.ui.ISurfaceComposer");
        parcelObtain.writeInt(!z ? 1 : 0);
        try {
            try {
                if (this.surfaceFlinger == null) {
                    this.surfaceFlinger = ServiceManager.getService("SurfaceFlinger");
                }
                IBinder iBinder = this.surfaceFlinger;
                if (iBinder != null) {
                    iBinder.getClass();
                    iBinder.transact(BaseSocket.ERROR_CONNECTION_ALREADY_CLOSED, parcelObtain, null, 0);
                    KgdLogUtil.i(TAG, "talkToSurfaceFlingerForHighlight, enable=" + z);
                } else {
                    KgdLogUtil.w(TAG, "talkToSurfaceFlingerForHighlight, sf null");
                }
                parcelObtain.recycle();
            } catch (Exception e) {
                KgdLogUtil.e(TAG, "talkToSurfaceFlingerForHighlight failed" + e.getMessage());
                parcelObtain.recycle();
            }
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }

    public final synchronized void updateDisplayIRISAndColorMode(Context context, boolean z, String str) {
        if (context != null) {
            try {
                KeyguardFeatureOption.INSTANCE.getClass();
                if (!KeyguardFeatureOption.isSupportUltrasonicFps() && this.isDisplayColorEnable != z) {
                    this.isDisplayColorEnable = z;
                    Companion companion = Companion;
                    boolean zIsEnableIrisSwitch = companion.isEnableIrisSwitch();
                    KgdLogUtil.i(TAG, "updateDisplayIRISAndColorMode, enable= " + z + ", isEnableIrisSwitch = " + zIsEnableIrisSwitch + ", reason=" + str);
                    if (zIsEnableIrisSwitch) {
                        Companion.access$enableDisplayIRIS(companion, !z);
                    }
                    colorModeControl(context, z);
                }
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void updateHighlightState(android.content.Context r2, java.lang.String r3) {
        /*
            r1 = this;
            monitor-enter(r1)
            com.android.keyguard.KeyguardUpdateMonitor r0 = r1.keyguardUpdateMonitor     // Catch: java.lang.Throwable -> L22
            boolean r0 = r0.mKeyguardShowing     // Catch: java.lang.Throwable -> L22
            if (r0 == 0) goto L24
            com.oplus.keyguard.utils.KeyguardRapidUnlockUtils$Companion r0 = com.oplus.keyguard.utils.KeyguardRapidUnlockUtils.Companion     // Catch: java.lang.Throwable -> L22
            boolean r0 = r0.getKeyguardComposed()     // Catch: java.lang.Throwable -> L22
            if (r0 == 0) goto L24
            com.oplus.systemui.biometrics.finger.FingerSwitchHelper$Companion r0 = com.oplus.systemui.biometrics.finger.FingerSwitchHelper.Companion     // Catch: java.lang.Throwable -> L22
            com.oplus.systemui.biometrics.finger.FingerSwitchHelper r0 = r0.getInstance(r2)     // Catch: java.lang.Throwable -> L22
            boolean r0 = r0.isFingerprintUnlockEnable()     // Catch: java.lang.Throwable -> L22
            if (r0 == 0) goto L24
            com.android.keyguard.KeyguardUpdateMonitor r0 = r1.keyguardUpdateMonitor     // Catch: java.lang.Throwable -> L22
            boolean r0 = r0.mKeyguardGoingAway     // Catch: java.lang.Throwable -> L22
            if (r0 == 0) goto L2a
            goto L24
        L22:
            r2 = move-exception
            goto L32
        L24:
            com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech r0 = r1.uiMech     // Catch: java.lang.Throwable -> L22
            boolean r0 = r0.isServiceRequest     // Catch: java.lang.Throwable -> L22
            if (r0 == 0) goto L2c
        L2a:
            r0 = 1
            goto L2d
        L2c:
            r0 = 0
        L2d:
            r1.highlightControl(r2, r0, r3)     // Catch: java.lang.Throwable -> L22
            monitor-exit(r1)
            return
        L32:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L22
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.OnScreenHighLightControl.updateHighlightState(android.content.Context, java.lang.String):void");
    }
}
