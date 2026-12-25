package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda8 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Function0 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float fM6111getDEFAULT_HEIGHTD9Ej5fM;
        float fAbs;
        switch (this.$r8$classId) {
            case 0:
                MediaPresentationStyle mediaPresentationStyle = (MediaPresentationStyle) this.f$0;
                Function0 function0 = this.f$1;
                Density density = (Density) obj;
                int iOrdinal = mediaPresentationStyle.ordinal();
                if (iOrdinal == 0) {
                    fM6111getDEFAULT_HEIGHTD9Ej5fM = Media.INSTANCE.m6111getDEFAULT_HEIGHTD9Ej5fM();
                } else if (iOrdinal == 1) {
                    fM6111getDEFAULT_HEIGHTD9Ej5fM = Dp.Companion.m4522getUnspecifiedD9Ej5fM();
                } else if (iOrdinal == 2) {
                    Media media = Media.INSTANCE;
                    fM6111getDEFAULT_HEIGHTD9Ej5fM = DpKt.m4524lerpMdfbLM(media.m6110getCOMPRESSED_HEIGHTD9Ej5fM(), media.m6111getDEFAULT_HEIGHTD9Ej5fM(), ((Number) function0.invoke()).floatValue());
                } else {
                    if (iOrdinal != 3) {
                        Path$$ExternalSyntheticBUOutline0.m("Invalid carousel presentation");
                        return null;
                    }
                    fM6111getDEFAULT_HEIGHTD9Ej5fM = Media.INSTANCE.m6109getCOMPACT_HEIGHTD9Ej5fM();
                }
                return Integer.valueOf(density.mo233roundToPx0680j_4(fM6111getDEFAULT_HEIGHTD9Ej5fM));
            default:
                Function0 function02 = this.f$1;
                Placeable placeable = (Placeable) this.f$0;
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                LayoutCoordinates coordinates = placementScope.getCoordinates();
                if (coordinates != null) {
                    long jMo3828getSizeYbymL2g = coordinates.mo3828getSizeYbymL2g();
                    float fFloatValue = ((Number) function02.invoke()).floatValue();
                    if (fFloatValue >= 0.0f) {
                        fAbs = ((Math.abs(fFloatValue) * ((int) (jMo3828getSizeYbymL2g >> 32))) - placeable.getMeasuredWidth()) / 2.0f;
                    } else {
                        fAbs = ((1.0f - (Math.abs(fFloatValue) / 2.0f)) * ((int) (jMo3828getSizeYbymL2g >> 32))) - (placeable.getMeasuredWidth() / 2);
                    }
                    placementScope.place(placeable, Math.round(fAbs), (((int) (jMo3828getSizeYbymL2g & 4294967295L)) - placeable.getMeasuredHeight()) / 2, 0.0f);
                }
                return Unit.INSTANCE;
        }
    }
}
