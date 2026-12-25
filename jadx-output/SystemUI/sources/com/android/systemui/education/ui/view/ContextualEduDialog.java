package com.android.systemui.education.ui.view;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.systemui.education.ui.viewmodel.ContextualEduToastViewModel;
import com.heytap.accessory.constant.FastPairConstants;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ContextualEduDialog extends Dialog {
    private final AccessibilityManager accessibilityManager;
    private final ContextualEduToastViewModel model;

    public ContextualEduDialog(Context context, ContextualEduToastViewModel contextualEduToastViewModel, AccessibilityManager accessibilityManager) {
        super(context);
        this.model = contextualEduToastViewModel;
        this.accessibilityManager = accessibilityManager;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        Window window = getWindow();
        if (window != null) {
            window.requestFeature(1);
            window.setType(2008);
            window.addFlags(40);
            window.clearFlags(2);
            window.setBackgroundDrawableResource(R.color.transparent);
        }
        setCanceledOnTouchOutside(false);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setGravity(81);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.width = -2;
            layoutParams.height = -2;
            layoutParams.copyFrom(window2.getAttributes());
            layoutParams.y = window2.getContext().getResources().getDimensionPixelSize(com.android.systemui.R.dimen.contextual_edu_dialog_bottom_margin);
            window2.setAttributes(layoutParams);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setTitle(getContext().getString(com.android.systemui.R.string.contextual_education_dialog_title));
        }
        setContentView(com.android.systemui.R.layout.contextual_edu_dialog);
        TextView textView = (TextView) findViewById(com.android.systemui.R.id.edu_message);
        if (textView != null) {
            textView.setText(this.model.getMessage());
        }
        ImageView imageView = (ImageView) findViewById(com.android.systemui.R.id.edu_icon);
        if (imageView != null) {
            imageView.setImageResource(this.model.getIcon());
        }
        if (this.accessibilityManager.isEnabled()) {
            AccessibilityManager accessibilityManager = this.accessibilityManager;
            AccessibilityEvent accessibilityEvent = new AccessibilityEvent(FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR);
            accessibilityEvent.getText().add(this.model.getMessage());
            accessibilityManager.sendAccessibilityEvent(accessibilityEvent);
        }
        super.onCreate(bundle);
    }
}
