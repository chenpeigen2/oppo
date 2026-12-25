package androidx.compose.ui.draw;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.unit.DpRect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface InnerShadowScope extends ShadowScope {
    @Override // androidx.compose.ui.draw.ShadowScope
    /* synthetic */ float getAlpha();

    @Override // androidx.compose.ui.draw.ShadowScope
    /* renamed from: getBlendMode-0nO6VwU */
    /* synthetic */ int mo2729getBlendMode0nO6VwU();

    @Override // androidx.compose.ui.draw.ShadowScope
    /* synthetic */ Brush getBrush();

    @Override // androidx.compose.ui.draw.ShadowScope
    /* renamed from: getColor-0d7_KjU */
    /* synthetic */ long mo2730getColor0d7_KjU();

    @Override // androidx.compose.ui.draw.ShadowScope, androidx.compose.ui.unit.Density
    /* synthetic */ float getDensity();

    @Override // androidx.compose.ui.draw.ShadowScope, androidx.compose.ui.unit.Density, androidx.compose.ui.unit.FontScaling
    /* synthetic */ float getFontScale();

    @Override // androidx.compose.ui.draw.ShadowScope
    /* renamed from: getOffset-F1C5BW0 */
    /* synthetic */ long mo2731getOffsetF1C5BW0();

    @Override // androidx.compose.ui.draw.ShadowScope
    /* synthetic */ float getRadius();

    @Override // androidx.compose.ui.draw.ShadowScope
    /* synthetic */ float getSpread();

    @Override // androidx.compose.ui.draw.ShadowScope
    /* synthetic */ void setAlpha(float f);

    @Override // androidx.compose.ui.draw.ShadowScope
    /* renamed from: setBlendMode-s9anfk8 */
    /* synthetic */ void mo2732setBlendModes9anfk8(int i);

    @Override // androidx.compose.ui.draw.ShadowScope
    /* synthetic */ void setBrush(Brush brush);

    @Override // androidx.compose.ui.draw.ShadowScope
    /* renamed from: setColor-8_81llA */
    /* synthetic */ void mo2733setColor8_81llA(long j);

    @Override // androidx.compose.ui.draw.ShadowScope
    /* renamed from: setOffset-k-4lQ0M */
    /* synthetic */ void mo2734setOffsetk4lQ0M(long j);

    @Override // androidx.compose.ui.draw.ShadowScope
    /* synthetic */ void setRadius(float f);

    @Override // androidx.compose.ui.draw.ShadowScope
    /* synthetic */ void setSpread(float f);

    @Override // androidx.compose.ui.draw.ShadowScope, androidx.compose.ui.unit.Density
    /* bridge */ /* synthetic */ default Rect toRect(DpRect dpRect) {
        return super.toRect(dpRect);
    }
}
