package com.oplus.securitykeyboardui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.IBinder;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class KeyboardPopupWindow extends PopupWindow {
    public static final int[] ABOVE_ANCHOR_STATE_SET = {R.attr.state_above_anchor};
    public boolean mAboveAnchor;
    public boolean mAllowScrollingAnchorParent;
    public WeakReference mAnchor;
    public int mAnchorXoff;
    public int mAnchorYoff;
    public int mAnchoredGravity;
    public int mAnimationStyle;
    public boolean mAttachedInDecor;
    public boolean mAttachedInDecorSet;
    public Drawable mBackground;
    public boolean mClipToScreen;
    public boolean mClippingEnabled;
    public View mContentView;
    public Context mContext;
    public final int[] mDrawingLocation;
    public float mElevation;
    public boolean mFocusable;
    public int mHeight;
    public int mHeightMode;
    public boolean mIgnoreCheekPress;
    public int mInputMethodMode;
    public boolean mIsDropdown;
    public boolean mIsShowing;
    public int mLastHeight;
    public int mLastWidth;
    public boolean mLayoutInScreen;
    public boolean mLayoutInsetDecor;
    public boolean mNotTouchModal;
    public OnPreInvokePopupListener mOnPreInvokePopupListener;
    public final AnonymousClass1 mOnScrollChangedListener;
    public boolean mOutsideTouchable;
    public final boolean mOverlapAnchor;
    public int mPopupHeight;
    public View mPopupView;
    public boolean mPopupViewInitialLayoutDirectionInherited;
    public int mPopupWidth;
    public final int[] mScreenLocation;
    public int mSoftInputMode;
    public int mSplitTouchEnabled;
    public final Rect mTempRect;
    public View.OnTouchListener mTouchInterceptor;
    public boolean mTouchable;
    public int mWidth;
    public int mWidthMode;
    public int mWindowLayoutType;
    public WindowManager mWindowManager;

    /* renamed from: com.oplus.securitykeyboardui.KeyboardPopupWindow$1, reason: invalid class name */
    public final class AnonymousClass1 implements ViewTreeObserver.OnScrollChangedListener {
        public /* synthetic */ KeyboardPopupWindow this$0;

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public final void onScrollChanged() {
            View view;
            WeakReference weakReference = this.this$0.mAnchor;
            View view2 = weakReference != null ? (View) weakReference.get() : null;
            if (view2 == null || (view = this.this$0.mPopupView) == null) {
                return;
            }
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) view.getLayoutParams();
            KeyboardPopupWindow keyboardPopupWindow = this.this$0;
            keyboardPopupWindow.updateAboveAnchorOverride(keyboardPopupWindow.findDropDownPosition(view2, layoutParams, keyboardPopupWindow.mAnchorXoff, keyboardPopupWindow.mAnchorYoff, keyboardPopupWindow.mAnchoredGravity));
            this.this$0.update(layoutParams.x, layoutParams.y, -1, -1, true);
        }
    }

    public interface OnDismissListener {
    }

    public interface OnPreInvokePopupListener {
    }

    public final class PopupViewContainer extends FrameLayout {
        public PopupViewContainer(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
            KeyEvent.DispatcherState keyDispatcherState;
            if (keyEvent.getKeyCode() == 4 && getKeyDispatcherState() != null) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() != 1 || (keyDispatcherState = getKeyDispatcherState()) == null || !keyDispatcherState.isTracking(keyEvent) || keyEvent.isCanceled()) {
                    return super.dispatchKeyEvent(keyEvent);
                }
                KeyboardPopupWindow.this.dismiss();
                return true;
            }
            return super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup, android.view.View
        public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
            View.OnTouchListener onTouchListener = KeyboardPopupWindow.this.mTouchInterceptor;
            if (onTouchListener == null || !onTouchListener.onTouch(this, motionEvent)) {
                return super.dispatchTouchEvent(motionEvent);
            }
            return true;
        }

        @Override // android.view.ViewGroup, android.view.View
        public final int[] onCreateDrawableState(int i) {
            if (!KeyboardPopupWindow.this.mAboveAnchor) {
                return super.onCreateDrawableState(i);
            }
            int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
            View.mergeDrawableStates(iArrOnCreateDrawableState, KeyboardPopupWindow.ABOVE_ANCHOR_STATE_SET);
            return iArrOnCreateDrawableState;
        }

        @Override // android.view.View
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if ((motionEvent.getAction() != 0 || (x >= 0 && x < getWidth() && y >= 0 && y < getHeight())) && motionEvent.getAction() != 4) {
                return super.onTouchEvent(motionEvent);
            }
            KeyboardPopupWindow.this.dismiss();
            return true;
        }

        @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
        public final void sendAccessibilityEvent(int i) {
            View view = KeyboardPopupWindow.this.mContentView;
            if (view != null) {
                view.sendAccessibilityEvent(i);
            } else {
                super.sendAccessibilityEvent(i);
            }
        }
    }

    public KeyboardPopupWindow(Context context, AttributeSet attributeSet, int i, int i2) {
        this.mInputMethodMode = 0;
        this.mSoftInputMode = 1;
        this.mTouchable = true;
        this.mOutsideTouchable = false;
        this.mClippingEnabled = true;
        this.mSplitTouchEnabled = -1;
        this.mAllowScrollingAnchorParent = true;
        this.mLayoutInsetDecor = false;
        this.mAttachedInDecor = true;
        this.mAttachedInDecorSet = false;
        this.mDrawingLocation = new int[2];
        this.mScreenLocation = new int[2];
        this.mTempRect = new Rect();
        this.mWindowLayoutType = 1000;
        this.mIgnoreCheekPress = false;
        this.mAnimationStyle = -1;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnScrollChangedListener = anonymousClass1;
        this.mOnPreInvokePopupListener = null;
        this.mContext = context;
        this.mWindowManager = (WindowManager) context.getSystemService("window");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SkuPopupWindow, i, i2);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.SkuPopupWindowCompat, i, i2);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        this.mElevation = typedArrayObtainStyledAttributes2.getDimension(1, 0.0f);
        this.mOverlapAnchor = typedArrayObtainStyledAttributes.getBoolean(2, false);
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
        this.mAnimationStyle = resourceId != 2132017223 ? resourceId : -1;
        typedArrayObtainStyledAttributes2.recycle();
        typedArrayObtainStyledAttributes.recycle();
        setBackgroundDrawable(drawable);
    }

    public final int computeAnimationResource() {
        int i = this.mAnimationStyle;
        if (i != -1) {
            return i;
        }
        if (this.mIsDropdown) {
            return this.mAboveAnchor ? com.android.systemui.R.style.Animation_sku_DropDownUp : com.android.systemui.R.style.Animation_sku_DropDownDown;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b A[PHI: r3
  0x001b: PHI (r3v3 int) = (r3v2 int), (r3v20 int) binds: [B:11:0x0019, B:8:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int computeFlags(int r3) {
        /*
            r2 = this;
            r0 = -8815129(0xffffffffff797de7, float:-3.316315E38)
            r3 = r3 & r0
            boolean r0 = r2.mIgnoreCheekPress
            if (r0 == 0) goto Lc
            r0 = 32768(0x8000, float:4.5918E-41)
            r3 = r3 | r0
        Lc:
            boolean r0 = r2.mFocusable
            int r1 = r2.mInputMethodMode
            if (r0 != 0) goto L18
            r3 = r3 | 8
            r0 = 1
            if (r1 != r0) goto L1e
            goto L1b
        L18:
            r0 = 2
            if (r1 != r0) goto L1e
        L1b:
            r0 = 131072(0x20000, float:1.83671E-40)
            r3 = r3 | r0
        L1e:
            boolean r0 = r2.mTouchable
            if (r0 != 0) goto L24
            r3 = r3 | 16
        L24:
            boolean r0 = r2.mOutsideTouchable
            if (r0 == 0) goto L2b
            r0 = 262144(0x40000, float:3.67342E-40)
            r3 = r3 | r0
        L2b:
            boolean r0 = r2.mClippingEnabled
            if (r0 != 0) goto L31
            r3 = r3 | 512(0x200, float:7.17E-43)
        L31:
            boolean r0 = r2.isSplitTouchEnabled()
            if (r0 == 0) goto L3a
            r0 = 8388608(0x800000, float:1.1754944E-38)
            r3 = r3 | r0
        L3a:
            boolean r0 = r2.mLayoutInScreen
            if (r0 == 0) goto L40
            r3 = r3 | 256(0x100, float:3.59E-43)
        L40:
            boolean r0 = r2.mLayoutInsetDecor
            if (r0 == 0) goto L47
            r0 = 65536(0x10000, float:9.1835E-41)
            r3 = r3 | r0
        L47:
            boolean r0 = r2.mNotTouchModal
            if (r0 == 0) goto L4d
            r3 = r3 | 32
        L4d:
            boolean r2 = r2.mAttachedInDecor
            if (r2 == 0) goto L55
            r2 = 1073741824(0x40000000, float:2.0)
            r2 = r2 | r3
            return r2
        L55:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.securitykeyboardui.KeyboardPopupWindow.computeFlags(int):int");
    }

    public final WindowManager.LayoutParams createPopupLayout(IBinder iBinder) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        int i = this.mWidth;
        this.mLastWidth = i;
        layoutParams.width = i;
        int i2 = this.mHeight;
        this.mLastHeight = i2;
        layoutParams.height = i2;
        Drawable drawable = this.mBackground;
        layoutParams.format = drawable != null ? drawable.getOpacity() : -3;
        layoutParams.flags = computeFlags(layoutParams.flags);
        layoutParams.type = this.mWindowLayoutType;
        layoutParams.token = iBinder;
        layoutParams.softInputMode = this.mSoftInputMode;
        layoutParams.setTitle("PopupWindow:" + Integer.toHexString(hashCode()));
        return layoutParams;
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        if (!this.mIsShowing || this.mPopupView == null) {
            return;
        }
        this.mIsShowing = false;
        unregisterForScrollChanged();
        try {
            this.mWindowManager.removeViewImmediate(this.mPopupView);
        } finally {
            View view = this.mPopupView;
            View view2 = this.mContentView;
            if (view != view2 && (view instanceof ViewGroup)) {
                ((ViewGroup) view).removeView(view2);
            }
            this.mPopupView = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r20v9 */
    public final boolean findDropDownPosition(View view, WindowManager.LayoutParams layoutParams, int i, int i2, int i3) {
        boolean z;
        boolean z2;
        ?? r20;
        int height = view.getHeight();
        int width = view.getWidth();
        int i4 = this.mOverlapAnchor ? i2 - height : i2;
        view.getLocationInWindow(this.mDrawingLocation);
        int[] iArr = this.mDrawingLocation;
        layoutParams.x = iArr[0] + i;
        layoutParams.y = iArr[1] + height + i4;
        int absoluteGravity = Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7;
        if (absoluteGravity == 5) {
            layoutParams.x -= this.mPopupWidth - width;
        }
        layoutParams.gravity = 51;
        view.getLocationOnScreen(this.mScreenLocation);
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        int i5 = this.mScreenLocation[1] + height + i4;
        View rootView = view.getRootView();
        if (i5 + this.mPopupHeight > rect.bottom || (layoutParams.x + this.mPopupWidth) - rootView.getWidth() > 0) {
            if (this.mAllowScrollingAnchorParent) {
                int scrollX = view.getScrollX();
                int scrollY = view.getScrollY();
                z = false;
                view.requestRectangleOnScreen(new Rect(scrollX, scrollY, this.mPopupWidth + scrollX + i, this.mPopupHeight + scrollY + height + i4), true);
            } else {
                z = false;
            }
            view.getLocationInWindow(this.mDrawingLocation);
            int[] iArr2 = this.mDrawingLocation;
            int i6 = iArr2[z ? 1 : 0] + i;
            layoutParams.x = i6;
            layoutParams.y = iArr2[1] + height + i4;
            if (absoluteGravity == 5) {
                layoutParams.x = i6 - (this.mPopupWidth - width);
            }
            view.getLocationOnScreen(this.mScreenLocation);
            int i7 = rect.bottom;
            int i8 = this.mScreenLocation[1];
            z2 = ((i7 - i8) - height) - i4 < (i8 - i4) - rect.top ? true : z ? 1 : 0;
            if (z2) {
                layoutParams.gravity = 83;
                layoutParams.y = (rootView.getHeight() - this.mDrawingLocation[1]) + i4;
                r20 = z;
            } else {
                layoutParams.y = this.mDrawingLocation[1] + height + i4;
                r20 = z;
            }
        } else {
            r20 = 0;
            z2 = false;
        }
        if (this.mClipToScreen) {
            int i9 = rect.right;
            int i10 = rect.left;
            int i11 = i9 - i10;
            int i12 = layoutParams.x;
            int i13 = layoutParams.width;
            int i14 = i12 + i13;
            if (i14 > i11) {
                layoutParams.x = i12 - (i14 - i11);
            }
            if (layoutParams.x < i10) {
                layoutParams.x = i10;
                layoutParams.width = Math.min(i13, i11);
            }
            if (z2) {
                int i15 = (this.mScreenLocation[1] + i4) - this.mPopupHeight;
                if (i15 < 0) {
                    layoutParams.y += i15;
                }
            } else {
                layoutParams.y = Math.max(layoutParams.y, rect.top);
            }
        }
        layoutParams.gravity |= 268435456;
        int[] iArr3 = this.mDrawingLocation;
        int i16 = iArr3[r20];
        int i17 = iArr3[1];
        return z2;
    }

    @Override // android.widget.PopupWindow
    public int getAnimationStyle() {
        return this.mAnimationStyle;
    }

    @Override // android.widget.PopupWindow
    public Drawable getBackground() {
        return this.mBackground;
    }

    @Override // android.widget.PopupWindow
    public View getContentView() {
        return this.mContentView;
    }

    @Override // android.widget.PopupWindow
    public float getElevation() {
        return this.mElevation;
    }

    @Override // android.widget.PopupWindow
    public int getHeight() {
        return this.mHeight;
    }

    @Override // android.widget.PopupWindow
    public int getInputMethodMode() {
        return this.mInputMethodMode;
    }

    @Override // android.widget.PopupWindow
    public final int getMaxAvailableHeight(View view, int i, boolean z) {
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        int[] iArr = this.mDrawingLocation;
        view.getLocationOnScreen(iArr);
        int i2 = rect.bottom;
        if (z) {
            i2 = view.getContext().getResources().getDisplayMetrics().heightPixels;
        }
        int iMax = Math.max((i2 - (view.getHeight() + iArr[1])) - i, (iArr[1] - rect.top) + i);
        Drawable drawable = this.mBackground;
        if (drawable == null) {
            return iMax;
        }
        drawable.getPadding(this.mTempRect);
        Rect rect2 = this.mTempRect;
        return iMax - (rect2.top + rect2.bottom);
    }

    @Override // android.widget.PopupWindow
    public int getSoftInputMode() {
        return this.mSoftInputMode;
    }

    @Override // android.widget.PopupWindow
    public int getWidth() {
        return this.mWidth;
    }

    @Override // android.widget.PopupWindow
    public int getWindowLayoutType() {
        return this.mWindowLayoutType;
    }

    public final void invokePopup(WindowManager.LayoutParams layoutParams) {
        if (this.mOnPreInvokePopupListener != null) {
            layoutParams.flags |= 8192;
            layoutParams.setTitle("skuSecurityPopupWindow");
        }
        Context context = this.mContext;
        if (context != null) {
            layoutParams.packageName = context.getPackageName();
        }
        this.mPopupView.setFitsSystemWindows(this.mLayoutInsetDecor);
        setLayoutDirectionFromAnchor();
        this.mWindowManager.addView(this.mPopupView, layoutParams);
    }

    @Override // android.widget.PopupWindow
    public final boolean isAboveAnchor() {
        return this.mAboveAnchor;
    }

    @Override // android.widget.PopupWindow
    public final boolean isAttachedInDecor() {
        return this.mAttachedInDecor;
    }

    @Override // android.widget.PopupWindow
    public final boolean isClippingEnabled() {
        return this.mClippingEnabled;
    }

    @Override // android.widget.PopupWindow
    public final boolean isFocusable() {
        return this.mFocusable;
    }

    public final boolean isLayoutInScreenEnabled() {
        return this.mLayoutInScreen;
    }

    @Override // android.widget.PopupWindow
    public final boolean isOutsideTouchable() {
        return this.mOutsideTouchable;
    }

    @Override // android.widget.PopupWindow
    public final boolean isShowing() {
        return this.mIsShowing;
    }

    @Override // android.widget.PopupWindow
    public final boolean isSplitTouchEnabled() {
        Context context;
        int i = this.mSplitTouchEnabled;
        return (i >= 0 || (context = this.mContext) == null) ? i == 1 : context.getApplicationInfo().targetSdkVersion >= 11;
    }

    @Override // android.widget.PopupWindow
    public final boolean isTouchable() {
        return this.mTouchable;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void preparePopup(android.view.WindowManager.LayoutParams r5) {
        /*
            r4 = this;
            android.view.View r0 = r4.mContentView
            if (r0 == 0) goto L49
            android.content.Context r1 = r4.mContext
            if (r1 == 0) goto L49
            android.view.WindowManager r1 = r4.mWindowManager
            if (r1 == 0) goto L49
            android.graphics.drawable.Drawable r1 = r4.mBackground
            if (r1 == 0) goto L34
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            r1 = -1
            if (r0 == 0) goto L1d
            int r0 = r0.height
            r2 = -2
            if (r0 != r2) goto L1d
            goto L1e
        L1d:
            r2 = r1
        L1e:
            com.oplus.securitykeyboardui.KeyboardPopupWindow$PopupViewContainer r0 = new com.oplus.securitykeyboardui.KeyboardPopupWindow$PopupViewContainer
            android.content.Context r3 = r4.mContext
            r0.<init>(r3)
            android.widget.FrameLayout$LayoutParams r3 = new android.widget.FrameLayout$LayoutParams
            r3.<init>(r1, r2)
            android.graphics.drawable.Drawable r1 = r4.mBackground
            r0.setBackgroundDrawable(r1)
            android.view.View r1 = r4.mContentView
            r0.addView(r1, r3)
        L34:
            r4.mPopupView = r0
            android.view.View r0 = r4.mPopupView
            float r1 = r4.mElevation
            r0.setElevation(r1)
            r0 = 1
            r4.mPopupViewInitialLayoutDirectionInherited = r0
            int r0 = r5.width
            r4.mPopupWidth = r0
            int r5 = r5.height
            r4.mPopupHeight = r5
            return
        L49:
            java.lang.String r4 = "You must specify a valid content view by calling setContentView() before attempting to show the popup."
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.securitykeyboardui.KeyboardPopupWindow.preparePopup(android.view.WindowManager$LayoutParams):void");
    }

    public void setAllowScrollingAnchorParent(boolean z) {
        this.mAllowScrollingAnchorParent = z;
    }

    @Override // android.widget.PopupWindow
    public void setAnimationStyle(int i) {
        this.mAnimationStyle = i;
    }

    @Override // android.widget.PopupWindow
    public void setAttachedInDecor(boolean z) {
        this.mAttachedInDecor = z;
        this.mAttachedInDecorSet = true;
    }

    @Override // android.widget.PopupWindow
    public void setBackgroundDrawable(Drawable drawable) {
        this.mBackground = drawable;
        boolean z = drawable instanceof StateListDrawable;
    }

    public void setClipToScreenEnabled(boolean z) {
        this.mClipToScreen = z;
        setClippingEnabled(!z);
    }

    @Override // android.widget.PopupWindow
    public void setClippingEnabled(boolean z) {
        this.mClippingEnabled = z;
    }

    @Override // android.widget.PopupWindow
    public void setContentView(View view) {
        if (this.mIsShowing) {
            return;
        }
        this.mContentView = view;
        if (this.mContext == null && view != null) {
            this.mContext = view.getContext();
        }
        if (this.mWindowManager == null && this.mContentView != null) {
            this.mWindowManager = (WindowManager) this.mContext.getSystemService("window");
        }
        Context context = this.mContext;
        if (context == null || this.mAttachedInDecorSet) {
            return;
        }
        setAttachedInDecor(context.getApplicationInfo().targetSdkVersion >= 22);
    }

    @Override // android.widget.PopupWindow
    public void setElevation(float f) {
        this.mElevation = f;
    }

    @Override // android.widget.PopupWindow
    public void setFocusable(boolean z) {
        this.mFocusable = z;
    }

    @Override // android.widget.PopupWindow
    public void setHeight(int i) {
        this.mHeight = i;
    }

    @Override // android.widget.PopupWindow
    public final void setIgnoreCheekPress() {
        this.mIgnoreCheekPress = true;
    }

    @Override // android.widget.PopupWindow
    public void setInputMethodMode(int i) {
        this.mInputMethodMode = i;
    }

    public final void setLayoutDirectionFromAnchor() {
        View view;
        WeakReference weakReference = this.mAnchor;
        if (weakReference == null || (view = (View) weakReference.get()) == null || !this.mPopupViewInitialLayoutDirectionInherited) {
            return;
        }
        this.mPopupView.setLayoutDirection(view.getLayoutDirection());
    }

    public void setLayoutInScreenEnabled(boolean z) {
        this.mLayoutInScreen = z;
    }

    public void setLayoutInsetDecor(boolean z) {
        this.mLayoutInsetDecor = z;
    }

    public void setOnDismissListener(OnDismissListener onDismissListener) {
    }

    public void setOnPreInvokePopupListener(OnPreInvokePopupListener onPreInvokePopupListener) {
        this.mOnPreInvokePopupListener = onPreInvokePopupListener;
    }

    @Override // android.widget.PopupWindow
    public void setOutsideTouchable(boolean z) {
        this.mOutsideTouchable = z;
    }

    @Override // android.widget.PopupWindow
    public void setSoftInputMode(int i) {
        this.mSoftInputMode = i;
    }

    @Override // android.widget.PopupWindow
    public void setSplitTouchEnabled(boolean z) {
        this.mSplitTouchEnabled = z ? 1 : 0;
    }

    @Override // android.widget.PopupWindow
    public void setTouchInterceptor(View.OnTouchListener onTouchListener) {
        this.mTouchInterceptor = onTouchListener;
    }

    @Override // android.widget.PopupWindow
    public void setTouchModal(boolean z) {
        this.mNotTouchModal = !z;
    }

    @Override // android.widget.PopupWindow
    public void setTouchable(boolean z) {
        this.mTouchable = z;
    }

    @Override // android.widget.PopupWindow
    public void setWidth(int i) {
        this.mWidth = i;
    }

    @Override // android.widget.PopupWindow
    public final void setWindowLayoutMode(int i, int i2) {
        this.mWidthMode = i;
        this.mHeightMode = i2;
    }

    @Override // android.widget.PopupWindow
    public void setWindowLayoutType(int i) {
        this.mWindowLayoutType = i;
    }

    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View view, int i, int i2, int i3) {
        if (this.mIsShowing || this.mContentView == null) {
            return;
        }
        unregisterForScrollChanged();
        this.mAnchor = new WeakReference(view);
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnScrollChangedListener(this.mOnScrollChangedListener);
        }
        this.mAnchorXoff = i;
        this.mAnchorYoff = i2;
        this.mAnchoredGravity = i3;
        this.mIsShowing = true;
        this.mIsDropdown = true;
        WindowManager.LayoutParams layoutParamsCreatePopupLayout = createPopupLayout(view.getWindowToken());
        preparePopup(layoutParamsCreatePopupLayout);
        updateAboveAnchorOverride(findDropDownPosition(view, layoutParamsCreatePopupLayout, i, i2, i3));
        int i4 = this.mHeightMode;
        if (i4 < 0) {
            this.mLastHeight = i4;
            layoutParamsCreatePopupLayout.height = i4;
        }
        int i5 = this.mWidthMode;
        if (i5 < 0) {
            this.mLastWidth = i5;
            layoutParamsCreatePopupLayout.width = i5;
        }
        layoutParamsCreatePopupLayout.windowAnimations = computeAnimationResource();
        invokePopup(layoutParamsCreatePopupLayout);
    }

    public final void showAtLocation(IBinder iBinder, int i, int i2, int i3) {
        if (this.mIsShowing || this.mContentView == null) {
            return;
        }
        unregisterForScrollChanged();
        this.mIsShowing = true;
        this.mIsDropdown = false;
        WindowManager.LayoutParams layoutParamsCreatePopupLayout = createPopupLayout(iBinder);
        layoutParamsCreatePopupLayout.windowAnimations = computeAnimationResource();
        preparePopup(layoutParamsCreatePopupLayout);
        if (i == 0) {
            i = 8388659;
        }
        layoutParamsCreatePopupLayout.gravity = i;
        layoutParamsCreatePopupLayout.x = i2;
        layoutParamsCreatePopupLayout.y = i3;
        int i4 = this.mHeightMode;
        if (i4 < 0) {
            this.mLastHeight = i4;
            layoutParamsCreatePopupLayout.height = i4;
        }
        int i5 = this.mWidthMode;
        if (i5 < 0) {
            this.mLastWidth = i5;
            layoutParamsCreatePopupLayout.width = i5;
        }
        invokePopup(layoutParamsCreatePopupLayout);
    }

    public final void unregisterForScrollChanged() {
        WeakReference weakReference = this.mAnchor;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null) {
            view.getViewTreeObserver().removeOnScrollChangedListener(this.mOnScrollChangedListener);
        }
        this.mAnchor = null;
    }

    public final void update(View view, boolean z, int i, int i2, int i3, int i4, int i5) {
        int i6;
        int i7 = i3;
        if (!this.mIsShowing || this.mContentView == null) {
            return;
        }
        WeakReference weakReference = this.mAnchor;
        boolean z2 = z && !(this.mAnchorXoff == i && this.mAnchorYoff == i2);
        if (weakReference == null || weakReference.get() != view || (z2 && !this.mIsDropdown)) {
            unregisterForScrollChanged();
            this.mAnchor = new WeakReference(view);
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.addOnScrollChangedListener(this.mOnScrollChangedListener);
            }
            this.mAnchorXoff = i;
            this.mAnchorYoff = i2;
            this.mAnchoredGravity = i5;
        } else if (z2) {
            this.mAnchorXoff = i;
            this.mAnchorYoff = i2;
            this.mAnchoredGravity = i5;
        }
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) this.mPopupView.getLayoutParams();
        if (i7 == -1) {
            i7 = this.mPopupWidth;
        } else {
            this.mPopupWidth = i7;
        }
        int i8 = i7;
        if (i4 == -1) {
            i6 = this.mPopupHeight;
        } else {
            this.mPopupHeight = i4;
            i6 = i4;
        }
        int i9 = layoutParams.x;
        int i10 = layoutParams.y;
        updateAboveAnchorOverride(z ? findDropDownPosition(view, layoutParams, i, i2, i5) : findDropDownPosition(view, layoutParams, this.mAnchorXoff, this.mAnchorYoff, this.mAnchoredGravity));
        int i11 = layoutParams.x;
        int i12 = layoutParams.y;
        update(i11, i12, i8, i6, (i9 == i11 && i10 == i12) ? false : true);
    }

    public final void updateAboveAnchorOverride(boolean z) {
        if (z != this.mAboveAnchor) {
            this.mAboveAnchor = z;
            if (this.mBackground != null) {
                this.mPopupView.refreshDrawableState();
            }
        }
    }

    @Override // android.widget.PopupWindow
    public final void showAtLocation(View view, int i, int i2, int i3) {
        try {
            showAtLocation(view.getWindowToken(), i, i2, i3);
        } catch (Exception e) {
            Log.e("KeyboardPopupWindow", e.toString());
        }
    }

    @Override // android.widget.PopupWindow
    public final int getMaxAvailableHeight(View view, int i) {
        return getMaxAvailableHeight(view, i, false);
    }

    @Override // android.widget.PopupWindow
    public final int getMaxAvailableHeight(View view) {
        return getMaxAvailableHeight(view, 0, false);
    }

    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View view, int i, int i2) {
        showAsDropDown(view, i, i2, 8388659);
    }

    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View view) {
        showAsDropDown(view, 0, 0);
    }

    public KeyboardPopupWindow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public KeyboardPopupWindow(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public KeyboardPopupWindow(Context context) {
        this(context, null);
    }

    @Override // android.widget.PopupWindow
    public final void update(int i, int i2) {
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) this.mPopupView.getLayoutParams();
        update(layoutParams.x, layoutParams.y, i, i2, false);
    }

    @Override // android.widget.PopupWindow
    public final void update(int i, int i2, int i3, int i4) {
        update(i, i2, i3, i4, false);
    }

    @Override // android.widget.PopupWindow
    public final void update(int i, int i2, int i3, int i4, boolean z) {
        if (i3 != -1) {
            this.mLastWidth = i3;
            setWidth(i3);
        }
        if (i4 != -1) {
            this.mLastHeight = i4;
            setHeight(i4);
        }
        if (!this.mIsShowing || this.mContentView == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) this.mPopupView.getLayoutParams();
        int i5 = this.mWidthMode;
        if (i5 >= 0) {
            i5 = this.mLastWidth;
        }
        boolean z2 = true;
        if (i3 != -1 && layoutParams.width != i5) {
            this.mLastWidth = i5;
            layoutParams.width = i5;
            z = true;
        }
        int i6 = this.mHeightMode;
        if (i6 >= 0) {
            i6 = this.mLastHeight;
        }
        if (i4 != -1 && layoutParams.height != i6) {
            this.mLastHeight = i6;
            layoutParams.height = i6;
            z = true;
        }
        if (layoutParams.x != i) {
            layoutParams.x = i;
            z = true;
        }
        if (layoutParams.y != i2) {
            layoutParams.y = i2;
            z = true;
        }
        int iComputeAnimationResource = computeAnimationResource();
        if (iComputeAnimationResource != layoutParams.windowAnimations) {
            layoutParams.windowAnimations = iComputeAnimationResource;
            z = true;
        }
        int iComputeFlags = computeFlags(layoutParams.flags);
        if (iComputeFlags != layoutParams.flags) {
            layoutParams.flags = iComputeFlags;
        } else {
            z2 = z;
        }
        if (z2) {
            setLayoutDirectionFromAnchor();
            this.mWindowManager.updateViewLayout(this.mPopupView, layoutParams);
        }
    }

    @Override // android.widget.PopupWindow
    public final void update(View view, int i, int i2) {
        update(view, false, 0, 0, i, i2, this.mAnchoredGravity);
    }

    @Override // android.widget.PopupWindow
    public final void update(View view, int i, int i2, int i3, int i4) {
        update(view, true, i, i2, i3, i4, this.mAnchoredGravity);
    }

    @Override // android.widget.PopupWindow
    public final void update() {
        boolean z;
        if (!this.mIsShowing || this.mContentView == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) this.mPopupView.getLayoutParams();
        int iComputeAnimationResource = computeAnimationResource();
        boolean z2 = true;
        if (iComputeAnimationResource != layoutParams.windowAnimations) {
            layoutParams.windowAnimations = iComputeAnimationResource;
            z = true;
        } else {
            z = false;
        }
        int iComputeFlags = computeFlags(layoutParams.flags);
        if (iComputeFlags != layoutParams.flags) {
            layoutParams.flags = iComputeFlags;
        } else {
            z2 = z;
        }
        if (z2) {
            setLayoutDirectionFromAnchor();
            this.mWindowManager.updateViewLayout(this.mPopupView, layoutParams);
        }
    }
}
