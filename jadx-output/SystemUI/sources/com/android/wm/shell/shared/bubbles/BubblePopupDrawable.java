package com.android.wm.shell.shared.bubbles;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.mechanics.haptics.SegmentHaptics$SpringTension$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.udfps.NormalizedTouchData$$ExternalSyntheticOutline0;
import com.android.wm.shell.shared.bubbles.BubblePopupDrawable;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BubblePopupDrawable extends Drawable {
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final ReadWriteProperty arrowDirection$delegate;
    private final ReadWriteProperty arrowPosition$delegate;
    private final Config config;
    private final Paint paint;
    private final Path path;
    private boolean shouldUpdatePath;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ArrowDirection {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ArrowDirection[] $VALUES;
        public static final ArrowDirection UP = new ArrowDirection("UP", 0);
        public static final ArrowDirection DOWN = new ArrowDirection("DOWN", 1);

        private static final /* synthetic */ ArrowDirection[] $values() {
            return new ArrowDirection[]{UP, DOWN};
        }

        static {
            ArrowDirection[] arrowDirectionArr$values = $values();
            $VALUES = arrowDirectionArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(arrowDirectionArr$values);
        }

        private ArrowDirection(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static ArrowDirection valueOf(String str) {
            return (ArrowDirection) Enum.valueOf(ArrowDirection.class, str);
        }

        public static ArrowDirection[] values() {
            return (ArrowDirection[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Config {
        private final float arrowHeight;
        private final float arrowRadius;
        private final float arrowWidth;
        private final int color;
        private final int contentPadding;
        private final float cornerRadius;

        public Config(int i, float f, int i2, float f2, float f3, float f4) {
            this.color = i;
            this.cornerRadius = f;
            this.contentPadding = i2;
            this.arrowWidth = f2;
            this.arrowHeight = f3;
            this.arrowRadius = f4;
        }

        public static /* synthetic */ Config copy$default(Config config, int i, float f, int i2, float f2, float f3, float f4, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = config.color;
            }
            if ((i3 & 2) != 0) {
                f = config.cornerRadius;
            }
            if ((i3 & 4) != 0) {
                i2 = config.contentPadding;
            }
            if ((i3 & 8) != 0) {
                f2 = config.arrowWidth;
            }
            if ((i3 & 16) != 0) {
                f3 = config.arrowHeight;
            }
            if ((i3 & 32) != 0) {
                f4 = config.arrowRadius;
            }
            float f5 = f3;
            float f6 = f4;
            return config.copy(i, f, i2, f2, f5, f6);
        }

        public final int component1() {
            return this.color;
        }

        public final float component2() {
            return this.cornerRadius;
        }

        public final int component3() {
            return this.contentPadding;
        }

        public final float component4() {
            return this.arrowWidth;
        }

        public final float component5() {
            return this.arrowHeight;
        }

        public final float component6() {
            return this.arrowRadius;
        }

        public final Config copy(int i, float f, int i2, float f2, float f3, float f4) {
            return new Config(i, f, i2, f2, f3, f4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return this.color == config.color && Float.compare(this.cornerRadius, config.cornerRadius) == 0 && this.contentPadding == config.contentPadding && Float.compare(this.arrowWidth, config.arrowWidth) == 0 && Float.compare(this.arrowHeight, config.arrowHeight) == 0 && Float.compare(this.arrowRadius, config.arrowRadius) == 0;
        }

        public final float getArrowHeight() {
            return this.arrowHeight;
        }

        public final float getArrowRadius() {
            return this.arrowRadius;
        }

        public final float getArrowWidth() {
            return this.arrowWidth;
        }

        public final int getColor() {
            return this.color;
        }

        public final int getContentPadding() {
            return this.contentPadding;
        }

        public final float getCornerRadius() {
            return this.cornerRadius;
        }

        public int hashCode() {
            return Float.hashCode(this.arrowRadius) + ChangeSize$$ExternalSyntheticOutline0.m(this.arrowHeight, ChangeSize$$ExternalSyntheticOutline0.m(this.arrowWidth, MonoSpline$$ExternalSyntheticOutline0.m(this.contentPadding, ChangeSize$$ExternalSyntheticOutline0.m(this.cornerRadius, Integer.hashCode(this.color) * 31, 31), 31), 31), 31);
        }

        public String toString() {
            int i = this.color;
            float f = this.cornerRadius;
            int i2 = this.contentPadding;
            float f2 = this.arrowWidth;
            float f3 = this.arrowHeight;
            float f4 = this.arrowRadius;
            StringBuilder sbM = NormalizedTouchData$$ExternalSyntheticOutline0.m(f, i, "Config(color=", ", cornerRadius=", ", contentPadding=");
            IconProvider$$ExternalSyntheticOutline0.m(f2, i2, ", arrowWidth=", ", arrowHeight=", sbM);
            return SegmentHaptics$SpringTension$$ExternalSyntheticOutline0.m(sbM, f3, ", arrowRadius=", f4, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ArrowDirection.values().length];
            try {
                iArr[ArrowDirection.UP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ArrowDirection.DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(BubblePopupDrawable.class, "arrowDirection", "getArrowDirection()Lcom/android/wm/shell/shared/bubbles/BubblePopupDrawable$ArrowDirection;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, new MutablePropertyReference1Impl(BubblePopupDrawable.class, "arrowPosition", "getArrowPosition()Lcom/android/wm/shell/shared/bubbles/BubblePopupDrawable$ArrowPosition;", 0)};
    }

    public BubblePopupDrawable(Config config) {
        this.config = config;
        final ArrowDirection arrowDirection = ArrowDirection.UP;
        this.arrowDirection$delegate = new ObservableProperty(arrowDirection) { // from class: com.android.wm.shell.shared.bubbles.BubblePopupDrawable$special$$inlined$observable$1
            @Override // kotlin.properties.ObservableProperty
            public void afterChange(KProperty kProperty, BubblePopupDrawable.ArrowDirection arrowDirection2, BubblePopupDrawable.ArrowDirection arrowDirection3) {
                this.requestPathUpdate();
            }
        };
        final ArrowPosition.Center center = ArrowPosition.Center.INSTANCE;
        this.arrowPosition$delegate = new ObservableProperty(center) { // from class: com.android.wm.shell.shared.bubbles.BubblePopupDrawable$special$$inlined$observable$2
            @Override // kotlin.properties.ObservableProperty
            public void afterChange(KProperty kProperty, BubblePopupDrawable.ArrowPosition arrowPosition, BubblePopupDrawable.ArrowPosition arrowPosition2) {
                this.requestPathUpdate();
            }
        };
        this.path = new Path();
        Paint paint = new Paint();
        this.paint = paint;
        this.shouldUpdatePath = true;
        paint.setColor(config.getColor());
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
    }

    private final void addRoundedArrow(Path path) {
        float arrowWidth = this.config.getArrowWidth() / (this.config.getArrowHeight() * 2.0f);
        double dAtan = (float) Math.atan(arrowWidth);
        float degrees = (float) Math.toDegrees(dAtan);
        float arrowRadius = this.config.getArrowRadius() / ((float) Math.sin(dAtan));
        float arrowRadius2 = this.config.getArrowRadius() / arrowWidth;
        float fCos = ((float) Math.cos(dAtan)) * arrowRadius2;
        float fSin = arrowRadius2 * ((float) Math.sin(dAtan));
        float arrowWidth2 = this.config.getArrowWidth() / 2.0f;
        path.moveTo(0.0f, this.config.getArrowHeight());
        path.lineTo(arrowWidth2 - fSin, fCos);
        path.arcTo(arrowWidth2 - this.config.getArrowRadius(), arrowRadius - this.config.getArrowRadius(), this.config.getArrowRadius() + arrowWidth2, this.config.getArrowRadius() + arrowRadius, 180.0f + degrees, 180.0f - (2.0f * degrees), false);
        path.lineTo(this.config.getArrowWidth(), this.config.getArrowHeight());
        path.close();
    }

    private final void addRoundedArrowPositioned(Path path, ArrowPosition arrowPosition) {
        Matrix matrix = new Matrix();
        matrix.setTranslate(-RangesKt___RangesKt.coerceIn(positionValue(arrowPosition) - (this.config.getArrowWidth() / 2.0f), this.config.getCornerRadius(), (getBounds().width() - this.config.getCornerRadius()) - this.config.getArrowWidth()), 0.0f);
        path.transform(matrix);
        addRoundedArrow(path);
        matrix.invert(matrix);
        path.transform(matrix);
    }

    private final float positionValue(ArrowPosition arrowPosition) {
        if (arrowPosition instanceof ArrowPosition.Start) {
            return 0.0f;
        }
        if (arrowPosition instanceof ArrowPosition.Center) {
            return getBounds().width() / 2.0f;
        }
        if (arrowPosition instanceof ArrowPosition.End) {
            return getBounds().width();
        }
        if (arrowPosition instanceof ArrowPosition.Custom) {
            return ((ArrowPosition.Custom) arrowPosition).getValue();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestPathUpdate() {
        this.shouldUpdatePath = true;
    }

    private final void updatePath() {
        if (getBounds().isEmpty()) {
            return;
        }
        this.path.reset();
        RectF rectF = new RectF(getBounds());
        int i = WhenMappings.$EnumSwitchMapping$0[getArrowDirection().ordinal()];
        if (i == 1) {
            addRoundedArrowPositioned(this.path, getArrowPosition());
            rectF.top = this.config.getArrowHeight() + rectF.top;
        } else {
            if (i != 2) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            Matrix matrix = new Matrix();
            matrix.setScale(1.0f, -1.0f, getBounds().width() / 2.0f, getBounds().height() / 2.0f);
            this.path.transform(matrix);
            addRoundedArrowPositioned(this.path, getArrowPosition());
            matrix.invert(matrix);
            this.path.transform(matrix);
            rectF.bottom -= this.config.getArrowHeight();
        }
        this.path.addRoundRect(rectF, this.config.getCornerRadius(), this.config.getCornerRadius(), Path.Direction.CW);
    }

    private final void updatePathIfNeeded() {
        if (this.shouldUpdatePath) {
            updatePath();
            this.shouldUpdatePath = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        updatePathIfNeeded();
        canvas.drawPath(this.path, this.paint);
    }

    public final ArrowDirection getArrowDirection() {
        return (ArrowDirection) this.arrowDirection$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final ArrowPosition getArrowPosition() {
        return (ArrowPosition) this.arrowPosition$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final Config getConfig() {
        return this.config;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.paint.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        updatePathIfNeeded();
        outline.setPath(this.path);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        rect.set(this.config.getContentPadding(), this.config.getContentPadding(), this.config.getContentPadding(), this.config.getContentPadding());
        int i = WhenMappings.$EnumSwitchMapping$0[getArrowDirection().ordinal()];
        if (i == 1) {
            rect.top += (int) this.config.getArrowHeight();
        } else {
            if (i != 2) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return false;
            }
            rect.bottom += (int) this.config.getArrowHeight();
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        requestPathUpdate();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.paint.setAlpha(i);
    }

    public final void setArrowDirection(ArrowDirection arrowDirection) {
        this.arrowDirection$delegate.setValue(this, $$delegatedProperties[0], arrowDirection);
    }

    public final void setArrowPosition(ArrowPosition arrowPosition) {
        this.arrowPosition$delegate.setValue(this, $$delegatedProperties[1], arrowPosition);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class ArrowPosition {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Center extends ArrowPosition {
            public static final Center INSTANCE = new Center();

            private Center() {
                super(null);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Custom extends ArrowPosition {
            private final float value;

            public Custom(float f) {
                super(null);
                this.value = f;
            }

            public final float getValue() {
                return this.value;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class End extends ArrowPosition {
            public static final End INSTANCE = new End();

            private End() {
                super(null);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Start extends ArrowPosition {
            public static final Start INSTANCE = new Start();

            private Start() {
                super(null);
            }
        }

        public /* synthetic */ ArrowPosition(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ArrowPosition() {
        }
    }
}
