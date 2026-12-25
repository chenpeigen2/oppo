package com.android.wm.shell.animation;

import android.graphics.Rect;
import android.graphics.RectF;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FloatProperties {
    public static final Companion Companion = new Companion(null);
    public static final FloatPropertyCompat RECT_X = new FloatPropertyCompat() { // from class: com.android.wm.shell.animation.FloatProperties$Companion$RECT_X$1
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(Rect rect) {
            if (rect != null) {
                return rect.left;
            }
            return -3.4028235E38f;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(Rect rect, float f) {
            if (rect != null) {
                rect.offsetTo((int) f, rect.top);
            }
        }
    };
    public static final FloatPropertyCompat RECT_Y = new FloatPropertyCompat() { // from class: com.android.wm.shell.animation.FloatProperties$Companion$RECT_Y$1
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(Rect rect) {
            if (rect != null) {
                return rect.top;
            }
            return -3.4028235E38f;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(Rect rect, float f) {
            if (rect != null) {
                rect.offsetTo(rect.left, (int) f);
            }
        }
    };
    public static final FloatPropertyCompat RECT_WIDTH = new FloatPropertyCompat() { // from class: com.android.wm.shell.animation.FloatProperties$Companion$RECT_WIDTH$1
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(Rect rect, float f) {
            rect.right = rect.left + ((int) f);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(Rect rect) {
            return rect.width();
        }
    };
    public static final FloatPropertyCompat RECT_HEIGHT = new FloatPropertyCompat() { // from class: com.android.wm.shell.animation.FloatProperties$Companion$RECT_HEIGHT$1
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(Rect rect, float f) {
            rect.bottom = rect.top + ((int) f);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(Rect rect) {
            return rect.height();
        }
    };
    public static final FloatPropertyCompat RECTF_X = new FloatPropertyCompat() { // from class: com.android.wm.shell.animation.FloatProperties$Companion$RECTF_X$1
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(RectF rectF) {
            if (rectF != null) {
                return rectF.left;
            }
            return -3.4028235E38f;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(RectF rectF, float f) {
            if (rectF != null) {
                rectF.offsetTo(f, rectF.top);
            }
        }
    };
    public static final FloatPropertyCompat RECTF_Y = new FloatPropertyCompat() { // from class: com.android.wm.shell.animation.FloatProperties$Companion$RECTF_Y$1
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(RectF rectF) {
            if (rectF != null) {
                return rectF.top;
            }
            return -3.4028235E38f;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(RectF rectF, float f) {
            if (rectF != null) {
                rectF.offsetTo(rectF.left, f);
            }
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
