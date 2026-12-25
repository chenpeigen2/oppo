package com.coui.appcompat.list;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ListView;
import com.android.systemui.R;
import com.coui.appcompat.scrollbar.COUIScrollBar;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppInfo;
import com.support.listview.R$styleable;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIListView extends ListView implements COUIScrollBar.COUIScrollable {
    private static final float DEFAULT_INTERACTING_NESTED_SCROLL_ANGLE = 20.0f;
    private static final double DEGREE_TO_ARC_CONSTANT = 0.017453292519943295d;
    private static final int INVALID_SCROLL_CHOICE_POSITION = -2;
    private static final int SCROLLBARS_NONE = 0;
    private static final int SCROLLBARS_VERTICAL = 512;
    private static final long SCROLL_CHOICE_SCROLL_DELAY = 50;
    private static final String TAG = "COUIListView";
    private COUIScrollBar mCOUIScrollBar;
    private int mCheckItemId;
    private Runnable mDelayedScroll;
    private boolean mEnableDispatchEventWhileScrolling;
    private float mEventFilterAngle;
    private boolean mFlag;
    private int mInitialTouchX;
    private int mInitialTouchY;
    private int mLastPosition;
    private int mLastSite;
    private int mLasterPosition;
    private int mLeftOffset;
    private boolean mMultiChoice;
    private int mRightOffset;
    private ScrollMultiChoiceListener mScrollMultiChoiceListener;
    private Drawable mScrollbarThumbVertical;
    private int mScrollbars;
    private int mScrollbarsSize;
    private int mStyle;
    private boolean mUpScroll;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.list.COUIListView$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ COUIListView this$0;

        @Override // java.lang.Runnable
        public final void run() {
            boolean z = this.this$0.mUpScroll;
            COUIListView cOUIListView = this.this$0;
            if (z) {
                cOUIListView.setSelectionFromTop(cOUIListView.getFirstVisiblePosition() - 1, -this.this$0.getPaddingTop());
            } else {
                cOUIListView.alignBottomChild(cOUIListView.getLastVisiblePosition() + 1, this.this$0.getPaddingBottom());
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ScrollMultiChoiceListener {
    }

    public COUIListView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mMultiChoice = true;
        this.mLastPosition = -2;
        this.mLasterPosition = -2;
        this.mFlag = false;
        this.mUpScroll = true;
        this.mLastSite = -1;
        this.mCheckItemId = -1;
        this.mScrollbars = 0;
        this.mEventFilterAngle = DEFAULT_INTERACTING_NESTED_SCROLL_ANGLE;
        this.mEnableDispatchEventWhileScrolling = false;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDelayedScroll = anonymousClass1;
        if (attributeSet == null || attributeSet.getStyleAttribute() == 0) {
            this.mStyle = i;
        } else {
            this.mStyle = attributeSet.getStyleAttribute();
        }
        if (context != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIListView, i, i2);
            this.mScrollbars = typedArrayObtainStyledAttributes.getInteger(2, 0);
            this.mScrollbarsSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            this.mScrollbarThumbVertical = typedArrayObtainStyledAttributes.getDrawable(1);
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.mScrollbars == 512) {
            COUIScrollBar cOUIScrollBarBuild = new COUIScrollBar.Builder(this).build();
            this.mCOUIScrollBar = cOUIScrollBarBuild;
            int i3 = this.mScrollbarsSize;
            if (i3 != 0) {
                cOUIScrollBarBuild.setThumbSize(i3);
            }
            Drawable drawable = this.mScrollbarThumbVertical;
            if (drawable != null) {
                this.mCOUIScrollBar.setThumbDrawable(drawable);
            }
        }
        this.mLeftOffset = getResources().getDimensionPixelOffset(R.dimen.coui_listview_scrollchoice_left_offset);
        this.mRightOffset = getResources().getDimensionPixelOffset(R.dimen.coui_listview_scrollchoice_right_offset);
    }

    public final void alignBottomChild(int i, int i2) {
        setSelectionFromTop(i, (((getHeight() - getPaddingTop()) - getPaddingBottom()) - getChildAt(getChildCount() - 1).getHeight()) + i2);
    }

    @Override // android.view.View
    public boolean awakenScrollBars() {
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar == null) {
            return super.awakenScrollBars();
        }
        cOUIScrollBar.awakenScrollBars(2000L);
        return false;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar != null) {
            cOUIScrollBar.dispatchDrawOver(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.mEnableDispatchEventWhileScrolling && (motionEvent.getAction() & 255) == 0) {
            super.onTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public COUIScrollBar getCOUIScrollDelegate() {
        return this.mCOUIScrollBar;
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public View getCOUIScrollableView() {
        return this;
    }

    public final boolean isInScrollRange(MotionEvent motionEvent) {
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        int rawX = (int) motionEvent.getRawX();
        int[] iArr = new int[2];
        try {
            if (this.mCheckItemId <= 0) {
                this.mMultiChoice = false;
                return false;
            }
            CheckBox checkBox = (CheckBox) getChildAt(iPointToPosition - getFirstVisiblePosition()).findViewById(this.mCheckItemId);
            checkBox.getLocationOnScreen(iArr);
            int i = iArr[0];
            int i2 = i - this.mLeftOffset;
            int i3 = i + this.mRightOffset;
            if (checkBox.getVisibility() == 0 && rawX > i2 && rawX < i3 && iPointToPosition > getHeaderViewsCount() - 1 && iPointToPosition < getCount() - getFooterViewsCount()) {
                this.mMultiChoice = true;
                return true;
            }
            if (motionEvent.getActionMasked() == 0) {
                this.mMultiChoice = false;
            }
            return false;
        } catch (Exception unused) {
            if (motionEvent.getActionMasked() == 0) {
                this.mMultiChoice = false;
            }
            return false;
        }
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar != null) {
            cOUIScrollBar.onAttachedToWindow();
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar != null) {
            cOUIScrollBar.mView = null;
            this.mCOUIScrollBar = null;
        }
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar != null) {
            if (motionEvent.getActionMasked() == 0 ? cOUIScrollBar.onTouchEventInternal(motionEvent) : false) {
                return true;
            }
        }
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.mInitialTouchX = (int) motionEvent.getX();
            this.mInitialTouchY = (int) motionEvent.getY();
            if (isInScrollRange(motionEvent)) {
                return true;
            }
        }
        if (action == 2) {
            float fAbs = Math.abs(motionEvent.getX() - this.mInitialTouchX);
            float fAbs2 = Math.abs(motionEvent.getY() - this.mInitialTouchY);
            if (fAbs != 0.0f && this.mEnableDispatchEventWhileScrolling && Math.abs(fAbs2 / fAbs) < Math.tan(this.mEventFilterAngle * DEGREE_TO_ARC_CONSTANT)) {
                return false;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
    
        if (r4 != 2) goto L23;
     */
    @Override // android.widget.AbsListView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            com.coui.appcompat.scrollbar.COUIScrollBar r0 = r6.mCOUIScrollBar
            r1 = 1
            if (r0 == 0) goto Lc
            boolean r0 = r0.onTouchEventInternal(r7)
            if (r0 == 0) goto Lc
            return r1
        Lc:
            boolean r0 = r6.mMultiChoice
            r2 = 0
            r3 = -2
            if (r0 == 0) goto L44
            boolean r0 = r6.isInScrollRange(r7)
            if (r0 == 0) goto L44
            float r0 = r7.getX()
            int r0 = (int) r0
            float r4 = r7.getY()
            int r4 = (int) r4
            int r0 = r6.pointToPosition(r0, r4)
            int r4 = r7.getActionMasked()
            if (r4 == 0) goto L37
            if (r4 == r1) goto L32
            r5 = 2
            if (r4 == r5) goto L39
            goto L44
        L32:
            r6.mLastPosition = r3
            r6.mLasterPosition = r3
            goto L44
        L37:
            r6.mFlag = r1
        L39:
            int r7 = r6.getCount()
            int r7 = r7 - r1
            if (r0 != r7) goto L43
            r6.alignBottomChild(r0, r2)
        L43:
            return r1
        L44:
            int r0 = r7.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            if (r0 == r1) goto L50
            r4 = 3
            if (r0 == r4) goto L50
            goto L5d
        L50:
            r6.mUpScroll = r1
            r6.mLastPosition = r3
            r6.mLasterPosition = r3
            r6.mFlag = r2
            r6.mMultiChoice = r1
            r0 = -1
            r6.mLastSite = r0
        L5d:
            boolean r6 = super.onTouchEvent(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.list.COUIListView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar != null) {
            cOUIScrollBar.onVisibilityChanged(i);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar != null && cOUIScrollBar.mIfShowWhenStateChange && i == 0) {
            cOUIScrollBar.awakenScrollBars(cOUIScrollBar.mScrollCache.scrollBarDefaultDelayBeforeFade * 4);
        }
    }

    public void refresh() throws Resources.NotFoundException {
        String resourceTypeName = getResources().getResourceTypeName(this.mStyle);
        boolean zEquals = "attr".equals(resourceTypeName);
        int[] iArr = R$styleable.COUIListView;
        TypedArray typedArrayObtainStyledAttributes = null;
        if (zEquals) {
            typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, iArr, this.mStyle, 0);
        } else if (PictorialAppInfo.STYLE.equals(resourceTypeName)) {
            typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, iArr, 0, this.mStyle);
        }
        if (typedArrayObtainStyledAttributes != null) {
            this.mScrollbarThumbVertical = typedArrayObtainStyledAttributes.getDrawable(1);
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.mScrollbars == 512) {
            Drawable drawable = this.mScrollbarThumbVertical;
            COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
            if (drawable != null) {
                cOUIScrollBar.setThumbDrawable(drawable);
            } else {
                cOUIScrollBar.refreshScrollBarColor();
            }
        }
        invalidate();
    }

    public void setCheckItemId(int i) {
        this.mCheckItemId = i;
    }

    public void setDispatchEventWhileScrolling(boolean z) {
        this.mEnableDispatchEventWhileScrolling = z;
    }

    public void setEventFilterTangent(float f) {
        this.mEventFilterAngle = f;
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public void setNewCOUIScrollDelegate(COUIScrollBar cOUIScrollBar) {
        if (cOUIScrollBar == null) {
            Path$$ExternalSyntheticBUOutline0.m("setNewFastScrollDelegate must NOT be NULL.");
        } else {
            this.mCOUIScrollBar = cOUIScrollBar;
            cOUIScrollBar.onAttachedToWindow();
        }
    }

    public void setScrollMultiChoiceListener(ScrollMultiChoiceListener scrollMultiChoiceListener) {
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public int superComputeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public int superComputeVerticalScrollOffset() {
        return super.computeVerticalScrollOffset();
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public int superComputeVerticalScrollRange() {
        return super.computeVerticalScrollRange();
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public void superOnTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
    }

    public COUIListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, android.R.attr.listViewStyle);
    }

    public COUIListView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R.style.Widget_COUI_ListView);
    }

    public COUIListView(Context context) {
        this(context, null);
    }
}
