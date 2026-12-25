package com.oplus.systemui.qs.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.plugins.ActivityStarter;
import com.oplus.systemui.notification.utlils.NotificationColorUtil;
import com.oplus.systemui.qs.OplusQSCarrierTextController;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.utils.DateViewTextConfig;
import com.oplusos.systemui.common.typeface.SystemTypefaceHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusSecondCarrierText extends AnimateChangeTextView implements SystemTypefaceHelper.SystemUIFontCallback {
    public static final /* synthetic */ int $r8$clinit = 0;
    public float mAppliedSizePx;
    public CharSequence mCarrierText;
    public OplusQSCarrierTextController.CarrierTextCallback mCarrierTextCallback;
    public final OplusQSCarrierTextController mCarrierTextController;
    public final Context mContext;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final KeyguardUpdateMonitorCallback mKeyguardUpdateMonitorCallback;
    public int mLastAvailableWidth;
    public int mLastMeasuredTextLength;
    public CharSequence mLastText;
    public float mMaxTextSizePx;
    public float mMinTextSizePx;
    public float mTargetSizePx;
    public TextPaint mTextPaint;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.widget.OplusSecondCarrierText$1, reason: invalid class name */
    public final class AnonymousClass1 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ OplusSecondCarrierText this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardVisibilityChanged(boolean z) throws Resources.NotFoundException {
            OplusSecondCarrierText oplusSecondCarrierText = this.this$0;
            int i = OplusSecondCarrierText.$r8$clinit;
            oplusSecondCarrierText.refreshTextSizeBounds();
            oplusSecondCarrierText.updateTextSize$1();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.widget.OplusSecondCarrierText$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements OplusQSCarrierTextController.CarrierTextCallback {
        public /* synthetic */ OplusSecondCarrierText this$0;

        @Override // com.oplus.systemui.qs.OplusQSCarrierTextController.CarrierTextCallback
        public void setVisible(boolean z) {
            OplusSecondCarrierText oplusSecondCarrierText = this.this$0;
            if (z) {
                oplusSecondCarrierText.setVisibility(0);
                return;
            }
            oplusSecondCarrierText.mCarrierText = "";
            oplusSecondCarrierText.mLastText = "";
            oplusSecondCarrierText.setText("");
            oplusSecondCarrierText.setTextWithAnima("", -1.0f);
            oplusSecondCarrierText.setAlpha(1.0f);
            oplusSecondCarrierText.setVisibility(8);
        }

        @Override // com.oplus.systemui.qs.OplusQSCarrierTextController.CarrierTextCallback
        public final void updateCarrierInfo(OplusQSCarrierTextController.OplusCarrierTextCallbackInfo oplusCarrierTextCallbackInfo) {
            OplusSecondCarrierText oplusSecondCarrierText = this.this$0;
            CharSequence charSequence = oplusCarrierTextCallbackInfo.carrierText;
            oplusSecondCarrierText.mCarrierText = charSequence;
            if (!TextUtils.equals(charSequence, oplusSecondCarrierText.mLastText)) {
                LogUtil.i(LogUtil.TAG_QS, "OplusSecondCarrierText", "refreshUI updateCarrierInfo carrierText ");
                CharSequence charSequence2 = oplusSecondCarrierText.mCarrierText;
                String string = charSequence2 != null ? charSequence2.toString() : "";
                if (oplusSecondCarrierText.needApplyNewTextSize() && QsColorUtil.getSeparateNotificationAndQSState()) {
                    oplusSecondCarrierText.setTextWithAnima(string, oplusSecondCarrierText.mTargetSizePx);
                    oplusSecondCarrierText.mAppliedSizePx = oplusSecondCarrierText.mTargetSizePx;
                } else {
                    oplusSecondCarrierText.setTextWithAnima(string, -1.0f);
                }
                oplusSecondCarrierText.setClickable(false);
                oplusSecondCarrierText.mLastText = string;
            }
            if (TextUtils.isEmpty(oplusSecondCarrierText.mCarrierText)) {
                return;
            }
            oplusSecondCarrierText.setVisibility(0);
        }
    }

    public OplusSecondCarrierText(Context context, AttributeSet attributeSet, ActivityStarter activityStarter) {
        super(context, attributeSet);
        this.mLastText = "";
        this.mLastAvailableWidth = -1;
        this.mLastMeasuredTextLength = -1;
        this.mTextPaint = null;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardUpdateMonitorCallback = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCarrierTextCallback = anonymousClass2;
        this.mContext = context;
        this.mCarrierTextController = (OplusQSCarrierTextController) DependencyEx.sDependency.getDependency(OplusQSCarrierTextController.class);
        this.mKeyguardUpdateMonitor = (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class);
        this.mMaxTextSizePx = getResources().getDimension(R.dimen.qs_header_carrier_auto_size_max);
        this.mMinTextSizePx = getResources().getDimension(R.dimen.qs_header_carrier_auto_size_min);
        this.mAppliedSizePx = this.mMaxTextSizePx;
        this.mTextPaint = new TextPaint(getPaint());
        setHorizontalFadingEdgeEnabled(true);
        setHorizontallyScrolling(true);
        setEllipsize(null);
        setMarqueeRepeatLimit(1);
    }

    public final boolean canFitAtSizePx(CharSequence charSequence, float f, int i) {
        if (this.mTextPaint == null) {
            this.mTextPaint = new TextPaint(getPaint());
        }
        this.mTextPaint.setTextSize(f);
        return this.mTextPaint.measureText(charSequence, 0, charSequence.length()) <= ((float) i);
    }

    public final boolean needApplyNewTextSize() {
        int iCeil;
        float f;
        int i;
        int i2;
        if (QsColorUtil.getSeparateNotificationAndQSState()) {
            int width = (getWidth() - getCompoundPaddingLeft()) - getCompoundPaddingRight();
            if (width > 0) {
                CharSequence charSequence = this.mCarrierText;
                if (!TextUtils.equals(this.mLastText, charSequence) || this.mLastAvailableWidth != width) {
                    int length = TextUtils.isEmpty(charSequence) ? 0 : charSequence.length();
                    int i3 = this.mLastAvailableWidth;
                    boolean z = Math.abs(this.mAppliedSizePx - this.mMaxTextSizePx) < 0.5f;
                    boolean z2 = Math.abs(this.mAppliedSizePx - this.mMinTextSizePx) < 0.5f;
                    if (z && i3 >= 0 && width > i3) {
                        f = this.mMaxTextSizePx;
                    } else if (z && (i2 = this.mLastMeasuredTextLength) >= 0 && length < i2) {
                        f = this.mMaxTextSizePx;
                    } else if (!z2 || (i = this.mLastMeasuredTextLength) < 0 || length <= i) {
                        CharSequence charSequence2 = this.mCarrierText;
                        if (TextUtils.isEmpty(charSequence2)) {
                            f = this.mMaxTextSizePx;
                        } else {
                            int width2 = (getWidth() - getCompoundPaddingLeft()) - getCompoundPaddingRight();
                            float f2 = this.mMaxTextSizePx;
                            if (width2 <= 0) {
                                f = f2;
                            } else if (canFitAtSizePx(charSequence2, f2, width2)) {
                                f = this.mMaxTextSizePx;
                            } else {
                                boolean zCanFitAtSizePx = canFitAtSizePx(charSequence2, this.mMinTextSizePx, width2);
                                float f3 = this.mMinTextSizePx;
                                if (zCanFitAtSizePx) {
                                    float f4 = this.mMaxTextSizePx;
                                    float fMax = Math.max(0.0f, f4 - f3);
                                    if (fMax <= 0.0f) {
                                        iCeil = 0;
                                    } else {
                                        double dMax = fMax / Math.max(0.01f, 0.25f);
                                        iCeil = dMax <= 1.0d ? 1 : (int) Math.ceil(Math.log(dMax) / Math.log(2.0d));
                                    }
                                    for (int i4 = 0; i4 < iCeil && f4 - f3 > 0.25f; i4++) {
                                        float f5 = (f3 + f4) / 2.0f;
                                        if (canFitAtSizePx(charSequence2, f5, width2)) {
                                            f3 = f5;
                                        } else {
                                            f4 = f5;
                                        }
                                    }
                                }
                                f = f3;
                            }
                        }
                    } else {
                        f = this.mMinTextSizePx;
                    }
                    this.mLastAvailableWidth = width;
                    this.mLastMeasuredTextLength = length;
                    this.mTargetSizePx = f;
                }
            }
        }
        this.mTargetSizePx = this.mMaxTextSizePx;
        return Math.abs(this.mTargetSizePx - this.mAppliedSizePx) >= 0.5f;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() throws Resources.NotFoundException {
        super.onAttachedToWindow();
        this.mCarrierTextController.setListening(this.mCarrierTextCallback);
        SystemTypefaceHelper companion = SystemTypefaceHelper.Companion.getInstance(this.mContext);
        Objects.requireNonNull(companion);
        OplusQSClock$$ExternalSyntheticLambda0 oplusQSClock$$ExternalSyntheticLambda0 = new OplusQSClock$$ExternalSyntheticLambda0();
        oplusQSClock$$ExternalSyntheticLambda0.f$0 = companion;
        VarHandle.storeStoreFence();
        companion.addCallback(this, oplusQSClock$$ExternalSyntheticLambda0);
        this.mKeyguardUpdateMonitor.registerCallback(this.mKeyguardUpdateMonitorCallback);
        OplusQSCarrierTextController oplusQSCarrierTextController = this.mCarrierTextController;
        if (oplusQSCarrierTextController == null) {
            return;
        }
        oplusQSCarrierTextController.updateCarrierTextInBgThread(false);
        updateTextColor();
        refreshTextSizeBounds();
        updateTextSize$1();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        OplusQSCarrierTextController oplusQSCarrierTextController = this.mCarrierTextController;
        if (oplusQSCarrierTextController == null) {
            return;
        }
        oplusQSCarrierTextController.updateCarrierTextInBgThread(false);
        updateTextColor();
        refreshTextSizeBounds();
        updateTextSize$1();
    }

    @Override // com.oplus.systemui.qs.widget.AnimateChangeTextView, androidx.appcompat.widget.AppCompatTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mCarrierTextController.removeCallback(this.mCarrierTextCallback);
        this.mKeyguardUpdateMonitor.removeCallback(this.mKeyguardUpdateMonitorCallback);
        SystemTypefaceHelper.Companion.getInstance(this.mContext).removeCallback(this);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LogUtil.i(LogUtil.TAG_QS, "OplusSecondCarrierText", TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i3, "onSizeChanged() w = ", ", oldw ="));
        if (i != i3) {
            updateTextSize$1();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        LogUtil.i(LogUtil.TAG_QS, "OplusSecondCarrierText", "onWindowFocusChanged()");
        if (z && getVisibility() == 0) {
            updateTextSize$1();
        }
    }

    public final void refreshTextSizeBounds() throws Resources.NotFoundException {
        float dimension;
        float dimension2;
        if (!QsColorUtil.getSeparateNotificationAndQSState() || this.mKeyguardUpdateMonitor.isKeyguardVisible$1()) {
            dimension = getResources().getDimension(R.dimen.qs_header_carrier_auto_size_max);
            dimension2 = getResources().getDimension(R.dimen.qs_header_carrier_auto_size_min);
        } else {
            DateViewTextConfig dateViewTextConfig = DateViewTextConfig.INSTANCE;
            dateViewTextConfig.updateScale(this.mContext, new OplusQSDateView$$ExternalSyntheticLambda0());
            dimension = dateViewTextConfig.getTextSize();
            dimension2 = dateViewTextConfig.getCarrierMinTextSize();
        }
        if (Math.abs(dimension - this.mMaxTextSizePx) >= 0.5f || Math.abs(dimension2 - this.mMinTextSizePx) >= 0.5f) {
            this.mMaxTextSizePx = dimension;
            this.mMinTextSizePx = dimension2;
            this.mLastAvailableWidth = -1;
            this.mLastMeasuredTextLength = -1;
        }
    }

    @Override // com.oplusos.systemui.common.typeface.SystemTypefaceHelper.SystemUIFontCallback
    public void setFontTypeface(Typeface typeface, int i) {
        setTypeface(typeface);
        this.mLastAvailableWidth = -1;
        this.mLastMeasuredTextLength = -1;
        updateTextSize$1();
    }

    public void setMarqueeAllowedByPanel(boolean z) {
        if (z) {
            setEllipsize(TextUtils.TruncateAt.MARQUEE);
            setMarqueeRepeatLimit(1);
            setSelected(true);
        } else {
            setEllipsize(null);
            setSelected(false);
            if (getScrollX() == 0 && getScrollY() == 0) {
                return;
            }
            scrollTo(0, 0);
        }
    }

    public final void updateTextColor() {
        int qSDateTimeColor = NotificationColorUtil.getQSDateTimeColor(this.mContext);
        if (getCurrentTextColor() == qSDateTimeColor) {
            return;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_QS, "OplusSecondCarrierText", "applyTextColor color = " + Integer.toHexString(qSDateTimeColor));
        }
        setTextColor(qSDateTimeColor);
    }

    public final void updateTextSize$1() {
        if (needApplyNewTextSize()) {
            setSuppressTextSizeAnimation(!QsColorUtil.getSeparateNotificationAndQSState());
            float f = this.mTargetSizePx;
            LogUtil.i(LogUtil.TAG_QS, "OplusSecondCarrierText", "applyTextSize sizePx=" + f + " lastSizePx=" + this.mAppliedSizePx);
            setTextSize(0, f);
            this.mAppliedSizePx = f;
        }
    }

    public OplusSecondCarrierText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, (ActivityStarter) DependencyEx.sDependency.getDependency(ActivityStarter.class));
    }
}
