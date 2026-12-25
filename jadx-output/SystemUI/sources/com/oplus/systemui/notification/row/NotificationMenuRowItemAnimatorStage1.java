package com.oplus.systemui.notification.row;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.systemui.keyguard.clock.WeatherInfoParseHelper$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.row.NotificationMenuRowParams;
import com.oplusos.systemui.common.olivelink.Spring;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationMenuRowItemAnimatorStage1 {
    private final Map<View, COUISpringAnimation> animMap = new LinkedHashMap();
    private final Context context;
    public final float deleteDistance;
    private final NotificationMenuViewMetaBallDeviceParams deviceParams;
    public final float fadeEnd;
    public final float fadeStart;
    public float lastCursor;
    public float lastTranslation;
    public final float minimumVisibleChange;
    private final Spring oneSpring;
    public final float settingDistance;
    public float translationDelete;
    private final MenuViewInfoProvider viewInfo;

    public NotificationMenuRowItemAnimatorStage1(MenuViewInfoProvider menuViewInfoProvider, Context context, NotificationMenuViewMetaBallDeviceParams notificationMenuViewMetaBallDeviceParams) {
        this.viewInfo = menuViewInfoProvider;
        this.context = context;
        this.deviceParams = notificationMenuViewMetaBallDeviceParams;
        NotificationMenuRowParams.AnimateParamOne animateParamOne = NotificationMenuRowParams.AnimateParamOne.INSTANCE;
        this.oneSpring = animateParamOne.getOneAnimate();
        this.fadeStart = animateParamOne.getFADE_START().get().floatValue();
        this.fadeEnd = animateParamOne.getFADE_END().get().floatValue();
        this.minimumVisibleChange = animateParamOne.getMinimumVisibleChange_ONE().get().floatValue();
        this.deleteDistance = DeviceUtil.dp2px(context, animateParamOne.getDeleteDistance().get().floatValue());
        this.settingDistance = DeviceUtil.dp2px(context, animateParamOne.getSettingDistance().get().floatValue());
    }

    public static void logAndSetTranslationX(View view, float f, String str) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            WeatherInfoParseHelper$$ExternalSyntheticOutline0.m("stage1-", NotificationMenuRowLog.simpleNameAndHash(view) + " [" + str + "] setTranslationX = " + view.getTranslationX(), "NotificationMenuRowMetaBall-->", "SystemUi--Notification");
        }
        view.setTranslationX(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void updateDrawableAlpha(float f, View view) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            WeatherInfoParseHelper$$ExternalSyntheticOutline0.m("stage1-", "NotificationMenuRowMetaBall updateDrawableAlpha " + NotificationMenuRowLog.simpleNameAndHash(view) + "  alpha = " + f, "NotificationMenuRowMetaBall-->", "SystemUi--Notification");
        }
        IOplusMenuRowItemView iOplusMenuRowItemView = view instanceof IOplusMenuRowItemView ? (IOplusMenuRowItemView) view : null;
        if (iOplusMenuRowItemView != null) {
            iOplusMenuRowItemView.updateAlpha(f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void updateViewBlur(float f, View view) {
        IOplusMenuRowItemView iOplusMenuRowItemView = view instanceof IOplusMenuRowItemView ? (IOplusMenuRowItemView) view : null;
        if (iOplusMenuRowItemView != null) {
            iOplusMenuRowItemView.updateBlurRatio(f);
        }
    }

    public final void animClear() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "NotificationMenuRowMetaBall-->".concat("stage1-animClear"));
        }
        for (Map.Entry<View, COUISpringAnimation> entry : this.animMap.entrySet()) {
            entry.getKey();
            entry.getValue().skipToEnd();
        }
        if (this.animMap.isEmpty()) {
            return;
        }
        this.animMap.clear();
    }

    public final void childChangeShape(ViewGroup viewGroup, View view, View view2) {
        int width = view.getWidth();
        int width2 = this.viewInfo.getIconSize(false).getWidth();
        int iconMargin = this.viewInfo.getIconMargin() + width2;
        int iconMarginExtra = this.viewInfo.getIconMarginExtra();
        int childCount = viewGroup.getChildCount();
        NotificationMenuViewHorizontalState notificationMenuViewHorizontalStateResolveWidthState = this.deviceParams.resolveWidthState(width, view2.getRight(), width2 + this.translationDelete, iconMarginExtra);
        if (!this.animMap.containsKey(view2)) {
            view2.setTranslationX(notificationMenuViewHorizontalStateResolveWidthState.getTranslationX());
        }
        view2.layout(notificationMenuViewHorizontalStateResolveWidthState.getLeft(), view2.getTop(), notificationMenuViewHorizontalStateResolveWidthState.getRight(), view2.getBottom());
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            WeatherInfoParseHelper$$ExternalSyntheticOutline0.m("stage1-", TextFieldBuffer$$ExternalSyntheticOutline0.m(view2.getLeft(), view2.getRight(), "delete left:", " right:"), "NotificationMenuRowMetaBall-->", "SystemUi--Notification");
        }
        if (childCount > 1) {
            View childAt = viewGroup.getChildAt(1);
            if (this.animMap.containsKey(childAt)) {
                return;
            }
            float fResolveDefaultTranslationX = this.deviceParams.resolveDefaultTranslationX(view.getWidth(), 1, iconMargin, width2, iconMarginExtra);
            NotificationMenuViewMetaBallDeviceParams notificationMenuViewMetaBallDeviceParams = this.deviceParams;
            float f = this.translationDelete;
            childAt.setTranslationX(notificationMenuViewMetaBallDeviceParams.isRtl ? fResolveDefaultTranslationX + f : fResolveDefaultTranslationX - f);
        }
    }

    public final float getLastTranslation() {
        return this.lastTranslation;
    }

    public final float getTranslationDelete() {
        return this.translationDelete;
    }

    public final boolean isRunningAnimation() {
        return !this.animMap.isEmpty();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onParentTranslationUpdated(android.view.View r25, float r26, android.view.ViewGroup r27) {
        /*
            Method dump skipped, instructions count: 777
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.row.NotificationMenuRowItemAnimatorStage1.onParentTranslationUpdated(android.view.View, float, android.view.ViewGroup):void");
    }

    public final void setLastTranslation(float f) {
        this.lastTranslation = f;
    }

    public final void setTranslationDelete(float f) {
        this.translationDelete = f;
    }

    public final void startReboundAnimation(View view, int i, float f, float f2, View view2, ViewGroup viewGroup) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "startReboundAnimation --- ", NotificationMenuRowLog.simpleNameAndHash(view), ", ", ", ");
            sbM4621m.append(f);
            sbM4621m.append(" to ");
            sbM4621m.append(f2);
            WeatherInfoParseHelper$$ExternalSyntheticOutline0.m("stage1-", sbM4621m.toString(), "NotificationMenuRowMetaBall-->", "SystemUi--Notification");
        }
        if (this.animMap.containsKey(view)) {
            return;
        }
        logAndSetTranslationX(view, f, "start animate");
        float fAbs = Math.abs(f - f2);
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
        cOUISpringAnimation.setMinimumVisibleChange(this.minimumVisibleChange);
        NotificationMenuRowParams.INSTANCE.loadOLiveLinkParam(cOUISpringAnimation, this.oneSpring);
        cOUISpringAnimation.setStartValue(fAbs);
        NotificationMenuRowItemAnimatorStage1$animateToOriginalPosition$1$1 notificationMenuRowItemAnimatorStage1$animateToOriginalPosition$1$1 = new NotificationMenuRowItemAnimatorStage1$animateToOriginalPosition$1$1();
        notificationMenuRowItemAnimatorStage1$animateToOriginalPosition$1$1.this$0 = this;
        notificationMenuRowItemAnimatorStage1$animateToOriginalPosition$1$1.$toX = f2;
        notificationMenuRowItemAnimatorStage1$animateToOriginalPosition$1$1.$child = view;
        notificationMenuRowItemAnimatorStage1$animateToOriginalPosition$1$1.$childIndex = i;
        notificationMenuRowItemAnimatorStage1$animateToOriginalPosition$1$1.$container = viewGroup;
        notificationMenuRowItemAnimatorStage1$animateToOriginalPosition$1$1.$parent = view2;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addUpdateListener(notificationMenuRowItemAnimatorStage1$animateToOriginalPosition$1$1);
        NotificationMenuRowItemAnimatorStage1$animateToOriginalPosition$1$2 notificationMenuRowItemAnimatorStage1$animateToOriginalPosition$1$2 = new NotificationMenuRowItemAnimatorStage1$animateToOriginalPosition$1$2();
        notificationMenuRowItemAnimatorStage1$animateToOriginalPosition$1$2.this$0 = this;
        notificationMenuRowItemAnimatorStage1$animateToOriginalPosition$1$2.$child = view;
        notificationMenuRowItemAnimatorStage1$animateToOriginalPosition$1$2.$toX = f2;
        notificationMenuRowItemAnimatorStage1$animateToOriginalPosition$1$2.$childIndex = i;
        notificationMenuRowItemAnimatorStage1$animateToOriginalPosition$1$2.$container = viewGroup;
        notificationMenuRowItemAnimatorStage1$animateToOriginalPosition$1$2.$parent = view2;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addEndListener(notificationMenuRowItemAnimatorStage1$animateToOriginalPosition$1$2);
        this.animMap.put(view, cOUISpringAnimation);
        cOUISpringAnimation.animateToFinalPosition(0.0f);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            WeatherInfoParseHelper$$ExternalSyntheticOutline0.m("stage1-", Bundler$$ExternalSyntheticOutline0.m("child ", NotificationMenuRowLog.simpleNameAndHash(view), " over Range start animation"), "NotificationMenuRowMetaBall-->", "SystemUi--Notification");
        }
    }

    public final void updateChildState(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.getClass();
            updateDrawableAlpha(1.0f, childAt);
            updateViewBlur(0.0f, childAt);
        }
    }
}
