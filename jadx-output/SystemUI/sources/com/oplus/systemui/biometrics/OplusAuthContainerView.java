package com.oplus.systemui.biometrics;

import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Handler;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.util.AttributeSet;
import android.view.IRotationWatcher;
import android.view.IWindowManager;
import android.view.WindowManagerGlobal;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusAuthContainerView extends FrameLayout {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusAuthContainerView";
    private AnimatorSet mAnimatorSet;
    public boolean mListenersRegistered;
    public int mRotation;
    private final IRotationWatcher.Stub mRotationWatcher;
    private LinearLayout mSideFpTip;
    private SpringAnimation mSpringAnim;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public /* synthetic */ OplusAuthContainerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final int getPosition() {
        int i = SystemProperties.getInt("debug.side.tip.position", -1);
        int dimension = (int) getContext().getResources().getDimension(R.dimen.side_fp_tip_position);
        if (!DeviceStateController.getInstance().isOpenOrHalfOpen()) {
            dimension = (int) getContext().getResources().getDimension(R.dimen.side_fp_tip_position_close);
        }
        return i > 0 ? i : dimension;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isSupportSidefps()) {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isFoldDevice() || FeatureOption.isFoldRemapDisabled()) {
                return;
            }
            startSideTipAnim();
            if (this.mListenersRegistered) {
                return;
            }
            this.mListenersRegistered = true;
            try {
                IWindowManager windowManagerService = WindowManagerGlobal.getWindowManagerService();
                if (windowManagerService != null) {
                    windowManagerService.watchRotation(this.mRotationWatcher, getContext().getDisplay().getDisplayId());
                }
            } catch (RemoteException unused) {
                KgdLogUtil.w(TAG, "registerListeners RemoteException");
            } catch (IllegalArgumentException unused2) {
                this.mListenersRegistered = false;
                KgdLogUtil.w(TAG, "RegisterListeners for the display failed");
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.mListenersRegistered) {
            this.mListenersRegistered = false;
            try {
                IWindowManager windowManagerService = WindowManagerGlobal.getWindowManagerService();
                if (windowManagerService != null) {
                    windowManagerService.removeRotationWatcher(this.mRotationWatcher);
                }
            } catch (RemoteException unused) {
                KgdLogUtil.w(TAG, "unregisterListeners RemoteException");
            }
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mSideFpTip = (LinearLayout) findViewById(R.id.side_fp_tip);
    }

    public final void showSideFpTipView() {
        LinearLayout linearLayout = this.mSideFpTip;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startSideTipAnim() {
        /*
            Method dump skipped, instructions count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.OplusAuthContainerView.startSideTipAnim():void");
    }

    public OplusAuthContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public OplusAuthContainerView(Context context) {
        this(context, null, 0, 6, null);
    }

    public OplusAuthContainerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mRotation = -1;
        this.mRotationWatcher = new IRotationWatcher.Stub() { // from class: com.oplus.systemui.biometrics.OplusAuthContainerView$mRotationWatcher$1
            public void onRotationChanged(int i2) {
                if (this.this$0.mRotation != i2) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        KeyguardService$$ExternalSyntheticOutline0.m(i2, "onRotationChanged ", "OplusAuthContainerView-->", "SystemUi--Keyguard");
                    }
                    this.this$0.mRotation = i2;
                    Handler mainHandler = SystemUIThreadUtil.getMainHandler();
                    OplusAuthContainerView oplusAuthContainerView = this.this$0;
                    OplusAuthContainerView$mRotationWatcher$1$onRotationChanged$2 oplusAuthContainerView$mRotationWatcher$1$onRotationChanged$2 = new OplusAuthContainerView$mRotationWatcher$1$onRotationChanged$2();
                    oplusAuthContainerView$mRotationWatcher$1$onRotationChanged$2.this$0 = oplusAuthContainerView;
                    VarHandle.storeStoreFence();
                    mainHandler.post(oplusAuthContainerView$mRotationWatcher$1$onRotationChanged$2);
                }
            }
        };
    }
}
