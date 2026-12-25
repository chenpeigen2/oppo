package com.android.systemui.keyguard;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.keyguard.helper.ColorChangeCallback;
import com.android.systemui.keyguard.shared.quickaffordance.ExtendAction;
import kotlin.Pair;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OplusKeyguardBottomAreaControllerEx {
    public static final Companion Companion = new Companion();
    public static final String DISPLAY_MODE_DEFAULT = "Default";
    public static final String DISPLAY_MODE_LOCKSCREEN_MAGAZINE = "LockscreenMagazine";
    public static final String DISPLAY_MODE_LOCKSCREEN_SIGNATURE = "LockscreenSignature";
    public static final String DISPLAY_MODE_WORK_PROFILE = "WorkProfile";
    public static final String TAG = "OplusKeyguardBottomAreaController";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface BottomAreaHeightListener {
        void onKeyguardBottomAreaHeightChange();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public void addBottomAreaHeightListener(BottomAreaHeightListener bottomAreaHeightListener) {
    }

    public void addColorChangeCallback(ColorChangeCallback colorChangeCallback) {
    }

    public Flow disableQuickAffordanceFlow() {
        return FlowKt.flowOf(Boolean.FALSE);
    }

    public Flow getExtendActionFlow(boolean z) {
        return FlowKt.flowOf(ExtendAction.Invalid.INSTANCE);
    }

    public int getFpType() {
        return 0;
    }

    public View getIconAtPosition(float f, float f2) {
        return null;
    }

    public String getInstalledCameraPkgName(Context context) {
        return null;
    }

    public Rect getNotificationCapsuleViewPositionRegion() {
        return new Rect();
    }

    public View getSliderLayout() {
        return null;
    }

    public void hideOplusKgdTips(String str) {
    }

    public void initOplusAffordanceStatusSync() {
    }

    public boolean isEnterPictorialSlidePage() {
        return false;
    }

    public boolean isLaunchingAffordance() {
        return false;
    }

    public boolean needUpdateStudySpace(int i) {
        return false;
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public boolean onIntercept(MotionEvent motionEvent) {
        return false;
    }

    public void onPreviewLoad(View view, View view2) {
    }

    public void onSliderPageDragStarted() {
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public void removeBottomAreaHeightListener(BottomAreaHeightListener bottomAreaHeightListener) {
    }

    public void removeColorChangeCallback(ColorChangeCallback colorChangeCallback) {
    }

    public void reset(boolean z) {
    }

    public void setBottomAreaVisibility(int i) {
    }

    public void setCurrentEndSelection(String str) {
    }

    public void setCurrentStartSelection(String str) {
    }

    public void setKeyguardNotificationCapsuleController(KeyguardNotificationCapsuleViewControllerEx keyguardNotificationCapsuleViewControllerEx) {
    }

    public void setKeyguardThemeColoringType(int i) {
    }

    public void setStartEndAffordanceId(Pair<String, String> pair) {
    }

    public void showKeyguardAffordanceTips(String str, String str2, boolean z, boolean z2, boolean z3) {
    }

    public void updateAffordanceAlpha(float f) {
    }

    public void updateNotificationCapsulePosition(int i) {
    }

    public void updateOplusKgdTipAlpha(float f) {
    }

    public void updateStateAfterPluginChanged() {
    }

    public void updateStudySpaceVisibility() {
    }

    public void uploadAffordanceLaunchInfo(String str) {
    }
}
