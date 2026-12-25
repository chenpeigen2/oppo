package com.android.keyguard;

import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.Button;
import com.android.internal.util.EmergencyAffordanceManager;
import com.android.systemui.DependencyEx;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class EmergencyButton extends Button {
    public int mDownX;
    public int mDownY;
    public final EmergencyAffordanceManager mEmergencyAffordanceManager;
    public final boolean mEnableEmergencyCallWhileSimLocked;
    public boolean mLongPressWasDragged;
    public OplusEmergencyButtonEx mOplusEmergencyButton;

    /* renamed from: $r8$lambda$HEMKmkVNKF-XedRWg2uz8LyJ1f8, reason: not valid java name */
    public static /* synthetic */ boolean m5124$r8$lambda$HEMKmkVNKFXedRWg2uz8LyJ1f8(EmergencyButton emergencyButton) {
        if (emergencyButton.getVisibility() != 0 || !TextUtils.equals(emergencyButton.getText(), emergencyButton.getEmergencyButtonLabel()) || emergencyButton.mLongPressWasDragged || !emergencyButton.mEmergencyAffordanceManager.needsEmergencyAffordance()) {
            return false;
        }
        emergencyButton.mEmergencyAffordanceManager.performEmergencyCall();
        return true;
    }

    public EmergencyButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mEnableEmergencyCallWhileSimLocked = ((Button) this).mContext.getResources().getBoolean(R.bool.config_lidControlsScreenLock);
        this.mEmergencyAffordanceManager = new EmergencyAffordanceManager(context);
    }

    private String getEmergencyButtonLabel() {
        return ((Button) this).mContext.getString(R.string.month_day_year);
    }

    private OplusEmergencyButtonEx getOplusEmergencyButton() {
        if (this.mOplusEmergencyButton == null) {
            this.mOplusEmergencyButton = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).createOplusEmergencyButton();
        }
        return this.mOplusEmergencyButton;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getOplusEmergencyButton().onAttachedToWindow();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getOplusEmergencyButton().onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        if (this.mEmergencyAffordanceManager.needsEmergencyAffordance()) {
            EmergencyButton$$ExternalSyntheticLambda0 emergencyButton$$ExternalSyntheticLambda0 = new EmergencyButton$$ExternalSyntheticLambda0();
            emergencyButton$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            setOnLongClickListener(emergencyButton$$ExternalSyntheticLambda0);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (motionEvent.getActionMasked() == 0) {
            this.mDownX = x;
            this.mDownY = y;
            this.mLongPressWasDragged = false;
        } else {
            int iAbs = Math.abs(x - this.mDownX);
            int iAbs2 = Math.abs(y - this.mDownY);
            int scaledTouchSlop = ViewConfiguration.get(((Button) this).mContext).getScaledTouchSlop();
            if (Math.abs(iAbs2) > scaledTouchSlop || Math.abs(iAbs) > scaledTouchSlop) {
                this.mLongPressWasDragged = true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (getOplusEmergencyButton().disableShowEmergencyButton()) {
            super.setVisibility(4);
        } else {
            super.setVisibility(i);
        }
    }

    public final void updateEmergencyCallButton(boolean z, boolean z2, boolean z3, boolean z4) {
        if (!z2) {
            z4 = false;
        } else if (z) {
            z4 = true;
        } else if (z3) {
            z4 = this.mEnableEmergencyCallWhileSimLocked;
        }
        if (getOplusEmergencyButton().updateEmergencyCallButton(this, z, z4)) {
            return;
        }
        if (!z4) {
            setVisibility(8);
        } else {
            setVisibility(0);
            setText(z ? R.string.next_button_label : R.string.month_day_year);
        }
    }

    public EmergencyButton(Context context) {
        this(context, null);
    }
}
