package com.android.systemui.headline.ui.compose;

import androidx.compose.ui.geometry.Offset;
import com.android.compose.animation.scene.ElementMatcher;
import com.android.compose.animation.scene.PropertyTransformationBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HeadlineTransitionsKt$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ElementMatcher f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        ElementMatcher elementMatcher = this.f$0;
        PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
        switch (i) {
            case 0:
                propertyTransformationBuilder.fade(elementMatcher);
                break;
            case 1:
                propertyTransformationBuilder.fade(elementMatcher);
                propertyTransformationBuilder.mo4863scaleDrawmoWRBKg(elementMatcher, 0.0f, 0.0f, Offset.Companion.m2842getUnspecifiedF1C5BW0());
                break;
            case 2:
                propertyTransformationBuilder.fade(elementMatcher);
                propertyTransformationBuilder.mo4863scaleDrawmoWRBKg(elementMatcher, 0.0f, 0.0f, Offset.Companion.m2842getUnspecifiedF1C5BW0());
                break;
            case 3:
                propertyTransformationBuilder.fade(elementMatcher);
                break;
            case 4:
                propertyTransformationBuilder.fade(elementMatcher);
                break;
            case 5:
                propertyTransformationBuilder.fade(elementMatcher);
                break;
            case 6:
                propertyTransformationBuilder.fade(elementMatcher);
                propertyTransformationBuilder.mo4863scaleDrawmoWRBKg(elementMatcher, 0.0f, 0.0f, Offset.Companion.m2842getUnspecifiedF1C5BW0());
                break;
            case 7:
                propertyTransformationBuilder.fade(elementMatcher);
                propertyTransformationBuilder.mo4863scaleDrawmoWRBKg(elementMatcher, 0.0f, 0.0f, Offset.Companion.m2842getUnspecifiedF1C5BW0());
                break;
            default:
                propertyTransformationBuilder.fade(elementMatcher);
                break;
        }
        return Unit.INSTANCE;
    }
}
