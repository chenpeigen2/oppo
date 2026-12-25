package com.coui.appcompat.checkbox;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewDebug;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.dialog.COUISecurityAlertDialogBuilder;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.state.COUIMaskRippleDrawable;
import com.coui.appcompat.state.COUIStateEffectDrawable;
import com.coui.appcompat.uiutil.COUIWorkHandler;
import com.heytap.accessory.constant.AFConstants;
import com.support.appcompat.R$styleable;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUICheckBox extends AppCompatButton implements Checkable {
    public static final int[] ALLSELECT_SET;
    public static final Rect BUTTON_DRAWABLE_BOUNDS;
    public static final boolean COUI_DEBUG;
    public static final int[] PARTSELECT_SET;
    public AccessibilityManager mAccessibilityManager;
    public final AtomicBoolean mAsyncLock;
    public boolean mBroadcasting;
    public Drawable mButtonDrawable;
    public int mButtonResource;
    public final int mDrawableTextMargin;
    public final COUIMaskRippleDrawable mMaskRippleDrawable;
    public OnStateChangeListener mOnStateChangeListener;
    public int mPendingState;
    public int mState;
    public final COUIStateEffectDrawable mStateEffectBackground;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LoadDrawableRunnable implements Runnable {
        public AttributeSet mAttrs;
        public int mDefStyle;
        public WeakReference mWeakCheckbox;

        @Override // java.lang.Runnable
        public final void run() throws Resources.NotFoundException {
            COUICheckBox cOUICheckBox = (COUICheckBox) this.mWeakCheckbox.get();
            if (cOUICheckBox != null && cOUICheckBox.mAsyncLock.compareAndSet(false, true)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean z = COUICheckBox.COUI_DEBUG;
                if (z) {
                    Log.d("COUICheckBox", "runnable run, current thread = " + Thread.currentThread() + " start time = " + jCurrentTimeMillis);
                }
                TypedArray typedArrayObtainStyledAttributes = cOUICheckBox.getContext().obtainStyledAttributes(this.mAttrs, R$styleable.COUICheckBox, this.mDefStyle, 0);
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
                if (drawable != null) {
                    if (Looper.getMainLooper() == Looper.myLooper()) {
                        COUICheckBox.access$200(cOUICheckBox, drawable);
                    } else {
                        COUICheckBox$LoadDrawableRunnable$$ExternalSyntheticLambda0 cOUICheckBox$LoadDrawableRunnable$$ExternalSyntheticLambda0 = new COUICheckBox$LoadDrawableRunnable$$ExternalSyntheticLambda0();
                        cOUICheckBox$LoadDrawableRunnable$$ExternalSyntheticLambda0.f$0 = cOUICheckBox;
                        cOUICheckBox$LoadDrawableRunnable$$ExternalSyntheticLambda0.f$1 = drawable;
                        VarHandle.storeStoreFence();
                        cOUICheckBox.postOnAnimation(cOUICheckBox$LoadDrawableRunnable$$ExternalSyntheticLambda0);
                    }
                }
                if (z) {
                    Log.d("COUICheckBox", "end time = " + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnStateChangeListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new AnonymousClass1();
        public int mState;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.coui.appcompat.checkbox.COUICheckBox$SavedState$1, reason: invalid class name */
        public final class AnonymousClass1 implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.mState = 0;
                savedState.mState = ((Integer) parcel.readValue(null)).intValue();
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("CompoundButton.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" state=");
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.mState, "}", sb);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Integer.valueOf(this.mState));
        }
    }

    static {
        COUI_DEBUG = COUILog.LOG_DEBUG || Log.isLoggable("COUICheckBox", 3);
        ALLSELECT_SET = new int[]{R.attr.coui_state_allSelect};
        PARTSELECT_SET = new int[]{R.attr.coui_state_partSelect};
        BUTTON_DRAWABLE_BOUNDS = new Rect();
    }

    public COUICheckBox(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.mAsyncLock = new AtomicBoolean(false);
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICheckBox, i, 0);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        int integer = typedArrayObtainStyledAttributes.getInteger(2, 0);
        this.mPendingState = integer;
        if (COUI_DEBUG) {
            StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("asyncLoad = ", " drawable check = ", z);
            sbM.append(resourceId == R.drawable.coui_checkbox_state);
            sbM.append(" thread check = ");
            ChildHelper$$ExternalSyntheticOutline0.m("COUICheckBox", sbM, Looper.getMainLooper() == Looper.myLooper());
        }
        if (z && resourceId == R.drawable.coui_checkbox_state && Looper.getMainLooper() == Looper.myLooper()) {
            LoadDrawableRunnable loadDrawableRunnable = new LoadDrawableRunnable();
            loadDrawableRunnable.mWeakCheckbox = new WeakReference(this);
            loadDrawableRunnable.mAttrs = attributeSet;
            loadDrawableRunnable.mDefStyle = i;
            VarHandle.storeStoreFence();
            COUIWorkHandler.getInstance().start(loadDrawableRunnable);
            postDelayed(loadDrawableRunnable, 100L);
            configDefaultDrawable(this.mPendingState);
        } else {
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
            if (drawable != null) {
                setButtonDrawable(drawable);
                this.mPendingState = -1;
                setState(integer);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        if (attributeSet != null) {
            attributeSet.getStyleAttribute();
        }
        COUIMaskRippleDrawable cOUIMaskRippleDrawable = new COUIMaskRippleDrawable(getContext());
        this.mMaskRippleDrawable = cOUIMaskRippleDrawable;
        cOUIMaskRippleDrawable.setCircleRippleMask(COUIMaskRippleDrawable.getMaskRippleRadiusByType(1, getContext()));
        Drawable[] drawableArr = new Drawable[2];
        drawableArr[0] = getBackground() == null ? new ColorDrawable(0) : getBackground();
        drawableArr[1] = this.mMaskRippleDrawable;
        COUIStateEffectDrawable cOUIStateEffectDrawable = new COUIStateEffectDrawable(drawableArr);
        this.mStateEffectBackground = cOUIStateEffectDrawable;
        super.setBackground(cOUIStateEffectDrawable);
        setForceDarkAllowed(false);
        this.mDrawableTextMargin = getContext().getResources().getDimensionPixelSize(R.dimen.coui_checkbox_margin_between_text_drawable);
    }

    public static void access$200(COUICheckBox cOUICheckBox, Drawable drawable) throws Resources.NotFoundException {
        cOUICheckBox.setButtonDrawable(drawable);
        int i = cOUICheckBox.mPendingState;
        if (i == 1) {
            drawable.setState(PARTSELECT_SET);
        } else if (i == 2) {
            drawable.setState(ALLSELECT_SET);
        }
        drawable.jumpToCurrentState();
        int i2 = cOUICheckBox.mPendingState;
        cOUICheckBox.mPendingState = -1;
        cOUICheckBox.setState(i2);
    }

    private CharSequence getButtonStateDescription() {
        int i = this.mState;
        return i == 2 ? getContext().getResources().getString(R.string.coui_accessibility_checked) : i == 0 ? getContext().getResources().getString(R.string.coui_accessibility_unchecked) : getContext().getResources().getString(R.string.coui_accessibility_partchecked);
    }

    public final void configDefaultDrawable(int i) throws Resources.NotFoundException {
        int i2 = i != 0 ? i != 1 ? i != 2 ? -1 : isEnabled() ? R.drawable.coui_btn_check_on_normal : R.drawable.coui_btn_check_on_disabled : isEnabled() ? R.drawable.coui_btn_part_check_on_normal : R.drawable.coui_btn_part_check_on_disabled : isEnabled() ? R.drawable.coui_btn_check_off_normal : R.drawable.coui_btn_check_off_disabled;
        if (i2 != -1) {
            setButtonDrawable(i2);
        }
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (isEnabled() && motionEvent.getActionMasked() == 9) {
            setHovered(true);
        }
        if (motionEvent.getActionMasked() == 10) {
            setHovered(false);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Drawable drawable = this.mButtonDrawable;
        if (drawable != null) {
            int gravity = getGravity() & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int height = gravity != 16 ? gravity != 80 ? 0 : getHeight() - intrinsicHeight : (getHeight() - intrinsicHeight) / 2;
            BUTTON_DRAWABLE_BOUNDS.set(getLayoutDirection() == 1 ? (getWidth() - intrinsicWidth) - getPaddingRight() : getPaddingLeft(), height, getLayoutDirection() == 1 ? getWidth() - getPaddingRight() : intrinsicWidth + getPaddingLeft(), intrinsicHeight + height);
        }
        if (isFocusable() || isClickable()) {
            this.mMaskRippleDrawable.setDrawableEnabled(true);
        } else {
            this.mMaskRippleDrawable.setDrawableEnabled(false);
        }
        this.mStateEffectBackground.setBounds(BUTTON_DRAWABLE_BOUNDS);
        super.draw(canvas);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.mButtonDrawable != null) {
            this.mButtonDrawable.setState(getDrawableState());
            invalidate();
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "android.widget.CompoundButton";
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingLeft() {
        Drawable drawable;
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        if (getLayoutDirection() == 1 || (drawable = this.mButtonDrawable) == null) {
            return compoundPaddingLeft;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth() + compoundPaddingLeft;
        return !TextUtils.isEmpty(getText()) ? intrinsicWidth + this.mDrawableTextMargin : intrinsicWidth;
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingRight() {
        Drawable drawable;
        int compoundPaddingRight = super.getCompoundPaddingRight();
        if (getLayoutDirection() != 1 || (drawable = this.mButtonDrawable) == null) {
            return compoundPaddingRight;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth() + compoundPaddingRight;
        return !TextUtils.isEmpty(getText()) ? intrinsicWidth + this.mDrawableTextMargin : intrinsicWidth;
    }

    @ViewDebug.ExportedProperty
    public int getState() {
        return this.mState;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return getState() == 2;
    }

    @Override // android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.mButtonDrawable;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (getState() == 1) {
            Button.mergeDrawableStates(iArrOnCreateDrawableState, PARTSELECT_SET);
        }
        if (getState() == 2) {
            Button.mergeDrawableStates(iArrOnCreateDrawableState, ALLSELECT_SET);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Drawable drawable = this.mButtonDrawable;
        if (drawable != null) {
            Rect rect = BUTTON_DRAWABLE_BOUNDS;
            drawable.setBounds(rect);
            drawable.draw(canvas);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(rect.left, rect.top, rect.right, rect.bottom);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (this.mState == 2) {
            accessibilityEvent.setChecked(true);
        } else {
            accessibilityEvent.setChecked(false);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCheckable(true);
        if (this.mState == 2) {
            accessibilityNodeInfo.setChecked(true);
        } else {
            accessibilityNodeInfo.setChecked(false);
        }
        accessibilityNodeInfo.setClassName("android.widget.CompoundButton");
        accessibilityNodeInfo.setStateDescription(getButtonStateDescription());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) throws Resources.NotFoundException {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setState(savedState.mState);
        requestLayout();
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.mState = 0;
        savedState.mState = getState();
        return savedState;
    }

    @Override // android.view.View
    public final boolean performClick() throws Resources.NotFoundException {
        toggle();
        return super.performClick();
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

    public void setButtonDrawable(Drawable drawable) {
        if (drawable != null) {
            Drawable drawable2 = this.mButtonDrawable;
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.mButtonDrawable);
            }
            drawable.setCallback(this);
            drawable.setState(getDrawableState());
            drawable.setVisible(getVisibility() == 0, false);
            this.mButtonDrawable = drawable;
            drawable.setState(null);
            setMinHeight(this.mButtonDrawable.getIntrinsicHeight());
        }
        refreshDrawableState();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) throws Resources.NotFoundException {
        if (z) {
            setState(2);
        } else {
            setState(0);
        }
    }

    public void setOnStateChangeListener(OnStateChangeListener onStateChangeListener) {
        this.mOnStateChangeListener = onStateChangeListener;
    }

    public void setState(int i) throws Resources.NotFoundException {
        if (this.mPendingState != -1) {
            this.mPendingState = i;
            configDefaultDrawable(i);
            return;
        }
        if (this.mState != i) {
            this.mState = i;
            refreshDrawableState();
            if (this.mBroadcasting) {
                return;
            }
            this.mBroadcasting = true;
            OnStateChangeListener onStateChangeListener = this.mOnStateChangeListener;
            if (onStateChangeListener != null) {
                int i2 = this.mState;
                COUISecurityAlertDialogBuilder cOUISecurityAlertDialogBuilder = ((COUISecurityAlertDialogBuilder.AnonymousClass3) onStateChangeListener).this$0;
                boolean z = i2 == 2;
                cOUISecurityAlertDialogBuilder.mIsChecked = z;
                COUISecurityAlertDialogBuilder.OnSelectedListener onSelectedListener = cOUISecurityAlertDialogBuilder.mOnSelectedListener;
                if (onSelectedListener != null) {
                    onSelectedListener.onSelected(0, z);
                }
            }
            this.mBroadcasting = false;
            if (getImportantForAccessibility() == 0) {
                setImportantForAccessibility(1);
            }
            if (this.mAccessibilityManager == null) {
                this.mAccessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
            }
            if (this.mAccessibilityManager.isEnabled()) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(2048);
                accessibilityEventObtain.setContentChangeTypes(64);
                sendAccessibilityEventUnchecked(accessibilityEventObtain);
            }
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() throws Resources.NotFoundException {
        setState(this.mState >= 2 ? 0 : 2);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.mButtonDrawable;
    }

    public void setButtonDrawable(int i) throws Resources.NotFoundException {
        Drawable drawable;
        if (i == 0 || i != this.mButtonResource) {
            this.mButtonResource = i;
            if (i != 0) {
                Resources resources = getResources();
                int i2 = this.mButtonResource;
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
                drawable = resources.getDrawable(i2, theme);
            } else {
                drawable = null;
            }
            setButtonDrawable(drawable);
        }
    }

    public COUICheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.couiCheckBoxStyle);
    }

    public COUICheckBox(Context context) {
        this(context, null);
    }
}
