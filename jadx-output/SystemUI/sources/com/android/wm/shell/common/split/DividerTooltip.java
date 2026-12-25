package com.android.wm.shell.common.split;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.android.wm.shell.R;
import com.android.wm.shell.common.pip.PipUtils;
import com.android.wm.shell.shared.TypefaceUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DividerTooltip extends AppCompatTextView {
    private static final int TOOLTIP_DISTANCE_FROM_HANDLE_DP = 16;
    private static final int TOOLTIP_PADDING_DP = 12;
    private final int mDividerHandleLengthPx;
    private boolean mIsLeftRightSplit;
    public static final Companion Companion = new Companion(null);
    private static final int TOOLTIP_TEXT_COLOR = Color.parseColor("#4A3F08");
    private static final int TOOLTIP_BG_COLOR = Color.parseColor("#F5E29D");
    private static final TypefaceUtils.FontFamily TOOLTIP_FONT = TypefaceUtils.FontFamily.GSF_BODY_MEDIUM_EMPHASIZED;

    public DividerTooltip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDividerHandleLengthPx = getResources().getDimensionPixelSize(R.dimen.split_divider_handle_width);
        setAlpha(0.0f);
        setTextColor(TOOLTIP_TEXT_COLOR);
        setBackgroundColor(TOOLTIP_BG_COLOR);
        TypefaceUtils.Companion.setTypeface$default(TypefaceUtils.Companion, this, TOOLTIP_FONT, 0, 4, null);
    }

    private final int dpToPx(int i) {
        return PipUtils.dpToPx(i, ((TextView) this).mContext.getResources().getDisplayMetrics());
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (getLayoutParams() == null) {
            return;
        }
        Rect rect = new Rect();
        getPaint().getTextBounds(charSequence.toString(), 0, charSequence.length(), rect);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.height = (dpToPx(12) * 2) + rect.height();
        int iDpToPx = (dpToPx(12) * 2) + rect.width();
        layoutParams.width = iDpToPx;
        if (this.mIsLeftRightSplit) {
            layoutParams.bottomMargin = (layoutParams.height / 2) + (this.mDividerHandleLengthPx / 2) + dpToPx(16);
            layoutParams.rightMargin = 0;
        } else {
            layoutParams.bottomMargin = 0;
            layoutParams.rightMargin = (iDpToPx / 2) + (this.mDividerHandleLengthPx / 2) + dpToPx(16);
        }
        setLayoutParams(layoutParams);
    }

    public final void setIsLeftRightSplit(boolean z) {
        this.mIsLeftRightSplit = z;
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
