package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.coui.appcompat.rippleutil.COUIPressMaskDrawable;
import com.coui.appcompat.rippleutil.COUIPressRippleDrawable;
import com.coui.appcompat.state.COUIMaskRippleDrawable;
import com.coui.appcompat.statelistutil.COUIStateListUtil;
import com.coui.appcompat.textviewcompatutil.COUITextViewCompatUtil;
import com.support.preference.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIPreferenceCategory extends PreferenceCategory {
    public final Context mContext;
    public int mHorizontalMarginType;
    public int mIconInRight;
    public int mIconWithTitle;
    public View.OnClickListener mItemviewClickListener;
    public final int mLayoutTitleMarginEndLarge;
    public final int mLayoutTitleMarginStartLarge;
    public final int mLayoutTitleMarginStartSmall;
    public final ArrayMap mMarginEndMap;
    public int mMarginTopType;
    public COUIMaskRippleDrawable mMaskRippleDrawable;
    public String mRightIconContentDescription;
    public String mTextInReddot;
    public String mTextInRight;
    public View.OnClickListener mTitleIconClickListener;
    public String mTitleIconContentDescription;
    public boolean mTitleOnly;
    public TextView mTitleTextView;
    public int mTitleType;
    public View mWidgetLayout;
    public View.OnClickListener mWidgetLayoutClickListener;
    public int mWidgetLayoutRes;

    public COUIPreferenceCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mHorizontalMarginType = 1;
        this.mTitleType = 0;
        this.mMarginTopType = 0;
        this.mTitleTextView = null;
        this.mTitleOnly = false;
        this.mContext = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreferenceCategory, 0, 0);
        this.mTextInRight = typedArrayObtainStyledAttributes.getString(8);
        this.mIconInRight = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        this.mIconWithTitle = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.mTextInReddot = typedArrayObtainStyledAttributes.getString(7);
        this.mHorizontalMarginType = typedArrayObtainStyledAttributes.getInteger(9, this.mHorizontalMarginType);
        this.mTitleType = typedArrayObtainStyledAttributes.getInteger(10, this.mTitleType);
        this.mMarginTopType = typedArrayObtainStyledAttributes.getInteger(11, this.mMarginTopType);
        this.mTitleIconContentDescription = typedArrayObtainStyledAttributes.getString(4);
        this.mRightIconContentDescription = typedArrayObtainStyledAttributes.getString(2);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, androidx.preference.R$styleable.Preference, 0, 0);
        this.mWidgetLayoutRes = typedArrayObtainStyledAttributes2.getResourceId(35, typedArrayObtainStyledAttributes2.getResourceId(9, 0));
        typedArrayObtainStyledAttributes2.recycle();
        this.mLayoutTitleMarginStartLarge = context.getResources().getDimensionPixelSize(R.dimen.support_preference_category_layout_title_margin_start_large);
        this.mLayoutTitleMarginStartSmall = context.getResources().getDimensionPixelSize(R.dimen.support_preference_category_layout_title_margin_start_small);
        this.mLayoutTitleMarginEndLarge = context.getResources().getDimensionPixelSize(R.dimen.support_preference_category_layout_title_margin_end_large);
        ArrayMap arrayMap = new ArrayMap();
        this.mMarginEndMap = arrayMap;
        arrayMap.put(Integer.valueOf(R.layout.coui_preference_category_widget_layout_checkbox), 0);
        arrayMap.put(Integer.valueOf(R.layout.coui_preference_category_widget_layout_loading), 0);
        arrayMap.put(Integer.valueOf(R.layout.coui_preference_category_widget_layout_singleicon), Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.coui_preference_category_Loading_marginend)));
        arrayMap.put(Integer.valueOf(R.layout.coui_preference_category_widget_layout_textbutton), Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.coui_preference_category_textbutton_marginend)));
        arrayMap.put(Integer.valueOf(R.layout.coui_preference_category_widget_layout_textwithicon), 0);
        ensureMaskRippleDrawable();
    }

    public final void ensureMaskRippleDrawable() {
        if (this.mMaskRippleDrawable == null) {
            COUIMaskRippleDrawable cOUIMaskRippleDrawable = new COUIMaskRippleDrawable(getContext());
            this.mMaskRippleDrawable = cOUIMaskRippleDrawable;
            cOUIMaskRippleDrawable.setCircleRippleMask(getContext().getResources().getDimensionPixelSize(R.dimen.coui_preference_widget_layout_single_icon_radius));
        }
    }

    public View getWidgetLayout() {
        return this.mWidgetLayout;
    }

    @Override // androidx.preference.PreferenceCategory, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        ImageView imageView;
        boolean z;
        TextView textView;
        int i;
        int i2;
        super.onBindViewHolder(preferenceViewHolder);
        this.mTitleOnly = true;
        View viewFindViewById = preferenceViewHolder.findViewById(android.R.id.title);
        if (viewFindViewById instanceof TextView) {
            this.mTitleTextView = (TextView) viewFindViewById;
        }
        View viewFindViewById2 = preferenceViewHolder.findViewById(R.id.icon_with_title);
        TextView textView2 = null;
        if (viewFindViewById2 instanceof ImageView) {
            imageView = (ImageView) viewFindViewById2;
            View.OnClickListener onClickListener = this.mTitleIconClickListener;
            if (onClickListener != null) {
                imageView.setOnClickListener(onClickListener);
                ensureMaskRippleDrawable();
                imageView.setBackground(this.mMaskRippleDrawable);
            }
            if (!TextUtils.isEmpty(this.mTitleIconContentDescription)) {
                imageView.setContentDescription(this.mTitleIconContentDescription);
            }
        } else {
            imageView = null;
        }
        View viewFindViewById3 = preferenceViewHolder.findViewById(R.id.reddot_with_title);
        COUIHintRedDot cOUIHintRedDot = viewFindViewById3 instanceof COUIHintRedDot ? (COUIHintRedDot) viewFindViewById3 : null;
        if (imageView == null) {
            z = false;
        } else {
            int i3 = this.mIconWithTitle;
            if (i3 != 0) {
                imageView.setImageResource(i3);
                imageView.setVisibility(0);
                this.mTitleOnly = false;
                if (viewFindViewById.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams();
                    if (this.mTitleType == 2) {
                        marginLayoutParams.setMarginEnd(getContext().getResources().getDimensionPixelSize(R.dimen.coui_category_title_margin_end_with_icon_large));
                    } else {
                        marginLayoutParams.setMarginEnd(getContext().getResources().getDimensionPixelSize(R.dimen.coui_category_title_margin_end_with_icon_small));
                    }
                    viewFindViewById.setLayoutParams(marginLayoutParams);
                }
                z = true;
            } else {
                imageView.setVisibility(8);
                z = false;
            }
        }
        if (cOUIHintRedDot != null) {
            if (TextUtils.isEmpty(this.mTextInReddot) || z) {
                cOUIHintRedDot.setVisibility(8);
            } else {
                cOUIHintRedDot.setPointMode(2);
                cOUIHintRedDot.setPointText(this.mTextInReddot);
                cOUIHintRedDot.setVisibility(0);
                this.mTitleOnly = false;
                if ((viewFindViewById.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) && (viewFindViewById.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams();
                    marginLayoutParams2.setMarginEnd(getContext().getResources().getDimensionPixelSize(R.dimen.coui_category_title_pading_end_with_reddot_default));
                    viewFindViewById.setLayoutParams(marginLayoutParams2);
                }
            }
        }
        TextView textView3 = this.mTitleTextView;
        if (textView3 != null && textView3.getVisibility() == 0) {
            int i4 = this.mTitleType;
            TextView textView4 = this.mTitleTextView;
            if (i4 == 0) {
                textView4.setTextSize(2, 12.0f);
                this.mTitleTextView.setMinHeight(getContext().getResources().getDimensionPixelSize(R.dimen.coui_preference_category_text_height));
                TextView textView5 = this.mTitleTextView;
                if (z) {
                    textView5.setTextColor(COUIContextUtil.getAttrColor(getContext(), R.attr.couiColorPrimaryNeutral));
                } else {
                    textView5.setTextColor(COUIContextUtil.getAttrColor(getContext(), R.attr.couiColorSecondNeutral));
                }
            } else if (i4 == 2) {
                textView4.setTextSize(2, 16.0f);
                this.mTitleTextView.setMinHeight(getContext().getResources().getDimensionPixelSize(R.dimen.coui_preference_category_text_height_large));
                this.mTitleTextView.setTextColor(COUIContextUtil.getAttrColor(getContext(), R.attr.couiColorPrimaryNeutral));
            } else {
                textView4.setTextSize(2, 14.0f);
                this.mTitleTextView.setMinHeight(getContext().getResources().getDimensionPixelSize(R.dimen.coui_preference_category_text_height_medium));
                this.mTitleTextView.setTextColor(COUIContextUtil.getAttrColor(getContext(), R.attr.couiColorPrimaryNeutral));
            }
            if (this.mTitleTextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.mTitleTextView.getLayoutParams();
                if (this.mHorizontalMarginType == 0) {
                    int marginStart = marginLayoutParams3.getMarginStart();
                    int i5 = this.mLayoutTitleMarginStartSmall;
                    if (marginStart != i5) {
                        marginLayoutParams3.setMarginStart(i5);
                    }
                } else {
                    this.mTitleTextView.setLayoutParams(marginLayoutParams3);
                    int marginStart2 = marginLayoutParams3.getMarginStart();
                    int i6 = this.mLayoutTitleMarginStartLarge;
                    if (marginStart2 != i6) {
                        marginLayoutParams3.setMarginStart(i6);
                    }
                }
                this.mTitleTextView.setLayoutParams(marginLayoutParams3);
                View view = preferenceViewHolder.itemView;
                view.setPadding(view.getPaddingStart(), 0, preferenceViewHolder.itemView.getPaddingEnd(), 0);
                int i7 = this.mTitleType;
                if (i7 == 0) {
                    marginLayoutParams3.topMargin = getContext().getResources().getDimensionPixelSize(R.dimen.support_preference_category_layout_title_margin_end_new);
                    marginLayoutParams3.bottomMargin = getContext().getResources().getDimensionPixelSize(R.dimen.support_preference_category_layout_title_margin_end_new);
                } else if (i7 == 2) {
                    marginLayoutParams3.topMargin = getContext().getResources().getDimensionPixelSize(R.dimen.coui_common_category_text_padding_top_Large_style);
                    marginLayoutParams3.bottomMargin = getContext().getResources().getDimensionPixelSize(R.dimen.coui_common_category_text_padding_bottom_large_style);
                } else {
                    marginLayoutParams3.topMargin = getContext().getResources().getDimensionPixelSize(R.dimen.coui_common_category_text_padding_top_medium_style);
                    marginLayoutParams3.bottomMargin = getContext().getResources().getDimensionPixelSize(R.dimen.coui_common_category_text_padding_bottom_medium_style);
                }
                this.mTitleTextView.setLayoutParams(marginLayoutParams3);
            }
        }
        if (preferenceViewHolder.itemView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) preferenceViewHolder.itemView.getLayoutParams();
            int i8 = this.mMarginTopType;
            if (i8 == 0) {
                marginLayoutParams4.topMargin = getContext().getResources().getDimensionPixelSize(R.dimen.coui_preference_category_margintop_large);
            } else if (i8 == 1) {
                marginLayoutParams4.topMargin = getContext().getResources().getDimensionPixelSize(R.dimen.coui_preference_category_margintop_small);
            } else if (i8 == 2) {
                marginLayoutParams4.topMargin = getContext().getResources().getDimensionPixelSize(R.dimen.coui_preference_category_margintop_zero);
            }
        }
        View viewFindViewById4 = preferenceViewHolder.findViewById(android.R.id.widget_frame);
        if (this.mWidgetLayoutRes != 0) {
            if (!(viewFindViewById4 instanceof LinearLayout)) {
                return;
            }
            LinearLayout linearLayout = (LinearLayout) viewFindViewById4;
            if (linearLayout.getChildCount() > 0) {
                linearLayout.removeAllViews();
            }
            View viewInflate = LayoutInflater.from(this.mContext).inflate(this.mWidgetLayoutRes, (ViewGroup) linearLayout, false);
            this.mWidgetLayout = viewInflate;
            if (viewInflate == null) {
                Log.e("COUIPreferenceCategory", "inflate mWidgetLayoutRes failed");
                return;
            }
            this.mTitleOnly = false;
            if (viewInflate.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) this.mWidgetLayout.getLayoutParams();
                if (this.mHorizontalMarginType == 0) {
                    if (marginLayoutParams5.getMarginEnd() != ((Integer) this.mMarginEndMap.get(Integer.valueOf(this.mWidgetLayoutRes))).intValue()) {
                        marginLayoutParams5.setMarginEnd(((Integer) this.mMarginEndMap.get(Integer.valueOf(this.mWidgetLayoutRes))).intValue());
                        this.mWidgetLayout.setLayoutParams(marginLayoutParams5);
                    }
                } else if (marginLayoutParams5.getMarginEnd() != ((Integer) this.mMarginEndMap.get(Integer.valueOf(this.mWidgetLayoutRes))).intValue() + this.mLayoutTitleMarginEndLarge) {
                    marginLayoutParams5.setMarginEnd(((Integer) this.mMarginEndMap.get(Integer.valueOf(this.mWidgetLayoutRes))).intValue() + this.mLayoutTitleMarginEndLarge);
                    this.mWidgetLayout.setLayoutParams(marginLayoutParams5);
                }
            }
            if (!(this.mWidgetLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) this.mWidgetLayout.getLayoutParams();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(marginLayoutParams6.width, marginLayoutParams6.height);
            layoutParams.gravity = 16;
            layoutParams.setMarginStart(marginLayoutParams6.getMarginStart());
            layoutParams.topMargin = marginLayoutParams6.topMargin;
            layoutParams.setMarginEnd(marginLayoutParams6.getMarginEnd());
            layoutParams.bottomMargin = marginLayoutParams6.bottomMargin;
            linearLayout.addView(this.mWidgetLayout, layoutParams);
            linearLayout.setVisibility(0);
            if (this.mWidgetLayoutClickListener != null) {
                if (this.mWidgetLayoutRes == R.layout.coui_preference_category_widget_layout_singleicon) {
                    ensureMaskRippleDrawable();
                    linearLayout.getChildAt(0).setBackground(this.mMaskRippleDrawable);
                } else {
                    COUITextViewCompatUtil.setPressRippleDrawable(this.mWidgetLayout);
                }
                this.mWidgetLayout.setOnClickListener(this.mWidgetLayoutClickListener);
            } else {
                View.OnClickListener onClickListener2 = this.mItemviewClickListener;
                if (onClickListener2 != null) {
                    preferenceViewHolder.itemView.setOnClickListener(onClickListener2);
                    View view2 = preferenceViewHolder.itemView;
                    if (view2 != null) {
                        int attrColor = COUIContextUtil.getAttrColor(view2.getContext(), R.attr.couiColorPressBackground);
                        int i9 = COUIPressRippleDrawable.TRANSPARENT;
                        view2.setBackground(new COUIPressRippleDrawable(COUIStateListUtil.createColorStateList(attrColor, i9), new ColorDrawable(i9), new COUIPressMaskDrawable()));
                    }
                }
            }
            int i10 = this.mWidgetLayoutRes;
            if (i10 == R.layout.coui_preference_category_widget_layout_textwithicon) {
                textView2 = (TextView) linearLayout.findViewById(R.id.text_in_composition);
                if (textView2 != null && !TextUtils.isEmpty(this.mTextInRight)) {
                    textView2.setText(this.mTextInRight);
                    textView2.setVisibility(0);
                }
                if (this.mWidgetLayoutClickListener == null || (this instanceof COUILoadingPreferenceCategory)) {
                    textView2.setTextColor(COUIContextUtil.getAttrColor(R.attr.couiColorSecondNeutral, 0, getContext()));
                } else {
                    textView2.setTextColor(COUIContextUtil.getAttrColor(R.attr.couiColorPrimaryNeutral, 0, getContext()));
                }
                ImageView imageView2 = (ImageView) linearLayout.findViewById(R.id.icon_in_composition);
                if (imageView2 != null && (i2 = this.mIconInRight) != 0) {
                    imageView2.setImageResource(i2);
                    imageView2.setVisibility(0);
                }
            } else if (i10 == R.layout.coui_preference_category_widget_layout_textbutton) {
                textView2 = (TextView) linearLayout.findViewById(R.id.text_button);
                if (textView2 != null && !TextUtils.isEmpty(this.mTextInRight)) {
                    textView2.setText(this.mTextInRight);
                    textView2.setVisibility(0);
                    COUITextViewCompatUtil.setPressRippleDrawable(textView2);
                }
            } else if (i10 == R.layout.coui_preference_category_widget_layout_singleicon) {
                ImageView imageView3 = (ImageView) linearLayout.findViewById(R.id.singleIcon);
                if (imageView3 != null && (i = this.mIconInRight) != 0) {
                    imageView3.setImageResource(i);
                    imageView3.setVisibility(0);
                    if (!TextUtils.isEmpty(this.mRightIconContentDescription)) {
                        imageView3.setContentDescription(this.mRightIconContentDescription);
                    }
                }
            } else if (i10 == R.layout.coui_preference_category_widget_layout_loading) {
                textView2 = (TextView) this.mWidgetLayout.findViewById(R.id.text_in_loading);
            }
            if (textView2 != null) {
                if (this.mTitleType == 0) {
                    textView2.setTextSize(2, 12.0f);
                } else {
                    textView2.setTextSize(2, 14.0f);
                    linearLayout.getChildAt(0).setMinimumHeight(getContext().getResources().getDimensionPixelSize(R.dimen.coui_preference_widget_layout_min_height_when_title_isnot_small));
                }
            }
        } else if (viewFindViewById4 != null) {
            viewFindViewById4.setVisibility(8);
        }
        if (this.mTitleOnly && (textView = this.mTitleTextView) != null && (textView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams7 = (ViewGroup.MarginLayoutParams) this.mTitleTextView.getLayoutParams();
            marginLayoutParams7.setMarginEnd(marginLayoutParams7.getMarginStart());
            this.mTitleTextView.setLayoutParams(marginLayoutParams7);
        }
    }

    public void setHorizontalMarginType(int i) {
        if (this.mHorizontalMarginType != i) {
            this.mHorizontalMarginType = i;
            notifyChanged();
        }
    }

    public void setIconInRight(int i) {
        if (this.mIconInRight != i) {
            this.mIconInRight = i;
            notifyChanged();
        }
    }

    public void setIconWithTitle(int i) {
        this.mIconWithTitle = i;
    }

    public void setItemViewLayoutClickListener(View.OnClickListener onClickListener) {
        this.mItemviewClickListener = onClickListener;
    }

    public void setMarginTopType(int i) {
        if (this.mMarginTopType != i) {
            this.mMarginTopType = i;
            notifyChanged();
        }
    }

    public void setRightIconContentDescription(String str) {
        this.mRightIconContentDescription = str;
        notifyChanged();
    }

    public void setTextInReddot(String str) {
        this.mTextInReddot = str;
    }

    public void setTextInRight(String str) {
        if (TextUtils.equals(str, this.mTextInRight)) {
            return;
        }
        this.mTextInRight = str;
        notifyChanged();
    }

    public void setTitleIconClickListener(View.OnClickListener onClickListener) {
        this.mTitleIconClickListener = onClickListener;
    }

    public void setTitleIconContentDescription(String str) {
        this.mTitleIconContentDescription = str;
        notifyChanged();
    }

    public void setTitleType(int i) {
        if (this.mTitleType != i) {
            this.mTitleType = i;
            notifyChanged();
        }
    }

    public void setWidgetLayoutClickListener(View.OnClickListener onClickListener) {
        this.mWidgetLayoutClickListener = onClickListener;
    }

    public void setWidgetLayoutRes(int i) {
        this.mWidgetLayoutRes = i;
    }
}
