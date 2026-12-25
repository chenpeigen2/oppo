package androidx.media3.common.text;

import android.graphics.Bitmap;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import androidx.media3.common.util.Util;
import com.google.common.base.Preconditions;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import org.checkerframework.dataflow.qual.Pure;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Cue {
    public static final String FIELD_BITMAP_BYTES;
    public static final String FIELD_BITMAP_HEIGHT;
    public static final String FIELD_BITMAP_PARCELABLE;
    public static final String FIELD_CUSTOM_SPANS;
    public static final String FIELD_LINE;
    public static final String FIELD_LINE_ANCHOR;
    public static final String FIELD_LINE_TYPE;
    public static final String FIELD_MULTI_ROW_ALIGNMENT;
    public static final String FIELD_POSITION;
    public static final String FIELD_POSITION_ANCHOR;
    public static final String FIELD_SHEAR_DEGREES;
    public static final String FIELD_SIZE;
    public static final String FIELD_TEXT;
    public static final String FIELD_TEXT_ALIGNMENT;
    public static final String FIELD_TEXT_SIZE;
    public static final String FIELD_TEXT_SIZE_TYPE;
    public static final String FIELD_VERTICAL_TYPE;
    public static final String FIELD_WINDOW_COLOR;
    public static final String FIELD_WINDOW_COLOR_SET;
    public static final String FIELD_Z_INDEX;
    public Bitmap bitmap;
    public float bitmapHeight;
    public float line;
    public int lineAnchor;
    public int lineType;
    public Layout.Alignment multiRowAlignment;
    public float position;
    public int positionAnchor;
    public float shearDegrees;
    public float size;
    public CharSequence text;
    public Layout.Alignment textAlignment;
    public float textSize;
    public int textSizeType;
    public int verticalType;
    public int windowColor;
    public boolean windowColorSet;
    public int zIndex;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public float shearDegrees;
        public int zIndex;
        public CharSequence text = null;
        public Bitmap bitmap = null;
        public Layout.Alignment textAlignment = null;
        public Layout.Alignment multiRowAlignment = null;
        public float line = -3.4028235E38f;
        public int lineType = Integer.MIN_VALUE;
        public int lineAnchor = Integer.MIN_VALUE;
        public float position = -3.4028235E38f;
        public int positionAnchor = Integer.MIN_VALUE;
        public int textSizeType = Integer.MIN_VALUE;
        public float textSize = -3.4028235E38f;
        public float size = -3.4028235E38f;
        public float bitmapHeight = -3.4028235E38f;
        public boolean windowColorSet = false;
        public int windowColor = -16777216;
        public int verticalType = Integer.MIN_VALUE;

        public final Cue build() {
            CharSequence charSequence = this.text;
            Layout.Alignment alignment = this.textAlignment;
            Layout.Alignment alignment2 = this.multiRowAlignment;
            Bitmap bitmap = this.bitmap;
            float f = this.line;
            int i = this.lineType;
            int i2 = this.lineAnchor;
            float f2 = this.position;
            int i3 = this.positionAnchor;
            int i4 = this.textSizeType;
            float f3 = this.textSize;
            float f4 = this.size;
            float f5 = this.bitmapHeight;
            boolean z = this.windowColorSet;
            int i5 = this.windowColor;
            int i6 = this.verticalType;
            float f6 = this.shearDegrees;
            int i7 = this.zIndex;
            Cue cue = new Cue();
            if (charSequence == null) {
                bitmap.getClass();
            } else {
                Preconditions.checkArgument(bitmap == null);
            }
            if (charSequence instanceof Spanned) {
                cue.text = SpannedString.valueOf(charSequence);
            } else if (charSequence != null) {
                cue.text = charSequence.toString();
            } else {
                cue.text = null;
            }
            cue.textAlignment = alignment;
            cue.multiRowAlignment = alignment2;
            cue.bitmap = bitmap;
            cue.line = f;
            cue.lineType = i;
            cue.lineAnchor = i2;
            cue.position = f2;
            cue.positionAnchor = i3;
            cue.size = f4;
            cue.bitmapHeight = f5;
            cue.windowColorSet = z;
            cue.windowColor = i5;
            cue.textSizeType = i4;
            cue.textSize = f3;
            cue.verticalType = i6;
            cue.shearDegrees = f6;
            cue.zIndex = i7;
            VarHandle.storeStoreFence();
            return cue;
        }

        @Pure
        public Bitmap getBitmap() {
            return this.bitmap;
        }

        @Pure
        public float getBitmapHeight() {
            return this.bitmapHeight;
        }

        @Pure
        public float getLine() {
            return this.line;
        }

        @Pure
        public int getLineAnchor() {
            return this.lineAnchor;
        }

        @Pure
        public int getLineType() {
            return this.lineType;
        }

        @Pure
        public float getPosition() {
            return this.position;
        }

        @Pure
        public int getPositionAnchor() {
            return this.positionAnchor;
        }

        @Pure
        public float getSize() {
            return this.size;
        }

        @Pure
        public CharSequence getText() {
            return this.text;
        }

        @Pure
        public Layout.Alignment getTextAlignment() {
            return this.textAlignment;
        }

        @Pure
        public float getTextSize() {
            return this.textSize;
        }

        @Pure
        public int getTextSizeType() {
            return this.textSizeType;
        }

        @Pure
        public int getVerticalType() {
            return this.verticalType;
        }

        @Pure
        public int getWindowColor() {
            return this.windowColor;
        }

        @Pure
        public int getZIndex() {
            return this.zIndex;
        }

        public Builder setBitmap(Bitmap bitmap) {
            this.bitmap = bitmap;
            this.text = null;
            return this;
        }

        public Builder setBitmapHeight(float f) {
            this.bitmapHeight = f;
            return this;
        }

        public Builder setLineAnchor(int i) {
            this.lineAnchor = i;
            return this;
        }

        public Builder setMultiRowAlignment(Layout.Alignment alignment) {
            this.multiRowAlignment = alignment;
            return this;
        }

        public Builder setPosition(float f) {
            this.position = f;
            return this;
        }

        public Builder setPositionAnchor(int i) {
            this.positionAnchor = i;
            return this;
        }

        public Builder setShearDegrees(float f) {
            this.shearDegrees = f;
            return this;
        }

        public Builder setSize(float f) {
            this.size = f;
            return this;
        }

        public Builder setText(CharSequence charSequence) {
            this.text = charSequence;
            this.bitmap = null;
            return this;
        }

        public Builder setTextAlignment(Layout.Alignment alignment) {
            this.textAlignment = alignment;
            return this;
        }

        public Builder setVerticalType(int i) {
            this.verticalType = i;
            return this;
        }

        public Builder setWindowColor(int i) {
            this.windowColor = i;
            this.windowColorSet = true;
            return this;
        }

        public Builder setZIndex(int i) {
            this.zIndex = i;
            return this;
        }
    }

    static {
        new Builder().setText("").build();
        String str = Util.DEVICE_DEBUG_INFO;
        FIELD_TEXT = Integer.toString(0, 36);
        FIELD_CUSTOM_SPANS = Integer.toString(17, 36);
        FIELD_TEXT_ALIGNMENT = Integer.toString(1, 36);
        FIELD_MULTI_ROW_ALIGNMENT = Integer.toString(2, 36);
        FIELD_BITMAP_PARCELABLE = Integer.toString(3, 36);
        FIELD_BITMAP_BYTES = Integer.toString(18, 36);
        FIELD_LINE = Integer.toString(4, 36);
        FIELD_LINE_TYPE = Integer.toString(5, 36);
        FIELD_LINE_ANCHOR = Integer.toString(6, 36);
        FIELD_POSITION = Integer.toString(7, 36);
        FIELD_POSITION_ANCHOR = Integer.toString(8, 36);
        FIELD_TEXT_SIZE_TYPE = Integer.toString(9, 36);
        FIELD_TEXT_SIZE = Integer.toString(10, 36);
        FIELD_SIZE = Integer.toString(11, 36);
        FIELD_BITMAP_HEIGHT = Integer.toString(12, 36);
        FIELD_WINDOW_COLOR = Integer.toString(13, 36);
        FIELD_WINDOW_COLOR_SET = Integer.toString(14, 36);
        FIELD_VERTICAL_TYPE = Integer.toString(15, 36);
        FIELD_SHEAR_DEGREES = Integer.toString(16, 36);
        FIELD_Z_INDEX = Integer.toString(19, 36);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Cue.class != obj.getClass()) {
            return false;
        }
        Cue cue = (Cue) obj;
        if (!TextUtils.equals(this.text, cue.text) || this.textAlignment != cue.textAlignment || this.multiRowAlignment != cue.multiRowAlignment) {
            return false;
        }
        Bitmap bitmap = this.bitmap;
        Bitmap bitmap2 = cue.bitmap;
        if (bitmap == null) {
            if (bitmap2 != null) {
                return false;
            }
        } else if (bitmap2 == null || !bitmap.sameAs(bitmap2)) {
            return false;
        }
        return this.line == cue.line && this.lineType == cue.lineType && this.lineAnchor == cue.lineAnchor && this.position == cue.position && this.positionAnchor == cue.positionAnchor && this.size == cue.size && this.bitmapHeight == cue.bitmapHeight && this.windowColorSet == cue.windowColorSet && this.windowColor == cue.windowColor && this.textSizeType == cue.textSizeType && this.textSize == cue.textSize && this.verticalType == cue.verticalType && this.shearDegrees == cue.shearDegrees && this.zIndex == cue.zIndex;
    }

    public final int hashCode() {
        return Objects.hash(this.text, this.textAlignment, this.multiRowAlignment, this.bitmap, Float.valueOf(this.line), Integer.valueOf(this.lineType), Integer.valueOf(this.lineAnchor), Float.valueOf(this.position), Integer.valueOf(this.positionAnchor), Float.valueOf(this.size), Float.valueOf(this.bitmapHeight), Boolean.valueOf(this.windowColorSet), Integer.valueOf(this.windowColor), Integer.valueOf(this.textSizeType), Float.valueOf(this.textSize), Integer.valueOf(this.verticalType), Float.valueOf(this.shearDegrees), Integer.valueOf(this.zIndex));
    }
}
