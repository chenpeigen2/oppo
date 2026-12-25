package androidx.compose.animation.graphics.vector.compat;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.compose.animation.graphics.res.AnimatorResources_androidKt;
import androidx.compose.animation.graphics.vector.AnimatedImageVector;
import androidx.compose.animation.graphics.vector.AnimatedVectorTarget;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.res.VectorResources_androidKt;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class XmlAnimatedVectorParser_androidKt {
    private static final String TagAnimatedVector = "animated-vector";
    private static final String TagAnimatedVectorTarget = "target";

    /* JADX WARN: Finally extract failed */
    public static final AnimatedImageVector parseAnimatedImageVector(XmlPullParser xmlPullParser, Resources resources, Resources.Theme theme, AttributeSet attributeSet) {
        TypedArray typedArrayObtainAttributes;
        TypedArray typedArrayObtainAttributes2;
        int[] styleable_animated_vector_drawable = AndroidVectorResources.INSTANCE.getSTYLEABLE_ANIMATED_VECTOR_DRAWABLE();
        if (theme == null || (typedArrayObtainAttributes = theme.obtainStyledAttributes(attributeSet, styleable_animated_vector_drawable, 0, 0)) == null) {
            typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, styleable_animated_vector_drawable);
        }
        try {
            int resourceId = typedArrayObtainAttributes.getResourceId(0, 0);
            ArrayList arrayList = new ArrayList();
            xmlPullParser.next();
            while (!XmlPullParserUtils_androidKt.isAtEnd(xmlPullParser) && (xmlPullParser.getEventType() != 3 || !Intrinsics.areEqual(xmlPullParser.getName(), TagAnimatedVector))) {
                if (xmlPullParser.getEventType() == 2 && Intrinsics.areEqual(xmlPullParser.getName(), TagAnimatedVectorTarget)) {
                    int[] styleable_animated_vector_drawable_target = AndroidVectorResources.INSTANCE.getSTYLEABLE_ANIMATED_VECTOR_DRAWABLE_TARGET();
                    if (theme == null || (typedArrayObtainAttributes2 = theme.obtainStyledAttributes(attributeSet, styleable_animated_vector_drawable_target, 0, 0)) == null) {
                        typedArrayObtainAttributes2 = resources.obtainAttributes(attributeSet, styleable_animated_vector_drawable_target);
                    }
                    try {
                        String string = typedArrayObtainAttributes2.getString(0);
                        if (string == null) {
                            string = "";
                        }
                        AnimatedVectorTarget animatedVectorTarget = new AnimatedVectorTarget(string, AnimatorResources_androidKt.loadAnimatorResource(theme, resources, typedArrayObtainAttributes2.getResourceId(1, 0)));
                        typedArrayObtainAttributes2.recycle();
                        arrayList.add(animatedVectorTarget);
                    } catch (Throwable th) {
                        typedArrayObtainAttributes2.recycle();
                        throw th;
                    }
                }
                xmlPullParser.next();
            }
            AnimatedImageVector animatedImageVector = new AnimatedImageVector(VectorResources_androidKt.vectorResource(ImageVector.Companion, theme, resources, resourceId), arrayList);
            typedArrayObtainAttributes.recycle();
            return animatedImageVector;
        } catch (Throwable th2) {
            typedArrayObtainAttributes.recycle();
            throw th2;
        }
    }
}
