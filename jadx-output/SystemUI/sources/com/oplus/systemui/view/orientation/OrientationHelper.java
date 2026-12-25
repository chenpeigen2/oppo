package com.oplus.systemui.view.orientation;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.systemui.util.ConvenienceExtensionsKt;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OrientationHelper {
    public static final Companion Companion = new Companion();
    private final Delegate delegate;
    public boolean isLandscape;
    public boolean isLandscapeEnable;
    public boolean isLayoutRtl;
    private final int[] tmpLocation = new int[2];
    private final View view;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* JADX WARN: Multi-variable type inference failed */
        public final Rect getLocationRectOnScreen(View view) {
            if (view == 0) {
                return new Rect(0, 0, 0, 0);
            }
            Rect orientationLocationRectOnScreen = view instanceof OrientationWidget ? ((OrientationWidget) view).getOrientationLocationRectOnScreen() : null;
            if (orientationLocationRectOnScreen != null) {
                return orientationLocationRectOnScreen;
            }
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i = iArr[0];
            return new Rect(i, iArr[1], view.getWidth() + i, view.getHeight() + iArr[1]);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Delegate {
        void actualDispatchDraw(Canvas canvas);

        boolean actualDispatchTouchEvent(MotionEvent motionEvent);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OrientationWidget {
        void bindHelper(OrientationHelper orientationHelper);

        Rect getOrientationLocationRectOnScreen();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OrientationHelper(Delegate delegate) {
        this.delegate = delegate;
        this.view = delegate instanceof View ? (View) delegate : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void bindOrientationChildren(View view) {
        if (view instanceof OrientationWidget) {
            ((OrientationWidget) view).bindHelper(this);
        }
        if (view instanceof ViewGroup) {
            for (View view2 : ConvenienceExtensionsKt.getChildren((ViewGroup) view)) {
                view2.getClass();
                bindOrientationChildren(view2);
            }
        }
    }

    public final void convertChildLocationInWindow(View view, int[] iArr) {
        View view2;
        if (!isLandscapedStyle() || iArr == null || iArr.length < 2 || (view2 = this.view) == null) {
            return;
        }
        view2.getLocationInWindow(this.tmpLocation);
        int width = ((view2.getWidth() + this.tmpLocation[1]) + this.tmpLocation[0]) - (view.getHeight() + iArr[1]);
        boolean z = this.isLayoutRtl;
        int[] iArr2 = this.tmpLocation;
        int height = z ? (view2.getHeight() - view2.getWidth()) + (iArr[0] - iArr2[0]) + iArr2[1] : (iArr[0] - iArr2[0]) + iArr2[1];
        iArr[0] = width;
        iArr[1] = height;
    }

    public final void dispatchDraw(Canvas canvas) {
        if (!isLandscapedStyle() || canvas == null || this.view == null) {
            this.delegate.actualDispatchDraw(canvas);
            return;
        }
        canvas.save();
        boolean z = this.isLayoutRtl;
        View view = this.view;
        if (z) {
            canvas.translate(view.getWidth(), this.view.getHeight() - this.view.getWidth());
        } else {
            canvas.translate(view.getWidth(), 0.0f);
        }
        canvas.rotate(90.0f);
        this.delegate.actualDispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.view == null || !isLandscapedStyle() || motionEvent == null) {
            return this.delegate.actualDispatchTouchEvent(motionEvent);
        }
        float y = motionEvent.getY();
        float width = r0.getWidth() - motionEvent.getX();
        motionEvent.offsetLocation(y, width);
        boolean zActualDispatchTouchEvent = this.delegate.actualDispatchTouchEvent(motionEvent);
        motionEvent.offsetLocation(-y, -width);
        return zActualDispatchTouchEvent;
    }

    public final Rect getOrientationLocationRectOnScreen(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        rect.left = iArr[0];
        rect.top = iArr[1];
        boolean zIsLandscapedStyle = isLandscapedStyle();
        int i = rect.left;
        if (zIsLandscapedStyle) {
            rect.right = view.getHeight() + i;
            rect.bottom = view.getWidth() + rect.top;
            return rect;
        }
        rect.right = view.getWidth() + i;
        rect.bottom = view.getHeight() + rect.top;
        return rect;
    }

    public final boolean isLandscapedStyle() {
        return this.isLandscapeEnable && this.isLandscape;
    }

    public final void onLayoutPending() {
        if (isLandscapedStyle()) {
            View view = this.view;
            if (view instanceof ViewGroup) {
                Iterator<Object> it = ConvenienceExtensionsKt.getChildren((ViewGroup) view).iterator();
                while (it.hasNext()) {
                    ViewGroup.LayoutParams layoutParams = ((View) it.next()).getLayoutParams();
                    FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                    if (layoutParams2 != null) {
                        layoutParams2.gravity = 8388659;
                    }
                }
            }
        }
    }

    public final void setLandscape(boolean z) {
        this.isLandscape = z;
    }

    public final void setLandscapeEnable(boolean z) {
        this.isLandscapeEnable = z;
    }

    public final void setLayoutRtl(boolean z) {
        this.isLayoutRtl = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void unbindOrientationChildren(View view) {
        if (view instanceof OrientationWidget) {
            ((OrientationWidget) view).bindHelper(null);
        }
        if (view instanceof ViewGroup) {
            for (View view2 : ConvenienceExtensionsKt.getChildren((ViewGroup) view)) {
                view2.getClass();
                unbindOrientationChildren(view2);
            }
        }
    }
}
