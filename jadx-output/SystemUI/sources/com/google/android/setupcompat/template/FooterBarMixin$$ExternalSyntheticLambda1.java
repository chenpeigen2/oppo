package com.google.android.setupcompat.template;

import android.content.res.Resources;
import android.widget.Button;
import android.widget.LinearLayout;
import com.android.systemui.R;
import com.google.android.setupcompat.util.KeyboardHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FooterBarMixin$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FooterBarMixin f$0;
    public /* synthetic */ Button f$1;

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        switch (this.$r8$classId) {
            case 0:
                FooterBarMixin footerBarMixin = this.f$0;
                Button button = this.f$1;
                if (KeyboardHelper.isKeyboardFocusEnhancementEnabled(footerBarMixin.context) && KeyboardHelper.hasHardwareKeyboard(footerBarMixin.context)) {
                    button.requestFocus();
                    break;
                }
                break;
            case 1:
                FooterBarMixin footerBarMixin2 = this.f$0;
                Button button2 = this.f$1;
                if (KeyboardHelper.isKeyboardFocusEnhancementEnabled(footerBarMixin2.context) && KeyboardHelper.hasHardwareKeyboard(footerBarMixin2.context)) {
                    if (footerBarMixin2.primaryButtonId == 0 || footerBarMixin2.getPrimaryButtonView().getVisibility() != 0) {
                        button2.requestFocus();
                        break;
                    }
                }
                break;
            case 2:
                FooterBarMixin footerBarMixin3 = this.f$0;
                Button button3 = this.f$1;
                if (KeyboardHelper.isKeyboardFocusEnhancementEnabled(footerBarMixin3.context) && KeyboardHelper.hasHardwareKeyboard(footerBarMixin3.context)) {
                    button3.requestFocus();
                    break;
                }
                break;
            default:
                FooterBarMixin footerBarMixin4 = this.f$0;
                Button button4 = this.f$1;
                int measuredWidth = (footerBarMixin4.buttonContainer.getMeasuredWidth() - footerBarMixin4.windowInsetLeft) - footerBarMixin4.windowInsetRight;
                boolean z = footerBarMixin4.context.getResources().getBoolean(R.bool.sucTwoPaneLayoutStyle);
                LinearLayout linearLayout = footerBarMixin4.buttonContainer;
                if (!z) {
                    linearLayout.setGravity(17);
                    break;
                } else {
                    linearLayout.setGravity(16);
                    int dimensionPixelSize = footerBarMixin4.context.getResources().getDimensionPixelSize(R.dimen.suc_glif_expressive_down_button_width);
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button4.getLayoutParams();
                    footerBarMixin4.buttonContainer.setPaddingRelative((int) (Math.round(((measuredWidth * 0.75d) - (dimensionPixelSize / 2.0d)) - (layoutParams.getMarginEnd() + layoutParams.getMarginStart())) + footerBarMixin4.windowInsetLeft), footerBarMixin4.buttonContainer.getPaddingTop(), footerBarMixin4.buttonContainer.getPaddingEnd(), footerBarMixin4.buttonContainer.getPaddingBottom());
                    break;
                }
        }
    }
}
