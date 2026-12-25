package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.android.systemui.statusbar.notification.LaunchAnimationParameters;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.util.ReferenceExtKt;
import com.oplus.systemui.notification.row.material.NotificationBlurMode;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import java.io.PrintWriter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class NotificationBackgroundViewExt {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final Companion Companion;
    public static final String TAG = "NotificationBackgroundViewExt";
    public NotificationBackgroundView bgView;
    private final Context context;
    public boolean drawingAppearAnimation;
    private final ReadWriteProperty onDrawListener$delegate = ReferenceExtKt.weakReference(null);
    public int stackedNotificationMaskColor;
    public float stackedProgress;
    private final ViewBlurProxy viewBlurProxy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(NotificationBackgroundViewExt.class, "onDrawListener", "getOnDrawListener()Lkotlin/jvm/functions/Function0;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl};
        Companion = new Companion();
    }

    public NotificationBackgroundViewExt(Context context) {
        this.context = context;
    }

    public final void bindView(NotificationBackgroundView notificationBackgroundView, AttributeSet attributeSet) {
        setBgView(notificationBackgroundView);
    }

    public void calculateAndDrawIcon(NotificationBackgroundView notificationBackgroundView, Canvas canvas) {
    }

    public void draw(Canvas canvas, Drawable drawable) {
        getBgView().draw(canvas, drawable);
    }

    public void drawClickEffectIfNeed(int i, int i2, int i3, int i4, Canvas canvas) {
    }

    public void drawIcon(Canvas canvas) {
    }

    public void dump(PrintWriter printWriter, String[] strArr) {
    }

    public final NotificationBackgroundView getBgView() {
        NotificationBackgroundView notificationBackgroundView = this.bgView;
        if (notificationBackgroundView != null) {
            return notificationBackgroundView;
        }
        return null;
    }

    public int getClickEffectAlpha() {
        return 0;
    }

    public final Context getContext() {
        return this.context;
    }

    public boolean getDrawingAppearAnimation() {
        return this.drawingAppearAnimation;
    }

    public boolean getGlobalVisibleRect(Rect rect, Point point) {
        return false;
    }

    public Function0 getOnDrawListener() {
        return (Function0) this.onDrawListener$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public boolean getOplusStyle() {
        return false;
    }

    public int getStackedNotificationMaskColor() {
        return this.stackedNotificationMaskColor;
    }

    public float getStackedProgress() {
        return this.stackedProgress;
    }

    public ViewBlurProxy getViewBlurProxy() {
        return this.viewBlurProxy;
    }

    public void init() {
    }

    public boolean noColorized() {
        return true;
    }

    public void notifyBlurParamChanged(NotificationBlurMode notificationBlurMode) {
    }

    public void notifyMaterialColorChanged() {
    }

    public void onHeadsUpStateChanged(boolean z) {
    }

    public void onVisibilityAggregated(boolean z) {
    }

    public void refreshHeadsUpShadowUiStyle(boolean z) {
    }

    public final void setBgView(NotificationBackgroundView notificationBackgroundView) {
        this.bgView = notificationBackgroundView;
    }

    public void setClickEffectAlpha(int i) {
    }

    public void setDrawingAppearAnimation(boolean z) {
        this.drawingAppearAnimation = z;
    }

    public boolean setExpandAnimationSize(ExpandableNotificationRow expandableNotificationRow, NotificationBackgroundView notificationBackgroundView, LaunchAnimationParameters launchAnimationParameters, int i) {
        return false;
    }

    public void setIcon(Drawable drawable) {
    }

    public void setIconBounds(NotificationBackgroundView notificationBackgroundView, int i, int i2, int i3, int i4) {
    }

    public void setOnDrawListener(Function0 function0) {
        this.onDrawListener$delegate.setValue(this, $$delegatedProperties[0], function0);
    }

    public void setOplusMcsBg(NotificationEntry notificationEntry) {
    }

    public void setStackedNotificationMaskColor(int i) {
        this.stackedNotificationMaskColor = i;
    }

    public void setStackedProgress(float f) {
        this.stackedProgress = f;
    }

    public boolean shouldInterceptInvalidate() {
        return false;
    }

    public void updateRadius(float f, float f2) {
    }

    public boolean verifyDrawablePlus(Drawable drawable) {
        return false;
    }
}
