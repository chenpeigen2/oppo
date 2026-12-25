package com.oplus.charge.viewmodel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemProperties;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.view.inspector.WindowInspector;
import android.widget.FrameLayout;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.internal.graphics.drawable.BackgroundBlurDrawable;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.oplus.charge.model.OplusChargeInfo;
import com.oplus.charge.util.ChargeLogUtil;
import com.oplus.charge.util.ChargeUtil;
import com.oplus.charge.view.ChargeAnimLayoutVfxWaterWave;
import com.oplus.charge.view.ChargingSiphonAnimLayout;
import com.oplus.charge.view.CircleView;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusChargeAnimImpl {
    public static final Companion Companion = new Companion();
    private static final String SINGLE_SPEEDUP_KEY = "single_speed_charge_state";
    public static final String TAG = "OplusChargeAnimImpl";
    private static volatile OplusChargeAnimImpl instance;
    private BackgroundBlurDrawable blurDrawable;
    private IUpdateChargingAnimCallback chargeAnimCallback;
    private ChargeAnimLayoutVfxWaterWave chargeAnimLayoutVfx;
    private FrameLayout chargeAnimView;
    private CircleView circleView;
    private FrameLayout contentLayout;
    private Context context;
    private final Runnable delayStartVfxAnimRunnable;
    private final Runnable delayStopVfxAnimRunnable;
    private final IChargeAnimFadeOut fadeOutListener;
    private ChargingSiphonAnimLayout frameChargeLayout;
    private LayoutInflater inflater;
    public boolean isSmartChargeSwitchOn;
    public int level;
    public boolean longClickTriggered;

    @SuppressLint({"ClickableViewAccessibility"})
    private View.OnTouchListener mCircleToucheListener;
    private final Runnable mDelayCancelAnimRunnable;

    @SuppressLint({"ClickableViewAccessibility"})
    private View.OnTouchListener mToucheListener;
    private View.OnLongClickListener onLongClickListener;
    private PowerManager powerManager;
    private final WindowManager.LayoutParams subParams;
    public boolean supportSubDisplay;
    private WindowManager windowManager;
    private OplusChargeInfo oplusChargeInfo = new OplusChargeInfo();
    private final FrameLayout.LayoutParams subLayoutParams = new FrameLayout.LayoutParams(-1, -1);
    private ArrayList<IChargeAnimChangedListener> chargeAnimChangedListeners = new ArrayList<>();
    private String reason = "";
    private final Handler handler = new Handler(Looper.getMainLooper());
    public boolean isOpen = true;
    public int chargeAnimState = 4;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final OplusChargeAnimImpl getInstance(Context context) {
            OplusChargeAnimImpl oplusChargeAnimImpl;
            OplusChargeAnimImpl oplusChargeAnimImpl2 = OplusChargeAnimImpl.instance;
            if (oplusChargeAnimImpl2 != null) {
                return oplusChargeAnimImpl2;
            }
            synchronized (this) {
                oplusChargeAnimImpl = OplusChargeAnimImpl.instance;
                if (oplusChargeAnimImpl == null) {
                    oplusChargeAnimImpl = new OplusChargeAnimImpl(context);
                    OplusChargeAnimImpl.instance = oplusChargeAnimImpl;
                    oplusChargeAnimImpl.powerManager = (PowerManager) context.getSystemService("power");
                }
            }
            return oplusChargeAnimImpl;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface IChargeAnimChangedListener {
    }

    public OplusChargeAnimImpl(Context context) {
        this.context = context;
        int i = 1;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.flags = (layoutParams.flags & (-65539)) | 17696000;
        layoutParams.format = -3;
        layoutParams.gravity = 17;
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.setTitle("OplusSubChargeAnimationView");
        layoutParams.privateFlags = 16;
        layoutParams.type = 2038;
        layoutParams.layoutInDisplayCutoutMode = 1;
        if (ChargeUtil.sIsShowing) {
            layoutParams.userActivityTimeout = 15000L;
        }
        this.subParams = layoutParams;
        int i2 = 0;
        OplusChargeAnimImpl$mToucheListener$1 oplusChargeAnimImpl$mToucheListener$1 = new OplusChargeAnimImpl$mToucheListener$1(i2);
        oplusChargeAnimImpl$mToucheListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mToucheListener = oplusChargeAnimImpl$mToucheListener$1;
        OplusChargeAnimImpl$mToucheListener$1 oplusChargeAnimImpl$mToucheListener$12 = new OplusChargeAnimImpl$mToucheListener$1(i);
        oplusChargeAnimImpl$mToucheListener$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCircleToucheListener = oplusChargeAnimImpl$mToucheListener$12;
        OplusChargeAnimImpl$onLongClickListener$1 oplusChargeAnimImpl$onLongClickListener$1 = new OplusChargeAnimImpl$onLongClickListener$1();
        oplusChargeAnimImpl$onLongClickListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onLongClickListener = oplusChargeAnimImpl$onLongClickListener$1;
        OplusChargeAnimImpl$fadeOutListener$1 oplusChargeAnimImpl$fadeOutListener$1 = new OplusChargeAnimImpl$fadeOutListener$1();
        oplusChargeAnimImpl$fadeOutListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.fadeOutListener = oplusChargeAnimImpl$fadeOutListener$1;
        OplusChargeAnimImpl$delayStopVfxAnimRunnable$1 oplusChargeAnimImpl$delayStopVfxAnimRunnable$1 = new OplusChargeAnimImpl$delayStopVfxAnimRunnable$1(2);
        oplusChargeAnimImpl$delayStopVfxAnimRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDelayCancelAnimRunnable = oplusChargeAnimImpl$delayStopVfxAnimRunnable$1;
        OplusChargeAnimImpl$delayStopVfxAnimRunnable$1 oplusChargeAnimImpl$delayStopVfxAnimRunnable$12 = new OplusChargeAnimImpl$delayStopVfxAnimRunnable$1(i);
        oplusChargeAnimImpl$delayStopVfxAnimRunnable$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.delayStartVfxAnimRunnable = oplusChargeAnimImpl$delayStopVfxAnimRunnable$12;
        OplusChargeAnimImpl$delayStopVfxAnimRunnable$1 oplusChargeAnimImpl$delayStopVfxAnimRunnable$13 = new OplusChargeAnimImpl$delayStopVfxAnimRunnable$1(i2);
        oplusChargeAnimImpl$delayStopVfxAnimRunnable$13.this$0 = this;
        VarHandle.storeStoreFence();
        this.delayStopVfxAnimRunnable = oplusChargeAnimImpl$delayStopVfxAnimRunnable$13;
    }

    public static final void access$notifyWaterWaveStart(OplusChargeAnimImpl oplusChargeAnimImpl, float f) {
        ArrayList<IChargeAnimChangedListener> arrayList = oplusChargeAnimImpl.chargeAnimChangedListeners;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            IChargeAnimChangedListener iChargeAnimChangedListener = arrayList.get(i);
            i++;
            ((OplusChargeAnimController) iChargeAnimChangedListener).onWaterWaveVFXStart();
        }
    }

    public static final void access$singleChargeSpeedUp(OplusChargeAnimImpl oplusChargeAnimImpl) {
        if (!oplusChargeAnimImpl.oplusChargeInfo.isSupportSingleSmartCharge || ChargeUtil.getCurrentUser() != 0) {
            ChargeLogUtil.d(TAG, "singleChargeSpeedUp return not support or not systerm user");
            return;
        }
        if (ChargeUtil.mIsChargeProtectionStatus) {
            ChargeLogUtil.d(TAG, "singleChargeSpeedUp return charge protection status");
            return;
        }
        BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new OplusChargeAnimImpl$singleChargeSpeedUp$1(oplusChargeAnimImpl, null), 2);
        IUpdateChargingAnimCallback iUpdateChargingAnimCallback = oplusChargeAnimImpl.chargeAnimCallback;
        if (iUpdateChargingAnimCallback != null) {
            iUpdateChargingAnimCallback.onSingleSpeedUpCharge();
        }
    }

    public final boolean allowWaterWave() {
        Typeface typeface = ChargeUtil.mTypeface;
        boolean z = false;
        boolean z2 = SystemProperties.getInt("persist.sys.oplus.anim_level", -1) == 1;
        boolean z3 = this.chargeAnimLayoutVfx != null;
        if (z2 && z3) {
            z = true;
        }
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("allowWaterWave = ", ", isChargingAnimShow = ", ", isHighAnimLevel = ", z, z3);
        sbM.append(z2);
        ChargeLogUtil.i(TAG, sbM.toString());
        return z;
    }

    public final Context getContext() {
        return this.context;
    }

    public final void notifyChargeAnimChanged(int i) {
        ArrayList<IChargeAnimChangedListener> arrayList = this.chargeAnimChangedListeners;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            IChargeAnimChangedListener iChargeAnimChangedListener = arrayList.get(i2);
            i2++;
            ((OplusChargeAnimController) iChargeAnimChangedListener).onChargeAnimChange(i);
        }
    }

    public final void notifyWaterWaveStop() {
        ArrayList<IChargeAnimChangedListener> arrayList = this.chargeAnimChangedListeners;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            IChargeAnimChangedListener iChargeAnimChangedListener = arrayList.get(i);
            i++;
            ((OplusChargeAnimController) iChargeAnimChangedListener).onWaterWaveVFXStop();
        }
    }

    public final void registerListener(IChargeAnimChangedListener iChargeAnimChangedListener) {
        if (this.chargeAnimChangedListeners.contains(iChargeAnimChangedListener)) {
            return;
        }
        this.chargeAnimChangedListeners.add(iChargeAnimChangedListener);
    }

    public final void removeMainChargeView() {
        WindowManager windowManager;
        if (WindowInspector.getGlobalWindowViews().contains(this.chargeAnimView)) {
            ChargeLogUtil.i(TAG, "remove mChargeAnimView");
            Context context = this.context;
            if (context != null && (windowManager = (WindowManager) context.getSystemService(WindowManager.class)) != null) {
                windowManager.removeView(this.chargeAnimView);
            }
            FrameLayout frameLayout = this.chargeAnimView;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            ChargeAnimLayoutVfxWaterWave chargeAnimLayoutVfxWaterWave = this.chargeAnimLayoutVfx;
            if (chargeAnimLayoutVfxWaterWave != null) {
                chargeAnimLayoutVfxWaterWave.setFadeOutCallback(null);
            }
            ChargingSiphonAnimLayout chargingSiphonAnimLayout = this.frameChargeLayout;
            if (chargingSiphonAnimLayout != null) {
                chargingSiphonAnimLayout.setFadeOutCallback(null);
            }
            ChargeUtil.setSubDisplayShow(false);
        }
    }

    public final void removeSubVFXView() {
        WindowManager windowManager;
        if (WindowInspector.getGlobalWindowViews().contains(this.contentLayout)) {
            ChargeLogUtil.i(TAG, "remove contentLayout");
            Context context = this.context;
            if (context != null && (windowManager = (WindowManager) context.getSystemService(WindowManager.class)) != null) {
                windowManager.removeView(this.contentLayout);
            }
            FrameLayout frameLayout = this.contentLayout;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            ChargeAnimLayoutVfxWaterWave chargeAnimLayoutVfxWaterWave = this.chargeAnimLayoutVfx;
            if (chargeAnimLayoutVfxWaterWave != null) {
                chargeAnimLayoutVfxWaterWave.setFadeOutCallback(null);
            }
            ChargeUtil.setSubDisplayShow(false);
        }
    }

    public final void removeView() {
        Object objM10817constructorimpl;
        if (this.chargeAnimLayoutVfx == null && this.frameChargeLayout == null) {
            return;
        }
        ChargeLogUtil.i(TAG, "removeView, reason: " + this.reason);
        if (!ChargeUtil.getIsUseFrameCharge() && allowWaterWave()) {
            if (this.handler.hasCallbacks(this.delayStartVfxAnimRunnable)) {
                this.handler.removeCallbacks(this.delayStartVfxAnimRunnable);
            }
            if (this.handler.hasCallbacks(this.delayStopVfxAnimRunnable)) {
                this.handler.removeCallbacks(this.delayStopVfxAnimRunnable);
            }
            notifyWaterWaveStop();
        }
        try {
            if (!this.supportSubDisplay || this.isOpen) {
                removeMainChargeView();
            } else {
                removeSubVFXView();
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) != null) {
            Log.e(TAG, "remove mChargeAnimLayoutVfx fails , IllegalArgumentException");
        }
        ChargeAnimLayoutVfxWaterWave chargeAnimLayoutVfxWaterWave = this.chargeAnimLayoutVfx;
        if (chargeAnimLayoutVfxWaterWave != null) {
            chargeAnimLayoutVfxWaterWave.wattageCache = -1;
        }
        if (chargeAnimLayoutVfxWaterWave != null) {
            chargeAnimLayoutVfxWaterWave.removeRingView();
        }
        this.chargeAnimLayoutVfx = null;
        this.frameChargeLayout = null;
        this.chargeAnimCallback = null;
        this.chargeAnimView = null;
        this.circleView = null;
        this.contentLayout = null;
        this.chargeAnimState = 4;
        if (this.handler.hasCallbacks(this.mDelayCancelAnimRunnable)) {
            this.handler.removeCallbacks(this.mDelayCancelAnimRunnable);
        }
        notifyChargeAnimChanged(4);
    }

    public final void setContext(Context context) {
        this.context = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0182 A[PHI: r4
  0x0182: PHI (r4v12 int) = (r4v8 int), (r4v8 int), (r4v8 int), (r4v46 int), (r4v46 int), (r4v46 int) binds: [B:85:0x019d, B:87:0x01a3, B:89:0x01a9, B:70:0x016c, B:72:0x0172, B:74:0x0178] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateChargeAnimState(int r10, java.lang.String r11) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1004
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.charge.viewmodel.OplusChargeAnimImpl.updateChargeAnimState(int, java.lang.String):void");
    }

    public final void updateContext(Context context) {
        this.context = context;
    }

    public final void updateLevel(int i) {
        IUpdateChargingAnimCallback iUpdateChargingAnimCallback;
        ChargeLogUtil.i(TAG, "updateLevel level=" + i);
        if (i != this.level) {
            this.level = i;
            this.oplusChargeInfo.setLevel(i);
            if (this.chargeAnimState != 2 || (iUpdateChargingAnimCallback = this.chargeAnimCallback) == null) {
                return;
            }
            iUpdateChargingAnimCallback.onUpdateLevel(i);
        }
    }

    public final void updateOpenState(boolean z) {
        if (this.isOpen != z) {
            this.reason = "fold change";
            removeView();
            this.isOpen = z;
        }
    }

    public final void updateOplusChargeInfo(boolean z, int i, String str, int i2, int i3, boolean z2, boolean z3) {
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("updateOplusChargeInfo-  chargeAnimState : ", this.chargeAnimState, ", isWirelessCharge : ", ", chargeWattage : ", z);
        ConstraintWidget$$ExternalSyntheticOutline0.m(i2, str, ", chargeWattageOrigin : ", ", chargerTechnology : ", sbM);
        ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(i3, ", isHeatStateActive : ", ",, isSupportSingleSmartCharge : ", sbM, z2);
        sbM.append(z3);
        ChargeLogUtil.i(TAG, sbM.toString());
        boolean zUpdateChargeInfoAndCheckNeedRefresh = this.oplusChargeInfo.updateChargeInfoAndCheckNeedRefresh(z, i, str, i2, i3, z2, z3);
        if (this.chargeAnimState == 2 && zUpdateChargeInfoAndCheckNeedRefresh) {
            ChargeLogUtil.i(TAG, "updateOplusChargeInfo onChargingAnimChanged");
            IUpdateChargingAnimCallback iUpdateChargingAnimCallback = this.chargeAnimCallback;
            if (iUpdateChargingAnimCallback != null) {
                iUpdateChargingAnimCallback.onChargingAnimChanged(this.oplusChargeInfo, this.isSmartChargeSwitchOn);
            }
            IUpdateChargingAnimCallback iUpdateChargingAnimCallback2 = this.chargeAnimCallback;
            if (iUpdateChargingAnimCallback2 != null) {
                iUpdateChargingAnimCallback2.onResume();
            }
        }
    }
}
