package com.coui.appcompat.passworddial.gesture;

import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.passworddial.key.PasswordDialIconKeyView;
import com.coui.appcompat.passworddial.key.PasswordDialKeyView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PasswordDialGestureRegions {
    public static final PasswordDialGestureRegions INSTANCE = new PasswordDialGestureRegions();

    public final RectF boundsOfViewInHost(View view, View view2) {
        RectF transformedScreenRect$coui_support_passworddial_release = getTransformedScreenRect$coui_support_passworddial_release(view2);
        if (transformedScreenRect$coui_support_passworddial_release == null) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        float f = transformedScreenRect$coui_support_passworddial_release.left;
        float f2 = iArr[0];
        float f3 = transformedScreenRect$coui_support_passworddial_release.top;
        float f4 = iArr[1];
        return new RectF(f - f2, f3 - f4, transformedScreenRect$coui_support_passworddial_release.right - f2, transformedScreenRect$coui_support_passworddial_release.bottom - f4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final PasswordDialGestureRegionSnapshot buildSnapshot(View view, View view2, ViewGroup viewGroup, List<? extends View> list, View view3, boolean z, boolean z2, Float f, Float f2) {
        char c;
        Pair pair;
        List listEmptyList;
        RectF rectFBoundsOfViewInHost;
        Pair pair2;
        RectF rectFBoundsOfViewInHost2;
        T rectF;
        ViewGroup viewGroup2 = viewGroup;
        float width = view.getWidth();
        if (width < 1.0f) {
            width = 1.0f;
        }
        float height = view.getHeight();
        float f3 = height >= 1.0f ? height : 1.0f;
        RectF rectF2 = new RectF(0.0f, 0.0f, width, f3);
        int i = 0;
        if (list.size() < 3) {
            float width2 = view.getWidth() * 0.5f;
            pair = TuplesKt.to(Float.valueOf(width2), Float.valueOf(width2));
            c = 1;
        } else {
            float viewCenterXOnScreen = getViewCenterXOnScreen(list.get(0));
            float viewCenterXOnScreen2 = getViewCenterXOnScreen(list.get(1));
            float viewCenterXOnScreen3 = getViewCenterXOnScreen(list.get(2));
            c = 1;
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            float f4 = iArr[0];
            pair = TuplesKt.to(Float.valueOf(((viewCenterXOnScreen + viewCenterXOnScreen2) * 0.5f) - f4), Float.valueOf(((viewCenterXOnScreen2 + viewCenterXOnScreen3) * 0.5f) - f4));
        }
        float fFloatValue = ((Number) pair.component1()).floatValue();
        float fFloatValue2 = ((Number) pair.component2()).floatValue();
        RectF rectF3 = new RectF(0.0f, 0.0f, fFloatValue, f3);
        RectF rectF4 = new RectF(fFloatValue, 0.0f, fFloatValue2, f3);
        RectF rectF5 = new RectF(fFloatValue2, 0.0f, width, f3);
        RectF rectFBoundsOfViewInHost3 = view3 != null ? INSTANCE.boundsOfViewInHost(view, view3) : null;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        int childCount = viewGroup2.getChildCount();
        int i2 = 0;
        while (i2 < childCount) {
            int i3 = i;
            View childAt = viewGroup2.getChildAt(i2);
            if (childAt.getVisibility() == 0 && (((childAt instanceof PasswordDialKeyView) || (childAt instanceof PasswordDialIconKeyView)) && (rectFBoundsOfViewInHost2 = boundsOfViewInHost(view, childAt)) != null)) {
                T t = ref$ObjectRef.element;
                if (t == 0) {
                    rectF = new RectF(rectFBoundsOfViewInHost2);
                } else {
                    RectF rectF6 = (RectF) t;
                    rectF6.union(rectFBoundsOfViewInHost2);
                    rectF = rectF6;
                }
                ref$ObjectRef.element = rectF;
            }
            i2++;
            i = i3;
        }
        int i4 = i;
        RectF rectFBoundsOfViewInHost4 = (RectF) ref$ObjectRef.element;
        if (rectFBoundsOfViewInHost4 == null) {
            rectFBoundsOfViewInHost4 = boundsOfViewInHost(view, viewGroup2);
        }
        if (z2) {
            ArrayList arrayList = new ArrayList();
            int childCount2 = viewGroup2.getChildCount();
            int i5 = i4;
            while (i5 < childCount2) {
                View childAt2 = viewGroup2.getChildAt(i5);
                if (childAt2.getVisibility() == 0 && (((childAt2 instanceof PasswordDialKeyView) || (childAt2 instanceof PasswordDialIconKeyView)) && (rectFBoundsOfViewInHost = boundsOfViewInHost(view, childAt2)) != null)) {
                    arrayList.add(rectFBoundsOfViewInHost);
                }
                i5++;
                viewGroup2 = viewGroup;
            }
            listEmptyList = arrayList;
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (f == null || f2 == null) {
            pair2 = null;
        } else {
            view.getLocationOnScreen(new int[2]);
            pair2 = new Pair(Float.valueOf(f.floatValue() - r6[i4]), Float.valueOf(f2.floatValue() - r6[c]));
        }
        TouchArea touchAreaResolveTouchArea = f != null ? INSTANCE.resolveTouchArea(f.floatValue(), list) : null;
        float[] fArr = new float[2];
        fArr[i4] = fFloatValue;
        fArr[c] = fFloatValue2;
        return new PasswordDialGestureRegionSnapshot(rectF2, rectFBoundsOfViewInHost3, rectF3, rectF4, rectF5, fArr, rectFBoundsOfViewInHost4, listEmptyList, touchAreaResolveTouchArea, pair2, z);
    }

    public final RectF getTransformedScreenRect$coui_support_passworddial_release(View view) {
        if (view.getWidth() <= 0 || view.getHeight() <= 0) {
            return null;
        }
        view.getLocationOnScreen(new int[2]);
        float translationX = view.getTranslationX() + r3[0];
        float translationY = view.getTranslationY() + r3[1];
        return new RectF(translationX, translationY, view.getWidth() + translationX, view.getHeight() + translationY);
    }

    public final float getViewCenterXOnScreen(View view) {
        RectF transformedScreenRect$coui_support_passworddial_release = getTransformedScreenRect$coui_support_passworddial_release(view);
        if (transformedScreenRect$coui_support_passworddial_release == null) {
            return 0.0f;
        }
        return (transformedScreenRect$coui_support_passworddial_release.left + transformedScreenRect$coui_support_passworddial_release.right) * 0.5f;
    }

    public final boolean isRawPointInsideViewOnScreen$coui_support_passworddial_release(View view, float f, float f2) {
        RectF transformedScreenRect$coui_support_passworddial_release = getTransformedScreenRect$coui_support_passworddial_release(view);
        return transformedScreenRect$coui_support_passworddial_release != null && f >= transformedScreenRect$coui_support_passworddial_release.left && f < transformedScreenRect$coui_support_passworddial_release.right && f2 >= transformedScreenRect$coui_support_passworddial_release.top && f2 < transformedScreenRect$coui_support_passworddial_release.bottom;
    }

    public final boolean isTouchInDialMatrix(ViewGroup viewGroup, float f, float f2) {
        if (isRawPointInsideViewOnScreen$coui_support_passworddial_release(viewGroup, f, f2)) {
            return true;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0 && (((childAt instanceof PasswordDialKeyView) || (childAt instanceof PasswordDialIconKeyView)) && isRawPointInsideViewOnScreen$coui_support_passworddial_release(childAt, f, f2))) {
                return true;
            }
        }
        return false;
    }

    public final boolean isTouchOnDialKey(ViewGroup viewGroup, float f, float f2) {
        if (viewGroup.getWidth() > 0 && viewGroup.getHeight() > 0) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0 && (((childAt instanceof PasswordDialKeyView) || (childAt instanceof PasswordDialIconKeyView)) && isRawPointInsideViewOnScreen$coui_support_passworddial_release(childAt, f, f2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final float resolveCenterTouchRawX(List<? extends View> list) {
        View view = (View) CollectionsKt___CollectionsKt.getOrNull(list, 1);
        if (view == null) {
            view = (View) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        }
        if (view != null) {
            return getViewCenterXOnScreen(view);
        }
        return 0.0f;
    }

    public final DialDeferPolicy resolveDeferPolicy(ViewGroup viewGroup, float f, float f2, boolean z) {
        return !z ? isTouchOnDialKey(viewGroup, f, f2) ? DialDeferPolicy.DEFER_TO_KEY : isTouchInDialMatrix(viewGroup, f, f2) ? DialDeferPolicy.PANEL_IMMEDIATE : DialDeferPolicy.PANEL_DEFER_SLOP : isTouchOnDialKey(viewGroup, f, f2) ? DialDeferPolicy.DEFER_TO_KEY : DialDeferPolicy.PANEL_DEFER_SLOP;
    }

    public final TouchArea resolveTouchArea(float f, List<? extends View> list) {
        if (list.size() < 3) {
            return TouchArea.CENTER;
        }
        float viewCenterXOnScreen = getViewCenterXOnScreen(list.get(0));
        float viewCenterXOnScreen2 = getViewCenterXOnScreen(list.get(1));
        float viewCenterXOnScreen3 = getViewCenterXOnScreen(list.get(2));
        if (viewCenterXOnScreen >= viewCenterXOnScreen2 || viewCenterXOnScreen2 >= viewCenterXOnScreen3) {
            return TouchArea.CENTER;
        }
        return f < (viewCenterXOnScreen + viewCenterXOnScreen2) * 0.5f ? TouchArea.LEFT : f < (viewCenterXOnScreen2 + viewCenterXOnScreen3) * 0.5f ? TouchArea.CENTER : TouchArea.RIGHT;
    }
}
