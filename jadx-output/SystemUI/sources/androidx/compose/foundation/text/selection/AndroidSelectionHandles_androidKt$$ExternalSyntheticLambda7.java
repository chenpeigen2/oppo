package androidx.compose.foundation.text.selection;

import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ImageBitmap;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AndroidSelectionHandles_androidKt$$ExternalSyntheticLambda7 implements Function1 {
    public /* synthetic */ long f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ boolean f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = this.f$0;
        Function0 function0 = this.f$1;
        boolean z = this.f$2;
        CacheDrawScope cacheDrawScope = (CacheDrawScope) obj;
        ImageBitmap imageBitmapCreateHandleImage = AndroidSelectionHandles_androidKt.createHandleImage(cacheDrawScope, Float.intBitsToFloat((int) (cacheDrawScope.m2744getSizeNHjbRc() >> 32)) / 2.0f);
        ColorFilter colorFilterM3036tintxETnrds = ColorFilter.Companion.m3036tintxETnrds(j, BlendMode.Companion.m2964getSrcIn0nO6VwU());
        AndroidSelectionHandles_androidKt$$ExternalSyntheticLambda8 androidSelectionHandles_androidKt$$ExternalSyntheticLambda8 = new AndroidSelectionHandles_androidKt$$ExternalSyntheticLambda8();
        androidSelectionHandles_androidKt$$ExternalSyntheticLambda8.f$0 = function0;
        androidSelectionHandles_androidKt$$ExternalSyntheticLambda8.f$1 = z;
        androidSelectionHandles_androidKt$$ExternalSyntheticLambda8.f$2 = imageBitmapCreateHandleImage;
        androidSelectionHandles_androidKt$$ExternalSyntheticLambda8.f$3 = colorFilterM3036tintxETnrds;
        VarHandle.storeStoreFence();
        return cacheDrawScope.onDrawWithContent(androidSelectionHandles_androidKt$$ExternalSyntheticLambda8);
    }
}
