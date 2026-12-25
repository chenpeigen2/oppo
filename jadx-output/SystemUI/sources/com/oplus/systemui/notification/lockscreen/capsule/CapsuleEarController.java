package com.oplus.systemui.notification.lockscreen.capsule;

import android.util.Log;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CapsuleEarController {
    public static final Companion Companion = new Companion();
    private static final String KEY_BASE_TRANSITION_Y = "base";
    private static final String TAG = "CapsuleEarController";
    private WeakReference<CapsuleItemView> baseCard;
    public float baseTransitionY;
    public boolean currentIsShow;
    private String holdBaseTransitionY;
    private final CapsuleEarView leftEarView;
    public boolean needIntercept;
    public boolean needShow;
    private final CapsuleEarView rightEarView;
    private String usedTransitionYKey = "base";
    private final Map<String, Float> transitionYRequest = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public CapsuleEarController(CapsuleEarView capsuleEarView, CapsuleEarView capsuleEarView2) {
        this.leftEarView = capsuleEarView;
        this.rightEarView = capsuleEarView2;
    }

    private final float getTransitionY() {
        return this.rightEarView.getTranslationY();
    }

    private final void setTransitionY(float f) {
        this.leftEarView.setTranslationY(f);
        this.rightEarView.setTranslationY(f);
    }

    public final void checkAndClearAllTransitionY() {
        if (this.transitionYRequest.isEmpty()) {
            return;
        }
        LogUtil.w$default(LogUtil.TAG_NOTIFICATION, TAG, "checkAndClearAllTransitionY: " + this.transitionYRequest.keySet(), null, 8);
        this.transitionYRequest.clear();
    }

    public final void clearTransitionY(String str) {
        this.transitionYRequest.remove(str);
        updateTransitionY();
    }

    public final WeakReference<CapsuleItemView> getBaseCard() {
        return this.baseCard;
    }

    public final boolean getCurrentIsShow() {
        return this.currentIsShow;
    }

    public final float getEarAlpha() {
        return this.leftEarView.getAlpha();
    }

    public final boolean getEarVisible() {
        return this.leftEarView.getVisibility() == 0 || this.rightEarView.getVisibility() == 0;
    }

    public final String getHoldBaseTransitionY() {
        return this.holdBaseTransitionY;
    }

    public final CapsuleEarView getLeftEarView() {
        return this.leftEarView;
    }

    public final boolean getNeedIntercept() {
        return this.needIntercept;
    }

    public final boolean getNeedShow() {
        return this.needShow;
    }

    public final CapsuleEarView getRightEarView() {
        return this.rightEarView;
    }

    public final float getTransitionX() {
        return this.rightEarView.getTranslationX();
    }

    public final boolean isUsedSelfTransitionY(String str) {
        return Intrinsics.areEqual(str, this.usedTransitionYKey);
    }

    public final void requestTransitionY(String str, float f) {
        this.transitionYRequest.put(str, Float.valueOf(f));
        updateTransitionY();
    }

    public final void setBaseCard(WeakReference<CapsuleItemView> weakReference) {
        this.baseCard = weakReference;
    }

    public final void setCurrentIsShow(boolean z) {
        this.currentIsShow = z;
    }

    public final void setEarAlpha(float f) {
        this.leftEarView.setTransitionAlpha(f);
        this.rightEarView.setTransitionAlpha(f);
    }

    public final void setEarVisible(boolean z) {
        if (this.needIntercept) {
            return;
        }
        CapsuleEarView capsuleEarView = this.leftEarView;
        if (z) {
            capsuleEarView.setVisibility(0);
            this.rightEarView.setVisibility(0);
        } else {
            capsuleEarView.setVisibility(4);
            this.rightEarView.setVisibility(4);
        }
    }

    public final void setHoldBaseTransitionY(String str) {
        this.holdBaseTransitionY = str;
        updateTransitionY();
    }

    public final void setNeedIntercept(boolean z) {
        this.needIntercept = z;
    }

    public final void setNeedShow(boolean z) {
        this.needShow = z;
    }

    public final void setScrimAlpha(float f) {
        this.leftEarView.setScrimAlpha(f);
        this.rightEarView.setScrimAlpha(f);
    }

    public final void setTransitionX(float f) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("EarController.transitionX:", f, ", ", this.leftEarView.getTranslationX(), "CapsuleEarController-->"));
        }
        this.leftEarView.setTranslationX(f);
        this.rightEarView.setTranslationX(-f);
    }

    public final void updateTransitionY() {
        String str = this.holdBaseTransitionY;
        float fFloatValue = (str == null || this.transitionYRequest.get(str) != null) ? 0.0f : this.baseTransitionY;
        String key = "base";
        for (Map.Entry<String, Float> entry : this.transitionYRequest.entrySet()) {
            if (entry.getValue().floatValue() > fFloatValue) {
                key = entry.getKey();
                fFloatValue = entry.getValue().floatValue();
            }
        }
        if (fFloatValue == 0.0f) {
            fFloatValue = this.baseTransitionY;
        }
        this.usedTransitionYKey = key;
        if (getTransitionY() == fFloatValue) {
            return;
        }
        setTransitionY(fFloatValue);
    }
}
