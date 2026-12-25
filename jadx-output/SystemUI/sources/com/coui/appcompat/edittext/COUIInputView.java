package com.coui.appcompat.edittext;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.systemui.R;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.input.COUILockScreenPwdInputLayout$$ExternalSyntheticLambda2;
import com.coui.appcompat.preference.COUIInputPreference;
import com.support.input.R$styleable;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIInputView extends ConstraintLayout {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final View mButtonLayout;
    public Paint mCountPaint;
    public final TextView mCountTextView;
    public boolean mCustomFormat;
    public final ImageButton mDeleteButton;
    public final boolean mEditLineColor;
    public COUIEditText mEditText;
    public final LinearLayout mEdittextContainer;
    public boolean mEnableError;
    public boolean mEnableInputCount;
    public boolean mEnablePassword;
    public final TextView mErrorText;
    public ValueAnimator mHideErrorTextAnimator;
    public CharSequence mHint;
    public int mInputType;
    public int mMaxCount;
    public OnEditTextChangeListener mOnEditTextChangeListener;
    public AnonymousClass5 mOnFocusChangeListener;
    public final CheckBox mPasswordButton;
    public int mPasswordType;
    public final COUIEaseInterpolator mPathInterpolator;
    public ValueAnimator mShowErrorTextAnimator;
    public String mSpaceString;
    public final int mTextMinHeightInInputView;
    public AnonymousClass4 mTextWatcher;
    public CharSequence mTitle;
    public final TextView mTitleTextView;
    public final AnonymousClass1 mUpdateRunnable;
    public String replaceString;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.edittext.COUIInputView$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ COUIInputView this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    COUIInputView cOUIInputView = this.this$0;
                    cOUIInputView.mEditText.setPaddingRelative(0, cOUIInputView.getEdittextPaddingTop(), this.this$0.getEdittextPaddingEnd(), this.this$0.getEdittextPaddingBottom());
                    TextView textView = this.this$0.mTitleTextView;
                    textView.setPaddingRelative(textView.getPaddingStart(), this.this$0.getTitlePaddingTop(), this.this$0.mTitleTextView.getPaddingEnd(), this.this$0.mTitleTextView.getPaddingBottom());
                    int edittextPaddingTop = (this.this$0.getEdittextPaddingTop() - this.this$0.getEdittextPaddingBottom()) / 2;
                    View view = this.this$0.mButtonLayout;
                    if (view != null) {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = edittextPaddingTop;
                            view.setLayoutParams(layoutParams);
                            break;
                        }
                    }
                    break;
                default:
                    this.this$0.mDeleteButton.setVisibility(0);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.edittext.COUIInputView$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnClickListener {
        public /* synthetic */ COUIInputView this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.this$0.mEditText.getTextDeleteListener();
            Editable text = this.this$0.mEditText.getText();
            text.delete(0, text.length());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.edittext.COUIInputView$3, reason: invalid class name */
    public final class AnonymousClass3 {
        public /* synthetic */ COUIInputView this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.edittext.COUIInputView$4, reason: invalid class name */
    public final class AnonymousClass4 implements TextWatcher {
        public /* synthetic */ COUIInputView this$0;

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            COUIInputView cOUIInputView = this.this$0;
            if (cOUIInputView.mEnableInputCount && cOUIInputView.mMaxCount > 0) {
                OnEditTextChangeListener onEditTextChangeListener = cOUIInputView.mOnEditTextChangeListener;
                if (onEditTextChangeListener != null) {
                    ((COUILockScreenPwdInputLayout$$ExternalSyntheticLambda2) onEditTextChangeListener).afterTextChange(editable);
                } else {
                    int length = editable.length();
                    COUIInputView cOUIInputView2 = this.this$0;
                    int i = cOUIInputView2.mMaxCount;
                    TextView textView = cOUIInputView2.mCountTextView;
                    if (length < i) {
                        textView.setText(length + "/" + this.this$0.mMaxCount);
                        COUIInputView cOUIInputView3 = this.this$0;
                        cOUIInputView3.mCountTextView.setTextColor(COUIContextUtil.getAttrColor(cOUIInputView3.getContext(), R.attr.couiColorHintNeutral));
                    } else {
                        textView.setText(this.this$0.mMaxCount + "/" + this.this$0.mMaxCount);
                        COUIInputView cOUIInputView4 = this.this$0;
                        cOUIInputView4.mCountTextView.setTextColor(COUIContextUtil.getAttrColor(cOUIInputView4.getContext(), R.attr.couiColorError));
                        COUIInputView cOUIInputView5 = this.this$0;
                        int i2 = cOUIInputView5.mMaxCount;
                        if (length > i2) {
                            cOUIInputView5.mEditText.setText(editable.subSequence(0, i2));
                        }
                    }
                }
            }
            COUIInputView cOUIInputView6 = this.this$0;
            COUIInputView.access$500(cOUIInputView6, cOUIInputView6.hasFocus());
            this.this$0.updatePadding$1(true);
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            COUIInputView cOUIInputView = this.this$0;
            if ((cOUIInputView instanceof COUIInputPreference.COUICardListItemInputView) && cOUIInputView.mCustomFormat) {
                cOUIInputView.handleCustomStyleText(charSequence);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.edittext.COUIInputView$5, reason: invalid class name */
    public final class AnonymousClass5 implements View.OnFocusChangeListener {
        public /* synthetic */ COUIInputView this$0;

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z) {
            COUIInputView.access$500(this.this$0, z);
            this.this$0.updatePadding$1(true);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.edittext.COUIInputView$7, reason: invalid class name */
    public final class AnonymousClass7 implements CompoundButton.OnCheckedChangeListener {
        public /* synthetic */ COUIInputView this$0;

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            COUIInputView cOUIInputView = this.this$0;
            int i = cOUIInputView.mInputType;
            if (z) {
                if (i == 1 || i == 2) {
                    cOUIInputView.mEditText.setInputType(2);
                    return;
                } else {
                    cOUIInputView.mEditText.setInputType(145);
                    return;
                }
            }
            if (i == 1 || i == 2) {
                cOUIInputView.mEditText.setInputType(18);
            } else {
                cOUIInputView.mEditText.setInputType(129);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.edittext.COUIInputView$8, reason: invalid class name */
    public final class AnonymousClass8 implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ COUIInputView this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.mErrorText.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
                default:
                    this.this$0.mErrorText.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ErrorStateChangeCallback {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnEditTextChangeListener {
    }

    public COUIInputView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.mOnEditTextChangeListener = null;
        this.mPathInterpolator = new COUIEaseInterpolator();
        this.mCountPaint = null;
        this.mEditLineColor = false;
        this.mCustomFormat = true;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateRunnable = anonymousClass1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIInputView, i, 0);
        this.mTitle = typedArrayObtainStyledAttributes.getText(9);
        this.mHint = typedArrayObtainStyledAttributes.getText(4);
        this.mEnablePassword = typedArrayObtainStyledAttributes.getBoolean(3, false);
        this.mPasswordType = typedArrayObtainStyledAttributes.getInt(8, 0);
        this.mEnableError = typedArrayObtainStyledAttributes.getBoolean(1, false);
        this.mMaxCount = typedArrayObtainStyledAttributes.getInt(6, 0);
        this.mEnableInputCount = typedArrayObtainStyledAttributes.getBoolean(2, false);
        this.mInputType = typedArrayObtainStyledAttributes.getInt(7, -1);
        this.mCustomFormat = typedArrayObtainStyledAttributes.getBoolean(5, true);
        this.mEditLineColor = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(getLayoutResId(), (ViewGroup) this, true);
        this.mTitleTextView = (TextView) findViewById(R.id.title);
        this.mCountTextView = (TextView) findViewById(R.id.input_count);
        this.mErrorText = (TextView) findViewById(R.id.text_input_error);
        View viewFindViewById = findViewById(R.id.button_layout);
        this.mButtonLayout = viewFindViewById;
        this.mEdittextContainer = (LinearLayout) findViewById(R.id.edittext_container);
        this.mDeleteButton = (ImageButton) findViewById(R.id.delete_button);
        this.mPasswordButton = (CheckBox) findViewById(R.id.checkbox_password);
        getResources().getDimensionPixelSize(R.dimen.coui_inputview_delete_button_margin_end_with_passwordicon);
        this.mTextMinHeightInInputView = getResources().getDimensionPixelOffset(R.dimen.coui_inputView_edittext_content_minheight);
        nowInit(context, attributeSet);
        if (viewFindViewById != null) {
            COUIInputView$$ExternalSyntheticLambda0 cOUIInputView$$ExternalSyntheticLambda0 = new COUIInputView$$ExternalSyntheticLambda0();
            cOUIInputView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            viewFindViewById.addOnLayoutChangeListener(cOUIInputView$$ExternalSyntheticLambda0);
        }
    }

    public static void access$500(COUIInputView cOUIInputView, boolean z) {
        ImageButton imageButton = cOUIInputView.mDeleteButton;
        if (imageButton != null) {
            int visibility = imageButton.getVisibility();
            COUIEditText cOUIEditText = cOUIInputView.mEditText;
            int i = 1;
            if (!(visibility == 0 ? cOUIEditText.mQuickDelete : cOUIEditText.mQuickDelete && cOUIInputView.getCustomButtonShowNum() < 2) || !z || TextUtils.isEmpty(cOUIInputView.mEditText.getText().toString())) {
                cOUIInputView.mDeleteButton.setVisibility(8);
                return;
            }
            ImageButton imageButton2 = cOUIInputView.mDeleteButton;
            boolean localVisibleRect = imageButton2.getLocalVisibleRect(new Rect());
            int visibility2 = imageButton2.getVisibility();
            boolean zIsShown = imageButton2.isShown();
            if (localVisibleRect && visibility2 == 0 && zIsShown) {
                return;
            }
            cOUIInputView.mDeleteButton.setVisibility(4);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
            anonymousClass1.this$0 = cOUIInputView;
            VarHandle.storeStoreFence();
            cOUIInputView.post(anonymousClass1);
        }
    }

    private int getCountTextWidth() {
        if (!this.mEnableInputCount) {
            return 0;
        }
        if (this.mCountPaint == null) {
            Paint paint = new Paint();
            this.mCountPaint = paint;
            paint.setTextSize(this.mCountTextView.getTextSize());
        }
        return ((int) this.mCountPaint.measureText((String) this.mCountTextView.getText())) + 8;
    }

    private int getCustomButtonShowNum() {
        TextView textView;
        View view = this.mButtonLayout;
        if (!(view instanceof ViewGroup)) {
            return 0;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i = 0;
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt.getVisibility() == 0 && (textView = this.mCountTextView) != null && textView.getId() != childAt.getId()) {
                i++;
            }
        }
        return i;
    }

    public TextView getCountTextView() {
        return this.mCountTextView;
    }

    public COUIEditText getEditText() {
        return this.mEditText;
    }

    public int getEdittextPaddingBottom() {
        return !TextUtils.isEmpty(this.mTitle) ? getResources().getDimensionPixelSize(R.dimen.coui_input_edit_error_text_has_title_padding_bottom) : (int) getResources().getDimension(R.dimen.coui_input_edit_text_no_title_padding_bottom);
    }

    public int getEdittextPaddingEnd() {
        return this.mButtonLayout.getWidth();
    }

    public int getEdittextPaddingTop() {
        return !TextUtils.isEmpty(this.mTitle) ? getResources().getDimensionPixelSize(R.dimen.coui_input_edit_text_has_title_padding_top) : (int) getResources().getDimension(R.dimen.coui_input_edit_text_no_title_padding_top);
    }

    public CharSequence getHint() {
        return this.mHint;
    }

    public int getLayoutResId() {
        return R.layout.coui_input_view;
    }

    public int getMaxCount() {
        return this.mMaxCount;
    }

    public CharSequence getTitle() {
        return this.mTitle;
    }

    public int getTitlePaddingTop() {
        return getResources().getDimensionPixelSize(R.dimen.coui_input_preference_title_padding_top);
    }

    public final void handleCustomStyleText(CharSequence charSequence) {
        if (Locale.getDefault().getLanguage().equals("zh")) {
            String str = this.mSpaceString;
            if (str == null || !str.equals(charSequence.toString())) {
                this.mSpaceString = charSequence.toString();
                boolean z = charSequence.length() > 0 && Pattern.matches("^((13[0-9])|(14[5,7])|(15[0-3,5-9])|(17[0,3,5-8])|(18[0-9])|(147))\\d{8}$", charSequence);
                boolean z2 = charSequence.length() > 0 && Pattern.matches("^([1-9]{1})(\\d{14}|\\d{15}|\\d{16}|\\d{17}|\\d{18})$", charSequence);
                if (!z && !z2) {
                    resetCustomStyleText(charSequence);
                    return;
                }
                this.replaceString = charSequence.toString();
                SpannableString spannableString = new SpannableString(charSequence);
                int length = spannableString.length() / 4;
                for (int i = 0; i < length; i++) {
                    if (z) {
                        int i2 = (i + 1) * 4;
                        spannableString.setSpan(new CustomEditTextSpan(), i2 - 2, i2 - 1, 17);
                    } else {
                        int i3 = (i + 1) * 4;
                        spannableString.setSpan(new CustomEditTextSpan(), i3 - 1, i3, 17);
                    }
                }
                int selectionStart = this.mEditText.getSelectionStart();
                this.mEditText.setText(spannableString);
                COUIEditText cOUIEditText = this.mEditText;
                cOUIEditText.setSelection(Math.min(selectionStart, cOUIEditText.getText().length()));
            }
        }
    }

    public final void handleWithCount() {
        handleWithCountTextView();
        if (this.mTextWatcher == null) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4();
            anonymousClass4.this$0 = this;
            VarHandle.storeStoreFence();
            this.mTextWatcher = anonymousClass4;
            this.mEditText.addTextChangedListener(anonymousClass4);
        }
        if (this.mOnFocusChangeListener == null) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5();
            anonymousClass5.this$0 = this;
            VarHandle.storeStoreFence();
            this.mOnFocusChangeListener = anonymousClass5;
            this.mEditText.setOnFocusChangeListener(anonymousClass5);
        }
    }

    public void handleWithCountTextView() {
        if (!this.mEnableInputCount || this.mMaxCount <= 0) {
            this.mCountTextView.setVisibility(8);
            return;
        }
        this.mCountTextView.setVisibility(0);
        this.mCountTextView.setText(this.mEditText.getText().length() + "/" + this.mMaxCount);
    }

    public final void handleWithError() {
        boolean z = this.mEnableError;
        TextView textView = this.mErrorText;
        if (!z) {
            textView.setVisibility(8);
            return;
        }
        if (!TextUtils.isEmpty(textView.getText())) {
            this.mErrorText.setVisibility(0);
        }
        COUIEditText cOUIEditText = this.mEditText;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        COUIErrorEditTextHelper cOUIErrorEditTextHelper = cOUIEditText.mErrorStateHelper;
        if (cOUIErrorEditTextHelper.mOnErrorStateChangedListeners == null) {
            cOUIErrorEditTextHelper.mOnErrorStateChangedListeners = new ArrayList();
        }
        if (cOUIErrorEditTextHelper.mOnErrorStateChangedListeners.contains(anonymousClass3)) {
            return;
        }
        cOUIErrorEditTextHelper.mOnErrorStateChangedListeners.add(anonymousClass3);
    }

    public final void handleWithPassword() {
        int visibility = this.mPasswordButton.getVisibility();
        boolean z = this.mEnablePassword;
        if (visibility != 0) {
            z = z && getCustomButtonShowNum() < 2;
        }
        CheckBox checkBox = this.mPasswordButton;
        if (!z) {
            checkBox.setVisibility(8);
            int i = this.mInputType;
            if (i == -1) {
                return;
            }
            if (i == 0) {
                this.mEditText.setInputType(1);
                return;
            }
            COUIEditText cOUIEditText = this.mEditText;
            if (i == 1) {
                cOUIEditText.setInputType(2);
                return;
            } else if (i != 2) {
                cOUIEditText.setInputType(0);
                return;
            } else {
                cOUIEditText.setInputType(18);
                return;
            }
        }
        checkBox.setVisibility(0);
        int i2 = this.mPasswordType;
        CheckBox checkBox2 = this.mPasswordButton;
        if (i2 == 1) {
            checkBox2.setChecked(false);
            int i3 = this.mInputType;
            if (i3 == 1 || i3 == 2) {
                this.mEditText.setInputType(18);
            } else {
                this.mEditText.setInputType(129);
            }
        } else {
            checkBox2.setChecked(true);
            int i4 = this.mInputType;
            if (i4 == 1 || i4 == 2) {
                this.mEditText.setInputType(2);
            } else {
                this.mEditText.setInputType(145);
            }
        }
        CheckBox checkBox3 = this.mPasswordButton;
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        anonymousClass7.this$0 = this;
        VarHandle.storeStoreFence();
        checkBox3.setOnCheckedChangeListener(anonymousClass7);
    }

    public COUIEditText instanceCOUIEditText(Context context, AttributeSet attributeSet) {
        context.getTheme().applyStyle(R.style.COUIInputViewStyle, true);
        COUIEditText cOUIEditText = new COUIEditText(context, attributeSet, R.attr.couiInputPreferenceEditTextStyle);
        cOUIEditText.setShowDeleteIcon(false);
        cOUIEditText.setVerticalScrollBarEnabled(false);
        cOUIEditText.setMinHeight(this.mTextMinHeightInInputView);
        return cOUIEditText;
    }

    public final void lazyInit(Context context, AttributeSet attributeSet) {
        COUIEditText cOUIEditTextInstanceCOUIEditText = instanceCOUIEditText(context, attributeSet);
        this.mEditText = cOUIEditTextInstanceCOUIEditText;
        cOUIEditTextInstanceCOUIEditText.setMaxLines(5);
        this.mEdittextContainer.addView(this.mEditText, -1, -2);
        if (!TextUtils.isEmpty(this.mTitle)) {
            this.mTitleTextView.setText(this.mTitle);
            this.mTitleTextView.setVisibility(0);
        }
        this.mEditText.setTopHint(this.mHint);
        if (this.mEditLineColor) {
            this.mEditText.setDefaultStrokeColor(COUIContextUtil.getAttrColor(getContext(), R.attr.couiColorPrimary));
        }
        handleWithCount();
        handleWithPassword();
        handleWithError();
        ImageButton imageButton = this.mDeleteButton;
        if (imageButton != null && !this.mEditText.mShowDeleteIcon) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            imageButton.setOnClickListener(anonymousClass2);
        }
        updatePadding$1(false);
    }

    public void nowInit(Context context, AttributeSet attributeSet) {
        lazyInit(context, attributeSet);
    }

    public final void resetCustomStyleText(CharSequence charSequence) {
        if (this.replaceString != null) {
            String strValueOf = String.valueOf(charSequence);
            int selectionStart = this.mEditText.getSelectionStart();
            this.mEditText.setText(strValueOf);
            COUIEditText cOUIEditText = this.mEditText;
            cOUIEditText.setSelection(Math.min(selectionStart, cOUIEditText.getText().length()));
            this.replaceString = null;
        }
    }

    public void setCustomFormat(Boolean bool) {
        this.mCustomFormat = bool.booleanValue();
        if (this.mEditText.getText() == null) {
            return;
        }
        if ((this instanceof COUIInputPreference.COUICardListItemInputView) && this.mCustomFormat) {
            handleCustomStyleText(this.mEditText.getText());
        } else {
            resetCustomStyleText(this.mEditText.getText());
        }
    }

    public void setEnableError(boolean z) {
        if (this.mEnableError != z) {
            this.mEnableError = z;
            handleWithError();
            updatePadding$1(false);
        }
    }

    public void setEnableInputCount(boolean z) {
        this.mEnableInputCount = z;
        handleWithCount();
        updatePadding$1(true);
    }

    public void setEnablePassword(boolean z) {
        if (this.mEnablePassword != z) {
            this.mEnablePassword = z;
            handleWithPassword();
            updatePadding$1(true);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.mEditText.setEnabled(z);
        this.mTitleTextView.setEnabled(z);
        this.mButtonLayout.setEnabled(z);
        this.mPasswordButton.setEnabled(z);
        this.mCountTextView.setEnabled(z);
    }

    public void setErrorStateChangeCallBack(ErrorStateChangeCallback errorStateChangeCallback) {
    }

    public void setHint(CharSequence charSequence) {
        this.mHint = charSequence;
        this.mEditText.setTopHint(charSequence);
    }

    public void setMaxCount(int i) {
        this.mMaxCount = i;
        handleWithCount();
    }

    public void setOnEditTextChangeListener(OnEditTextChangeListener onEditTextChangeListener) {
        this.mOnEditTextChangeListener = onEditTextChangeListener;
    }

    public void setPasswordType(int i) {
        if (this.mPasswordType != i) {
            this.mPasswordType = i;
            handleWithPassword();
            updatePadding$1(true);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null || charSequence.equals(this.mTitle)) {
            return;
        }
        this.mTitle = charSequence;
        if (!TextUtils.isEmpty(charSequence)) {
            this.mTitleTextView.setText(this.mTitle);
            this.mTitleTextView.setVisibility(0);
        }
        updatePadding$1(false);
    }

    public final void updatePadding$1(boolean z) {
        if (!z) {
            this.mUpdateRunnable.run();
        } else {
            this.mEditText.removeCallbacks(this.mUpdateRunnable);
            this.mEditText.post(this.mUpdateRunnable);
        }
    }

    public COUIInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIInputView(Context context) {
        this(context, null);
    }
}
