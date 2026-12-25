package com.oplus.systemui.shutdown.subdisplay;

import android.animation.FloatEvaluator;
import android.animation.IntEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.android.internal.widget.OplusViewExplorerByTouchHelper;
import com.android.systemui.R;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ShutdownView extends View {
    public static final String CONFIGURATION_MY = "my";
    public static final Companion Companion = new Companion();
    public static final String TAG = "ShutdownView";
    public final String accessContent;
    private RectF accessibilityHandleRect;
    public float barAlpha;
    public final int barHeight;
    public int barHeightDelta;
    private Paint barMaskPaint;
    private Paint barPaint;
    public final int barRadius;
    private RectF barRectF;
    public final int barWidth;
    private Rect cancelRect;
    private String cancelText;
    public final int controlDefaultBgColor;
    public final int defaultHandleColor;
    private RectF dismissDownAreaRectF;
    private RectF dismissLeftAreaRectF;
    private RectF dismissRightAreaRectF;
    private RectF dismissUpAreaRectF;
    private final ValueAnimator downAnimator;
    public float emergencyBarAlpha;
    public final int emergencyBarHeight;
    public final int emergencyBarOffset;
    private final Paint emergencyBarPaint;
    private RectF emergencyBarRectF;
    public final int emergencyBarWidth;
    private Drawable emergencyCallDrawable;
    private Drawable emergencyCallNormalDrawable;
    public final int emergencyIconWidth;
    public final int emergencyMarginDrawable;
    private Rect emergencyRect;
    public float emergencyScaleRatio;
    private String emergencyText;
    public float emergencyTextAlpha;
    private final TextPaint emergencyTextPaint;
    private final FloatEvaluator floatEvaluator;
    public float handleAlpha;
    public int handleColor;
    private final Paint handlePaint;
    private RectF handleRectF;
    public float handleScale;
    public float handleTransition;
    public final int handleWidth;
    private OnRebootListener onRebootListener;
    private OnShutdownListener onShutdownListener;
    private OperationListener operationListener;
    public final int rebootOffset;
    public float rebootRatio;
    public float rebootScale;
    public float rebootTextAlpha;
    public final int rebootTextHeight;
    public final int rebootTextOffset;
    public final String rebootTextOnBar;
    public final int rebootWidth;
    private final ValueAnimator.AnimatorUpdateListener scaleListener;
    public final int shutdownBarTopOffset;
    public float shutdownRatio;
    public float shutdownScale;
    public float shutdownTextAlpha;
    public final int shutdownTextOffset;
    public final String shutdownTextOnBar;
    public int shutdownViewHeight;
    public int shutdownViewWidth;
    private final TextPaint textOnBarPaint;
    private TouchEventListener touchEventListener;
    private OplusViewExplorerByTouchHelper touchHelper;
    public final ValueAnimator upAnimator;
    public final Context windowContext;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnRebootListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnShutdownListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OperationListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface TouchEventListener {
    }

    public ShutdownView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        Display secondaryDisplay;
        super(context, attributeSet, i);
        this.handleScale = 1.0f;
        this.floatEvaluator = new FloatEvaluator();
        this.barPaint = new Paint();
        this.barMaskPaint = new Paint();
        Paint paint = new Paint();
        this.emergencyBarPaint = paint;
        Paint paint2 = new Paint();
        this.handlePaint = paint2;
        TextPaint textPaint = new TextPaint();
        this.textOnBarPaint = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.emergencyTextPaint = textPaint2;
        this.barRectF = new RectF();
        this.accessibilityHandleRect = new RectF();
        this.emergencyBarRectF = new RectF();
        this.dismissUpAreaRectF = new RectF();
        this.dismissDownAreaRectF = new RectF();
        this.dismissLeftAreaRectF = new RectF();
        this.dismissRightAreaRectF = new RectF();
        this.cancelRect = new Rect();
        this.emergencyRect = new Rect();
        this.handleRectF = new RectF();
        this.rebootScale = 1.0f;
        this.rebootRatio = 1.0f;
        this.shutdownScale = 1.0f;
        this.shutdownRatio = 1.0f;
        this.handleAlpha = 1.0f;
        this.rebootTextAlpha = 1.0f;
        this.shutdownTextAlpha = 1.0f;
        this.emergencyBarAlpha = 1.0f;
        this.emergencyTextAlpha = 1.0f;
        this.emergencyScaleRatio = 1.0f;
        OplusSubDisplayUtils.Companion companion = OplusSubDisplayUtils.Companion;
        if (companion.getInstance(getContext()).getSupportSubDisplay() && (secondaryDisplay = companion.getInstance(getContext()).getSecondaryDisplay()) != null) {
            this.windowContext = getContext().createDisplayContext(secondaryDisplay).createWindowContext(2038, null).createContextAsUser(new UserHandle(OsBinderCacheUtils.getCurrentUserId()), 1);
        }
        Drawable drawable = getResources().getDrawable(R.drawable.icon_sos, null);
        this.emergencyCallNormalDrawable = drawable;
        this.emergencyCallDrawable = drawable;
        if (drawable != null) {
            drawable.setAlpha(0);
        }
        Context context2 = this.windowContext;
        this.cancelText = (context2 == null ? null : context2).getString(R.string.oplus_global_action_power_cancel_text);
        Context context3 = this.windowContext;
        this.emergencyText = (context3 == null ? null : context3).getString(R.string.emergency_help);
        String language = getResources().getConfiguration().getLocales().get(0).getLanguage();
        language.getClass();
        StringsKt__StringsJVMKt.startsWith(language, CONFIGURATION_MY, false);
        OplusViewExplorerByTouchHelper oplusViewExplorerByTouchHelper = new OplusViewExplorerByTouchHelper(this);
        this.touchHelper = oplusViewExplorerByTouchHelper;
        ShutdownView$initAccessibility$1 shutdownView$initAccessibility$1 = new ShutdownView$initAccessibility$1();
        shutdownView$initAccessibility$1.this$0 = this;
        VarHandle.storeStoreFence();
        oplusViewExplorerByTouchHelper.setOplusViewTalkBalkInteraction(shutdownView$initAccessibility$1);
        setAccessibilityDelegate(this.touchHelper);
        setImportantForAccessibility(1);
        Context context4 = this.windowContext;
        this.accessContent = (context4 == null ? null : context4).getString(R.string.oplus_global_action_shut_down_access);
        Context context5 = this.windowContext;
        this.rebootTextOnBar = (context5 == null ? null : context5).getString(R.string.oplus_global_action_reboot_text_on_bar);
        Context context6 = this.windowContext;
        this.shutdownTextOnBar = (context6 == null ? null : context6).getString(R.string.oplus_global_action_shutdown_text_on_bar);
        this.barWidth = getResources().getDimensionPixelSize(R.dimen.shutdown_bar_width);
        this.barHeight = getResources().getDimensionPixelSize(R.dimen.shutdown_bar_height);
        this.handleWidth = getResources().getDimensionPixelSize(R.dimen.shutdown_handle_width);
        this.barRadius = getResources().getDimensionPixelSize(R.dimen.shutdown_bar_radius);
        this.rebootTextHeight = getResources().getDimensionPixelSize(R.dimen.shutdown_reboot_text_height);
        this.rebootWidth = getResources().getDimensionPixelSize(R.dimen.shutdown_reboot_width);
        this.emergencyBarWidth = getResources().getDimensionPixelSize(R.dimen.shutdown_emergency_bar_width);
        this.emergencyBarHeight = getResources().getDimensionPixelSize(R.dimen.shutdown_emergency_bar_height);
        this.controlDefaultBgColor = getResources().getColor(R.color.oplus_handler_color, null);
        getResources().getColor(R.color.shutdown_color, null);
        getResources().getColor(R.color.shutdown_reboot_color, null);
        this.handleColor = getResources().getColor(R.color.oplus_handler_color, null);
        getResources().getColor(R.color.shutdown_color, null);
        getResources().getColor(R.color.shutdown_reboot_color, null);
        this.defaultHandleColor = getResources().getColor(R.color.oplus_handler_color, null);
        this.rebootOffset = getResources().getDimensionPixelSize(R.dimen.shutdown_reboot_text_offset);
        this.rebootTextOffset = getResources().getDimensionPixelSize(R.dimen.reboot_text_margin_top);
        this.shutdownTextOffset = getResources().getDimensionPixelSize(R.dimen.shutdown_text_margin_bottom);
        this.shutdownBarTopOffset = getResources().getDimensionPixelOffset(R.dimen.shutdown_bar_top_offset);
        this.emergencyBarOffset = getResources().getDimensionPixelSize(R.dimen.shutdown_emergency_bar_offset);
        this.emergencyIconWidth = getResources().getDimensionPixelSize(R.dimen.shutdown_emergency_icon_width);
        this.emergencyMarginDrawable = getResources().getDimensionPixelSize(R.dimen.shutdown_emergency_drawable_margin);
        this.barAlpha = 0.2f;
        Paint paint3 = this.barPaint;
        paint3.setAntiAlias(true);
        paint3.setColor(getContext().getColor(R.color.oplus_handler_color));
        paint3.setAlpha((int) (this.barAlpha * 255.0f));
        Paint.Style style = Paint.Style.FILL;
        paint3.setStyle(style);
        Paint paint4 = this.barMaskPaint;
        paint4.setAntiAlias(true);
        paint4.setColor(this.controlDefaultBgColor);
        paint4.setStyle(style);
        paint.setAntiAlias(true);
        paint.setStyle(style);
        paint.setColor(getContext().getColor(R.color.shutdown_emergency_bar_color));
        paint2.setAntiAlias(true);
        paint2.setStyle(style);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.shutdown_textsize_on_shutdown_bar);
        textPaint.setAntiAlias(true);
        textPaint.setColor(getContext().getColor(R.color.oplus_handler_color));
        textPaint.setTextSize(dimensionPixelSize);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.shutdown_emergency_text_size);
        textPaint2.setAntiAlias(true);
        textPaint2.setAlpha(0);
        textPaint2.setColor(getContext().getColor(R.color.oplus_handler_color));
        textPaint2.setTextSize(dimensionPixelSize2);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        Rect rect = this.cancelRect;
        rect.left = 0;
        rect.right = i2;
        rect.top = 0;
        rect.bottom = i3;
        RectF rectF = this.accessibilityHandleRect;
        rectF.left = 0.0f;
        rectF.right = i2;
        rectF.top = 0.0f;
        rectF.bottom = i3;
        ShutdownView$scaleListener$1 shutdownView$scaleListener$1 = new ShutdownView$scaleListener$1();
        shutdownView$scaleListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.scaleListener = shutdownView$scaleListener$1;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.93f);
        valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(shutdownView$scaleListener$1);
        this.downAnimator = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.93f, 1.0f);
        valueAnimatorOfFloat2.setInterpolator(new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f));
        valueAnimatorOfFloat2.setDuration(340L);
        valueAnimatorOfFloat2.addUpdateListener(shutdownView$scaleListener$1);
        this.upAnimator = valueAnimatorOfFloat2;
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        OplusViewExplorerByTouchHelper oplusViewExplorerByTouchHelper;
        if (motionEvent == null || (oplusViewExplorerByTouchHelper = this.touchHelper) == null) {
            return super.dispatchHoverEvent(motionEvent);
        }
        oplusViewExplorerByTouchHelper.dispatchHoverEvent(motionEvent);
        return true;
    }

    public final RectF getAccessibilityHandleRect() {
        return this.accessibilityHandleRect;
    }

    public final Rect getCancelRect() {
        return this.cancelRect;
    }

    public final RectF getDismissDownAreaRectF() {
        return this.dismissDownAreaRectF;
    }

    public final RectF getDismissLeftAreaRectF() {
        return this.dismissLeftAreaRectF;
    }

    public final RectF getDismissRightAreaRectF() {
        return this.dismissRightAreaRectF;
    }

    public final RectF getDismissUpAreaRectF() {
        return this.dismissUpAreaRectF;
    }

    public final RectF getEmergencyBarRectF() {
        return this.emergencyBarRectF;
    }

    public final Rect getEmergencyRect() {
        return this.emergencyRect;
    }

    public final RectF getHandleRectF() {
        return this.handleRectF;
    }

    public final float getHandleTransition() {
        return this.handleTransition;
    }

    public final float getRebootRatio() {
        return this.rebootRatio;
    }

    public final float getRebootScale() {
        return this.rebootScale;
    }

    public final int getRebootTransitionThreshold() {
        return getShutdownTransitionThreshold() * (-1);
    }

    public final float getShutdownRatio() {
        return this.shutdownRatio;
    }

    public final float getShutdownScale() {
        return this.shutdownScale;
    }

    public final int getShutdownTransitionThreshold() {
        return ((this.barHeight / 2) - (this.rebootWidth / 2)) - this.rebootOffset;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null, 31);
        RectF rectF = this.barRectF;
        int i = this.shutdownViewWidth;
        int i2 = this.barWidth;
        float f = (i - i2) / 2;
        rectF.left = f;
        rectF.right = f + i2;
        int i3 = this.shutdownViewHeight;
        int i4 = this.barHeight;
        float f2 = (((i3 - i4) / 2) + this.barHeightDelta) - this.shutdownBarTopOffset;
        rectF.top = f2;
        rectF.bottom = (f2 + i4) - (r6 * 2);
        this.barPaint.setAlpha((int) (this.barAlpha * 255.0f));
        RectF rectF2 = this.barRectF;
        float f3 = this.barRadius;
        canvas.drawRoundRect(rectF2, f3, f3, this.barPaint);
        if (this.handleTransition < 0.0f) {
            RectF rectF3 = this.barRectF;
            float f4 = rectF3.left;
            float fHeight = rectF3.top - rectF3.height();
            float f5 = this.handleTransition;
            RectF rectF4 = this.barRectF;
            this.barMaskPaint.setShader(new LinearGradient(f4, fHeight - ((int) (f5 * 2.0f)), rectF4.left, rectF4.top - ((int) (f5 * 3.4f)), getResources().getColor(R.color.mask_on_bar_gradient_green, null), 0, Shader.TileMode.CLAMP));
            RectF rectF5 = new RectF();
            RectF rectF6 = this.barRectF;
            rectF5.left = rectF6.left;
            rectF5.right = rectF6.right;
            rectF5.top = rectF6.top;
            rectF5.bottom = rectF6.bottom;
            float f6 = this.barRadius;
            canvas.drawRoundRect(rectF5, f6, f6, this.barMaskPaint);
        }
        if (this.handleTransition > 0.0f) {
            RectF rectF7 = this.barRectF;
            float f7 = rectF7.left;
            float fHeight2 = rectF7.height() + rectF7.bottom;
            float f8 = this.handleTransition;
            RectF rectF8 = this.barRectF;
            this.barMaskPaint.setShader(new LinearGradient(f7, fHeight2 - ((int) (f8 * 2.0f)), rectF8.left, rectF8.bottom - ((int) (f8 * 3.4f)), getResources().getColor(R.color.mask_on_bar_gradient_red, null), 0, Shader.TileMode.CLAMP));
            RectF rectF9 = new RectF();
            RectF rectF10 = this.barRectF;
            rectF9.left = rectF10.left;
            rectF9.right = rectF10.right;
            rectF9.top = rectF10.top;
            rectF9.bottom = rectF10.bottom;
            float f9 = this.barRadius;
            canvas.drawRoundRect(rectF9, f9, f9, this.barMaskPaint);
        }
        RectF rectF11 = this.emergencyBarRectF;
        float f10 = (this.barRectF.left + (this.barWidth / 2)) - (this.emergencyBarHeight / 2);
        rectF11.left = f10;
        float f11 = this.emergencyBarWidth;
        rectF11.right = f10 + f11;
        float f12 = this.shutdownViewHeight - this.emergencyBarOffset;
        rectF11.bottom = f12;
        rectF11.top = f12 - f11;
        this.emergencyBarPaint.setAlpha((int) (this.emergencyBarAlpha * 255.0f));
        float f13 = this.emergencyScaleRatio;
        float measuredWidth = getMeasuredWidth() / 2.0f;
        float f14 = ((this.shutdownViewHeight - this.emergencyBarOffset) - this.emergencyBarWidth) + (this.emergencyBarWidth / 2);
        canvas.save();
        canvas.scale(f13, f13, measuredWidth, f14);
        canvas.drawCircle(measuredWidth, f14, this.emergencyBarWidth / 2.0f, this.emergencyBarPaint);
        canvas.restore();
        int i5 = (int) (this.emergencyBarAlpha * 255.0f);
        Drawable drawable = this.emergencyCallDrawable;
        if (drawable != null) {
            drawable.setAlpha(i5);
        }
        Rect rect = this.emergencyRect;
        float fCenterX = this.emergencyBarRectF.centerX();
        int i6 = this.emergencyIconWidth;
        int i7 = (int) (fCenterX - (i6 / 2));
        rect.left = i7;
        rect.right = i7 + i6;
        float fCenterY = this.emergencyBarRectF.centerY();
        int i8 = this.emergencyIconWidth;
        int i9 = (int) (fCenterY - (i8 / 2));
        rect.top = i9;
        rect.bottom = i9 + i8;
        float f15 = this.emergencyScaleRatio;
        float measuredWidth2 = getMeasuredWidth() / 2.0f;
        float f16 = ((this.shutdownViewHeight - this.emergencyBarOffset) - this.emergencyBarWidth) + (this.emergencyBarWidth / 2);
        Drawable drawable2 = this.emergencyCallDrawable;
        if (drawable2 != null) {
            drawable2.setBounds(this.emergencyRect);
        }
        canvas.save();
        canvas.scale(f15, f15, measuredWidth2, f16);
        Drawable drawable3 = this.emergencyCallDrawable;
        if (drawable3 != null) {
            drawable3.draw(canvas);
        }
        canvas.restore();
        this.emergencyTextPaint.setAlpha(((int) (this.emergencyTextAlpha * 255.0f)) / 2);
        String str = this.emergencyText;
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(str, 0, str.length(), this.emergencyTextPaint, this.shutdownViewWidth);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayoutBuild = builderObtain.setAlignment(alignment).setLineSpacing(0.0f, 1.0f).setIncludePad(true).setTextDirection(TextDirectionHeuristics.LOCALE).build();
        int iCenterX = this.emergencyRect.centerX() - (staticLayoutBuild.getWidth() / 2);
        float f17 = this.emergencyBarRectF.bottom + this.emergencyMarginDrawable;
        canvas.save();
        canvas.translate(iCenterX, f17);
        staticLayoutBuild.draw(canvas);
        canvas.restore();
        canvas.restoreToCount(iSaveLayer);
        this.textOnBarPaint.setAlpha(((int) (this.rebootTextAlpha * 255.0f)) / 2);
        String str2 = this.rebootTextOnBar;
        StaticLayout staticLayout = new StaticLayout(str2 == null ? null : str2, this.textOnBarPaint, this.shutdownViewWidth, alignment, 1.0f, 0.0f, true);
        int iCenterX2 = ((int) this.barRectF.centerX()) - (staticLayout.getWidth() / 2);
        int i10 = ((int) this.barRectF.top) - this.rebootTextOffset;
        canvas.save();
        canvas.translate(iCenterX2, i10);
        staticLayout.draw(canvas);
        canvas.restore();
        this.textOnBarPaint.setAlpha(((int) (this.shutdownTextAlpha * 255.0f)) / 2);
        String str3 = this.shutdownTextOnBar;
        StaticLayout staticLayout2 = new StaticLayout(str3 == null ? null : str3, this.textOnBarPaint, this.shutdownViewWidth, alignment, 1.0f, 0.0f, true);
        int iCenterX3 = ((int) this.barRectF.centerX()) - (staticLayout2.getWidth() / 2);
        int i11 = (((int) this.barRectF.bottom) + this.shutdownTextOffset) - this.rebootTextHeight;
        canvas.save();
        canvas.translate(iCenterX3, i11);
        staticLayout2.draw(canvas);
        canvas.restore();
        this.handlePaint.setColor(this.handleColor);
        this.handlePaint.setAlpha((int) (this.handleAlpha * 255.0f));
        float fCenterX2 = this.barRectF.centerX();
        float f18 = ((this.shutdownViewHeight / 2) + this.handleTransition) - this.shutdownBarTopOffset;
        RectF rectF12 = this.handleRectF;
        float f19 = this.handleWidth / 2;
        rectF12.top = f18 - f19;
        rectF12.bottom = f18 + f19;
        rectF12.left = fCenterX2 - f19;
        rectF12.right = fCenterX2 + f19;
        canvas.save();
        float f20 = this.handleScale;
        canvas.scale(f20, f20, this.handleRectF.centerX(), this.handleRectF.centerY());
        canvas.drawArc(this.handleRectF, 0.0f, 360.0f, true, this.handlePaint);
        canvas.restore();
        RectF rectF13 = this.dismissUpAreaRectF;
        rectF13.top = 0.0f;
        RectF rectF14 = this.barRectF;
        rectF13.bottom = rectF14.top;
        rectF13.right = rectF14.right;
        rectF13.left = rectF14.left;
        RectF rectF15 = this.dismissDownAreaRectF;
        rectF15.top = rectF14.bottom;
        rectF15.bottom = this.emergencyBarRectF.top;
        rectF15.right = rectF14.right;
        rectF15.left = rectF14.left;
        RectF rectF16 = this.dismissRightAreaRectF;
        rectF16.top = 0.0f;
        float f21 = this.shutdownViewHeight;
        rectF16.bottom = f21;
        rectF16.left = rectF14.right;
        rectF16.right = f21;
        RectF rectF17 = this.dismissLeftAreaRectF;
        rectF17.top = 0.0f;
        rectF17.bottom = f21;
        rectF17.left = 0.0f;
        rectF17.right = rectF14.left;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.shutdownViewWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        this.shutdownViewHeight = measuredHeight;
        setMeasuredDimension(this.shutdownViewWidth, measuredHeight);
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0275  */
    @Override // android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 725
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.shutdown.subdisplay.ShutdownView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setAccessibilityHandleRect(RectF rectF) {
        this.accessibilityHandleRect = rectF;
    }

    public final void setBarAlpha(float f) {
        this.barAlpha = f;
        invalidate();
    }

    public final void setBarHeightDelta(int i) {
        this.barHeightDelta = i;
        invalidate();
    }

    public final void setCancelRect(Rect rect) {
        this.cancelRect = rect;
    }

    public final void setDismissDownAreaRectF(RectF rectF) {
        this.dismissDownAreaRectF = rectF;
    }

    public final void setDismissLeftAreaRectF(RectF rectF) {
        this.dismissLeftAreaRectF = rectF;
    }

    public final void setDismissRightAreaRectF(RectF rectF) {
        this.dismissRightAreaRectF = rectF;
    }

    public final void setDismissUpAreaRectF(RectF rectF) {
        this.dismissUpAreaRectF = rectF;
    }

    public final void setEmergencyAlpha(float f) {
        this.emergencyBarAlpha = f;
    }

    public final void setEmergencyBarRectF(RectF rectF) {
        this.emergencyBarRectF = rectF;
    }

    public final void setEmergencyRect(Rect rect) {
        this.emergencyRect = rect;
    }

    public final void setForegroundAlpha(float f) {
    }

    public final void setHandleAlpha(float f) {
        this.handleAlpha = f;
    }

    public final void setHandleRectF(RectF rectF) {
        this.handleRectF = rectF;
    }

    public final void setHandleScale(float f) {
        this.handleScale = f;
        invalidate();
    }

    public final void setHandleTransition(float f, boolean z) {
        this.handleTransition = f;
        float shutdownTransitionThreshold = getShutdownTransitionThreshold();
        float fAbs = Math.abs(f);
        float f2 = fAbs / shutdownTransitionThreshold;
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        if (f != 0.0f) {
            FloatEvaluator floatEvaluator = this.floatEvaluator;
            if (f < 0.0f) {
                this.rebootScale = floatEvaluator.evaluate(f2, (Number) 1, (Number) 1).floatValue();
                this.rebootRatio = this.floatEvaluator.evaluate(f2, (Number) Float.valueOf(0.67f), (Number) 1).floatValue();
                this.shutdownTextAlpha = this.floatEvaluator.evaluate(f2, (Number) 1, (Number) 0).floatValue();
            } else {
                this.shutdownScale = floatEvaluator.evaluate(f2, (Number) 1, (Number) 1).floatValue();
                this.shutdownRatio = this.floatEvaluator.evaluate(f2, (Number) Float.valueOf(0.75f), (Number) 1).floatValue();
                this.rebootTextAlpha = this.floatEvaluator.evaluate(f2, (Number) 1, (Number) 0).floatValue();
            }
            this.handleScale = this.floatEvaluator.evaluate(f2, (Number) Float.valueOf(1.0f), (Number) Float.valueOf(1.14f)).floatValue();
            IntEvaluator intEvaluator = new IntEvaluator();
            Integer numEvaluate = intEvaluator.evaluate(f2, Integer.valueOf(Color.red(this.controlDefaultBgColor)), (Integer) 0);
            Integer numEvaluate2 = intEvaluator.evaluate(f2, Integer.valueOf(Color.green(this.controlDefaultBgColor)), (Integer) 0);
            Integer numEvaluate3 = intEvaluator.evaluate(f2, Integer.valueOf(Color.blue(this.controlDefaultBgColor)), (Integer) 0);
            Paint paint = this.barMaskPaint;
            int iIntValue = ((numEvaluate.intValue() << 16) - 16777216) + (numEvaluate2.intValue() << 8);
            numEvaluate3.getClass();
            paint.setColor(numEvaluate3.intValue() + iIntValue);
            this.emergencyBarAlpha = this.floatEvaluator.evaluate(f2, (Number) 1, (Number) 0).floatValue();
            this.emergencyTextAlpha = this.floatEvaluator.evaluate(f2, (Number) 1, (Number) 0).floatValue();
        }
        if (fAbs - (shutdownTransitionThreshold / 2.0f) <= 0.0f) {
            this.handleColor = this.defaultHandleColor;
            invalidate();
        } else {
            if (z) {
                return;
            }
            invalidate();
        }
    }

    public final void setOnRebootListener(OnRebootListener onRebootListener) {
        this.onRebootListener = onRebootListener;
    }

    public final void setOnShutdownListener(OnShutdownListener onShutdownListener) {
        this.onShutdownListener = onShutdownListener;
    }

    public final void setOperationListener(OperationListener operationListener) {
        this.operationListener = operationListener;
    }

    public final void setRebootAlpha(float f) {
        this.rebootTextAlpha = f;
    }

    public final void setRebootRatio(float f) {
        this.rebootRatio = f;
    }

    public final void setRebootScale(float f) {
        this.rebootScale = f;
    }

    public final void setScale(float f) {
    }

    public final void setShutdownAlpha(float f) {
        this.shutdownTextAlpha = f;
    }

    public final void setShutdownRatio(float f) {
        this.shutdownRatio = f;
    }

    public final void setShutdownScale(float f) {
        this.shutdownScale = f;
    }

    public final void setTouchEventListener(TouchEventListener touchEventListener) {
        this.touchEventListener = touchEventListener;
    }

    public final void setHandleTransition(float f) {
        setHandleTransition(f, false);
    }

    public ShutdownView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ ShutdownView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public ShutdownView(Context context) {
        this(context, null, 0, 6, null);
    }
}
