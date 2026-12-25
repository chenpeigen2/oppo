package com.google.android.material.shape;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.Xml;
import com.android.systemui.R;
import com.google.android.material.R$styleable;
import com.google.android.material.shape.ShapeAppearanceModel;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class StateListShapeAppearanceModel {
    public StateListCornerSize bottomLeftCornerSizeOverride;
    public StateListCornerSize bottomRightCornerSizeOverride;
    public ShapeAppearanceModel defaultShape;
    public ShapeAppearanceModel[] shapeAppearanceModels;
    public int stateCount;
    public int[][] stateSpecs;
    public StateListCornerSize topLeftCornerSizeOverride;
    public StateListCornerSize topRightCornerSizeOverride;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public StateListCornerSize bottomLeftCornerSizeOverride;
        public StateListCornerSize bottomRightCornerSizeOverride;
        public ShapeAppearanceModel defaultShape;
        public ShapeAppearanceModel[] shapeAppearanceModels;
        public int stateCount;
        public int[][] stateSpecs;
        public StateListCornerSize topLeftCornerSizeOverride;
        public StateListCornerSize topRightCornerSizeOverride;

        public Builder(ShapeAppearanceModel shapeAppearanceModel) {
            initialize();
            addStateShapeAppearanceModel(StateSet.WILD_CARD, shapeAppearanceModel);
        }

        public final void addStateShapeAppearanceModel(int[] iArr, ShapeAppearanceModel shapeAppearanceModel) {
            int i = this.stateCount;
            if (i == 0 || iArr.length == 0) {
                this.defaultShape = shapeAppearanceModel;
            }
            int[][] iArr2 = this.stateSpecs;
            if (i >= iArr2.length) {
                int i2 = i + 10;
                int[][] iArr3 = new int[i2][];
                System.arraycopy(iArr2, 0, iArr3, 0, i);
                this.stateSpecs = iArr3;
                ShapeAppearanceModel[] shapeAppearanceModelArr = new ShapeAppearanceModel[i2];
                System.arraycopy(this.shapeAppearanceModels, 0, shapeAppearanceModelArr, 0, i);
                this.shapeAppearanceModels = shapeAppearanceModelArr;
            }
            int[][] iArr4 = this.stateSpecs;
            int i3 = this.stateCount;
            iArr4[i3] = iArr;
            this.shapeAppearanceModels[i3] = shapeAppearanceModel;
            this.stateCount = i3 + 1;
        }

        public final StateListShapeAppearanceModel build() {
            int i = this.stateCount;
            if (i == 0) {
                return null;
            }
            StateListShapeAppearanceModel stateListShapeAppearanceModel = new StateListShapeAppearanceModel();
            stateListShapeAppearanceModel.stateCount = i;
            stateListShapeAppearanceModel.defaultShape = this.defaultShape;
            stateListShapeAppearanceModel.stateSpecs = this.stateSpecs;
            stateListShapeAppearanceModel.shapeAppearanceModels = this.shapeAppearanceModels;
            stateListShapeAppearanceModel.topLeftCornerSizeOverride = this.topLeftCornerSizeOverride;
            stateListShapeAppearanceModel.topRightCornerSizeOverride = this.topRightCornerSizeOverride;
            stateListShapeAppearanceModel.bottomLeftCornerSizeOverride = this.bottomLeftCornerSizeOverride;
            stateListShapeAppearanceModel.bottomRightCornerSizeOverride = this.bottomRightCornerSizeOverride;
            VarHandle.storeStoreFence();
            return stateListShapeAppearanceModel;
        }

        public final void initialize() {
            this.defaultShape = new ShapeAppearanceModel();
            this.stateSpecs = new int[10][];
            this.shapeAppearanceModels = new ShapeAppearanceModel[10];
        }
    }

    public static void access$000(Builder builder, Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth && xmlPullParser.getName().equals("item")) {
                Resources resources = context.getResources();
                int[] iArr = R$styleable.MaterialShape;
                TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
                ShapeAppearanceModel shapeAppearanceModelBuild = ShapeAppearanceModel.builder(typedArrayObtainAttributes.getResourceId(0, 0), typedArrayObtainAttributes.getResourceId(1, 0), context).build();
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr2 = new int[attributeCount];
                int i = 0;
                for (int i2 = 0; i2 < attributeCount; i2++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i2);
                    if (attributeNameResource != R.attr.shapeAppearance && attributeNameResource != R.attr.shapeAppearanceOverlay) {
                        int i3 = i + 1;
                        if (!attributeSet.getAttributeBooleanValue(i2, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr2[i] = attributeNameResource;
                        i = i3;
                    }
                }
                builder.addStateShapeAppearanceModel(StateSet.trimStateSet(iArr2, i), shapeAppearanceModelBuild);
            }
        }
    }

    public static StateListShapeAppearanceModel create(Context context, TypedArray typedArray, int i) {
        XmlResourceParser xml;
        int next;
        int resourceId = typedArray.getResourceId(i, 0);
        if (resourceId == 0 || !Objects.equals(context.getResources().getResourceTypeName(resourceId), "xml")) {
            return null;
        }
        Builder builder = new Builder();
        builder.initialize();
        try {
            xml = context.getResources().getXml(resourceId);
        } catch (Resources.NotFoundException | IOException | XmlPullParserException unused) {
            builder.initialize();
        }
        try {
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next != 2) {
                throw new XmlPullParserException("No start tag found");
            }
            if (xml.getName().equals("selector")) {
                access$000(builder, context, xml, attributeSetAsAttributeSet, context.getTheme());
            }
            xml.close();
            return builder.build();
        } catch (Throwable th) {
            if (xml != null) {
                try {
                    xml.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final ShapeAppearanceModel getDefaultShape() {
        ShapeAppearanceModel shapeAppearanceModel = this.defaultShape;
        StateListCornerSize stateListCornerSize = this.bottomRightCornerSizeOverride;
        StateListCornerSize stateListCornerSize2 = this.bottomLeftCornerSizeOverride;
        StateListCornerSize stateListCornerSize3 = this.topRightCornerSizeOverride;
        StateListCornerSize stateListCornerSize4 = this.topLeftCornerSizeOverride;
        if (stateListCornerSize4 == null && stateListCornerSize3 == null && stateListCornerSize2 == null && stateListCornerSize == null) {
            return shapeAppearanceModel;
        }
        ShapeAppearanceModel.Builder builder = shapeAppearanceModel.toBuilder();
        if (stateListCornerSize4 != null) {
            builder.setTopLeftCornerSize(stateListCornerSize4.getDefaultCornerSize());
        }
        if (stateListCornerSize3 != null) {
            builder.setTopRightCornerSize(stateListCornerSize3.getDefaultCornerSize());
        }
        if (stateListCornerSize2 != null) {
            builder.setBottomLeftCornerSize(stateListCornerSize2.getDefaultCornerSize());
        }
        if (stateListCornerSize != null) {
            builder.setBottomRightCornerSize(stateListCornerSize.getDefaultCornerSize());
        }
        return builder.build();
    }

    public int getStateCount() {
        return this.stateCount;
    }

    public final boolean isStateful() {
        StateListCornerSize stateListCornerSize;
        StateListCornerSize stateListCornerSize2;
        StateListCornerSize stateListCornerSize3;
        StateListCornerSize stateListCornerSize4;
        return this.stateCount > 1 || ((stateListCornerSize = this.topLeftCornerSizeOverride) != null && stateListCornerSize.stateCount > 1) || (((stateListCornerSize2 = this.topRightCornerSizeOverride) != null && stateListCornerSize2.stateCount > 1) || (((stateListCornerSize3 = this.bottomLeftCornerSizeOverride) != null && stateListCornerSize3.stateCount > 1) || ((stateListCornerSize4 = this.bottomRightCornerSizeOverride) != null && stateListCornerSize4.stateCount > 1)));
    }
}
