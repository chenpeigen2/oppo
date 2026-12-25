package androidx.compose.animation.graphics.res;

import android.content.Context;
import android.content.res.Resources;
import android.util.Xml;
import androidx.compose.animation.graphics.vector.AnimatedImageVector;
import androidx.compose.animation.graphics.vector.compat.XmlAnimatedVectorParser_androidKt;
import androidx.compose.animation.graphics.vector.compat.XmlPullParserUtils_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.heytap.accessory.constant.AFConstants;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AnimatedVectorResources_androidKt {
    public static final AnimatedImageVector animatedVectorResource(AnimatedImageVector.Companion companion, int i, Composer composer, int i2) throws XmlPullParserException, IOException {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-976666674, i2, -1, "androidx.compose.animation.graphics.res.animatedVectorResource (AnimatedVectorResources.android.kt:40)");
        }
        Context context = (Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext());
        Resources resources = (Resources) composer.consume(AndroidCompositionLocals_androidKt.getLocalResources());
        Resources.Theme theme = context.getTheme();
        boolean z = (((i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) ^ 48) > 32 && composer.changed(i)) || (i2 & 48) == 32;
        Object objRememberedValue = composer.rememberedValue();
        if (z || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = loadAnimatedVectorResource(theme, resources, i);
            composer.updateRememberedValue(objRememberedValue);
        }
        AnimatedImageVector animatedImageVector = (AnimatedImageVector) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return animatedImageVector;
    }

    public static final AnimatedImageVector loadAnimatedVectorResource(Resources.Theme theme, Resources resources, int i) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserSeekToStartTag = XmlPullParserUtils_androidKt.seekToStartTag(resources.getXml(i));
        return XmlAnimatedVectorParser_androidKt.parseAnimatedImageVector(xmlPullParserSeekToStartTag, resources, theme, Xml.asAttributeSet(xmlPullParserSeekToStartTag));
    }
}
