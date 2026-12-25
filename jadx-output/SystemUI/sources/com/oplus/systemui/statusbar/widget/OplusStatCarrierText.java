package com.oplus.systemui.statusbar.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import com.android.keyguard.CarrierText;
import com.android.keyguard.logging.CarrierTextManagerLogger;
import com.android.settingslib.applications.InterestingConfigChanges;
import com.android.systemui.FontSizeUtils;
import com.android.systemui.R;
import com.oplus.systemui.statusbar.seeding.anim.CoordAnimIcon;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusStatCarrierText extends CarrierText implements CoordAnimIcon {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusStatCarrierText";
    private CarrierTextManagerLogger logger;
    private final InterestingConfigChanges mInterestingConfigChanges;
    public float transXForCoord;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.widget.OplusStatCarrierText$onConfigurationChanged$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements LogUtil.IDebug {
        public /* synthetic */ int $dimenPx;
        public /* synthetic */ OplusStatCarrierText this$0;

        @Override // com.oplusos.systemui.common.util.LogUtil.IDebug
        public final String debugInfo() {
            return "onConfigurationChanged sizeMismatch fix dimenPx=" + this.$dimenPx + " textSize=" + this.this$0.getTextSize();
        }
    }

    public OplusStatCarrierText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mInterestingConfigChanges = new InterestingConfigChanges(1073745920);
    }

    public final CarrierTextManagerLogger getLogger() {
        return this.logger;
    }

    @Override // com.oplus.systemui.statusbar.seeding.anim.CoordAnimIcon
    public float getTransXForCoord() {
        return this.transXForCoord;
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        boolean zApplyNewConfig = this.mInterestingConfigChanges.applyNewConfig(configuration);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.status_bar_operator_name_text_size);
        boolean z = ((int) getTextSize()) != dimensionPixelSize;
        if (zApplyNewConfig || z) {
            FontSizeUtils.updateFontSize(this, R.dimen.status_bar_operator_name_text_size);
            if (z) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.$dimenPx = dimensionPixelSize;
                anonymousClass1.this$0 = this;
                VarHandle.storeStoreFence();
                LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, null, anonymousClass1, 4);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        if (getTransXForCoord() == 0.0f) {
            super.onDraw(canvas);
            return;
        }
        canvas.save();
        canvas.translate(getTransXForCoord(), 0.0f);
        super.onDraw(canvas);
        canvas.restore();
    }

    public final void setLogger(CarrierTextManagerLogger carrierTextManagerLogger) {
        this.logger = carrierTextManagerLogger;
    }

    @Override // com.oplus.systemui.statusbar.seeding.anim.CoordAnimIcon
    public void setTransXForCoord(float f) {
        if (this.transXForCoord == f) {
            return;
        }
        this.transXForCoord = f;
        invalidate();
    }

    public final void startMarquee() {
        CarrierTextManagerLogger carrierTextManagerLogger;
        if (LogUtil.getNormalDebug() && isShown() && (carrierTextManagerLogger = this.logger) != null) {
            String strValueOf = String.valueOf(hasFocus());
            String strValueOf2 = String.valueOf(isSelected());
            CharSequence text = getText();
            String string = text != null ? text.toString() : null;
            carrierTextManagerLogger.logMarqueStack(strValueOf, strValueOf2, string + Log.getStackTraceString(new Throwable("startMarquee")));
        }
        super.startMarquee();
    }

    public final void stopMarquee() {
        CarrierTextManagerLogger carrierTextManagerLogger;
        if (LogUtil.getNormalDebug() && isShown() && (carrierTextManagerLogger = this.logger) != null) {
            String strValueOf = String.valueOf(hasFocus());
            String strValueOf2 = String.valueOf(isSelected());
            CharSequence text = getText();
            String string = text != null ? text.toString() : null;
            carrierTextManagerLogger.logMarqueStack(strValueOf, strValueOf2, string + Log.getStackTraceString(new Throwable("startMarquee")));
        }
        super.stopMarquee();
    }

    public OplusStatCarrierText(Context context) {
        this(context, null);
    }
}
