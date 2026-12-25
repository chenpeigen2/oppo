package com.android.systemui.keyboard.backlight.ui.view;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.flexibletask.utils.FlexibleUtils;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyboardBacklightDialog extends Dialog {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final Companion Companion = new Companion();
    private static final int[] LEFT_CORNERS_INDICES = {0, 1, 6, 7};
    private static final int[] RIGHT_CORNERS_INDICES = {2, 3, 4, 5};
    public final int backgroundColor;
    public int currentLevel;
    public final int defaultIconBackgroundColor;
    public final int defaultIconColor;
    public final int dialogBottomMargin;
    public final int dimmedIconBackgroundColor;
    public final int dimmedIconColor;
    public final int emptyRectangleColor;
    public final int filledRectangleColor;
    public BacklightIconProperties iconProperties;
    private final String levelContentDescription;
    public int maxLevel;
    public RootProperties rootProperties;
    public LinearLayout rootView;
    public StepViewProperties stepProperties;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BacklightIconProperties {
        public final int height;
        public final int padding;
        public final int width;

        public BacklightIconProperties(int i, int i2, int i3) {
            this.width = i;
            this.height = i2;
            this.padding = i3;
        }

        public final BacklightIconProperties copy(int i, int i2, int i3) {
            return new BacklightIconProperties(i, i2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BacklightIconProperties)) {
                return false;
            }
            BacklightIconProperties backlightIconProperties = (BacklightIconProperties) obj;
            return this.width == backlightIconProperties.width && this.height == backlightIconProperties.height && this.padding == backlightIconProperties.padding;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getPadding() {
            return this.padding;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int hashCode() {
            return Integer.hashCode(this.padding) + MonoSpline$$ExternalSyntheticOutline0.m(this.height, Integer.hashCode(this.width) * 31, 31);
        }

        public String toString() {
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.padding, ")", FloatList$$ExternalSyntheticOutline0.m("BacklightIconProperties(width=", this.width, this.height, ", height=", ", padding="));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int getBACKLIGHT_ICON_ID() {
            int i = KeyboardBacklightDialog.$r8$clinit;
            return R.id.backlight_icon;
        }

        public final int[] getLEFT_CORNERS_INDICES() {
            return KeyboardBacklightDialog.LEFT_CORNERS_INDICES;
        }

        public final int[] getRIGHT_CORNERS_INDICES() {
            return KeyboardBacklightDialog.RIGHT_CORNERS_INDICES;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RootProperties {
        public final float cornerRadius;
        public final int horizontalPadding;
        public final int verticalPadding;

        public RootProperties(float f, int i, int i2) {
            this.cornerRadius = f;
            this.verticalPadding = i;
            this.horizontalPadding = i2;
        }

        public final RootProperties copy(float f, int i, int i2) {
            return new RootProperties(f, i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RootProperties)) {
                return false;
            }
            RootProperties rootProperties = (RootProperties) obj;
            return Float.compare(this.cornerRadius, rootProperties.cornerRadius) == 0 && this.verticalPadding == rootProperties.verticalPadding && this.horizontalPadding == rootProperties.horizontalPadding;
        }

        public final float getCornerRadius() {
            return this.cornerRadius;
        }

        public final int getHorizontalPadding() {
            return this.horizontalPadding;
        }

        public final int getVerticalPadding() {
            return this.verticalPadding;
        }

        public final int hashCode() {
            return Integer.hashCode(this.horizontalPadding) + MonoSpline$$ExternalSyntheticOutline0.m(this.verticalPadding, Float.hashCode(this.cornerRadius) * 31, 31);
        }

        public String toString() {
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.horizontalPadding, ")", KeyboardBacklightDialog$RootProperties$$ExternalSyntheticOutline0.m(this.cornerRadius, this.verticalPadding, "RootProperties(cornerRadius=", ", verticalPadding=", ", horizontalPadding="));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StepViewProperties {
        public final int height;
        public final int horizontalMargin;
        public final float largeRadius;
        public final float smallRadius;
        public final int width;

        public StepViewProperties(int i, int i2, int i3, float f, float f2) {
            this.width = i;
            this.height = i2;
            this.horizontalMargin = i3;
            this.smallRadius = f;
            this.largeRadius = f2;
        }

        public final StepViewProperties copy(int i, int i2, int i3, float f, float f2) {
            return new StepViewProperties(i, i2, i3, f, f2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StepViewProperties)) {
                return false;
            }
            StepViewProperties stepViewProperties = (StepViewProperties) obj;
            return this.width == stepViewProperties.width && this.height == stepViewProperties.height && this.horizontalMargin == stepViewProperties.horizontalMargin && Float.compare(this.smallRadius, stepViewProperties.smallRadius) == 0 && Float.compare(this.largeRadius, stepViewProperties.largeRadius) == 0;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getHorizontalMargin() {
            return this.horizontalMargin;
        }

        public final float getLargeRadius() {
            return this.largeRadius;
        }

        public final float getSmallRadius() {
            return this.smallRadius;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int hashCode() {
            return Float.hashCode(this.largeRadius) + ChangeSize$$ExternalSyntheticOutline0.m(this.smallRadius, MonoSpline$$ExternalSyntheticOutline0.m(this.horizontalMargin, MonoSpline$$ExternalSyntheticOutline0.m(this.height, Integer.hashCode(this.width) * 31, 31), 31), 31);
        }

        public String toString() {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("StepViewProperties(width=", this.width, this.height, ", height=", ", horizontalMargin=");
            IconProvider$$ExternalSyntheticOutline0.m(this.smallRadius, this.horizontalMargin, ", smallRadius=", ", largeRadius=", sbM);
            return DpCornerSize$$ExternalSyntheticOutline0.m(this.largeRadius, ")", sbM);
        }
    }

    public KeyboardBacklightDialog(Context context, int i, int i2, int i3) {
        super(context, i3);
        this.dialogBottomMargin = 208;
        this.filledRectangleColor = context.getColor(android.R.color.profile_badge_2);
        this.emptyRectangleColor = context.getColor(android.R.color.primary_text_material_light);
        this.backgroundColor = context.getColor(android.R.color.ripple_material_dark);
        this.defaultIconColor = context.getColor(android.R.color.primary_text_default_material_dark);
        this.defaultIconBackgroundColor = context.getColor(android.R.color.profile_badge_2);
        this.dimmedIconColor = context.getColor(android.R.color.primary_text_holo_light);
        this.dimmedIconBackgroundColor = context.getColor(android.R.color.search_url_text_material_light);
        this.levelContentDescription = context.getString(R.string.keyboard_backlight_value);
        this.currentLevel = i;
        this.maxLevel = i2;
    }

    private final void setUpWindowProperties(Dialog dialog) {
        Window window = dialog.getWindow();
        if (window != null) {
            window.requestFeature(1);
            window.setType(FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT);
            window.addFlags(655360);
            window.clearFlags(2);
            window.setBackgroundDrawableResource(android.R.color.transparent);
            window.getAttributes().setTitle("KeyboardBacklightDialog");
        }
        setCanceledOnTouchOutside(true);
    }

    public static void updateColor(ShapeDrawable shapeDrawable, int i) {
        if (shapeDrawable.getPaint().getColor() != i) {
            shapeDrawable.getPaint().setColor(i);
            shapeDrawable.invalidateSelf();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        setUpWindowProperties(this);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(81);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(window.getAttributes());
            layoutParams.y = this.dialogBottomMargin;
            window.setAttributes(layoutParams);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setTitle(getContext().getString(R.string.keyboard_backlight_dialog_title));
        }
        Resources resources = getContext().getResources();
        this.rootProperties = new RootProperties(resources.getDimensionPixelSize(R.dimen.backlight_indicator_root_corner_radius), resources.getDimensionPixelSize(R.dimen.backlight_indicator_root_vertical_padding), resources.getDimensionPixelSize(R.dimen.backlight_indicator_root_horizontal_padding));
        this.iconProperties = new BacklightIconProperties(resources.getDimensionPixelSize(R.dimen.backlight_indicator_icon_width), resources.getDimensionPixelSize(R.dimen.backlight_indicator_icon_height), resources.getDimensionPixelSize(R.dimen.backlight_indicator_icon_padding));
        this.stepProperties = new StepViewProperties(resources.getDimensionPixelSize(R.dimen.backlight_indicator_step_width), resources.getDimensionPixelSize(R.dimen.backlight_indicator_step_height), resources.getDimensionPixelSize(R.dimen.backlight_indicator_step_horizontal_margin), resources.getDimensionPixelSize(R.dimen.backlight_indicator_step_small_radius), resources.getDimensionPixelSize(R.dimen.backlight_indicator_step_large_radius));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setId(R.id.keyboard_backlight_dialog_container);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        RootProperties rootProperties = this.rootProperties;
        if (rootProperties == null) {
            rootProperties = null;
        }
        int horizontalPadding = rootProperties.getHorizontalPadding();
        RootProperties rootProperties2 = this.rootProperties;
        if (rootProperties2 == null) {
            rootProperties2 = null;
        }
        int verticalPadding = rootProperties2.getVerticalPadding();
        RootProperties rootProperties3 = this.rootProperties;
        if (rootProperties3 == null) {
            rootProperties3 = null;
        }
        int horizontalPadding2 = rootProperties3.getHorizontalPadding();
        RootProperties rootProperties4 = this.rootProperties;
        if (rootProperties4 == null) {
            rootProperties4 = null;
        }
        linearLayout.setPadding(horizontalPadding, verticalPadding, horizontalPadding2, rootProperties4.getVerticalPadding());
        float[] fArr = new float[8];
        for (int i = 0; i < 8; i++) {
            RootProperties rootProperties5 = this.rootProperties;
            if (rootProperties5 == null) {
                rootProperties5 = null;
            }
            fArr[i] = rootProperties5.getCornerRadius();
        }
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        shapeDrawable.getPaint().setColor(this.backgroundColor);
        linearLayout.setBackground(shapeDrawable);
        this.rootView = linearLayout;
        setContentView(linearLayout);
        super.onCreate(bundle);
        updateState(this.currentLevel, this.maxLevel, true);
    }

    public final void updateState(int i, int i2, boolean z) {
        if (this.maxLevel != i2 || z) {
            this.maxLevel = i2;
            LinearLayout linearLayout = this.rootView;
            if (linearLayout == null) {
                linearLayout = null;
            }
            linearLayout.removeAllViews();
            LinearLayout linearLayout2 = this.rootView;
            if (linearLayout2 == null) {
                linearLayout2 = null;
            }
            StepViewProperties stepViewProperties = this.stepProperties;
            if (stepViewProperties == null) {
                stepViewProperties = null;
            }
            int height = stepViewProperties.getHeight();
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            shapeDrawable.setIntrinsicHeight(height);
            shapeDrawable.setIntrinsicWidth(height);
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.ic_keyboard_backlight);
            imageView.setId(R.id.backlight_icon);
            imageView.setColorFilter(this.defaultIconColor);
            BacklightIconProperties backlightIconProperties = this.iconProperties;
            if (backlightIconProperties == null) {
                backlightIconProperties = null;
            }
            int padding = backlightIconProperties.getPadding();
            imageView.setPadding(padding, padding, padding, padding);
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(height, height);
            StepViewProperties stepViewProperties2 = this.stepProperties;
            if (stepViewProperties2 == null) {
                stepViewProperties2 = null;
            }
            int horizontalMargin = stepViewProperties2.getHorizontalMargin();
            StepViewProperties stepViewProperties3 = this.stepProperties;
            if (stepViewProperties3 == null) {
                stepViewProperties3 = null;
            }
            int i3 = 0;
            marginLayoutParams.setMargins(horizontalMargin, 0, stepViewProperties3.getHorizontalMargin(), 0);
            imageView.setLayoutParams(marginLayoutParams);
            imageView.setBackground(shapeDrawable);
            linearLayout2.addView(imageView);
            IntRange intRange = new IntRange(1, this.maxLevel, 1);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRange, 10));
            IntIterator it = intRange.iterator();
            while (it.hasNext()) {
                int iNextInt = it.nextInt();
                FrameLayout frameLayout = new FrameLayout(getContext());
                StepViewProperties stepViewProperties4 = this.stepProperties;
                if (stepViewProperties4 == null) {
                    stepViewProperties4 = null;
                }
                int width = stepViewProperties4.getWidth();
                StepViewProperties stepViewProperties5 = this.stepProperties;
                if (stepViewProperties5 == null) {
                    stepViewProperties5 = null;
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(width, stepViewProperties5.getHeight());
                StepViewProperties stepViewProperties6 = this.stepProperties;
                if (stepViewProperties6 == null) {
                    stepViewProperties6 = null;
                }
                int horizontalMargin2 = stepViewProperties6.getHorizontalMargin();
                StepViewProperties stepViewProperties7 = this.stepProperties;
                if (stepViewProperties7 == null) {
                    stepViewProperties7 = null;
                }
                layoutParams.setMargins(horizontalMargin2, i3, stepViewProperties7.getHorizontalMargin(), i3);
                frameLayout.setLayoutParams(layoutParams);
                int i4 = this.maxLevel;
                StepViewProperties stepViewProperties8 = this.stepProperties;
                if (stepViewProperties8 == null) {
                    stepViewProperties8 = null;
                }
                float smallRadius = stepViewProperties8.getSmallRadius();
                StepViewProperties stepViewProperties9 = this.stepProperties;
                if (stepViewProperties9 == null) {
                    stepViewProperties9 = null;
                }
                float largeRadius = stepViewProperties9.getLargeRadius();
                float[] fArr = new float[8];
                while (i3 < 8) {
                    fArr[i3] = smallRadius;
                    i3++;
                }
                if (iNextInt == 1) {
                    for (int i5 : LEFT_CORNERS_INDICES) {
                        fArr[i5] = largeRadius;
                    }
                }
                if (iNextInt == i4) {
                    for (int i6 : RIGHT_CORNERS_INDICES) {
                        fArr[i6] = largeRadius;
                    }
                }
                ShapeDrawable shapeDrawable2 = new ShapeDrawable(new RoundRectShape(fArr, null, null));
                shapeDrawable2.getPaint().setColor(this.emptyRectangleColor);
                frameLayout.setBackground(shapeDrawable2);
                arrayList.add(frameLayout);
                i3 = 0;
            }
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                LinearLayout linearLayout3 = this.rootView;
                if (linearLayout3 == null) {
                    linearLayout3 = null;
                }
                linearLayout3.addView(frameLayout2);
            }
        }
        this.currentLevel = i;
        LinearLayout linearLayout4 = this.rootView;
        if (linearLayout4 == null) {
            linearLayout4 = null;
        }
        ImageView imageView2 = (ImageView) linearLayout4.requireViewById(R.id.backlight_icon);
        ShapeDrawable shapeDrawable3 = (ShapeDrawable) imageView2.getBackground();
        if (this.currentLevel == 0) {
            imageView2.setColorFilter(this.dimmedIconColor);
            updateColor(shapeDrawable3, this.dimmedIconBackgroundColor);
        } else {
            imageView2.setColorFilter(this.defaultIconColor);
            updateColor(shapeDrawable3, this.defaultIconBackgroundColor);
        }
        LinearLayout linearLayout5 = this.rootView;
        if (linearLayout5 == null) {
            linearLayout5 = null;
        }
        IntIterator it2 = RangesKt___RangesKt.until(1, linearLayout5.getChildCount()).iterator();
        while (it2.hasNext()) {
            int iNextInt2 = it2.nextInt();
            LinearLayout linearLayout6 = this.rootView;
            if (linearLayout6 == null) {
                linearLayout6 = null;
            }
            updateColor((ShapeDrawable) linearLayout6.getChildAt(iNextInt2).getBackground(), iNextInt2 <= this.currentLevel ? this.filledRectangleColor : this.emptyRectangleColor);
        }
        LinearLayout linearLayout7 = this.rootView;
        if (linearLayout7 == null) {
            linearLayout7 = null;
        }
        linearLayout7.setContentDescription(String.format(this.levelContentDescription, Arrays.copyOf(new Object[]{Integer.valueOf(this.currentLevel), Integer.valueOf(this.maxLevel)}, 2)));
        LinearLayout linearLayout8 = this.rootView;
        (linearLayout8 != null ? linearLayout8 : null).sendAccessibilityEvent(4);
    }
}
