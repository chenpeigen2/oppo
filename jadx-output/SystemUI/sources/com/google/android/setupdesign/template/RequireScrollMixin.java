package com.google.android.setupdesign.template;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.Log;
import android.widget.Button;
import com.android.systemui.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.setupcompat.template.FooterBarMixin;
import com.google.android.setupcompat.template.Mixin;
import com.google.android.setupdesign.GlifLayout;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RequireScrollMixin implements Mixin {
    public boolean everScrolledToBottom;
    public Handler handler;
    public boolean requiringScrollToBottom;
    public GlifLayout templateLayout;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.setupdesign.template.RequireScrollMixin$6, reason: invalid class name */
    public final class AnonymousClass6 implements Runnable {
        public /* synthetic */ RequireScrollMixin this$0;

        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnRequireScrollStateChangedListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ScrollHandlingDelegate {
    }

    public void generateGlifExpressiveDownButton(Context context, Button button, FooterBarMixin footerBarMixin) throws Resources.NotFoundException {
        Drawable drawable = context.getResources().getDrawable(R.drawable.sud_ic_down_arrow);
        if (!(button instanceof MaterialButton)) {
            Log.i("RequireScrollMixin", "Cannot set icon for the button. Skipping clean up text.");
            return;
        }
        MaterialButton materialButton = (MaterialButton) button;
        materialButton.setText("");
        materialButton.setIcon(drawable);
        materialButton.setIconGravity(2);
        materialButton.setIconPadding(0);
        materialButton.setIconSize(context.getResources().getDimensionPixelSize(R.dimen.sud_glif_expressive_down_button_icon_size));
        materialButton.setContentDescription(context.getText(R.string.sud_expressive_accessibility_more_button_label));
        footerBarMixin.setDownButtonForExpressiveStyle();
    }

    public OnRequireScrollStateChangedListener getOnRequireScrollStateChangedListener() {
        return null;
    }

    public final void notifyScrollabilityChange(boolean z) {
        if (z) {
            if (this.requiringScrollToBottom || this.everScrolledToBottom) {
                return;
            }
            postScrollStateChange(true);
            this.requiringScrollToBottom = true;
            return;
        }
        Handler handler = this.handler;
        RequireScrollMixin$$ExternalSyntheticLambda0 requireScrollMixin$$ExternalSyntheticLambda0 = new RequireScrollMixin$$ExternalSyntheticLambda0();
        requireScrollMixin$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        handler.post(requireScrollMixin$$ExternalSyntheticLambda0);
    }

    public final void postScrollStateChange(boolean z) {
        Handler handler = this.handler;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass6);
    }

    public void setEverScrolledToBottom(boolean z) {
        this.everScrolledToBottom = z;
    }

    public void setOnRequireScrollStateChangedListener(OnRequireScrollStateChangedListener onRequireScrollStateChangedListener) {
    }

    public void setScrollHandlingDelegate(ScrollHandlingDelegate scrollHandlingDelegate) {
    }
}
