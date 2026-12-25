package com.oplus.securitykeyboardui;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.oplus.securitykeyboardui.util.ScreenConfigUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

/* loaded from: classes8.dex */
public final class SecurityKeyboard {
    public int mCellHeight;
    public int mCellWidth;
    public int mDefaultHeight;
    public int mDefaultHorizontalGap;
    public int mDefaultVerticalGap;
    public int mDefaultWidth;
    public final int mDisplayHeight;
    public final int mDisplayWidth;
    public int[][] mGridNeighbors;
    public final List mKeys;
    public final List mModifierKeys;
    public int mProximityThreshold;
    public boolean mShifted;
    public int mTotalHeight;
    public int mTotalWidth;
    public int mNewShifted = 0;
    public final Key[] mShiftKeys = {null, null};
    public final int[] mShiftKeyIndices = {-1, -1};
    public final ArrayList rows = new ArrayList();
    public float mScaleWidthFactor = 1.0f;
    public int mKeyboardType = 0;

    public final class Key {
        public CharSequence announceText = null;
        public int[] codes;
        public int edgeFlags;
        public int gap;
        public int height;
        public Drawable icon;
        public Drawable iconPreview;
        public final SecurityKeyboard keyboard;
        public CharSequence label;
        public boolean on;
        public CharSequence popupCharacters;
        public int popupResId;
        public boolean pressed;
        public boolean repeatable;
        public boolean sticky;
        public CharSequence text;
        public int width;
        public int x;
        public int y;
        public static final int[] KEY_STATE_NORMAL_ON = {R.attr.state_checkable, R.attr.state_checked};
        public static final int[] KEY_STATE_PRESSED_ON = {R.attr.state_pressed, R.attr.state_checkable, R.attr.state_checked};
        public static final int[] KEY_STATE_NORMAL_OFF = {R.attr.state_checkable};
        public static final int[] KEY_STATE_PRESSED_OFF = {R.attr.state_pressed, R.attr.state_checkable};
        public static final int[] KEY_STATE_NORMAL = new int[0];
        public static final int[] KEY_STATE_PRESSED = {R.attr.state_pressed};

        public Key(Row row) {
            this.keyboard = row.parent;
            this.height = row.defaultHeight;
            this.width = row.defaultWidth;
            this.gap = row.defaultHorizontalGap;
            this.edgeFlags = row.rowEdgeFlags;
        }

        public int[] getCurrentDrawableState() {
            if (this.on) {
                return this.pressed ? KEY_STATE_PRESSED_ON : KEY_STATE_NORMAL_ON;
            }
            boolean z = this.sticky;
            boolean z2 = this.pressed;
            return z ? z2 ? KEY_STATE_PRESSED_OFF : KEY_STATE_NORMAL_OFF : z2 ? KEY_STATE_PRESSED : KEY_STATE_NORMAL;
        }

        public final void onReleased(boolean z) {
            this.pressed = !this.pressed;
            if (this.sticky && z) {
                this.on = !this.on;
            }
            Drawable drawable = this.icon;
            if (drawable != null) {
                drawable.setState(getCurrentDrawableState());
            }
        }

        public final int squaredDistanceFrom(int i, int i2) {
            int i3 = ((this.width / 2) + this.x) - i;
            int i4 = ((this.height / 2) + this.y) - i2;
            return (i4 * i4) + (i3 * i3);
        }
    }

    public final class Row {
        public int defaultHeight;
        public int defaultHorizontalGap;
        public int defaultWidth;
        public ArrayList mKeys;
        public int mode;
        public SecurityKeyboard parent;
        public int rowEdgeFlags;
        public int verticalGap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0084, code lost:
    
        r10 = r4.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0088, code lost:
    
        if (r10 == 1) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x008a, code lost:
    
        if (r10 != 3) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0094, code lost:
    
        if (r4.getName().equals("Row") == false) goto L99;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SecurityKeyboard(android.content.Context r17, int r18, int r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.securitykeyboardui.SecurityKeyboard.<init>(android.content.Context, int, int):void");
    }

    public static Key createKeyFromXml(Resources resources, Row row, int i, int i2, XmlResourceParser xmlResourceParser) {
        int i3;
        Key key = new Key(row);
        key.x = i;
        key.y = i2;
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), R$styleable.SkuSecurityKeyboard);
        SecurityKeyboard securityKeyboard = key.keyboard;
        key.width = getDimensionOrFraction(typedArrayObtainAttributes, 2, securityKeyboard.mDisplayWidth, row.defaultWidth);
        key.height = getDimensionOrFraction(typedArrayObtainAttributes, 1, securityKeyboard.mDisplayHeight, row.defaultHeight);
        key.gap = getDimensionOrFraction(typedArrayObtainAttributes, 0, securityKeyboard.mDisplayWidth, row.defaultHorizontalGap);
        typedArrayObtainAttributes.recycle();
        TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), R$styleable.SkuSecurityKeyboard_Key);
        key.x += key.gap;
        TypedValue typedValue = new TypedValue();
        typedArrayObtainAttributes2.getValue(0, typedValue);
        int i4 = typedValue.type;
        if (i4 == 16 || i4 == 17) {
            key.codes = new int[]{typedValue.data};
        } else if (i4 == 3) {
            String string = typedValue.string.toString();
            if (string.length() > 0) {
                int iIndexOf = 0;
                i3 = 1;
                while (true) {
                    iIndexOf = string.indexOf(",", iIndexOf + 1);
                    if (iIndexOf <= 0) {
                        break;
                    }
                    i3++;
                }
            } else {
                i3 = 0;
            }
            int[] iArr = new int[i3];
            StringTokenizer stringTokenizer = new StringTokenizer(string, ",");
            int i5 = 0;
            while (stringTokenizer.hasMoreTokens()) {
                int i6 = i5 + 1;
                try {
                    iArr[i5] = Integer.parseInt(stringTokenizer.nextToken());
                } catch (NumberFormatException unused) {
                    Log.e("SecurityKeyboard", "Error parsing keycodes ".concat(string));
                }
                i5 = i6;
            }
            key.codes = iArr;
        }
        Drawable drawable = typedArrayObtainAttributes2.getDrawable(1);
        key.iconPreview = drawable;
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        }
        key.popupCharacters = typedArrayObtainAttributes2.getText(11);
        key.popupResId = typedArrayObtainAttributes2.getResourceId(12, 0);
        key.repeatable = typedArrayObtainAttributes2.getBoolean(3, false);
        typedArrayObtainAttributes2.getBoolean(2, false);
        key.sticky = typedArrayObtainAttributes2.getBoolean(4, false);
        key.edgeFlags = row.rowEdgeFlags | typedArrayObtainAttributes2.getInt(6, 0);
        Drawable drawable2 = typedArrayObtainAttributes2.getDrawable(7);
        key.icon = drawable2;
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), key.icon.getIntrinsicHeight());
        }
        CharSequence text = typedArrayObtainAttributes2.getText(8);
        key.label = text;
        if (text != null && text.equals("///")) {
            key.label = "\\";
        }
        key.text = typedArrayObtainAttributes2.getText(9);
        key.announceText = typedArrayObtainAttributes2.getText(5);
        if (key.codes == null && !TextUtils.isEmpty(key.label)) {
            key.codes = new int[]{key.label.charAt(0)};
        }
        typedArrayObtainAttributes2.recycle();
        return key;
    }

    public static float getDensityScale(Context context) {
        float f;
        float f2;
        if (ScreenConfigUtil.isFoldScreen(context) || ScreenConfigUtil.isPad()) {
            f = DisplayMetrics.DENSITY_DEVICE_STABLE;
            f2 = context.getResources().getDisplayMetrics().densityDpi;
        } else {
            f = (context.getResources().getConfiguration().orientation == 1 ? context.getResources().getDisplayMetrics().widthPixels : context.getResources().getDisplayMetrics().heightPixels) / 360.0f;
            f2 = context.getResources().getDisplayMetrics().densityDpi / 160.0f;
        }
        return f / f2;
    }

    public static int getDimensionOrFraction(TypedArray typedArray, int i, int i2, int i3) {
        float fraction;
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue != null) {
            int i4 = typedValuePeekValue.type;
            if (i4 == 5) {
                fraction = typedArray.getDimension(i, i3);
            } else if (i4 == 6) {
                fraction = typedArray.getFraction(i, i2, i2, i3);
            }
            return Math.round(fraction);
        }
        return i3;
    }

    public final Row createRowFromXml(Resources resources, XmlResourceParser xmlResourceParser) {
        Row row = new Row();
        row.mKeys = new ArrayList();
        row.parent = this;
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), R$styleable.SkuSecurityKeyboard);
        int i = this.mDefaultWidth;
        int i2 = this.mDisplayWidth;
        row.defaultWidth = getDimensionOrFraction(typedArrayObtainAttributes, 2, i2, i);
        int i3 = this.mDefaultHeight;
        int i4 = this.mDisplayHeight;
        row.defaultHeight = getDimensionOrFraction(typedArrayObtainAttributes, 1, i4, i3);
        row.defaultHorizontalGap = getDimensionOrFraction(typedArrayObtainAttributes, 0, i2, this.mDefaultHorizontalGap);
        row.verticalGap = getDimensionOrFraction(typedArrayObtainAttributes, 3, i4, this.mDefaultVerticalGap);
        typedArrayObtainAttributes.recycle();
        TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), R$styleable.SkuSecurityKeyboard_Row);
        row.rowEdgeFlags = typedArrayObtainAttributes2.getInt(1, 0);
        row.mode = typedArrayObtainAttributes2.getResourceId(0, 0);
        typedArrayObtainAttributes2.recycle();
        return row;
    }

    public int getHeight() {
        return this.mTotalHeight;
    }

    public int getHorizontalGap() {
        return this.mDefaultHorizontalGap;
    }

    public int getKeyHeight() {
        return this.mDefaultHeight;
    }

    public int getKeyWidth() {
        return this.mDefaultWidth;
    }

    public int getKeyboardType() {
        return this.mKeyboardType;
    }

    public List<Key> getKeys() {
        return this.mKeys;
    }

    public int getMinWidth() {
        return this.mTotalWidth;
    }

    public List<Key> getModifierKeys() {
        return this.mModifierKeys;
    }

    public int getNewShifted() {
        return this.mNewShifted;
    }

    public int getShiftKeyIndex() {
        return this.mShiftKeyIndices[0];
    }

    public int[] getShiftKeyIndices() {
        return this.mShiftKeyIndices;
    }

    public int getVerticalGap() {
        return this.mDefaultVerticalGap;
    }

    public final void parseKeyboardAttributes(Resources resources, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), R$styleable.SkuSecurityKeyboard);
        int i = this.mDisplayWidth;
        this.mDefaultWidth = getDimensionOrFraction(typedArrayObtainAttributes, 2, i, i / 10);
        int i2 = this.mDisplayHeight;
        this.mDefaultHeight = getDimensionOrFraction(typedArrayObtainAttributes, 1, i2, 50);
        this.mDefaultHorizontalGap = getDimensionOrFraction(typedArrayObtainAttributes, 0, i, 0);
        this.mDefaultVerticalGap = getDimensionOrFraction(typedArrayObtainAttributes, 3, i2, 0);
        int i3 = (int) (this.mDefaultWidth * 1.8f);
        this.mProximityThreshold = i3 * i3;
        typedArrayObtainAttributes.recycle();
    }

    public final boolean resize(int i, int i2) {
        int i3;
        if (i == 0 || i <= (i3 = i2 * 2)) {
            return false;
        }
        int size = this.rows.size();
        boolean z = false;
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            Row row = (Row) this.rows.get(i5);
            int size2 = row.mKeys.size();
            if (i4 == 0) {
                for (int i6 = 0; i6 < size2; i6++) {
                    Key key = (Key) row.mKeys.get(i6);
                    i4 += key.width + key.gap;
                }
            }
            if (i4 > i && i4 != 0) {
                this.mScaleWidthFactor = (i - i3) / i4;
                int i7 = i2;
                for (int i8 = 0; i8 < size2; i8++) {
                    Key key2 = (Key) row.mKeys.get(i8);
                    float f = key2.width;
                    float f2 = this.mScaleWidthFactor;
                    int i9 = (int) (f * f2);
                    key2.width = i9;
                    int i10 = (int) (key2.gap * f2);
                    key2.gap = i10;
                    key2.x = i7 + i10;
                    i7 += i9 + i10;
                }
                z = true;
            }
        }
        this.mTotalWidth = i;
        Fragment$5$$ExternalSyntheticOutline0.m(this.mTotalWidth, "SecurityKeyboard", new StringBuilder("resize: mTotalWidth="));
        return z;
    }

    public void setHorizontalGap(int i) {
        this.mDefaultHorizontalGap = i;
    }

    public void setKeyHeight(int i) {
        this.mDefaultHeight = i;
    }

    public void setKeyWidth(int i) {
        this.mDefaultWidth = i;
    }

    public void setKeyboardType(int i) {
        this.mKeyboardType = i;
    }

    public void setNewShifted(int i) {
        for (Key key : this.mShiftKeys) {
            if (key != null) {
                if (i == 1 || i == 2) {
                    key.on = true;
                } else if (i == 0) {
                    key.on = false;
                }
            }
        }
        this.mNewShifted = i;
    }

    public boolean setShifted(boolean z) {
        for (Key key : this.mShiftKeys) {
            if (key != null) {
                key.on = z;
            }
        }
        if (this.mShifted == z) {
            return false;
        }
        this.mShifted = z;
        return true;
    }

    public void setVerticalGap(int i) {
        this.mDefaultVerticalGap = i;
    }
}
