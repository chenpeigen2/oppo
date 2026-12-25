package com.android.systemui.scrim;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.statusbar.phone.ScrimState;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class ScrimViewEx {
    private ViewBlurProxy.BlurType blurType;
    public boolean isBehind;
    public boolean isOplusLogic;
    private ViewBlurProxy.BlurType lastBlurType;
    private LogBuffer logBuffer;
    private ScrimState scrimState = ScrimState.UNINITIALIZED;
    public ScrimView scrimView;
    public float targetAlpha;
    private ViewBlurProxy viewBlurProxy;

    public ScrimViewEx(Context context) {
    }

    public void bindScrimView(ScrimView scrimView) {
        setScrimView(scrimView);
    }

    public ViewBlurProxy.BlurType getBlurType() {
        return this.blurType;
    }

    public ViewBlurProxy.BlurType getLastBlurType() {
        return this.lastBlurType;
    }

    public final LogBuffer getLogBuffer() {
        return this.logBuffer;
    }

    public final ScrimState getScrimState() {
        return this.scrimState;
    }

    public final ScrimView getScrimView() {
        ScrimView scrimView = this.scrimView;
        if (scrimView != null) {
            return scrimView;
        }
        return null;
    }

    public float getTargetAlpha() {
        return this.targetAlpha;
    }

    public final ViewBlurProxy getViewBlurProxy() {
        return this.viewBlurProxy;
    }

    public boolean isOplusLogic() {
        return this.isOplusLogic;
    }

    public final boolean isViewBlurProxyInitted() {
        return this.viewBlurProxy != null;
    }

    public final void setBehind(boolean z) {
        this.isBehind = z;
    }

    public void setBlurAmount(float f, String str) {
    }

    public void setBlurAndScaleAmount(float f, String str) {
    }

    public void setBlurType(ViewBlurProxy.BlurType blurType) {
        this.blurType = blurType;
    }

    public void setDisableUpdateColor(boolean z) {
    }

    public void setDrawable(Drawable drawable) {
    }

    public void setLastBlurType(ViewBlurProxy.BlurType blurType) {
        this.lastBlurType = blurType;
    }

    public final void setLogBuffer(LogBuffer logBuffer) {
        this.logBuffer = logBuffer;
    }

    public void setOplusLogic(boolean z) {
        this.isOplusLogic = z;
    }

    public void setScaleAmount(float f, String str) {
    }

    public final void setScrimState(ScrimState scrimState) {
        this.scrimState = scrimState;
    }

    public final void setScrimView(ScrimView scrimView) {
        this.scrimView = scrimView;
    }

    public void setTargetAlpha(float f) {
        this.targetAlpha = f;
    }

    public void setViewAlpha(float f) {
    }

    public final void setViewBlurProxy(ViewBlurProxy viewBlurProxy) {
        this.viewBlurProxy = viewBlurProxy;
    }

    public void updateColorWithTint(boolean z) {
    }
}
