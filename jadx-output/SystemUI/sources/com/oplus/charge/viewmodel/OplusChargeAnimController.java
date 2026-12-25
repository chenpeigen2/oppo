package com.oplus.charge.viewmodel;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.provider.Settings;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import com.coe.syseffect.COESysEffect;
import com.oplus.charge.util.ChargeLogUtil;
import com.oplus.charge.util.ChargeUtil;
import com.oplus.charge.viewmodel.OplusChargeAnimImpl;
import com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl;
import com.oplus.vfxsdk.common.Animator;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusChargeAnimController implements IOplusChargeAnimController, OplusChargeAnimImpl.IChargeAnimChangedListener {
    public static final Companion Companion = new Companion();
    private static OplusChargeAnimController mOplusChargeAnimController;
    private final ArrayList<IChargeAnimStateChangedListener> listeners = new ArrayList<>();
    private Context mContext;
    private OplusChargeAnimImpl mOplusChargeAnimImpl;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final OplusChargeAnimController getInstance(Context context) {
            if (OplusChargeAnimController.mOplusChargeAnimController == null) {
                OplusChargeAnimController.mOplusChargeAnimController = new OplusChargeAnimController(context);
            }
            return OplusChargeAnimController.mOplusChargeAnimController;
        }
    }

    public OplusChargeAnimController(Context context) throws Settings.SettingNotFoundException {
        this.mContext = context;
        this.mOplusChargeAnimImpl = OplusChargeAnimImpl.Companion.getInstance(this.mContext);
        Context context2 = this.mContext;
        Handler handler = new Handler();
        boolean z = ChargeLogUtil.sNormal;
        ChargeLogUtil.sContext = context2.getApplicationContext();
        ChargeLogUtil.updateLevel();
        ChargeLogUtil.ChargeLogObserver chargeLogObserver = new ChargeLogUtil.ChargeLogObserver(handler);
        ContentResolver contentResolver = context2.getContentResolver();
        contentResolver.registerContentObserver(ChargeLogUtil.ChargeLogObserver.sUriDebug, false, chargeLogObserver);
        contentResolver.registerContentObserver(ChargeLogUtil.ChargeLogObserver.sLogSwitchUri, false, chargeLogObserver);
        OplusChargeAnimImpl oplusChargeAnimImpl = this.mOplusChargeAnimImpl;
        if (oplusChargeAnimImpl != null) {
            oplusChargeAnimImpl.registerListener(this);
        }
    }

    public static final OplusChargeAnimController getInstance(Context context) {
        return Companion.getInstance(context);
    }

    @Override // com.oplus.charge.viewmodel.IOplusChargeAnimController
    public void cancelChargeAnim(String str) {
        super.cancelChargeAnim(str);
    }

    public final Context getMContext() {
        return this.mContext;
    }

    @Override // com.oplus.charge.viewmodel.IOplusChargeAnimController
    public void init(Context context) {
        super.init(context);
    }

    @Override // com.oplus.charge.viewmodel.IOplusChargeAnimController
    public void isHighFramePlatform(Boolean bool) {
        ChargeUtil.setIsHighFramePlatform(Intrinsics.areEqual(bool, Boolean.TRUE));
    }

    public final void onChargeAnimChange(int i) {
        ArrayList<IChargeAnimStateChangedListener> arrayList = this.listeners;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            IChargeAnimStateChangedListener iChargeAnimStateChangedListener = arrayList.get(i2);
            i2++;
            ChargingAnimationImpl chargingAnimationImpl = (ChargingAnimationImpl) iChargeAnimStateChangedListener;
            chargingAnimationImpl.dispatchAnimStateChange(i, chargingAnimationImpl.mOplusAddBatteryStatus.isChargingForKeyguard());
            int i3 = chargingAnimationImpl.mChargeAnimState;
            chargingAnimationImpl.mChargeAnimState = i;
            if (i == 1 && chargingAnimationImpl.mUpdateMonitor.isKeyguardVisible$1()) {
                KeyguardFeatureOption.INSTANCE.getClass();
                if (KeyguardFeatureOption.isSupportUdfps()) {
                    chargingAnimationImpl.mUpdateMonitor.updateFingerprintListeningState(2);
                }
            }
            int i4 = chargingAnimationImpl.mChargeAnimState;
            if (i4 == 4 && i3 != i4) {
                KeyguardFeatureOption.INSTANCE.getClass();
                if (KeyguardFeatureOption.isSupportUdfps()) {
                    chargingAnimationImpl.mUpdateMonitor.updateFingerprintListeningState(2);
                }
            }
            int i5 = chargingAnimationImpl.mChargeAnimState;
            if (i5 == 4 && i3 != i5) {
                chargingAnimationImpl.recordAnimShowingState(0);
            }
            StringBuilder sb = new StringBuilder("onAnimStateChanged , mChargeState : ");
            sb.append(chargingAnimationImpl.mChargeAnimState);
            sb.append(" , isScreenOn : ");
            sb.append(chargingAnimationImpl.mIsScreenOn);
            sb.append(" , mStateChanged : ");
            sb.append(chargingAnimationImpl.mStateChanged);
            sb.append(" , isGoingToSleep : ");
            OplusChargeAnimController$$ExternalSyntheticOutline0.m("ChargingAnimationImpl", sb, chargingAnimationImpl.mUpdateMonitor.mGoingToSleep);
        }
    }

    public final void onWaterWaveVFXStart() {
        ArrayList<IChargeAnimStateChangedListener> arrayList = this.listeners;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            IChargeAnimStateChangedListener iChargeAnimStateChangedListener = arrayList.get(i);
            i++;
            ChargingAnimationImpl chargingAnimationImpl = (ChargingAnimationImpl) iChargeAnimStateChangedListener;
            COESysEffect cOESysEffect = chargingAnimationImpl.mEeffectView;
            if (cOESysEffect != null) {
                cOESysEffect.stopAllAnim();
                try {
                    chargingAnimationImpl.mEeffectView.load("ripple_update_density_001.coz", false, false);
                    SurfaceControlViewHost surfaceControlViewHost = chargingAnimationImpl.mSurfaceControlViewHost;
                    if (surfaceControlViewHost == null || surfaceControlViewHost.getSurfacePackage() == null || chargingAnimationImpl.mSurfaceControlViewHost.getSurfacePackage().getSurfaceControl() == null) {
                        Context context = chargingAnimationImpl.mContext;
                        chargingAnimationImpl.mSurfaceControlViewHost = new SurfaceControlViewHost(context, context.getDisplay(), null, "SystemUI_Charge");
                    }
                    SurfaceControlViewHost surfaceControlViewHost2 = chargingAnimationImpl.mSurfaceControlViewHost;
                    if (surfaceControlViewHost2 == null || surfaceControlViewHost2.getSurfacePackage() == null || chargingAnimationImpl.mSurfaceControlViewHost.getSurfacePackage().getSurfaceControl() == null) {
                        KgdLogUtil.i("ChargingAnimationImpl", "onVFXStart surfaceControlViewHost is invalid");
                    } else {
                        SurfaceControl surfaceControl = chargingAnimationImpl.mSurfaceControlViewHost.getSurfacePackage().getSurfaceControl();
                        if (surfaceControl == null || !surfaceControl.isValid()) {
                            KgdLogUtil.i("ChargingAnimationImpl", "onVFXStart sc is invalid");
                        } else {
                            chargingAnimationImpl.mEeffectView.setSurfaceControl(surfaceControl);
                            chargingAnimationImpl.mEeffectView.setAnimMode("animator1", Animator.AnimMode.LOOP);
                            chargingAnimationImpl.mEeffectView.setDensity(ChargeUtil.getInitialDisplayDensity() / 160.0f);
                            chargingAnimationImpl.mEeffectView.playAnim("animator1");
                            KgdLogUtil.i("ChargingAnimationImpl", "onVFXStart playAnim");
                        }
                    }
                } catch (Exception e) {
                    KgdLogUtil.e("ChargingAnimationImpl", "Exception in onVFXStart: " + e.getMessage());
                }
            }
        }
    }

    public final void onWaterWaveVFXStop() {
        ArrayList<IChargeAnimStateChangedListener> arrayList = this.listeners;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            IChargeAnimStateChangedListener iChargeAnimStateChangedListener = arrayList.get(i);
            i++;
            COESysEffect cOESysEffect = ((ChargingAnimationImpl) iChargeAnimStateChangedListener).mEeffectView;
            if (cOESysEffect != null) {
                cOESysEffect.setAnimMode("animator1", Animator.AnimMode.ONCE);
                KgdLogUtil.i("ChargingAnimationImpl", "onVFXStop stopAllAnim");
            }
        }
    }

    public final void onWaterWaveVFXStopImmediately() {
        ArrayList<IChargeAnimStateChangedListener> arrayList = this.listeners;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            IChargeAnimStateChangedListener iChargeAnimStateChangedListener = arrayList.get(i);
            i++;
            ChargingAnimationImpl chargingAnimationImpl = (ChargingAnimationImpl) iChargeAnimStateChangedListener;
            COESysEffect cOESysEffect = chargingAnimationImpl.mEeffectView;
            if (cOESysEffect != null) {
                cOESysEffect.seekAnimToEnd("animator1");
                chargingAnimationImpl.mEeffectView.stopAllAnim();
                KgdLogUtil.i("ChargingAnimationImpl", "onVFXStopImmediately stopAllAnim");
            }
        }
    }

    public final void onWaterWaveVFXWeaken() {
        ArrayList<IChargeAnimStateChangedListener> arrayList = this.listeners;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            IChargeAnimStateChangedListener iChargeAnimStateChangedListener = arrayList.get(i);
            i++;
            iChargeAnimStateChangedListener.getClass();
        }
    }

    @Override // com.oplus.charge.viewmodel.IOplusChargeAnimController
    public void registerListener(IChargeAnimStateChangedListener iChargeAnimStateChangedListener) {
        if (CollectionsKt___CollectionsKt.contains(this.listeners, iChargeAnimStateChangedListener) || iChargeAnimStateChangedListener == null) {
            return;
        }
        this.listeners.add(iChargeAnimStateChangedListener);
    }

    @Override // com.oplus.charge.viewmodel.IOplusChargeAnimController
    public void setKeyguardShowing(boolean z) {
        super.setKeyguardShowing(z);
    }

    public final void setMContext(Context context) {
        this.mContext = context;
    }

    @Override // com.oplus.charge.viewmodel.IOplusChargeAnimController
    public void setPreventShow(boolean z) {
        super.setPreventShow(z);
    }

    @Override // com.oplus.charge.viewmodel.IOplusChargeAnimController
    public void setSupportSubDisplay(boolean z) {
        OplusChargeAnimImpl oplusChargeAnimImpl = this.mOplusChargeAnimImpl;
        if (oplusChargeAnimImpl != null) {
            oplusChargeAnimImpl.supportSubDisplay = z;
        }
    }

    @Override // com.oplus.charge.viewmodel.IOplusChargeAnimController
    public void updateChargeAnimState(int i, String str) throws Resources.NotFoundException {
        OplusChargeAnimImpl oplusChargeAnimImpl = this.mOplusChargeAnimImpl;
        if (oplusChargeAnimImpl != null) {
            oplusChargeAnimImpl.updateChargeAnimState(i, str);
        }
    }

    @Override // com.oplus.charge.viewmodel.IOplusChargeAnimController
    public void updateContext(Context context) {
        this.mContext = context;
        OplusChargeAnimImpl oplusChargeAnimImpl = this.mOplusChargeAnimImpl;
        if (oplusChargeAnimImpl != null) {
            oplusChargeAnimImpl.updateContext(context);
        }
    }

    public final void updateLevel(int i) {
        OplusChargeAnimImpl oplusChargeAnimImpl = this.mOplusChargeAnimImpl;
        if (oplusChargeAnimImpl != null) {
            oplusChargeAnimImpl.updateLevel(i);
        }
    }

    public final void updateOpenState(boolean z) {
        OplusChargeAnimImpl oplusChargeAnimImpl = this.mOplusChargeAnimImpl;
        if (oplusChargeAnimImpl != null) {
            oplusChargeAnimImpl.updateOpenState(z);
        }
    }

    @Override // com.oplus.charge.viewmodel.IOplusChargeAnimController
    public void updateOplusChargeInfo(boolean z, int i, String str, int i2, int i3, boolean z2, boolean z3) {
        OplusChargeAnimImpl oplusChargeAnimImpl = this.mOplusChargeAnimImpl;
        if (oplusChargeAnimImpl != null) {
            oplusChargeAnimImpl.updateOplusChargeInfo(z, i, str, i2, i3, z2, z3);
        }
    }

    public final void updateSmartSwitchState(boolean z) {
        OplusChargeAnimImpl oplusChargeAnimImpl = this.mOplusChargeAnimImpl;
        if (oplusChargeAnimImpl != null) {
            ChargeLogUtil.i(OplusChargeAnimImpl.TAG, "updateSmartSwitchState : " + z);
            oplusChargeAnimImpl.isSmartChargeSwitchOn = z;
        }
    }
}
