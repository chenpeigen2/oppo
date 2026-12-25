package com.android.wm.shell.windowdecor;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;
import com.android.wm.shell.R;
import com.android.wm.shell.windowdecor.extension.ResourcesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class HandleImageButton extends ImageButton {
    public static final Companion Companion = new Companion(null);
    private static final long HANDLE_HOVER_ANIM_DURATION = 300;
    private static final long HANDLE_PRESS_ANIM_DURATION = 200;
    private final int HANDLE_DEFAULT_PADDING;
    private final int HANDLE_HOVER_ENTER_PADDING;
    private final int HANDLE_PRESS_DOWN_PADDING;
    private final ValueAnimator handleAnimator;

    public HandleImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.handleAnimator = new ValueAnimator();
        this.HANDLE_HOVER_ENTER_PADDING = loadDimensionPixelSize(R.dimen.desktop_mode_fullscreen_decor_caption_horizontal_padding_hovered);
        this.HANDLE_PRESS_DOWN_PADDING = loadDimensionPixelSize(R.dimen.desktop_mode_fullscreen_decor_caption_horizontal_padding_touched);
        this.HANDLE_DEFAULT_PADDING = loadDimensionPixelSize(R.dimen.desktop_mode_fullscreen_decor_caption_horizontal_padding_default);
    }

    private final void animateHandle(long j, int i) {
        if (this.handleAnimator.isRunning()) {
            this.handleAnimator.cancel();
            this.handleAnimator.removeAllListeners();
        }
        this.handleAnimator.setDuration(j);
        this.handleAnimator.setIntValues(getPaddingLeft(), i);
        this.handleAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.windowdecor.HandleImageButton.animateHandle.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                HandleImageButton handleImageButton = HandleImageButton.this;
                handleImageButton.setPadding(iIntValue, handleImageButton.getPaddingTop(), iIntValue, HandleImageButton.this.getPaddingBottom());
            }
        });
        this.handleAnimator.start();
    }

    private final int loadDimensionPixelSize(int i) {
        return ResourcesKt.getDimensionPixelSize(getContext().getResources(), i, 0);
    }

    @Override // android.view.View
    public void onHoverChanged(boolean z) {
        super.onHoverChanged(z);
        if (z) {
            animateHandle(300L, this.HANDLE_HOVER_ENTER_PADDING);
        } else {
            if (isPressed()) {
                return;
            }
            animateHandle(300L, this.HANDLE_DEFAULT_PADDING);
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        if (isPressed() != z) {
            super.setPressed(z);
            if (z) {
                animateHandle(200L, this.HANDLE_PRESS_DOWN_PADDING);
            } else {
                animateHandle(200L, this.HANDLE_DEFAULT_PADDING);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
