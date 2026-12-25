package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import com.android.settingslib.widget.theme.R$styleable;
import com.android.systemui.R;
import com.google.android.material.button.MaterialButton;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CollapsableTextView extends ConstraintLayout {
    public static final Companion Companion = new Companion();
    private static final String LINK_BEGIN_MARKER = "LINK_BEGIN";
    private static final String LINK_END_MARKER = "LINK_END";
    private final LinearLayout collapseButton;
    private final ImageView collapseButtonIcon;
    private final CollapseButtonResources collapseButtonResources;
    private final TextView collapseButtonText;
    private View.OnClickListener hyperlinkListener;
    public boolean isCollapsable;
    public boolean isCollapsed;
    public boolean isLearnMoreEnabled;
    private View.OnClickListener learnMoreListener;
    private LearnMoreSpan learnMoreSpan;
    private CharSequence learnMoreText;
    private final LinkableTextView learnMoreTextView;
    public int minLines;
    private final TextView titleTextView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CollapseButtonResources {
        private final Drawable collapseIcon;
        private final String collapseText;
        private final Drawable expandIcon;
        private final String expandText;

        public CollapseButtonResources(Drawable drawable, Drawable drawable2, String str, String str2) {
            this.collapseIcon = drawable;
            this.expandIcon = drawable2;
            this.collapseText = str;
            this.expandText = str2;
        }

        public final Drawable component1() {
            return this.collapseIcon;
        }

        public final Drawable component2() {
            return this.expandIcon;
        }

        public final String component3() {
            return this.collapseText;
        }

        public final String component4() {
            return this.expandText;
        }

        public final CollapseButtonResources copy(Drawable drawable, Drawable drawable2, String str, String str2) {
            return new CollapseButtonResources(drawable, drawable2, str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CollapseButtonResources)) {
                return false;
            }
            CollapseButtonResources collapseButtonResources = (CollapseButtonResources) obj;
            return Intrinsics.areEqual(this.collapseIcon, collapseButtonResources.collapseIcon) && Intrinsics.areEqual(this.expandIcon, collapseButtonResources.expandIcon) && Intrinsics.areEqual(this.collapseText, collapseButtonResources.collapseText) && Intrinsics.areEqual(this.expandText, collapseButtonResources.expandText);
        }

        public final Drawable getCollapseIcon() {
            return this.collapseIcon;
        }

        public final String getCollapseText() {
            return this.collapseText;
        }

        public final Drawable getExpandIcon() {
            return this.expandIcon;
        }

        public final String getExpandText() {
            return this.expandText;
        }

        public final int hashCode() {
            return this.expandText.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.expandIcon.hashCode() + (this.collapseIcon.hashCode() * 31)) * 31, 31, this.collapseText);
        }

        public String toString() {
            Drawable drawable = this.collapseIcon;
            Drawable drawable2 = this.expandIcon;
            String str = this.collapseText;
            String str2 = this.expandText;
            StringBuilder sb = new StringBuilder("CollapseButtonResources(collapseIcon=");
            sb.append(drawable);
            sb.append(", expandIcon=");
            sb.append(drawable2);
            sb.append(", collapseText=");
            return FontRequest$$ExternalSyntheticOutline0.m(sb, str, ", expandText=", str2, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public CollapsableTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isCollapsable = true;
        this.minLines = 2;
        LayoutInflater.from(context).inflate(R.layout.settingslib_expressive_collapsable_textview, this);
        TextView textView = (TextView) findViewById(android.R.id.title);
        this.titleTextView = textView;
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.collapse_button);
        this.collapseButton = linearLayout;
        this.collapseButtonIcon = (ImageView) linearLayout.findViewById(android.R.id.icon1);
        this.collapseButtonText = (TextView) linearLayout.findViewById(android.R.id.text1);
        LinkableTextView linkableTextView = (LinkableTextView) findViewById(R.id.settingslib_expressive_learn_more);
        this.learnMoreTextView = linkableTextView;
        Drawable drawable = context.getDrawable(R.drawable.settingslib_expressive_icon_collapse);
        drawable.getClass();
        Drawable drawable2 = context.getDrawable(R.drawable.settingslib_expressive_icon_expand);
        drawable2.getClass();
        this.collapseButtonResources = new CollapseButtonResources(drawable, drawable2, context.getString(R.string.settingslib_expressive_text_collapse), context.getString(R.string.settingslib_expressive_text_expand));
        CollapsableTextView$$ExternalSyntheticLambda0 collapsableTextView$$ExternalSyntheticLambda0 = new CollapsableTextView$$ExternalSyntheticLambda0();
        collapsableTextView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        linearLayout.setOnClickListener(collapsableTextView$$ExternalSyntheticLambda0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CollapsableTextView, i, 0);
        int i2 = typedArrayObtainStyledAttributes.getInt(0, 8388611);
        if (i2 == 1 || i2 == 16 || i2 == 17) {
            centerHorizontally(textView);
            centerHorizontally(linearLayout);
            centerHorizontally(linkableTextView);
        }
        this.isCollapsable = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.minLines = typedArrayObtainStyledAttributes.getInt(1, 2);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void centerHorizontally(View view) {
        if (view instanceof MaterialButton) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) ((MaterialButton) view).getLayoutParams();
            layoutParams.startToStart = 0;
            layoutParams.endToEnd = 0;
        } else if (view instanceof TextView) {
            TextView textView = (TextView) view;
            textView.setGravity(17);
            textView.setTextAlignment(4);
        } else {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) view.getLayoutParams();
            layoutParams2.startToStart = 0;
            layoutParams2.endToEnd = 0;
        }
    }

    public final void formatLearnMoreText() {
        if (this.learnMoreListener == null || TextUtils.isEmpty(this.learnMoreText)) {
            this.learnMoreTextView.setVisibility(8);
            this.isLearnMoreEnabled = false;
            return;
        }
        SpannableString spannableString = new SpannableString(this.learnMoreText);
        LearnMoreSpan learnMoreSpan = this.learnMoreSpan;
        if (learnMoreSpan != null) {
            spannableString.removeSpan(learnMoreSpan);
        }
        View.OnClickListener onClickListener = this.learnMoreListener;
        onClickListener.getClass();
        LearnMoreSpan learnMoreSpan2 = new LearnMoreSpan("", onClickListener);
        this.learnMoreSpan = learnMoreSpan2;
        CharSequence charSequence = this.learnMoreText;
        charSequence.getClass();
        spannableString.setSpan(learnMoreSpan2, 0, charSequence.length(), 0);
        this.learnMoreTextView.setText(spannableString);
        this.learnMoreTextView.setVisibility(0);
        this.isLearnMoreEnabled = true;
    }

    public final LinkableTextView getLearnMoreTextView() {
        return this.learnMoreTextView;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        super.onMeasure(i, i2);
        updateView();
    }

    public final void setCollapsable(boolean z) {
        this.isCollapsable = z;
        if (z) {
            this.isCollapsed = true;
        }
        updateView();
    }

    public final void setHyperlinkListener(View.OnClickListener onClickListener) {
        if (Intrinsics.areEqual(this.hyperlinkListener, onClickListener)) {
            return;
        }
        this.hyperlinkListener = onClickListener;
        String string = this.titleTextView.getText().toString();
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, LINK_BEGIN_MARKER, 0, false, 6);
        String strReplace = StringsKt__StringsJVMKt.replace(string, LINK_BEGIN_MARKER, "", false);
        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) strReplace, LINK_END_MARKER, 0, false, 6);
        String strReplace2 = StringsKt__StringsJVMKt.replace(strReplace, LINK_END_MARKER, "", false);
        this.titleTextView.setText(strReplace2);
        if (iIndexOf$default == -1 || iIndexOf$default2 == -1 || iIndexOf$default >= iIndexOf$default2) {
            return;
        }
        this.titleTextView.setText(strReplace2, TextView.BufferType.SPANNABLE);
        this.titleTextView.setMovementMethod(LinkMovementMethod.getInstance());
        ((Spannable) this.titleTextView.getText()).setSpan(new ClickableSpan() { // from class: com.android.settingslib.widget.CollapsableTextView$linkifyTitle$spannableLink$1
            @Override // android.text.style.ClickableSpan
            public final void onClick(View view) {
                View.OnClickListener onClickListener2 = this.this$0.hyperlinkListener;
                if (onClickListener2 != null) {
                    onClickListener2.onClick(view);
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(true);
            }
        }, iIndexOf$default, iIndexOf$default2, 33);
    }

    public final void setLearnMoreAction(View.OnClickListener onClickListener) {
        if (Intrinsics.areEqual(this.learnMoreListener, onClickListener)) {
            return;
        }
        this.learnMoreListener = onClickListener;
        formatLearnMoreText();
    }

    public final void setLearnMoreEnabled(boolean z) {
        this.isLearnMoreEnabled = z;
    }

    public final void setLearnMoreText(CharSequence charSequence) {
        if (TextUtils.equals(this.learnMoreText, charSequence)) {
            return;
        }
        this.learnMoreText = charSequence;
        formatLearnMoreText();
    }

    public final void setMinLines(int i) {
        this.minLines = RangesKt___RangesKt.coerceIn(i, 1, 50);
        updateView();
    }

    public final void setText(String str) {
        this.titleTextView.setText(str);
    }

    public final void updateView() {
        boolean z = this.isCollapsed;
        ImageView imageView = this.collapseButtonIcon;
        if (z) {
            if (imageView != null) {
                imageView.setImageDrawable(this.collapseButtonResources.getExpandIcon());
            }
            TextView textView = this.collapseButtonText;
            if (textView != null) {
                textView.setText(this.collapseButtonResources.getExpandText());
            }
            this.titleTextView.setMaxLines(this.minLines);
            this.titleTextView.setEllipsize(null);
            this.titleTextView.setScrollBarSize(0);
        } else {
            if (imageView != null) {
                imageView.setImageDrawable(this.collapseButtonResources.getCollapseIcon());
            }
            TextView textView2 = this.collapseButtonText;
            if (textView2 != null) {
                textView2.setText(this.collapseButtonResources.getCollapseText());
            }
            this.titleTextView.setMaxLines(Integer.MAX_VALUE);
            this.titleTextView.setEllipsize(null);
        }
        this.collapseButton.setVisibility((!this.isCollapsable || this.titleTextView.getLineCount() <= this.minLines) ? 8 : 0);
        this.learnMoreTextView.setVisibility((!this.isLearnMoreEnabled || this.isCollapsed) ? 8 : 0);
    }

    public CollapsableTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ CollapsableTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public CollapsableTextView(Context context) {
        this(context, null, 0, 6, null);
    }
}
