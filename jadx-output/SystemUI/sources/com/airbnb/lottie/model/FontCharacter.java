package com.airbnb.lottie.model;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.airbnb.lottie.model.content.ShapeGroup;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FontCharacter {
    public char character;
    public String fontFamily;
    public List shapes;
    public String style;
    public double width;

    public static int hashFor(String str, char c, String str2) {
        return str2.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(c * 31, 31, str);
    }

    public List<ShapeGroup> getShapes() {
        return this.shapes;
    }

    public double getWidth() {
        return this.width;
    }

    public final int hashCode() {
        return hashFor(this.fontFamily, this.character, this.style);
    }
}
