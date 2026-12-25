package com.android.systemui.screencapture.record.largescreen.ui.compose;

import android.graphics.Rect;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import com.android.systemui.screencapture.record.largescreen.shared.model.AppWindowModel;
import com.heytap.accessory.constant.AFConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AppWindowBoxKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ AppWindowModel f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ long f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AppWindowModel appWindowModel = this.f$0;
        long j = this.f$1;
        float f = this.f$2;
        long j2 = this.f$3;
        DrawScope drawScope = (DrawScope) obj;
        Rect taskBounds = appWindowModel.getTaskBounds();
        float f2 = taskBounds.left;
        float f3 = taskBounds.top;
        long jFloatToRawIntBits = (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L);
        float fWidth = taskBounds.width();
        float fHeight = taskBounds.height();
        DrawScope.m3255drawRoundRectuAw5IA$default(drawScope, j, jFloatToRawIntBits, (Float.floatToRawIntBits(fWidth) << 32) | (Float.floatToRawIntBits(fHeight) & 4294967295L), (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L), null, 0.0f, 0, 240);
        for (Rect rect : appWindowModel.getOverlappingBounds()) {
            float f4 = rect.left;
            float f5 = rect.top;
            long jFloatToRawIntBits2 = (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L);
            float fWidth2 = rect.width();
            float fHeight2 = rect.height();
            DrawScope.m3255drawRoundRectuAw5IA$default(drawScope, j2, jFloatToRawIntBits2, (Float.floatToRawIntBits(fWidth2) << 32) | (Float.floatToRawIntBits(fHeight2) & 4294967295L), (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L), null, 0.0f, BlendMode.Companion.m2962getSrc0nO6VwU(), AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }
        return Unit.INSTANCE;
    }
}
