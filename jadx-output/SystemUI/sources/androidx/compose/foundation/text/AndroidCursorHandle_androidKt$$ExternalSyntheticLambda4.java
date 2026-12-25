package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ImageBitmap;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AndroidCursorHandle_androidKt$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ long f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = this.f$0;
        CacheDrawScope cacheDrawScope = (CacheDrawScope) obj;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (cacheDrawScope.m2744getSizeNHjbRc() >> 32)) / 2.0f;
        ImageBitmap imageBitmapCreateHandleImage = AndroidSelectionHandles_androidKt.createHandleImage(cacheDrawScope, fIntBitsToFloat);
        ColorFilter colorFilterM3036tintxETnrds = ColorFilter.Companion.m3036tintxETnrds(j, BlendMode.Companion.m2964getSrcIn0nO6VwU());
        AndroidCursorHandle_androidKt$$ExternalSyntheticLambda5 androidCursorHandle_androidKt$$ExternalSyntheticLambda5 = new AndroidCursorHandle_androidKt$$ExternalSyntheticLambda5();
        androidCursorHandle_androidKt$$ExternalSyntheticLambda5.f$0 = fIntBitsToFloat;
        androidCursorHandle_androidKt$$ExternalSyntheticLambda5.f$1 = imageBitmapCreateHandleImage;
        androidCursorHandle_androidKt$$ExternalSyntheticLambda5.f$2 = colorFilterM3036tintxETnrds;
        VarHandle.storeStoreFence();
        return cacheDrawScope.onDrawWithContent(androidCursorHandle_androidKt$$ExternalSyntheticLambda5);
    }
}
