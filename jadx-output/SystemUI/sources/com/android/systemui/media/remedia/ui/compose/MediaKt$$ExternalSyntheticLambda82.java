package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.TileMode;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import com.android.systemui.common.shared.model.Icon;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda82 implements Function1 {
    public /* synthetic */ Icon f$0;
    public /* synthetic */ long f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Icon icon = this.f$0;
        long j = this.f$1;
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
        layoutNodeDrawScope.drawContent();
        if (icon != null) {
            DrawScope.m3252drawRectAsUm42w$default(layoutNodeDrawScope, Brush.Companion.m2981radialGradientP_VxKs(new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.m2994boximpl(ColorKt.Color(Color.m3002getRedimpl(j), Color.m3001getGreenimpl(j), Color.m2999getBlueimpl(j), 0.65f, Color.m3000getColorSpaceimpl(j)))), TuplesKt.to(Float.valueOf(1.0f), Color.m2994boximpl(ColorKt.Color(Color.m3002getRedimpl(j), Color.m3001getGreenimpl(j), Color.m2999getBlueimpl(j), 0.75f, Color.m3000getColorSpaceimpl(j))))}, SizeKt.m2880getCenteruvyYCjk(layoutNodeDrawScope.mo3230getSizeNHjbRc()), Math.max(Float.intBitsToFloat((int) (layoutNodeDrawScope.mo3230getSizeNHjbRc() >> 32)), Float.intBitsToFloat((int) (layoutNodeDrawScope.mo3230getSizeNHjbRc() & 4294967295L))) / 2.0f, TileMode.Companion.m3174getClamp3opZhB0()), 0L, 0L, 0.0f, null, null, 0, 126);
        }
        return Unit.INSTANCE;
    }
}
