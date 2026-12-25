package com.coui.appcompat.tablayout;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.android.systemui.R;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.coui.appcompat.reddot.COUIHintRedDotMemento;
import com.coui.appcompat.state.COUIMaskEffectDrawable;
import com.coui.appcompat.state.COUIStateEffectDrawable;
import com.coui.appcompat.version.COUIVersionUtil;
import java.lang.invoke.VarHandle;
import java.util.WeakHashMap;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUITabView extends LinearLayout {
    public final COUITabLayout mCOUITabLayout;
    public ImageView mCustomIconView;
    public TextView mCustomTextView;
    public View mCustomView;
    public int mDefaultMaxLines;
    public COUIHintRedDot mHintRedDot;
    public ImageView mIconView;
    public final COUIMaskEffectDrawable mMaskEffectDrawable;
    public final int mNoticeWithNumberDescriptionId;
    public boolean mSelectedByClick;
    public final COUIStateEffectDrawable mStateEffectBackground;
    public COUITab mTab;
    public final RectF mTabRect;
    public TextView mTextFrame;

    public COUITabView(Context context, COUITabLayout cOUITabLayout) throws Resources.NotFoundException {
        super(context);
        RectF rectF = new RectF();
        this.mTabRect = rectF;
        this.mDefaultMaxLines = 1;
        this.mCOUITabLayout = cOUITabLayout;
        if (cOUITabLayout.mTabBackgroundResId != 0) {
            Resources resources = context.getResources();
            int i = cOUITabLayout.mTabBackgroundResId;
            Resources.Theme theme = getContext().getTheme();
            ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
            Drawable drawable = resources.getDrawable(i, theme);
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            setBackground(drawable);
        }
        int tabPaddingStart = cOUITabLayout.getTabPaddingStart();
        int tabPaddingTop = cOUITabLayout.getTabPaddingTop();
        int tabPaddingEnd = cOUITabLayout.getTabPaddingEnd();
        int tabPaddingBottom = cOUITabLayout.getTabPaddingBottom();
        WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
        setPaddingRelative(tabPaddingStart, tabPaddingTop, tabPaddingEnd, tabPaddingBottom);
        setGravity(17);
        setOrientation(0);
        setClickable(true);
        setDefaultFocusHighlightEnabled(false);
        COUIMaskEffectDrawable cOUIMaskEffectDrawable = new COUIMaskEffectDrawable(getContext(), 1);
        this.mMaskEffectDrawable = cOUIMaskEffectDrawable;
        cOUIMaskEffectDrawable.setMaskRect(rectF, Math.round(getResources().getDisplayMetrics().density * 8.0f), Math.round(getResources().getDisplayMetrics().density * 8.0f));
        COUIMaskEffectDrawable cOUIMaskEffectDrawable2 = this.mMaskEffectDrawable;
        cOUIMaskEffectDrawable2.mEnableSelectedState = false;
        cOUIMaskEffectDrawable2.setMinProgressForTouchEnterAnimation(0.0f);
        Drawable[] drawableArr = new Drawable[2];
        drawableArr[0] = getBackground() == null ? new ColorDrawable(0) : getBackground();
        drawableArr[1] = this.mMaskEffectDrawable;
        COUIStateEffectDrawable cOUIStateEffectDrawable = new COUIStateEffectDrawable(drawableArr);
        this.mStateEffectBackground = cOUIStateEffectDrawable;
        super.setBackground(cOUIStateEffectDrawable);
        setForceDarkAllowed(false);
        this.mNoticeWithNumberDescriptionId = R.plurals.red_dot_with_number_description;
    }

    public COUIHintRedDot getHintRedDot() {
        return this.mHintRedDot;
    }

    public boolean getSelectedByClick() {
        return this.mSelectedByClick;
    }

    public COUITab getTab() {
        return this.mTab;
    }

    public TextView getTextView() {
        return this.mTextFrame;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(ActionBar.Tab.class.getName());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) throws Resources.NotFoundException, NumberFormatException {
        TextView textView;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(ActionBar.Tab.class.getName());
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatWrap = AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo);
        accessibilityNodeInfoCompatWrap.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(0, 1, this.mTab.getPosition(), 1, false, isSelected()));
        if (isSelected()) {
            accessibilityNodeInfoCompatWrap.setClickable(false);
            accessibilityNodeInfoCompatWrap.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
        }
        CharSequence contentDescription = this.mTab.getContentDescription();
        if (this.mCustomView == null && ((contentDescription == null || contentDescription == "") && (textView = this.mTextFrame) != null)) {
            contentDescription = textView.getText();
        }
        if (this.mHintRedDot.getPointMode() == 1 || this.mHintRedDot.getPointMode() == 4) {
            contentDescription = ((Object) contentDescription) + "," + getResources().getString(R.string.red_dot_description);
        }
        if (this.mHintRedDot.getPointMode() == 2 || this.mHintRedDot.getPointMode() == 5) {
            String quantityString = "," + getResources().getString(R.string.red_dot_description);
            String pointText = this.mHintRedDot.getPointText();
            Integer numValueOf = null;
            if (pointText != null && !pointText.trim().isEmpty()) {
                try {
                    numValueOf = Integer.valueOf(pointText.trim());
                } catch (Exception unused) {
                }
            }
            if (numValueOf != null) {
                quantityString = getResources().getQuantityString(this.mNoticeWithNumberDescriptionId, numValueOf.intValue(), numValueOf);
            }
            contentDescription = ((Object) contentDescription) + "," + quantityString;
        }
        accessibilityNodeInfo.setContentDescription(contentDescription);
        accessibilityNodeInfoCompatWrap.setRoleDescription(getResources().getString(R.string.item_view_role_description));
        if (isSelected()) {
            return;
        }
        accessibilityNodeInfo.setStateDescription(getContext().getResources().getString(R.string.coui_accessibility_unselected));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mTabRect.set(0.0f, 0.0f, i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            if (motionEvent.getAction() == 0) {
                COUITabLayout cOUITabLayout = this.mCOUITabLayout;
                if (cOUITabLayout.mEnableVibrator) {
                    COUITab cOUITab = cOUITabLayout.mSelectedTab;
                    if (cOUITab != null && cOUITab.mView != this) {
                        performHapticFeedback(302);
                    }
                    this.mStateEffectBackground.setTouched(true);
                }
            }
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.mStateEffectBackground.setTouched(false);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean performClick() {
        boolean zPerformClick = super.performClick();
        if (this.mTab == null) {
            return zPerformClick;
        }
        if (!zPerformClick) {
            playSoundEffect(0);
        }
        this.mCOUITabLayout.mNeedAdjust = false;
        this.mSelectedByClick = true;
        COUITab cOUITab = this.mTab;
        COUITabLayout cOUITabLayout = cOUITab.mParent;
        if (cOUITabLayout == null) {
            Path$$ExternalSyntheticBUOutline0.m("Tab not attached to a COUITabLayout");
            return false;
        }
        cOUITabLayout.selectTab(cOUITab, true);
        this.mSelectedByClick = false;
        return true;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        COUIStateEffectDrawable cOUIStateEffectDrawable = this.mStateEffectBackground;
        if (cOUIStateEffectDrawable == null) {
            super.setBackground(drawable);
        } else if (drawable == null) {
            cOUIStateEffectDrawable.setViewBackground(new ColorDrawable(0));
        } else {
            cOUIStateEffectDrawable.setViewBackground(drawable);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        TextView textView = this.mTextFrame;
        if (textView != null) {
            textView.setEnabled(z);
        }
        ImageView imageView = this.mIconView;
        if (imageView != null) {
            imageView.setEnabled(z);
        }
        View view = this.mCustomView;
        if (view != null) {
            view.setEnabled(z);
        }
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        TextView textView;
        boolean z2 = isSelected() != z;
        super.setSelected(z);
        if (z2 && (textView = this.mTextFrame) != null) {
            COUITabLayout cOUITabLayout = this.mCOUITabLayout;
            if (z) {
                textView.setTypeface(cOUITabLayout.mSelectedTypeface);
            } else {
                textView.setTypeface(cOUITabLayout.mNormalTypeface);
            }
        }
        TextView textView2 = this.mTextFrame;
        if (textView2 != null) {
            textView2.setForceDarkAllowed(!z);
        }
        TextView textView3 = this.mTextFrame;
        if (textView3 != null) {
            textView3.setSelected(z);
        }
        ImageView imageView = this.mIconView;
        if (imageView != null) {
            imageView.setSelected(z);
        }
        View view = this.mCustomView;
        if (view != null) {
            view.setSelected(z);
        }
    }

    public void setTab(COUITab cOUITab) {
        if (cOUITab != this.mTab) {
            this.mTab = cOUITab;
            update();
        }
    }

    public final void update() {
        COUITab cOUITab = this.mTab;
        COUIHintRedDotMemento cOUIHintRedDotMemento = null;
        View customView = cOUITab != null ? cOUITab.getCustomView() : null;
        boolean z = false;
        if (customView != null) {
            ViewParent parent = customView.getParent();
            if (parent != this) {
                if (parent != null) {
                    ((ViewGroup) parent).removeView(customView);
                }
                addView(customView, 0, new ViewGroup.LayoutParams(-2, -2));
            }
            this.mCustomView = customView;
            TextView textView = this.mTextFrame;
            if (textView != null) {
                textView.setVisibility(8);
            }
            ImageView imageView = this.mIconView;
            if (imageView != null) {
                imageView.setVisibility(8);
                this.mIconView.setImageDrawable(null);
            }
            TextView textView2 = (TextView) customView.findViewById(android.R.id.text1);
            this.mCustomTextView = textView2;
            if (textView2 != null) {
                this.mDefaultMaxLines = textView2.getMaxLines();
            }
            this.mCustomIconView = (ImageView) customView.findViewById(android.R.id.icon);
        } else {
            View view = this.mCustomView;
            if (view != null) {
                removeView(view);
                this.mCustomView = null;
            }
            this.mCustomTextView = null;
            this.mCustomIconView = null;
        }
        if (this.mCustomView == null) {
            if (this.mIconView == null) {
                ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(R.layout.coui_tab_layout_icon, (ViewGroup) this, false);
                addView(imageView2, 0);
                this.mIconView = imageView2;
            }
            if (this.mTextFrame == null) {
                TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(R.layout.coui_tab_layout_text, (ViewGroup) this, false);
                this.mTextFrame = textView3;
                addView(textView3);
                TextView textView4 = this.mTextFrame;
                COUITabLayout cOUITabLayout = this.mCOUITabLayout;
                int i = cOUITabLayout.mTabPaddingStart;
                int i2 = cOUITabLayout.mTabPaddingTop;
                int i3 = cOUITabLayout.mTabPaddingEnd;
                int i4 = cOUITabLayout.mTabPaddingBottom;
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                textView4.setPaddingRelative(i, i2, i3, i4);
                this.mDefaultMaxLines = this.mTextFrame.getMaxLines();
                TextView textView5 = this.mTextFrame;
                boolean z2 = cOUITab != null && cOUITab.isSelected();
                if (textView5 != null) {
                    if (COUIVersionUtil.getOSVersionCode() < 12) {
                        textView5.getPaint().setFakeBoldText(z2);
                    } else {
                        textView5.setTypeface(z2 ? Typeface.create("sans-serif-medium", 0) : Typeface.DEFAULT);
                    }
                }
            }
            COUIHintRedDot cOUIHintRedDot = this.mHintRedDot;
            if (cOUIHintRedDot != null) {
                cOUIHintRedDotMemento = new COUIHintRedDotMemento();
                cOUIHintRedDotMemento.setPointMode(cOUIHintRedDot.getPointMode());
                cOUIHintRedDotMemento.setPointNumber(cOUIHintRedDot.getPointNumber());
                cOUIHintRedDotMemento.setPointText(cOUIHintRedDot.getPointText());
                removeView(this.mHintRedDot);
            }
            this.mHintRedDot = new COUIHintRedDot(getContext());
            this.mHintRedDot.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            addView(this.mHintRedDot);
            if (cOUIHintRedDotMemento != null) {
                COUIHintRedDot cOUIHintRedDot2 = this.mHintRedDot;
                cOUIHintRedDot2.setPointMode(cOUIHintRedDotMemento.mPointMode);
                cOUIHintRedDot2.setPointNumber(cOUIHintRedDotMemento.mPointNumber);
                cOUIHintRedDot2.setPointText(cOUIHintRedDotMemento.mPointText);
            }
            this.mTextFrame.setTextSize(0, this.mCOUITabLayout.getTabTextSize());
            if (cOUITab == null || !cOUITab.isSelected()) {
                this.mTextFrame.setTypeface(this.mCOUITabLayout.mNormalTypeface);
            } else {
                this.mTextFrame.setTypeface(this.mCOUITabLayout.mSelectedTypeface);
            }
            this.mTextFrame.setIncludeFontPadding(false);
            ColorStateList colorStateList = this.mCOUITabLayout.mTabTextColors;
            if (colorStateList != null) {
                this.mTextFrame.setTextColor(colorStateList);
            }
            updateTextAndIcon(this.mTextFrame, this.mIconView);
        } else {
            if (this.mTextFrame == null) {
                this.mTextFrame = (TextView) LayoutInflater.from(getContext()).inflate(R.layout.coui_tab_layout_text, (ViewGroup) this, false);
            }
            TextView textView6 = this.mCustomTextView;
            if (textView6 != null || this.mCustomIconView != null) {
                updateTextAndIcon(textView6, this.mCustomIconView);
            }
        }
        if (cOUITab != null && cOUITab.isSelected()) {
            z = true;
        }
        setSelected(z);
    }

    public final void updateTextAndIcon(TextView textView, ImageView imageView) {
        COUITab cOUITab = this.mTab;
        Drawable icon = cOUITab != null ? cOUITab.getIcon() : null;
        COUITab cOUITab2 = this.mTab;
        CharSequence text = cOUITab2 != null ? cOUITab2.getText() : null;
        COUITab cOUITab3 = this.mTab;
        CharSequence contentDescription = cOUITab3 != null ? cOUITab3.getContentDescription() : null;
        int iRound = 0;
        if (imageView != null) {
            if (icon != null) {
                imageView.setImageDrawable(icon);
                imageView.setVisibility(0);
                setVisibility(0);
            } else {
                imageView.setVisibility(8);
                imageView.setImageDrawable(null);
            }
            imageView.setContentDescription(contentDescription);
        }
        boolean zIsEmpty = TextUtils.isEmpty(text);
        if (textView != null) {
            if (zIsEmpty) {
                textView.setVisibility(8);
                textView.setText((CharSequence) null);
            } else {
                CharSequence text2 = textView.getText();
                textView.setText(text);
                textView.setVisibility(0);
                COUITabLayout cOUITabLayout = this.mCOUITabLayout;
                if (cOUITabLayout.mTabAlreadyMeasure) {
                    COUISlidingTabStrip cOUISlidingTabStrip = cOUITabLayout.mTabStrip;
                    if (cOUISlidingTabStrip != null) {
                        cOUITabLayout.mTabAlreadyMeasure = false;
                        cOUISlidingTabStrip.requestLayout();
                    }
                } else if (!text.equals(text2)) {
                    COUISlidingTabStrip cOUISlidingTabStrip2 = this.mCOUITabLayout.mTabStrip;
                    COUITabView$$ExternalSyntheticLambda0 cOUITabView$$ExternalSyntheticLambda0 = new COUITabView$$ExternalSyntheticLambda0();
                    cOUITabView$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    cOUISlidingTabStrip2.post(cOUITabView$$ExternalSyntheticLambda0);
                }
                textView.setMaxLines(this.mDefaultMaxLines);
                setVisibility(0);
            }
            textView.setContentDescription(contentDescription);
        }
        if (imageView != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
            if (!zIsEmpty && imageView.getVisibility() == 0) {
                iRound = Math.round(getResources().getDisplayMetrics().density * 8.0f);
            }
            if (iRound != marginLayoutParams.bottomMargin) {
                marginLayoutParams.bottomMargin = iRound;
                imageView.requestLayout();
            }
        }
        setTooltipText(zIsEmpty ? contentDescription : null);
    }
}
