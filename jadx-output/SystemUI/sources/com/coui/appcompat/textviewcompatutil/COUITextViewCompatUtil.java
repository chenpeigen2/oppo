package com.coui.appcompat.textviewcompatutil;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.android.systemui.R;
import com.coui.appcompat.state.COUIMaskRippleDrawable;
import com.coui.appcompat.textutil.COUIChangeTextUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class COUITextViewCompatUtil {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.textviewcompatutil.COUITextViewCompatUtil$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 extends AccessibilityDelegateCompat {
        @Override // androidx.core.view.AccessibilityDelegateCompat
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setClassName("android.widget.Button");
        }
    }

    public static void setButtonTextView(TextView textView) {
        setPressRippleDrawable(textView);
        COUIChangeTextUtil.adaptFontSize(textView, 4);
    }

    public static void setPressRippleDrawable(View view) throws Resources.NotFoundException {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -2);
        } else {
            layoutParams.width = -2;
            layoutParams.height = -2;
        }
        view.setLayoutParams(layoutParams);
        int dimensionPixelOffset = view.getContext().getResources().getDimensionPixelOffset(R.dimen.text_ripple_bg_padding_vertical);
        int dimensionPixelOffset2 = view.getContext().getResources().getDimensionPixelOffset(R.dimen.text_ripple_bg_padding_horizontal);
        view.setPadding(dimensionPixelOffset2, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset);
        COUIMaskRippleDrawable cOUIMaskRippleDrawable = new COUIMaskRippleDrawable(view.getContext());
        cOUIMaskRippleDrawable.setCustomRippleMask();
        view.setBackground(cOUIMaskRippleDrawable);
        view.setForceDarkAllowed(false);
        if (ViewCompat.getAccessibilityDelegate(view) == null) {
            ViewCompat.setAccessibilityDelegate(view, new AnonymousClass1());
        }
    }

    public static void setPressRippleDrawable(TextView textView) {
        setPressRippleDrawable((View) textView);
    }
}
