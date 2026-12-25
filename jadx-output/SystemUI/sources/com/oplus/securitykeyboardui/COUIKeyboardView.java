package com.oplus.securitykeyboardui;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.securitykeyboardui.util.ScreenConfigUtil;

/* loaded from: classes8.dex */
public class COUIKeyboardView extends LinearLayout implements View.OnClickListener {
    public final String mAccessClose;
    public final String mAccessDetail;
    public final ImageView mCloseButton;
    public boolean mCurrentCarDisplay;
    public final ImageView mDetailButton;
    public COUIKeyboardHelper mHelper;
    public final boolean mIsPadScreen;
    public final SecurityKeyboardView mKeyboardView;
    public final int mPadWidthOffset;
    public final RelativeLayout mTopView;
    public final int mWidthOffset;

    public interface OnClickButtonListener {
    }

    public interface OnClickSwitchListener {
    }

    public COUIKeyboardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        final int i2 = 0;
        this.mPadWidthOffset = 0;
        this.mCurrentCarDisplay = false;
        this.mIsPadScreen = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SkuKeyboardView, i, R.style.SkuKeyBoardView);
        final int i3 = 1;
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, true);
        this.mWidthOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        String string = typedArrayObtainStyledAttributes.getString(1);
        this.mIsPadScreen = ScreenConfigUtil.isPad();
        LayoutInflater.from(context).inflate(z ? R.layout.sku_security_keybord_view : R.layout.sku_unlock_keybord_view, (ViewGroup) this, true);
        ImageView imageView = (ImageView) findViewById(R.id.sku_keyboard_view_close);
        this.mCloseButton = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.sku_keyboard_view_detail);
        this.mDetailButton = imageView2;
        SecurityKeyboardView securityKeyboardView = (SecurityKeyboardView) findViewById(R.id.keyboardview);
        this.mKeyboardView = securityKeyboardView;
        this.mTopView = (RelativeLayout) findViewById(R.id.sku_keyboard_view_top);
        TextView textView = (TextView) findViewById(R.id.sku_keyboard_view_text);
        imageView.setVisibility(z ? 0 : 8);
        imageView.setOnClickListener(this);
        imageView2.setOnClickListener(this);
        securityKeyboardView.setProximityCorrectionEnabled(true);
        textView.setText(string);
        this.mAccessClose = context.getResources().getString(R.string.sku_keyboard_view_access_close_button);
        this.mAccessDetail = context.getResources().getString(R.string.sku_keyboard_view_access_detail_button);
        imageView.setAccessibilityDelegate(new View.AccessibilityDelegate(this) { // from class: com.oplus.securitykeyboardui.COUIKeyboardView.1
            public final /* synthetic */ COUIKeyboardView this$0;

            {
                this.this$0 = this;
            }

            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                int i4 = i2;
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                COUIKeyboardView cOUIKeyboardView = this.this$0;
                switch (i4) {
                    case 0:
                        String str = cOUIKeyboardView.mAccessClose;
                        if (str != null) {
                            accessibilityNodeInfo.setContentDescription(str);
                        }
                        accessibilityNodeInfo.setClassName(Button.class.getName());
                        break;
                    default:
                        String str2 = cOUIKeyboardView.mAccessDetail;
                        if (str2 != null) {
                            accessibilityNodeInfo.setContentDescription(str2);
                        }
                        accessibilityNodeInfo.setClassName(Button.class.getName());
                        break;
                }
            }
        });
        imageView2.setAccessibilityDelegate(new View.AccessibilityDelegate(this) { // from class: com.oplus.securitykeyboardui.COUIKeyboardView.1
            public final /* synthetic */ COUIKeyboardView this$0;

            {
                this.this$0 = this;
            }

            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                int i4 = i3;
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                COUIKeyboardView cOUIKeyboardView = this.this$0;
                switch (i4) {
                    case 0:
                        String str = cOUIKeyboardView.mAccessClose;
                        if (str != null) {
                            accessibilityNodeInfo.setContentDescription(str);
                        }
                        accessibilityNodeInfo.setClassName(Button.class.getName());
                        break;
                    default:
                        String str2 = cOUIKeyboardView.mAccessDetail;
                        if (str2 != null) {
                            accessibilityNodeInfo.setContentDescription(str2);
                        }
                        accessibilityNodeInfo.setClassName(Button.class.getName());
                        break;
                }
            }
        });
        if (ScreenConfigUtil.isPad()) {
            this.mPadWidthOffset = getResources().getDimensionPixelOffset(R.dimen.sku_pad_keyboard_view_width_offset);
            securityKeyboardView.setProximityCorrectionEnabled(false);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public COUIKeyboardHelper getKeyboardHelper() {
        return this.mHelper;
    }

    public SecurityKeyboardView getKeyboardView() {
        SecurityKeyboardView securityKeyboardView = this.mKeyboardView;
        if (securityKeyboardView != null) {
            return securityKeyboardView;
        }
        return null;
    }

    public View getTopView() {
        return this.mTopView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        view.getId();
        view.getId();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (getKeyboardView() != null && getKeyboardView().getKeyboard() != null) {
            int i3 = getContext().getResources().getDisplayMetrics().widthPixels;
            int minWidth = getKeyboardView().getKeyboard().getMinWidth();
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("adjustSizeChange measure width: ", size, minWidth, " mKeyboardWidth: ", " mDisplayWidth: ");
            sbM.append(i3);
            sbM.append(" KeyboardType: ");
            sbM.append(getKeyboardView().getKeyboard().getKeyboardType());
            sbM.append(" mCurrentCarDisplay: ");
            sbM.append(this.mCurrentCarDisplay);
            sbM.append(" mIsPadScreen: ");
            ChildHelper$$ExternalSyntheticOutline0.m("COUIKeyBoardView", sbM, this.mIsPadScreen);
            if (size >= minWidth && !this.mCurrentCarDisplay) {
                int i4 = (size - minWidth) / 2;
                SecurityKeyboardView securityKeyboardView = this.mKeyboardView;
                securityKeyboardView.setPadding(i4, securityKeyboardView.getPaddingTop(), i4, this.mKeyboardView.getPaddingBottom());
                ImageView imageView = this.mCloseButton;
                imageView.setPaddingRelative(imageView.getPaddingStart(), this.mCloseButton.getPaddingTop(), this.mWidthOffset + i4 + this.mPadWidthOffset, this.mCloseButton.getPaddingBottom());
                ImageView imageView2 = this.mDetailButton;
                imageView2.setPaddingRelative(i4 + this.mWidthOffset, imageView2.getPaddingTop(), this.mDetailButton.getPaddingEnd(), this.mDetailButton.getPaddingBottom());
                this.mKeyboardView.invalidateAllKeys();
            } else if (this.mIsPadScreen && size < minWidth && size == i3) {
                SecurityKeyboardView keyboardView = getKeyboardView();
                SecurityKeyboard securityKeyboard = keyboardView.mKeyboard;
                if (securityKeyboard != null) {
                    keyboardView.updateSpecialKeySize(securityKeyboard.resize(size, keyboardView.mModifyPadding));
                }
                keyboardView.mBuffer = null;
            } else {
                getKeyboardView().onSizeChanged(size, 0, minWidth, 0);
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCurrentCarDisplay(boolean z) {
        ChildHelper$$ExternalSyntheticOutline0.m("COUIKeyBoardView", RowView$$ExternalSyntheticOutline0.m("carDisplay: ", " lastCarDisplay: ", z), this.mCurrentCarDisplay);
        this.mCurrentCarDisplay = z;
        getKeyboardView().setCurrentCarDisplay(z);
    }

    public void setKeyBoardType(int i) {
    }

    public void setKeyboardHelper(COUIKeyboardHelper cOUIKeyboardHelper) {
        this.mHelper = cOUIKeyboardHelper;
    }

    public void setOnClickButtonListener(OnClickButtonListener onClickButtonListener) {
    }

    public void setOnClickSwitchListener(OnClickSwitchListener onClickSwitchListener) {
    }

    public COUIKeyboardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIKeyboardView(Context context) {
        this(context, null);
    }
}
