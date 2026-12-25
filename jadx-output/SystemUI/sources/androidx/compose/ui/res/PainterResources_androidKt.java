package androidx.compose.ui.res;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.painter.BitmapPainter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorPainterKt;
import androidx.compose.ui.graphics.vector.compat.XmlVectorParser_androidKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.ImageVectorCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class PainterResources_androidKt {
    private static final String errorMessage = "Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP";

    public static final Painter painterResource(int i, Composer composer, int i2) throws Resources.NotFoundException {
        Painter bitmapPainter;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(473971343, i2, -1, "androidx.compose.ui.res.painterResource (PainterResources.android.kt:56)");
        }
        Context context = (Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext());
        Resources resources = (Resources) composer.consume(AndroidCompositionLocals_androidKt.getLocalResources());
        TypedValue typedValueResolveResourcePath = ((ResourceIdCache) composer.consume(AndroidCompositionLocals_androidKt.getLocalResourceIdCache())).resolveResourcePath(resources, i);
        CharSequence charSequence = typedValueResolveResourcePath.string;
        boolean z = true;
        if (charSequence == null || !StringsKt__StringsKt.endsWith(charSequence, (CharSequence) ".xml", false)) {
            composer.startReplaceGroup(-1771643000);
            Object theme = context.getTheme();
            boolean zChanged = composer.changed(charSequence);
            if ((((i2 & 14) ^ 6) <= 4 || !composer.changed(i)) && (i2 & 6) != 4) {
                z = false;
            }
            boolean zChanged2 = zChanged | z | composer.changed(theme);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged2 || objRememberedValue == Composer.Companion.getEmpty()) {
                try {
                    objRememberedValue = ImageResources_androidKt.imageResource(ImageBitmap.Companion, resources, i);
                    composer.updateRememberedValue(objRememberedValue);
                } catch (Exception e) {
                    throw new ResourceResolutionException("Error attempting to load resource: " + ((Object) charSequence), e);
                }
            }
            bitmapPainter = new BitmapPainter((ImageBitmap) objRememberedValue);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-1771798434);
            Resources.Theme theme2 = context.getTheme();
            int i3 = typedValueResolveResourcePath.changingConfigurations;
            int i4 = (i2 << 6) & 896;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(21855625, i4, -1, "androidx.compose.ui.res.loadVectorResource (PainterResources.android.kt:87)");
            }
            ImageVectorCache imageVectorCache = (ImageVectorCache) composer.consume(AndroidCompositionLocals_androidKt.getLocalImageVectorCache());
            ImageVectorCache.Key key = new ImageVectorCache.Key(theme2, i);
            ImageVectorCache.ImageVectorEntry imageVectorEntryLoadVectorResourceInner = imageVectorCache.get(key);
            if (imageVectorEntryLoadVectorResourceInner == null) {
                XmlResourceParser xml = resources.getXml(i);
                if (!Intrinsics.areEqual(XmlVectorParser_androidKt.seekToStartTag(xml).getName(), "vector")) {
                    Path$$ExternalSyntheticBUOutline0.m(errorMessage);
                    return null;
                }
                imageVectorEntryLoadVectorResourceInner = VectorResources_androidKt.loadVectorResourceInner(theme2, resources, xml, i3);
                imageVectorCache.set(key, imageVectorEntryLoadVectorResourceInner);
            }
            ImageVector imageVector = imageVectorEntryLoadVectorResourceInner.getImageVector();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            bitmapPainter = VectorPainterKt.rememberVectorPainter(imageVector, composer, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return bitmapPainter;
    }
}
