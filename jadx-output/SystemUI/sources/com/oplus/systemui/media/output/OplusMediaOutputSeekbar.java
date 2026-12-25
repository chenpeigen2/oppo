package com.oplus.systemui.media.output;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.android.systemui.R;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.coui.appcompat.seekbar.animation.ClickAnimationHandler;
import com.oplus.graphics.OplusPathAdapter;
import java.lang.invoke.VarHandle;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputSeekbar extends COUISeekBar {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusMediaOutputSeekbar";
    private final Path clipPath;
    private final Rect drawableBoundsRect;
    private final OplusPathAdapter oplusPathAdapter;
    private COUISeekBar.OnSeekBarChangeListener seekBarChangeListener;
    public final int seekbarBackgroundRadius;
    private final RectF seekbarBackgroundRect;
    private Drawable seekbarProgressDrawable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.output.OplusMediaOutputSeekbar$1, reason: invalid class name */
    public final class AnonymousClass1 implements COUISeekBar.OnSeekBarChangeListener {
        public /* synthetic */ Context $context;
        public /* synthetic */ OplusMediaOutputSeekbar this$0;

        @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
            Resources resources = this.$context.getResources();
            OplusMediaOutputSeekbar oplusMediaOutputSeekbar = this.this$0;
            oplusMediaOutputSeekbar.setStateDescription(resources.getString(R.string.media_output_dialog_volume_percentage, Integer.valueOf(oplusMediaOutputSeekbar.getPercentage())));
            COUISeekBar.OnSeekBarChangeListener onSeekBarChangeListener = oplusMediaOutputSeekbar.seekBarChangeListener;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onProgressChanged(cOUISeekBar, i, z);
            }
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
            COUISeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.this$0.seekBarChangeListener;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onStartTrackingTouch(cOUISeekBar);
            }
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
            COUISeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.this$0.seekBarChangeListener;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onStopTrackingTouch(cOUISeekBar);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusMediaOutputSeekbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0, 12, null);
        this.seekbarBackgroundRadius = (int) (30.0f * getResources().getDisplayMetrics().density);
        this.seekbarBackgroundRect = new RectF();
        Path path = new Path();
        this.clipPath = path;
        this.oplusPathAdapter = new OplusPathAdapter(path, 1);
        this.drawableBoundsRect = new Rect();
        setThumb(null);
        setContentDescription(context.getString(R.string.media_output_dialog_accessibility_seekbar));
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$context = context;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        super.setOnSeekBarChangeListener(anonymousClass1);
    }

    public final void drawProgress(Canvas canvas) {
        Drawable drawable = this.seekbarProgressDrawable;
        if (drawable == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int width = (getWidth() - paddingLeft) - paddingRight;
        float f = paddingLeft;
        float width2 = getWidth() - paddingRight;
        float f2 = paddingTop;
        float height = getHeight() - paddingBottom;
        float drawProgressScale = getMState().getDrawProgressScale();
        float fMax = Math.max(f, Math.min(isLayoutRtl() ? (getWidth() - paddingRight) - (width * drawProgressScale) : (width * drawProgressScale) + f, width2));
        this.clipPath.reset();
        OplusPathAdapter oplusPathAdapter = this.oplusPathAdapter;
        int i = this.seekbarBackgroundRadius;
        oplusPathAdapter.addSmoothRoundRect(f, f2, width2, height, i, i, 1.0f, Path.Direction.CCW);
        Path path = this.clipPath;
        int iSave = canvas.save();
        canvas.clipPath(path);
        try {
            boolean zIsLayoutRtl = isLayoutRtl();
            Rect rect = this.drawableBoundsRect;
            if (zIsLayoutRtl) {
                rect.set((int) fMax, (int) f2, (int) width2, (int) height);
            } else {
                rect.set((int) f, (int) f2, (int) fMax, (int) height);
            }
            drawable.setBounds(this.drawableBoundsRect);
            drawable.draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th) {
            canvas.restoreToCount(iSave);
            throw th;
        }
    }

    public final int getPercentage() {
        Companion companion = Companion;
        int progress = getProgress();
        companion.getClass();
        companion.getClass();
        return (int) ((((progress / 1000) * 1000) * 100.0f) / getMax());
    }

    public final int getVolume() {
        Companion companion = Companion;
        int progress = getProgress();
        companion.getClass();
        return progress / 1000;
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        drawProgress(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        Companion companion = Companion;
        int min = getMin();
        companion.getClass();
        int max = getMax();
        companion.getClass();
        accessibilityNodeInfo.setRangeInfo(new AccessibilityNodeInfo.RangeInfo(0, min / 1000, max / 1000, getVolume()));
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS);
        CharSequence contentDescription = getContentDescription();
        if (contentDescription == null || contentDescription.length() == 0) {
            accessibilityNodeInfo.setContentDescription(getContext().getString(R.string.media_output_dialog_accessibility_seekbar));
        }
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarAdvanced, com.coui.appcompat.seekbar.core.COUISeekBarCore, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = (getHeight() - getHeight()) / 2;
        int paddingLeft = getPaddingLeft();
        this.seekbarBackgroundRect.set(paddingLeft, height, width + paddingLeft, r2 + height);
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        COUISeekBar.OnSeekBarChangeListener onSeekBarChangeListener;
        if (i != AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS.getId()) {
            return super.performAccessibilityAction(i, bundle);
        }
        if (bundle == null || !bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
            return false;
        }
        float f = bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE");
        Companion companion = Companion;
        int iRoundToInt = MathKt.roundToInt(f);
        companion.getClass();
        setProgress(iRoundToInt * 1000, false, false);
        if (!isEnabled() || (onSeekBarChangeListener = this.seekBarChangeListener) == null) {
            return true;
        }
        onSeekBarChangeListener.onStopTrackingTouch(this);
        return true;
    }

    public final void setMaxVolume(int i) {
        Companion.getClass();
        setMax(i * 1000);
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar
    public void setOnSeekBarChangeListener(COUISeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        this.seekBarChangeListener = onSeekBarChangeListener;
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public final void setProgress(int i, boolean z, boolean z2) {
        COUISpringAnimation clickAnim;
        ClickAnimationHandler mClickAnimHandler = getMClickAnimHandler();
        if (mClickAnimHandler != null && (clickAnim = mClickAnimHandler.getClickAnim()) != null) {
            clickAnim.cancel();
        }
        super.setProgress(i, z, z2);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        super.setProgressDrawable(drawable);
        this.seekbarProgressDrawable = drawable;
    }

    public final void setVolume(int i) {
        Companion.getClass();
        setProgress(i * 1000, true, false);
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarAdvanced
    public void startClickTransitionAnim(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 3) {
            return;
        }
        super.startClickTransitionAnim(motionEvent);
    }
}
