package com.oplus.securitykeyboardui;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.android.wm.shell.ShellTaskOrganizer;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.keyguard.security.view.OplusKeyguardPasswordViewController$onKeyboardCharListener$1;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.securitykeyboardui.KeyboardPopupWindow;
import com.oplus.securitykeyboardui.SecurityKeyboard;
import com.oplus.securitykeyboardui.util.ScreenConfigUtil;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public class SecurityKeyboardView extends View implements View.OnClickListener {
    public static final int[][] VIEW_SETS;
    public static final int[][][] VIEW_STATE_SETS;
    public boolean mAbortKey;
    public final AccessibilityManager mAccessibilityManager;
    public final float mBackgroundDimAmount;
    public final int mBgTopOffset;
    public final Paint mBlueShaderPaint;
    public Bitmap mBuffer;
    public Canvas mCanvas;
    public final Rect mClipRegion;
    public final int[] mCoordinates;
    public boolean mCurrentCarDisplay;
    public int mCurrentKey;
    public int mCurrentKeyIndex;
    public long mCurrentKeyTime;
    public final Rect mDirtyRect;
    public final boolean mDisambiguateSwipe;
    public final int[] mDistances;
    public int mDownKey;
    public long mDownTime;
    public boolean mDrawPending;
    public Drawable mEndKeyBg;
    public int mEndLabelSize;
    public final Paint mGaryShaderPaint;
    public GestureDetector mGestureDetector;
    public ColorStateList mGoTextColor;
    public AnonymousClass2 mHandler;
    public final List mIconState;
    public boolean mInMultiTap;
    public SecurityKeyboard.Key mInvalidatedKey;
    public boolean mIsDownFlag;
    public boolean mIsEnable;
    public final ArrayList mItem;
    public final ArrayList mItemBg;
    public ColorStateList mItemTextColor;
    public Drawable mKeyBackground;
    public final int[] mKeyIndices;
    public int mKeyTextColor;
    public final int mKeyTextSize;
    public SecurityKeyboard mKeyboard;
    public OnKeyboardActionListener mKeyboardActionListener;
    public boolean mKeyboardChanged;
    public OnKeyboardCharListener mKeyboardCharListener;
    public SecurityKeyboard.Key[] mKeys;
    public int mLastCodeX;
    public int mLastCodeY;
    public int mLastKey;
    public long mLastKeyTime;
    public long mLastMoveTime;
    public int mLastSentIndex;
    public long mLastTapTime;
    public int mLastX;
    public int mLastY;
    public float mLineWidth;
    public int mLowerLetterSize;
    public SecurityKeyboardView mMiniKeyboard;
    public final Map mMiniKeyboardCache;
    public View mMiniKeyboardContainer;
    public int mMiniKeyboardOffsetX;
    public int mMiniKeyboardOffsetY;
    public boolean mMiniKeyboardOnScreen;
    public int mModifyPadding;
    public int mNumberLetterSize;
    public int mOldPointerCount;
    public float mOldPointerX;
    public float mOldPointerY;
    public final Rect mPadding;
    public final Paint mPaint;
    public final PopupWindow mPopupKeyboard;
    public final int mPopupLayout;
    public View mPopupParent;
    public int mPopupPreviewX;
    public int mPopupPreviewY;
    public int mPopupX;
    public int mPopupY;
    public boolean mPossiblePoly;
    public final int mPreviewHeight;
    public final StringBuilder mPreviewLabel;
    public final int mPreviewOffset;
    public final KeyboardPopupWindow mPreviewPopup;
    public final TextView mPreviewText;
    public final int mPreviewTextSizeLarge;
    public final int mPreviewWidth;
    public int mPreviousIndex;
    public int mPreviousKey;
    public final List mPrivateFlags;
    public boolean mProximityCorrectOn;
    public int mProximityThreshold;
    public final float mRadii;
    public int mRepeatKeyIndex;
    public boolean mShowPreview;
    public int mSkipSymbolsLabelSize;
    public int mSpaceLabelSize;
    public final Drawable mSpecialAllItemBg;
    public Drawable mSpecialItemBg;
    public int mSpecialItemSize;
    public Drawable mSpecialKeyBg;
    public int mSpecialKeyHeight;
    public int mSpecialKeyWidth;
    public String[] mSpecialSymbols;
    public int mSpecialSymbolsOffset;
    public int mStartX;
    public int mStartY;
    public final int mSwipeThreshold;
    public final SwipeTracker mSwipeTracker;
    public int mSymbolsLabelSize;
    public int mTapCount;
    public ColorStateList mTextColor;
    public int mTransUpOffset;
    public final ArrayList mTransUpSpecialSymbols;
    public Typeface mTypeface;
    public final int mVerticalCorrection;
    public final Paint mWhiteShaderPaint;
    public static final int[] KEY_DELETE = {-5};
    public static final int[] LONG_PRESSABLE_STATE_SET = {R.attr.state_long_pressable};
    public static final int LONGPRESS_TIMEOUT = ViewConfiguration.getLongPressTimeout();
    public static final int MAX_NEARBY_KEYS = 12;
    public static final int[] VIEW_STATE_IDS = {R.attr.state_window_focused, 1, R.attr.state_selected, 2, R.attr.state_focused, 4, R.attr.state_enabled, 8, R.attr.state_pressed, 16, R.attr.state_activated, 32, R.attr.state_accelerated, 64, R.attr.state_hovered, 128, R.attr.state_drag_can_accept, 256, R.attr.state_drag_hovered, 512};
    public static final int STYLEABLE_LENGTH = 10;

    /* renamed from: com.oplus.securitykeyboardui.SecurityKeyboardView$1, reason: invalid class name */
    public final class AnonymousClass1 implements KeyboardPopupWindow.OnPreInvokePopupListener {
    }

    /* renamed from: com.oplus.securitykeyboardui.SecurityKeyboardView$4, reason: invalid class name */
    public final class AnonymousClass4 implements OnKeyboardActionListener {
        public /* synthetic */ SecurityKeyboardView this$0;

        @Override // com.oplus.securitykeyboardui.SecurityKeyboardView.OnKeyboardActionListener
        public final void onKey(int i, int[] iArr) {
            SecurityKeyboardView securityKeyboardView = this.this$0;
            securityKeyboardView.mKeyboardActionListener.onKey(i, iArr);
            securityKeyboardView.dismissPopupKeyboard();
        }

        @Override // com.oplus.securitykeyboardui.SecurityKeyboardView.OnKeyboardActionListener
        public final void onPress(int i) {
            this.this$0.mKeyboardActionListener.onPress(i);
        }

        @Override // com.oplus.securitykeyboardui.SecurityKeyboardView.OnKeyboardActionListener
        public final void onRelease(int i) {
            this.this$0.mKeyboardActionListener.onRelease(i);
        }

        @Override // com.oplus.securitykeyboardui.SecurityKeyboardView.OnKeyboardActionListener
        public final void onText(CharSequence charSequence) {
            SecurityKeyboardView securityKeyboardView = this.this$0;
            securityKeyboardView.mKeyboardActionListener.onText(charSequence);
            securityKeyboardView.dismissPopupKeyboard();
        }
    }

    public final class Item {
        public Drawable itemBg;
        public float mBottom;
        public TextPaint mSpecialTextPaint;
        public float mTop;
        public String text;

        public float getBottom() {
            return this.mBottom;
        }

        public Drawable getItemBg() {
            Drawable drawable = this.itemBg;
            if (drawable != null) {
                return drawable;
            }
            return null;
        }

        public String getText() {
            String str = this.text;
            if (str != null) {
                return str;
            }
            return null;
        }

        public float getTop() {
            return this.mTop;
        }

        public void setBottom(float f) {
            this.mBottom = f;
        }

        public void setTop(float f) {
            this.mTop = f;
        }
    }

    public interface OnKeyboardActionListener {
        void onKey(int i, int[] iArr);

        void onPress(int i);

        void onRelease(int i);

        void onText(CharSequence charSequence);
    }

    public interface OnKeyboardCharListener {
    }

    public final class SwipeTracker {
        public long[] mPastTime;
        public float[] mPastX;
        public float[] mPastY;
        public float mXVelocity;
        public float mYVelocity;

        public final void addPoint(float f, float f2, long j) {
            long[] jArr = this.mPastTime;
            int i = -1;
            int i2 = 0;
            while (i2 < 4) {
                long j2 = jArr[i2];
                if (j2 == 0) {
                    break;
                }
                if (j2 < j - 200) {
                    i = i2;
                }
                i2++;
            }
            if (i2 == 4 && i < 0) {
                i = 0;
            }
            if (i == i2) {
                i--;
            }
            float[] fArr = this.mPastX;
            float[] fArr2 = this.mPastY;
            if (i >= 0) {
                int i3 = i + 1;
                int i4 = 3 - i;
                System.arraycopy(fArr, i3, fArr, 0, i4);
                System.arraycopy(fArr2, i3, fArr2, 0, i4);
                System.arraycopy(jArr, i3, jArr, 0, i4);
                i2 -= i3;
            }
            fArr[i2] = f;
            fArr2[i2] = f2;
            jArr[i2] = j;
            int i5 = i2 + 1;
            if (i5 < 4) {
                jArr[i5] = 0;
            }
        }

        public float getXVelocity() {
            return this.mXVelocity;
        }

        public float getYVelocity() {
            return this.mYVelocity;
        }
    }

    static {
        int[] iArr = new int[20];
        for (int i = 0; i < STYLEABLE_LENGTH; i++) {
            int i2 = R$styleable.SkuViewDrawableStates[i];
            int i3 = 0;
            while (true) {
                int[] iArr2 = VIEW_STATE_IDS;
                if (i3 < iArr2.length) {
                    if (iArr2[i3] == i2) {
                        int i4 = i * 2;
                        iArr[i4] = i2;
                        iArr[i4 + 1] = iArr2[i3 + 1];
                    }
                    i3 += 2;
                }
            }
        }
        VIEW_STATE_SETS = new int[1024][][];
        VIEW_SETS = new int[1024][];
        int i5 = 0;
        while (true) {
            int[][] iArr3 = VIEW_SETS;
            if (i5 >= iArr3.length) {
                return;
            }
            iArr3[i5] = new int[Integer.bitCount(i5)];
            int i6 = 0;
            for (int i7 = 0; i7 < 20; i7 += 2) {
                if ((iArr[i7 + 1] & i5) != 0) {
                    VIEW_SETS[i5][i6] = iArr[i7];
                    i6++;
                }
            }
            i5++;
        }
    }

    @TargetApi(23)
    public SecurityKeyboardView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mCurrentKeyIndex = -1;
        this.mCoordinates = new int[2];
        this.mShowPreview = true;
        this.mCurrentKey = -1;
        this.mDownKey = -1;
        this.mKeyIndices = new int[12];
        this.mRepeatKeyIndex = -1;
        this.mClipRegion = new Rect(0, 0, 0, 0);
        SwipeTracker swipeTracker = new SwipeTracker();
        swipeTracker.mPastX = new float[4];
        swipeTracker.mPastY = new float[4];
        swipeTracker.mPastTime = new long[4];
        VarHandle.storeStoreFence();
        this.mSwipeTracker = swipeTracker;
        this.mOldPointerCount = 1;
        this.mDistances = new int[MAX_NEARBY_KEYS];
        this.mPreviewLabel = new StringBuilder(1);
        this.mDirtyRect = new Rect();
        this.mPrivateFlags = new ArrayList();
        this.mSpecialKeyBg = null;
        this.mEndKeyBg = null;
        this.mTypeface = null;
        this.mLowerLetterSize = 0;
        this.mNumberLetterSize = 0;
        this.mSpaceLabelSize = 0;
        this.mEndLabelSize = 0;
        this.mSymbolsLabelSize = 0;
        this.mSkipSymbolsLabelSize = 0;
        this.mIsEnable = true;
        this.mPreviousKey = -1;
        this.mIsDownFlag = false;
        this.mLineWidth = -1.0f;
        this.mSpecialKeyWidth = -1;
        this.mSpecialKeyHeight = -1;
        this.mSpecialSymbols = null;
        this.mTransUpSpecialSymbols = new ArrayList();
        this.mSpecialItemSize = -1;
        this.mBgTopOffset = 2;
        this.mPreviousIndex = -1;
        this.mItem = new ArrayList();
        this.mItemBg = new ArrayList();
        this.mIconState = new ArrayList();
        this.mModifyPadding = 0;
        this.mCurrentCarDisplay = false;
        if (attributeSet != null) {
            attributeSet.getStyleAttribute();
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SecurityKeyboardView, i, com.android.systemui.R.style.SkuSecurityKeyboardView);
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        this.mKeyBackground = typedArrayObtainStyledAttributes.getDrawable(11);
        this.mVerticalCorrection = typedArrayObtainStyledAttributes.getDimensionPixelOffset(21, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.mPreviewOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(6, 0);
        this.mPreviewHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 80);
        this.mPreviewWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 80);
        this.mKeyTextSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(14, 18);
        this.mKeyTextColor = typedArrayObtainStyledAttributes.getColor(13, -16777216);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(9, 14);
        this.mPopupLayout = typedArrayObtainStyledAttributes.getResourceId(10, 0);
        typedArrayObtainStyledAttributes.getColor(15, 0);
        typedArrayObtainStyledAttributes.getFloat(16, 0.0f);
        typedArrayObtainStyledAttributes.getInt(3, 0);
        this.mTextColor = typedArrayObtainStyledAttributes.getColorStateList(20);
        this.mGoTextColor = typedArrayObtainStyledAttributes.getColorStateList(1);
        this.mSpecialKeyBg = typedArrayObtainStyledAttributes.getDrawable(19);
        this.mEndKeyBg = typedArrayObtainStyledAttributes.getDrawable(0);
        this.mItemTextColor = typedArrayObtainStyledAttributes.getColorStateList(2);
        this.mSpecialItemBg = typedArrayObtainStyledAttributes.getDrawable(18);
        this.mSpecialAllItemBg = typedArrayObtainStyledAttributes.getDrawable(17);
        this.mBackgroundDimAmount = 0.5f;
        KeyboardPopupWindow keyboardPopupWindow = new KeyboardPopupWindow(context);
        this.mPreviewPopup = keyboardPopupWindow;
        if (resourceId != 0) {
            TextView textView = (TextView) layoutInflater.inflate(resourceId, (ViewGroup) null);
            this.mPreviewText = textView;
            this.mPreviewTextSizeLarge = (int) textView.getTextSize();
            keyboardPopupWindow.setContentView(textView);
            keyboardPopupWindow.setBackgroundDrawable(null);
        } else {
            this.mShowPreview = false;
        }
        keyboardPopupWindow.setTouchable(false);
        keyboardPopupWindow.setOnPreInvokePopupListener(new AnonymousClass1());
        PopupWindow popupWindow = new PopupWindow(context);
        this.mPopupKeyboard = popupWindow;
        popupWindow.setBackgroundDrawable(null);
        popupWindow.setClippingEnabled(false);
        this.mPopupParent = this;
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        paint.setTextSize(0.0f);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setAlpha(255);
        paint.setFontFeatureSettings(KeyguardUtils.RED_HORIZONTAL_CLOCK_DEFAULT_WGHT_VALUE);
        Paint paint2 = new Paint();
        this.mWhiteShaderPaint = paint2;
        paint2.setAntiAlias(true);
        paint2.setDither(true);
        paint2.setShadowLayer(5.0f, 0.0f, 0.0f, context.getColor(com.android.systemui.R.color.sku_shader_white));
        Paint paint3 = new Paint();
        this.mGaryShaderPaint = paint3;
        paint3.setAntiAlias(true);
        paint3.setDither(true);
        paint3.setShadowLayer(5.0f, 0.0f, 0.0f, context.getColor(com.android.systemui.R.color.sku_shader_gary));
        Paint paint4 = new Paint();
        this.mBlueShaderPaint = paint4;
        paint4.setAntiAlias(true);
        paint4.setDither(true);
        paint4.setShadowLayer(6.0f, 0.0f, 0.0f, context.getColor(com.android.systemui.R.color.sku_shader_blue));
        this.mRadii = getContext().getResources().getDimension(com.android.systemui.R.dimen.sku_security_password_key_radius);
        Rect rect = new Rect(0, 0, 0, 0);
        this.mPadding = rect;
        this.mMiniKeyboardCache = new HashMap();
        Drawable drawable = this.mKeyBackground;
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.mSwipeThreshold = (int) (getResources().getDisplayMetrics().density * 500.0f);
        this.mDisambiguateSwipe = true;
        this.mAccessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        resetMultiTap();
        setKeyboardType(1);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void setItemRestore(int i) {
        setIconPressed(i, false);
        Drawable itemBg = ((Item) this.mItem.get(i)).getItemBg();
        String text = ((Item) this.mItem.get(i)).getText();
        refreshIconState(i, itemBg);
        if (text == null || this.mItemTextColor == null) {
            return;
        }
        int[] iconState = getIconState(i);
        ColorStateList colorStateList = this.mItemTextColor;
        ((Item) this.mItem.get(i)).mSpecialTextPaint.setColor(colorStateList.getColorForState(iconState, colorStateList.getDefaultColor()));
        invalidate();
    }

    public final CharSequence adjustCase(CharSequence charSequence) {
        return (getNewShifted() < 1 || charSequence == null || charSequence.length() >= 3 || !Character.isLowerCase(charSequence.charAt(0))) ? charSequence : charSequence.toString().toUpperCase();
    }

    public final void detectAndSendKey(int i, int i2, int i3, long j) {
        if (i != -1) {
            SecurityKeyboard.Key[] keyArr = this.mKeys;
            if (i < keyArr.length) {
                SecurityKeyboard.Key key = keyArr[i];
                CharSequence charSequence = key.text;
                if (charSequence != null) {
                    this.mKeyboardActionListener.onText(charSequence);
                    this.mKeyboardActionListener.onRelease(-1);
                } else {
                    int i4 = key.codes[0];
                    int[] iArr = new int[MAX_NEARBY_KEYS];
                    Arrays.fill(iArr, -1);
                    getKeyIndices(i2, i3, iArr);
                    if (this.mInMultiTap) {
                        if (this.mTapCount != -1) {
                            this.mKeyboardActionListener.onKey(-5, KEY_DELETE);
                            sendCharToTarget(i4, key);
                        } else {
                            this.mTapCount = 0;
                        }
                        i4 = key.codes[this.mTapCount];
                    }
                    sendCharToTarget(i4, key);
                    this.mKeyboardActionListener.onKey(i4, iArr);
                    this.mKeyboardActionListener.onRelease(i4);
                }
                this.mLastSentIndex = i;
                this.mLastTapTime = j;
            }
        }
    }

    public final void dismissKeyPreview() {
        TextView textView = this.mPreviewText;
        if (textView != null) {
            textView.setVisibility(4);
        }
        KeyboardPopupWindow keyboardPopupWindow = this.mPreviewPopup;
        if (keyboardPopupWindow == null || !keyboardPopupWindow.mIsShowing) {
            return;
        }
        keyboardPopupWindow.dismiss();
    }

    public final void dismissPopupKeyboard() {
        if (this.mPopupKeyboard.isShowing()) {
            this.mPopupKeyboard.dismiss();
            this.mMiniKeyboardOnScreen = false;
            invalidateAllKeys();
        }
    }

    public final int[] getIconState(int i) {
        int iIntValue = ((Integer) ((ArrayList) this.mPrivateFlags).get(i)).intValue();
        if ((iIntValue & 1024) != 0) {
            List list = this.mIconState;
            int iIntValue2 = ((Integer) ((ArrayList) this.mPrivateFlags).get(i)).intValue();
            int i2 = (((Integer) ((ArrayList) this.mPrivateFlags).get(i)).intValue() & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? 16 : 0;
            if ((iIntValue2 & 32) == 0) {
                i2 |= 8;
            }
            if (hasWindowFocus()) {
                i2 |= 1;
            }
            list.set(i, VIEW_STATE_SETS[i][i2]);
            this.mPrivateFlags.set(i, Integer.valueOf(iIntValue & (-1025)));
        }
        return (int[]) ((ArrayList) this.mIconState).get(i);
    }

    public final int getIndexIndices(int i, int i2) {
        String[] strArr;
        int length;
        if (!isSecurityNumericKeyboard() || (strArr = this.mSpecialSymbols) == null || (length = strArr.length) <= 0) {
            return -1;
        }
        for (int i3 = 0; i3 < length; i3++) {
            if (i >= getPaddingLeft()) {
                if (i <= getPaddingLeft() + this.mSpecialKeyWidth) {
                    float f = i2;
                    if (f >= ((Item) this.mItem.get(i3)).getTop() && f <= ((Item) this.mItem.get(i3)).getBottom()) {
                        return i3;
                    }
                } else {
                    continue;
                }
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01c3 A[EDGE_INSN: B:129:0x01c3->B:107:0x01c3 BREAK  A[LOOP:4: B:99:0x0193->B:106:0x01be], PHI: r5 r11
  0x01c3: PHI (r5v3 int) = (r5v2 int), (r5v5 int), (r5v5 int) binds: [B:92:0x0185, B:96:0x018f, B:129:0x01c3] A[DONT_GENERATE, DONT_INLINE]
  0x01c3: PHI (r11v2 int) = (r11v1 int), (r11v4 int), (r11v4 int) binds: [B:92:0x0185, B:96:0x018f, B:129:0x01c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0181 A[PHI: r12
  0x0181: PHI (r12v5 int) = (r12v3 int), (r12v6 int) binds: [B:89:0x017f, B:86:0x017b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0187  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getKeyIndices(int r22, int r23, int[] r24) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.securitykeyboardui.SecurityKeyboardView.getKeyIndices(int, int, int[]):int");
    }

    public SecurityKeyboard getKeyboard() {
        return this.mKeyboard;
    }

    public int getNewShifted() {
        SecurityKeyboard securityKeyboard = this.mKeyboard;
        if (securityKeyboard != null) {
            return securityKeyboard.getNewShifted();
        }
        return -1;
    }

    public OnKeyboardActionListener getOnKeyboardActionListener() {
        return this.mKeyboardActionListener;
    }

    public final void initState() {
        int length = this.mSpecialSymbols.length;
        if (length > 0 || this.mSpecialItemBg.getConstantState() != null) {
            for (int i = 0; i < length; i++) {
                this.mItemBg.add(this.mSpecialItemBg.getConstantState().newDrawable());
                ArrayList arrayList = this.mItem;
                Drawable drawable = (Drawable) this.mItemBg.get(i);
                String str = this.mSpecialSymbols[i];
                Item item = new Item();
                item.text = null;
                item.itemBg = null;
                item.mTop = 0.0f;
                item.mBottom = 0.0f;
                TextPaint textPaint = new TextPaint(1);
                item.mSpecialTextPaint = textPaint;
                textPaint.setAntiAlias(true);
                textPaint.setTextSize(this.mSpecialItemSize);
                textPaint.setTypeface(this.mTypeface);
                item.text = str;
                item.itemBg = drawable;
                arrayList.add(item);
            }
            for (int i2 = 0; i2 < length; i2++) {
                int[][][] iArr = VIEW_STATE_SETS;
                int[][] iArr2 = VIEW_SETS;
                int[][] iArr3 = new int[iArr2.length][];
                iArr[i2] = iArr3;
                System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
            }
            this.mIconState.clear();
            this.mPrivateFlags.clear();
            for (int i3 = 0; i3 < length; i3++) {
                this.mIconState.add(new int[STYLEABLE_LENGTH]);
                this.mPrivateFlags.add(new Integer(0));
                refreshIconState(i3, ((Item) this.mItem.get(i3)).getItemBg());
                ColorStateList colorStateList = this.mItemTextColor;
                if (colorStateList != null) {
                    ((Item) this.mItem.get(i3)).mSpecialTextPaint.setColor(colorStateList.getColorForState(getIconState(i3), this.mItemTextColor.getDefaultColor()));
                }
            }
        }
    }

    public final void invalidateAllKeys() {
        this.mDirtyRect.union(0, 0, getWidth(), getHeight());
        this.mDrawPending = true;
        invalidate();
    }

    public final void invalidateKey(int i) {
        SecurityKeyboard.Key[] keyArr = this.mKeys;
        if (keyArr != null && i >= 0 && i < keyArr.length) {
            SecurityKeyboard.Key key = keyArr[i];
            this.mInvalidatedKey = key;
            this.mDirtyRect.union(getPaddingLeft() + key.x, getPaddingTop() + key.y, getPaddingLeft() + key.x + key.width, getPaddingTop() + key.y + key.height);
            onBufferDraw();
            invalidate(getPaddingLeft() + key.x, getPaddingTop() + key.y, getPaddingLeft() + key.x + key.width, getPaddingTop() + key.y + key.height);
        }
    }

    public final boolean isSecurityNumericKeyboard() {
        return this.mKeyboard.getKeyboardType() == 3;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.oplus.securitykeyboardui.SecurityKeyboardView$2] */
    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mGestureDetector == null) {
            GestureDetector gestureDetector = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.oplus.securitykeyboardui.SecurityKeyboardView.3
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                    int i = 0;
                    if (SecurityKeyboardView.this.mPossiblePoly) {
                        return false;
                    }
                    float fAbs = Math.abs(f);
                    float fAbs2 = Math.abs(f2);
                    float x = motionEvent2.getX() - motionEvent.getX();
                    float y = motionEvent2.getY() - motionEvent.getY();
                    int width = SecurityKeyboardView.this.getWidth() / 2;
                    int height = SecurityKeyboardView.this.getHeight() / 2;
                    SwipeTracker swipeTracker = SecurityKeyboardView.this.mSwipeTracker;
                    float[] fArr = swipeTracker.mPastX;
                    float[] fArr2 = swipeTracker.mPastY;
                    long[] jArr = swipeTracker.mPastTime;
                    float f3 = fArr[0];
                    float f4 = fArr2[0];
                    long j = jArr[0];
                    while (i < 4 && jArr[i] != 0) {
                        i++;
                    }
                    float f5 = 0.0f;
                    float f6 = 0.0f;
                    int i2 = 1;
                    while (i2 < i) {
                        int i3 = i2;
                        int i4 = i;
                        int i5 = (int) (jArr[i2] - j);
                        if (i5 != 0) {
                            float f7 = i5;
                            float f8 = ((fArr[i3] - f3) / f7) * 1000.0f;
                            f5 = f5 == 0.0f ? f8 : (f5 + f8) * 0.5f;
                            float f9 = ((fArr2[i3] - f4) / f7) * 1000.0f;
                            f6 = f6 == 0.0f ? f9 : (f6 + f9) * 0.5f;
                        }
                        i2 = i3 + 1;
                        i = i4;
                    }
                    swipeTracker.mXVelocity = f5 < 0.0f ? Math.max(f5, -3.4028235E38f) : Math.min(f5, Float.MAX_VALUE);
                    swipeTracker.mYVelocity = f6 < 0.0f ? Math.max(f6, -3.4028235E38f) : Math.min(f6, Float.MAX_VALUE);
                    float xVelocity = SecurityKeyboardView.this.mSwipeTracker.getXVelocity();
                    float yVelocity = SecurityKeyboardView.this.mSwipeTracker.getYVelocity();
                    SecurityKeyboardView securityKeyboardView = SecurityKeyboardView.this;
                    int i6 = securityKeyboardView.mSwipeThreshold;
                    float f10 = i6;
                    if (f <= f10 || fAbs2 >= fAbs || x <= width) {
                        float f11 = -i6;
                        if (f >= f11 || fAbs2 >= fAbs || x >= (-width)) {
                            if (f2 >= f11 || fAbs >= fAbs2 || y >= (-height)) {
                                if (f2 <= f10 || fAbs >= fAbs2 / 2.0f || y <= height) {
                                    return false;
                                }
                                if (!securityKeyboardView.mDisambiguateSwipe || yVelocity >= f2 / 4.0f) {
                                    securityKeyboardView.mKeyboardActionListener.getClass();
                                    return true;
                                }
                            } else if (!securityKeyboardView.mDisambiguateSwipe || yVelocity <= f2 / 4.0f) {
                                securityKeyboardView.mKeyboardActionListener.getClass();
                                return true;
                            }
                        } else if (!securityKeyboardView.mDisambiguateSwipe || xVelocity <= f / 4.0f) {
                            securityKeyboardView.mKeyboardActionListener.getClass();
                            return true;
                        }
                    } else if (!securityKeyboardView.mDisambiguateSwipe || xVelocity >= f / 4.0f) {
                        securityKeyboardView.mKeyboardActionListener.getClass();
                        return true;
                    }
                    securityKeyboardView.detectAndSendKey(securityKeyboardView.mDownKey, securityKeyboardView.mStartX, securityKeyboardView.mStartY, motionEvent.getEventTime());
                    return false;
                }
            });
            this.mGestureDetector = gestureDetector;
            gestureDetector.setIsLongpressEnabled(false);
        }
        if (this.mHandler == null) {
            this.mHandler = new Handler() { // from class: com.oplus.securitykeyboardui.SecurityKeyboardView.2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    int i;
                    SecurityKeyboard.Key key;
                    int i2;
                    SecurityKeyboard securityKeyboard;
                    int i3 = message.what;
                    SecurityKeyboardView securityKeyboardView = SecurityKeyboardView.this;
                    if (i3 == 1) {
                        int i4 = message.arg1;
                        int[] iArr = SecurityKeyboardView.KEY_DELETE;
                        securityKeyboardView.showKey(i4);
                        return;
                    }
                    if (i3 == 2) {
                        Log.d("SecurityKeyboardView", "handleMessage MSG_REMOVE_PREVIEW");
                        int[] iArr2 = SecurityKeyboardView.KEY_DELETE;
                        securityKeyboardView.dismissKeyPreview();
                        return;
                    }
                    if (i3 == 3) {
                        int[] iArr3 = SecurityKeyboardView.KEY_DELETE;
                        SecurityKeyboard.Key key2 = securityKeyboardView.mKeys[securityKeyboardView.mRepeatKeyIndex];
                        securityKeyboardView.detectAndSendKey(securityKeyboardView.mCurrentKey, key2.x, key2.y, securityKeyboardView.mLastTapTime);
                        sendMessageDelayed(Message.obtain(this, 3), 50L);
                        return;
                    }
                    if (i3 != 4) {
                        return;
                    }
                    if (securityKeyboardView.mPopupLayout != 0 && (i = securityKeyboardView.mCurrentKey) >= 0) {
                        SecurityKeyboard.Key[] keyArr = securityKeyboardView.mKeys;
                        if (i < keyArr.length && (i2 = (key = keyArr[i]).popupResId) != 0) {
                            View view = (View) securityKeyboardView.mMiniKeyboardCache.get(key);
                            securityKeyboardView.mMiniKeyboardContainer = view;
                            if (view == null) {
                                View viewInflate = ((LayoutInflater) securityKeyboardView.getContext().getSystemService("layout_inflater")).inflate(securityKeyboardView.mPopupLayout, (ViewGroup) null);
                                securityKeyboardView.mMiniKeyboardContainer = viewInflate;
                                securityKeyboardView.mMiniKeyboard = (SecurityKeyboardView) viewInflate.findViewById(R.id.keyboardView);
                                View viewFindViewById = securityKeyboardView.mMiniKeyboardContainer.findViewById(R.id.closeButton);
                                if (viewFindViewById != null) {
                                    viewFindViewById.setOnClickListener(securityKeyboardView);
                                }
                                SecurityKeyboardView securityKeyboardView2 = securityKeyboardView.mMiniKeyboard;
                                AnonymousClass4 anonymousClass4 = new AnonymousClass4();
                                anonymousClass4.this$0 = securityKeyboardView;
                                VarHandle.storeStoreFence();
                                securityKeyboardView2.setOnKeyboardActionListener(anonymousClass4);
                                if (key.popupCharacters != null) {
                                    Context context = securityKeyboardView.getContext();
                                    CharSequence charSequence = key.popupCharacters;
                                    int paddingRight = securityKeyboardView.getPaddingRight() + securityKeyboardView.getPaddingLeft();
                                    securityKeyboard = new SecurityKeyboard(context, i2, 0);
                                    securityKeyboard.mTotalWidth = 0;
                                    SecurityKeyboard.Row row = new SecurityKeyboard.Row();
                                    row.mKeys = new ArrayList();
                                    row.parent = securityKeyboard;
                                    row.defaultHeight = securityKeyboard.mDefaultHeight;
                                    row.defaultWidth = securityKeyboard.mDefaultWidth;
                                    row.defaultHorizontalGap = securityKeyboard.mDefaultHorizontalGap;
                                    row.verticalGap = securityKeyboard.mDefaultVerticalGap;
                                    row.rowEdgeFlags = 12;
                                    int i5 = 0;
                                    int i6 = 0;
                                    int i7 = 0;
                                    for (int i8 = 0; i8 < charSequence.length(); i8++) {
                                        int iCharAt = charSequence.charAt(i8);
                                        if (i6 >= Integer.MAX_VALUE || securityKeyboard.mDefaultWidth + i7 + paddingRight > securityKeyboard.mDisplayWidth) {
                                            i5 += securityKeyboard.mDefaultVerticalGap + securityKeyboard.mDefaultHeight;
                                            i6 = 0;
                                            i7 = 0;
                                        }
                                        SecurityKeyboard.Key key3 = new SecurityKeyboard.Key(row);
                                        key3.x = i7;
                                        key3.y = i5;
                                        key3.label = String.valueOf((char) iCharAt);
                                        key3.codes = new int[]{iCharAt};
                                        i6++;
                                        i7 += key3.width + key3.gap;
                                        securityKeyboard.mKeys.add(key3);
                                        row.mKeys.add(key3);
                                        if (i7 > securityKeyboard.mTotalWidth) {
                                            securityKeyboard.mTotalWidth = i7;
                                        }
                                    }
                                    securityKeyboard.mTotalHeight = i5 + securityKeyboard.mDefaultHeight;
                                    securityKeyboard.rows.add(row);
                                } else {
                                    securityKeyboard = new SecurityKeyboard(securityKeyboardView.getContext(), i2, 0);
                                }
                                securityKeyboardView.mMiniKeyboard.setKeyboard(securityKeyboard);
                                securityKeyboardView.mMiniKeyboard.setPopupParent(securityKeyboardView);
                                securityKeyboardView.mMiniKeyboardContainer.measure(View.MeasureSpec.makeMeasureSpec(securityKeyboardView.getWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(securityKeyboardView.getHeight(), Integer.MIN_VALUE));
                                securityKeyboardView.mMiniKeyboardCache.put(key, securityKeyboardView.mMiniKeyboardContainer);
                            } else {
                                securityKeyboardView.mMiniKeyboard = (SecurityKeyboardView) view.findViewById(R.id.keyboardView);
                            }
                            securityKeyboardView.getLocationInWindow(securityKeyboardView.mCoordinates);
                            securityKeyboardView.mPopupX = securityKeyboardView.getPaddingLeft() + key.x;
                            securityKeyboardView.mPopupY = securityKeyboardView.getPaddingTop() + key.y;
                            securityKeyboardView.mPopupX = (securityKeyboardView.mPopupX + key.width) - securityKeyboardView.mMiniKeyboardContainer.getMeasuredWidth();
                            securityKeyboardView.mPopupY -= securityKeyboardView.mMiniKeyboardContainer.getMeasuredHeight();
                            int paddingRight2 = securityKeyboardView.mMiniKeyboardContainer.getPaddingRight() + securityKeyboardView.mPopupX + securityKeyboardView.mCoordinates[0];
                            int paddingBottom = securityKeyboardView.mMiniKeyboardContainer.getPaddingBottom() + securityKeyboardView.mPopupY + securityKeyboardView.mCoordinates[1];
                            SecurityKeyboardView securityKeyboardView3 = securityKeyboardView.mMiniKeyboard;
                            securityKeyboardView3.mMiniKeyboardOffsetX = paddingRight2 < 0 ? 0 : paddingRight2;
                            securityKeyboardView3.mMiniKeyboardOffsetY = paddingBottom;
                            if (securityKeyboardView3.mPreviewPopup.mIsShowing) {
                                Log.d("SecurityKeyboardView", "PopupView is Showing");
                                securityKeyboardView3.mPreviewPopup.dismiss();
                            }
                            securityKeyboardView.mMiniKeyboard.setNewShifted(securityKeyboardView.getNewShifted());
                            securityKeyboardView.mPopupKeyboard.setContentView(securityKeyboardView.mMiniKeyboardContainer);
                            securityKeyboardView.mPopupKeyboard.setWidth(securityKeyboardView.mMiniKeyboardContainer.getMeasuredWidth());
                            securityKeyboardView.mPopupKeyboard.setHeight(securityKeyboardView.mMiniKeyboardContainer.getMeasuredHeight());
                            securityKeyboardView.mPopupKeyboard.showAtLocation(securityKeyboardView, 0, paddingRight2, paddingBottom);
                            securityKeyboardView.mMiniKeyboardOnScreen = true;
                            securityKeyboardView.invalidateAllKeys();
                            securityKeyboardView.mAbortKey = true;
                            securityKeyboardView.showPreview(-1);
                        }
                    }
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x013d  */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBufferDraw() {
        /*
            Method dump skipped, instructions count: 774
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.securitykeyboardui.SecurityKeyboardView.onBufferDraw():void");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        dismissPopupKeyboard();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        AnonymousClass2 anonymousClass2 = this.mHandler;
        if (anonymousClass2 != null) {
            anonymousClass2.removeMessages(2);
        }
        Log.d("SecurityKeyboardView", "onConfigurationChanged");
        dismissKeyPreview();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Log.d("SecurityKeyboardView", "closing");
        dismissKeyPreview();
        this.mPreviousKey = -1;
        removeMessages();
        dismissPopupKeyboard();
        this.mBuffer = null;
        this.mCanvas = null;
        this.mMiniKeyboardCache.clear();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.mDrawPending || this.mBuffer == null || this.mKeyboardChanged) {
            onBufferDraw();
        }
        canvas.drawBitmap(this.mBuffer, 0.0f, 0.0f, (Paint) null);
        if (isSecurityNumericKeyboard()) {
            int i = this.mSpecialSymbolsOffset;
            int paddingLeft = getPaddingLeft() + i;
            int i2 = this.mSpecialKeyWidth + paddingLeft;
            int paddingTop = getPaddingTop();
            int i3 = this.mSpecialKeyHeight;
            int i4 = paddingTop + i3;
            String[] strArr = this.mSpecialSymbols;
            float length = (i3 - ((strArr.length - 1) * this.mLineWidth)) / strArr.length;
            if (this.mItem == null) {
                return;
            }
            Drawable drawable = this.mSpecialAllItemBg;
            if (drawable != null) {
                drawable.setBounds(paddingLeft, paddingTop, i2, i4);
                this.mSpecialAllItemBg.draw(canvas);
            }
            for (int i5 = 0; i5 < this.mSpecialSymbols.length; i5++) {
                Drawable itemBg = ((Item) this.mItem.get(i5)).getItemBg();
                if (itemBg != null) {
                    int paddingLeft2 = getPaddingLeft() + i;
                    int i6 = this.mSpecialKeyWidth + paddingLeft2;
                    float f = i5;
                    float f2 = length * f;
                    int paddingTop2 = (int) ((this.mLineWidth * f) + getPaddingTop() + f2);
                    float paddingTop3 = (f * this.mLineWidth) + getPaddingTop() + f2;
                    itemBg.setBounds(paddingLeft2 + 1, paddingTop2 + 1, i6 - 1, ((int) (paddingTop2 + length)) - 1);
                    RectF rectF = new RectF(paddingLeft2 + 2, paddingTop2 + 3, i6 - 2, r12 - 2);
                    float f3 = this.mRadii;
                    canvas.drawRoundRect(rectF, f3, f3, this.mGaryShaderPaint);
                    itemBg.draw(canvas);
                    ((Item) this.mItem.get(i5)).setBottom(paddingTop3 + length);
                    ((Item) this.mItem.get(i5)).setTop(paddingTop3);
                }
            }
            for (int i7 = 0; i7 < this.mSpecialSymbols.length; i7++) {
                TextPaint textPaint = ((Item) this.mItem.get(i7)).mSpecialTextPaint;
                Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
                String str = this.mSpecialSymbols[i7];
                if (str != null) {
                    int iMeasureText = ((this.mSpecialKeyWidth - ((int) textPaint.measureText(str))) / 2) + getPaddingLeft() + i;
                    float paddingTop4 = ((this.mLineWidth + length) * i7) + getPaddingTop() + this.mBgTopOffset;
                    int i8 = fontMetricsInt.descent;
                    int i9 = fontMetricsInt.ascent;
                    canvas.drawText(this.mSpecialSymbols[i7], iMeasureText, (int) ((((length / 2.0f) + paddingTop4) - ((i8 - i9) / 2)) - i9), textPaint);
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        AccessibilityManager accessibilityManager = this.mAccessibilityManager;
        if (accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled()) {
            int i = 1;
            if (motionEvent.getPointerCount() == 1) {
                int action = motionEvent.getAction();
                if (action == 7) {
                    i = 2;
                } else if (action != 9) {
                    if (action == 10) {
                    }
                    onTouchEvent(motionEvent);
                    motionEvent.setAction(action);
                } else {
                    i = 0;
                }
                motionEvent.setAction(i);
                onTouchEvent(motionEvent);
                motionEvent.setAction(action);
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.mKeyboard == null) {
            setMeasuredDimension(getPaddingRight() + getPaddingLeft(), getPaddingBottom() + getPaddingTop());
            return;
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), getPaddingBottom() + getPaddingTop() + this.mKeyboard.getHeight());
    }

    /* JADX WARN: Removed duplicated region for block: B:189:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0178  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onModifiedTouchEvent(android.view.MotionEvent r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 1038
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.securitykeyboardui.SecurityKeyboardView.onModifiedTouchEvent(android.view.MotionEvent, boolean):boolean");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        SecurityKeyboard securityKeyboard = this.mKeyboard;
        if (securityKeyboard != null && this.mCurrentCarDisplay) {
            updateSpecialKeySize(securityKeyboard.resize(i, this.mModifyPadding));
        }
        this.mBuffer = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        int action = motionEvent.getAction();
        long eventTime = motionEvent.getEventTime();
        boolean zOnModifiedTouchEvent = true;
        if (pointerCount != this.mOldPointerCount) {
            if (pointerCount == 1) {
                MotionEvent motionEventObtain = MotionEvent.obtain(eventTime, eventTime, 0, motionEvent.getX(), motionEvent.getY(), motionEvent.getMetaState());
                boolean zOnModifiedTouchEvent2 = onModifiedTouchEvent(motionEventObtain, false);
                motionEventObtain.recycle();
                zOnModifiedTouchEvent = action == 1 ? onModifiedTouchEvent(motionEvent, true) : zOnModifiedTouchEvent2;
            } else {
                MotionEvent motionEventObtain2 = MotionEvent.obtain(eventTime, eventTime, 1, this.mOldPointerX, this.mOldPointerY, motionEvent.getMetaState());
                zOnModifiedTouchEvent = onModifiedTouchEvent(motionEventObtain2, true);
                motionEventObtain2.recycle();
            }
        } else if (pointerCount == 1) {
            zOnModifiedTouchEvent = onModifiedTouchEvent(motionEvent, false);
            this.mOldPointerX = motionEvent.getX();
            this.mOldPointerY = motionEvent.getY();
        }
        this.mOldPointerCount = pointerCount;
        return zOnModifiedTouchEvent;
    }

    public final void refreshIconState(int i, Drawable drawable) {
        this.mPrivateFlags.set(i, Integer.valueOf(((Integer) ((ArrayList) this.mPrivateFlags).get(i)).intValue() | 1024));
        int[] iconState = getIconState(i);
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(iconState);
    }

    public final void removeMessages() {
        AnonymousClass2 anonymousClass2 = this.mHandler;
        if (anonymousClass2 != null) {
            anonymousClass2.removeMessages(3);
            removeMessages(4);
            removeMessages(1);
            removeMessages(2);
        }
    }

    public final void resetMultiTap() {
        this.mLastSentIndex = -1;
        this.mTapCount = 0;
        this.mLastTapTime = -1L;
        this.mInMultiTap = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00cd, code lost:
    
        if (r0.equals("?#+") != false) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00da A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void sendAccessibilityEventForUnicodeCharacter(int r11, int r12, com.oplus.securitykeyboardui.SecurityKeyboard.Key r13) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.securitykeyboardui.SecurityKeyboardView.sendAccessibilityEventForUnicodeCharacter(int, int, com.oplus.securitykeyboardui.SecurityKeyboard$Key):void");
    }

    public final void sendCharToTarget(int i, SecurityKeyboard.Key key) {
        OnKeyboardCharListener onKeyboardCharListener = this.mKeyboardCharListener;
        if (onKeyboardCharListener == null || i == -1 || i == -2 || i == -6 || i == -7) {
            return;
        }
        if (i == 10) {
            ((OplusKeyguardPasswordViewController$onKeyboardCharListener$1) onKeyboardCharListener).onCharacter(2, "");
            return;
        }
        if (i == 32) {
            ((OplusKeyguardPasswordViewController$onKeyboardCharListener$1) onKeyboardCharListener).onCharacter(0, " ");
            return;
        }
        if (i == -5) {
            ((OplusKeyguardPasswordViewController$onKeyboardCharListener$1) onKeyboardCharListener).onCharacter(1, "");
            return;
        }
        CharSequence charSequence = key.label;
        String string = charSequence == null ? null : adjustCase(charSequence).toString();
        if (string != null) {
            ((OplusKeyguardPasswordViewController$onKeyboardCharListener$1) this.mKeyboardCharListener).onCharacter(0, string);
        }
    }

    public void setCurrentCarDisplay(boolean z) {
        this.mCurrentCarDisplay = z;
    }

    public void setEndKeyBg(Drawable drawable) {
        if (drawable != null) {
            this.mEndKeyBg = drawable;
            invalidate();
        }
    }

    public void setGoTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.mGoTextColor = colorStateList;
            invalidate();
        }
    }

    public final void setIconPressed(int i, boolean z) {
        int iIntValue = ((Integer) ((ArrayList) this.mPrivateFlags).get(i)).intValue();
        this.mPrivateFlags.set(i, Integer.valueOf(z ? iIntValue | FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : iIntValue & (-16385)));
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.mItemTextColor = colorStateList;
            initState();
            invalidate();
        }
    }

    public void setKeyBackground(Drawable drawable) {
        if (drawable != null) {
            this.mKeyBackground = drawable;
            drawable.getPadding(this.mPadding);
            invalidate();
        }
    }

    public void setKeyTextColor(int i) {
        if (i != this.mKeyTextColor) {
            this.mKeyTextColor = i;
            invalidate();
        }
    }

    public void setKeyboard(SecurityKeyboard securityKeyboard) {
        if (this.mKeyboard != null) {
            showPreview(-1);
            dismissKeyPreview();
        }
        removeMessages();
        this.mKeyboard = securityKeyboard;
        this.mTransUpOffset = (int) (securityKeyboard.getKeyHeight() * 0.15d);
        List<SecurityKeyboard.Key> keys = this.mKeyboard.getKeys();
        this.mKeys = (SecurityKeyboard.Key[]) keys.toArray(new SecurityKeyboard.Key[keys.size()]);
        requestLayout();
        this.mKeyboardChanged = true;
        invalidateAllKeys();
        SecurityKeyboard.Key[] keyArr = this.mKeys;
        if (keyArr != null) {
            int length = keyArr.length;
            int iMin = 0;
            for (SecurityKeyboard.Key key : keyArr) {
                iMin += Math.min(key.width, key.height) + key.gap;
            }
            if (iMin >= 0 && length != 0) {
                int i = (int) ((iMin * 1.4f) / length);
                this.mProximityThreshold = i * i;
            }
        }
        this.mMiniKeyboardCache.clear();
        this.mRepeatKeyIndex = -1;
        this.mAbortKey = true;
    }

    public void setKeyboardType(int i) {
        Resources resources;
        int i2;
        this.mTypeface = Typeface.DEFAULT;
        this.mLowerLetterSize = getResources().getDimensionPixelOffset(com.android.systemui.R.dimen.sku_security_keyboard_lower_letter_text_size);
        this.mSpaceLabelSize = getResources().getDimensionPixelOffset(com.android.systemui.R.dimen.sku_security_keyboard_space_label_text_size);
        this.mNumberLetterSize = getResources().getDimensionPixelOffset(com.android.systemui.R.dimen.sku_security_keyboard_lower_letter_text_size);
        this.mEndLabelSize = getResources().getDimensionPixelOffset(com.android.systemui.R.dimen.sku_security_keyboard_end_label_text_size);
        this.mSpecialItemSize = getResources().getDimensionPixelOffset(com.android.systemui.R.dimen.sku_security_numeric_keyboard_special_text_size);
        this.mSymbolsLabelSize = getResources().getDimensionPixelOffset(com.android.systemui.R.dimen.sku_password_kbd_symbols_special_symbols_textSize);
        this.mSkipSymbolsLabelSize = getResources().getDimensionPixelOffset(com.android.systemui.R.dimen.sku_password_kbd_skip_symbols_key_labelSize);
        this.mLineWidth = getResources().getDimension(com.android.systemui.R.dimen.sku_password_numeric_keyboard_line_width);
        this.mSpecialSymbols = getResources().getStringArray(com.android.systemui.R.array.sku_numeric_keyboard_special_symbol);
        String[] stringArray = getResources().getStringArray(com.android.systemui.R.array.sku_need_translate_up_special_symbols);
        if (stringArray != null) {
            this.mTransUpSpecialSymbols.addAll(Arrays.asList(stringArray));
        }
        getContext();
        if (ScreenConfigUtil.isPad()) {
            this.mSpecialKeyWidth = getResources().getDimensionPixelSize(com.android.systemui.R.dimen.sku_pad_security_password_numeric_delete_dimen_keyWidth);
            this.mSpecialKeyHeight = getResources().getDimensionPixelSize(com.android.systemui.R.dimen.sku_pad_security_password_numeric_special_height);
            resources = getResources();
            i2 = com.android.systemui.R.dimen.sku_pad_security_numeric_keyboard_special_symbol_offset;
        } else if (ScreenConfigUtil.isFoldScreen(getContext())) {
            this.mSpecialKeyWidth = getResources().getDimensionPixelSize(com.android.systemui.R.dimen.sku_fold_security_password_numeric_delete_dimen_keyWidth);
            this.mSpecialKeyHeight = getResources().getDimensionPixelSize(com.android.systemui.R.dimen.sku_fold_security_password_numeric_special_height);
            resources = getResources();
            i2 = com.android.systemui.R.dimen.sku_fold_security_numeric_keyboard_special_symbol_offset;
        } else {
            this.mSpecialKeyWidth = getResources().getDimensionPixelSize(com.android.systemui.R.dimen.sku_security_password_numeric_delete_dimen_keyWidth);
            this.mSpecialKeyHeight = getResources().getDimensionPixelSize(com.android.systemui.R.dimen.sku_security_password_numeric_special_height);
            resources = getResources();
            i2 = com.android.systemui.R.dimen.sku_security_numeric_keyboard_special_symbol_offset;
        }
        this.mSpecialSymbolsOffset = resources.getDimensionPixelOffset(i2);
        this.mSpecialKeyWidth = (int) (SecurityKeyboard.getDensityScale(getContext()) * this.mSpecialKeyWidth);
        this.mSpecialKeyHeight = (int) (SecurityKeyboard.getDensityScale(getContext()) * this.mSpecialKeyHeight);
        this.mLineWidth = SecurityKeyboard.getDensityScale(getContext()) * this.mLineWidth;
        this.mSpecialSymbolsOffset = (int) (SecurityKeyboard.getDensityScale(getContext()) * this.mSpecialSymbolsOffset);
        this.mModifyPadding = getResources().getDimensionPixelOffset(com.android.systemui.R.dimen.sku_password_keyboard_car_mode_modify_padding);
        initState();
    }

    public void setKeyboardViewEnabled(boolean z) {
        this.mIsEnable = z;
    }

    public void setNewShifted(int i) {
        SecurityKeyboard securityKeyboard = this.mKeyboard;
        if (securityKeyboard != null) {
            securityKeyboard.setNewShifted(i);
            invalidateAllKeys();
        }
    }

    public void setOnKeyboardActionListener(OnKeyboardActionListener onKeyboardActionListener) {
        this.mKeyboardActionListener = onKeyboardActionListener;
    }

    public void setOnKeyboardCharListener(OnKeyboardCharListener onKeyboardCharListener) {
        this.mKeyboardCharListener = onKeyboardCharListener;
    }

    public void setPopupParent(View view) {
        this.mPopupParent = view;
    }

    public void setPreviewEnabled(boolean z) {
        this.mShowPreview = z;
    }

    public void setProximityCorrectionEnabled(boolean z) {
        this.mProximityCorrectOn = z;
    }

    public boolean setShifted(boolean z) {
        SecurityKeyboard securityKeyboard = this.mKeyboard;
        if (securityKeyboard == null || !securityKeyboard.setShifted(z)) {
            return false;
        }
        invalidateAllKeys();
        return true;
    }

    public void setSpecialItemBg(Drawable drawable) {
        if (drawable != null) {
            this.mSpecialItemBg = drawable;
            initState();
            invalidate();
        }
    }

    public void setSpecialKeyBg(Drawable drawable) {
        if (drawable != null) {
            this.mSpecialKeyBg = drawable;
            invalidate();
        }
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.mTextColor = colorStateList;
            invalidate();
        }
    }

    public void setVerticalCorrection(int i) {
    }

    public final void showKey(int i) {
        CharSequence charSequence;
        TextView textView;
        Typeface typeface;
        KeyboardPopupWindow keyboardPopupWindow = this.mPreviewPopup;
        SecurityKeyboard.Key[] keyArr = this.mKeys;
        if (i < 0 || i >= keyArr.length) {
            return;
        }
        SecurityKeyboard.Key key = keyArr[i];
        Drawable drawable = key.icon;
        TextView textView2 = this.mPreviewText;
        if (drawable != null) {
            Drawable drawable2 = key.iconPreview;
            if (drawable2 != null) {
                drawable = drawable2;
            }
            textView2.setCompoundDrawables(null, null, null, drawable);
            this.mPreviewText.setText((CharSequence) null);
        } else {
            textView2.setCompoundDrawables(null, null, null, null);
            TextView textView3 = this.mPreviewText;
            if (this.mInMultiTap) {
                this.mPreviewLabel.setLength(0);
                StringBuilder sb = this.mPreviewLabel;
                int[] iArr = key.codes;
                int i2 = this.mTapCount;
                if (i2 < 0) {
                    i2 = 0;
                }
                sb.append((char) iArr[i2]);
                charSequence = this.mPreviewLabel;
            } else {
                charSequence = key.label;
            }
            textView3.setText(adjustCase(charSequence));
            if (key.label.length() <= 1 || key.codes.length >= 2) {
                this.mPreviewText.setTextSize(0, this.mPreviewTextSizeLarge);
                textView = this.mPreviewText;
                typeface = this.mTypeface;
            } else {
                this.mPreviewText.setTextSize(0, this.mKeyTextSize);
                textView = this.mPreviewText;
                typeface = Typeface.DEFAULT_BOLD;
            }
            textView.setTypeface(typeface);
        }
        this.mPreviewText.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int i3 = this.mPreviewWidth;
        int i4 = this.mPreviewHeight;
        ViewGroup.LayoutParams layoutParams = this.mPreviewText.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i3;
            layoutParams.height = i4;
        }
        this.mPopupPreviewX = getPaddingLeft() + (((key.width / 2) + key.x) - (this.mPreviewWidth / 2));
        this.mPopupPreviewY = (key.y - i4) + this.mPreviewOffset;
        removeMessages(2);
        getLocationInWindow(this.mCoordinates);
        int[] iArr2 = this.mCoordinates;
        iArr2[0] = iArr2[0] + this.mMiniKeyboardOffsetX;
        iArr2[1] = iArr2[1] + this.mMiniKeyboardOffsetY;
        this.mPreviewText.getBackground().setState(key.popupResId != 0 ? LONG_PRESSABLE_STATE_SET : View.EMPTY_STATE_SET);
        int i5 = this.mPopupPreviewX;
        int[] iArr3 = this.mCoordinates;
        this.mPopupPreviewX = i5 + iArr3[0];
        this.mPopupPreviewY += iArr3[1];
        getLocationOnScreen(iArr3);
        if (this.mPopupPreviewY + this.mCoordinates[1] < 0) {
            int i6 = key.x + key.width;
            int width = getWidth() / 2;
            int i7 = this.mPopupPreviewX;
            int i8 = (int) (key.width * 2.5d);
            this.mPopupPreviewX = i6 <= width ? i7 + i8 : i7 - i8;
            this.mPopupPreviewY += i4;
        }
        if (keyboardPopupWindow.mIsShowing) {
            keyboardPopupWindow.update(this.mPopupPreviewX, this.mPopupPreviewY, i3, i4, false);
        } else {
            keyboardPopupWindow.setWidth(i3);
            keyboardPopupWindow.setHeight(i4);
            keyboardPopupWindow.showAtLocation(this.mPopupParent, 0, this.mPopupPreviewX, this.mPopupPreviewY);
        }
        this.mPreviewText.setVisibility(0);
    }

    public final void showPreview(int i) {
        int i2 = this.mCurrentKeyIndex;
        KeyboardPopupWindow keyboardPopupWindow = this.mPreviewPopup;
        this.mCurrentKeyIndex = i;
        SecurityKeyboard.Key[] keyArr = this.mKeys;
        boolean z = false;
        if (i2 != i) {
            if (i2 != -1 && keyArr.length > i2) {
                SecurityKeyboard.Key key = keyArr[i2];
                key.onReleased(i == -1);
                invalidateKey(i2);
                int i3 = key.codes[0];
                sendAccessibilityEventForUnicodeCharacter(256, i3);
                sendAccessibilityEventForUnicodeCharacter(OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS, i3);
            }
            int i4 = this.mCurrentKeyIndex;
            if (i4 != -1 && keyArr.length > i4) {
                SecurityKeyboard.Key key2 = keyArr[i4];
                key2.pressed = !key2.pressed;
                Drawable drawable = key2.icon;
                if (drawable != null) {
                    drawable.setState(key2.getCurrentDrawableState());
                }
                invalidateKey(this.mCurrentKeyIndex);
                int i5 = key2.codes[0];
                sendAccessibilityEventForUnicodeCharacter(128, i5, key2);
                sendAccessibilityEventForUnicodeCharacter(32768, i5, key2);
            }
        }
        int i6 = this.mCurrentKeyIndex;
        AnonymousClass2 anonymousClass2 = this.mHandler;
        if (anonymousClass2 == null) {
            Log.d("SecurityKeyboardView", "handler is null");
        } else if (i6 == -1) {
            Log.d("SecurityKeyboardView", "handler isn't null and keyIndex is -1");
            AnonymousClass2 anonymousClass22 = this.mHandler;
            anonymousClass22.sendMessageDelayed(anonymousClass22.obtainMessage(2), 75L);
        } else {
            SecurityKeyboard.Key key3 = this.mKeys[i6];
            int i7 = key3.codes[0];
            if (key3.label == null || i7 == -1 || i7 == -5 || i7 == -2 || i7 == 10 || i7 == 32 || i7 == -6 || i7 == -7) {
                anonymousClass2.sendMessageDelayed(anonymousClass2.obtainMessage(2), 75L);
            } else {
                z = true;
            }
        }
        if (i2 != this.mCurrentKeyIndex && this.mShowPreview && z) {
            removeMessages(1);
            if (keyboardPopupWindow.mIsShowing && i == -1) {
                AnonymousClass2 anonymousClass23 = this.mHandler;
                anonymousClass23.sendMessageDelayed(anonymousClass23.obtainMessage(2), 75L);
            }
            if (i != -1) {
                if (keyboardPopupWindow.mIsShowing) {
                    this.mPreviewText.getVisibility();
                }
                showKey(i);
            }
        }
    }

    public final void updateSpecialKeySize(boolean z) {
        Resources resources;
        int i;
        if (z) {
            this.mSpecialSymbolsOffset = this.mModifyPadding;
            getContext();
            if (ScreenConfigUtil.isPad()) {
                resources = getResources();
                i = com.android.systemui.R.dimen.sku_pad_security_password_numeric_delete_dimen_keyWidth;
            } else if (ScreenConfigUtil.isFoldScreen(getContext())) {
                resources = getResources();
                i = com.android.systemui.R.dimen.sku_fold_security_password_numeric_delete_dimen_keyWidth;
            } else {
                resources = getResources();
                i = com.android.systemui.R.dimen.sku_security_password_numeric_delete_dimen_keyWidth;
            }
            this.mSpecialKeyWidth = resources.getDimensionPixelSize(i);
            this.mSpecialKeyWidth = (int) (SecurityKeyboard.getDensityScale(getContext()) * this.mSpecialKeyWidth);
            this.mSpecialSymbolsOffset = (int) (SecurityKeyboard.getDensityScale(getContext()) * this.mSpecialSymbolsOffset);
            this.mSpecialKeyWidth = (int) (this.mSpecialKeyWidth * this.mKeyboard.mScaleWidthFactor);
        }
    }

    public final void sendAccessibilityEventForUnicodeCharacter(int i, int i2) {
        Context context;
        int i3;
        String string;
        AccessibilityManager accessibilityManager = this.mAccessibilityManager;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i);
        onInitializeAccessibilityEvent(accessibilityEventObtain);
        if (i2 != 10) {
            switch (i2) {
                case -6:
                    context = getContext();
                    i3 = com.android.systemui.R.string.sku_keyboardview_keycode_alt;
                    break;
                case ShellTaskOrganizer.TASK_LISTENER_TYPE_FREEFORM /* -5 */:
                    context = getContext();
                    i3 = com.android.systemui.R.string.sku_keyboardview_keycode_delete;
                    break;
                case ShellTaskOrganizer.TASK_LISTENER_TYPE_PIP /* -4 */:
                    context = getContext();
                    i3 = com.android.systemui.R.string.sku_keyboardview_keycode_done;
                    break;
                case -3:
                    context = getContext();
                    i3 = com.android.systemui.R.string.sku_keyboardview_keycode_cancel;
                    break;
                case -2:
                    context = getContext();
                    i3 = com.android.systemui.R.string.sku_keyboardview_keycode_mode_change;
                    break;
                case -1:
                    context = getContext();
                    i3 = com.android.systemui.R.string.sku_keyboardview_keycode_shift;
                    break;
                default:
                    string = String.valueOf((char) i2);
                    break;
            }
            accessibilityEventObtain.getText().add(string);
            this.mAccessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
        context = getContext();
        i3 = com.android.systemui.R.string.sku_keyboardview_keycode_enter;
        string = context.getString(i3);
        accessibilityEventObtain.getText().add(string);
        this.mAccessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
    }

    public SecurityKeyboardView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, com.android.systemui.R.style.SkuSecurityKeyboardView);
    }

    public SecurityKeyboardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.android.systemui.R.attr.SkuSecurityKeyboardViewStyle);
    }
}
