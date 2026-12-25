package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile;

import android.view.ViewGroup;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import com.oplusos.systemui.common.olivelink.Spring;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt__RangesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class TileShareTransitionProperty extends ShareTransitionProperty {
    public static final Companion Companion = new Companion();
    private static final ClosedFloatingPointRange DEFORM_PROGRESS_RANGE;
    private static final SpanSize SIZE_1X1;
    private static final SpanSize SIZE_2X1;
    private static final SpanSize SIZE_2X2;
    private SpanSize curSpanSize;
    public boolean isCreateSpringAnimation;
    public float size1x1Height;
    public float size1x1Width;
    public float size2x1Width;
    public float size2x2Height;
    public boolean supportSize2x2;
    private final Map<SpanSize, OplusQSResizeableTileView> tilesViewMap;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ClosedFloatingPointRange getDEFORM_PROGRESS_RANGE() {
            return TileShareTransitionProperty.DEFORM_PROGRESS_RANGE;
        }

        public final SpanSize getSIZE_1X1() {
            return TileShareTransitionProperty.SIZE_1X1;
        }

        public final SpanSize getSIZE_2X1() {
            return TileShareTransitionProperty.SIZE_2X1;
        }

        public final SpanSize getSIZE_2X2() {
            return TileShareTransitionProperty.SIZE_2X2;
        }
    }

    static {
        SpanCache spanCache = SpanCache.INSTANCE;
        SIZE_1X1 = spanCache.spanSize(1, 1);
        SIZE_2X1 = spanCache.spanSize(2, 1);
        SIZE_2X2 = spanCache.spanSize(2, 2);
        DEFORM_PROGRESS_RANGE = RangesKt__RangesKt.rangeTo(0.5f, 1.0f);
    }

    public TileShareTransitionProperty(ViewGroup viewGroup, int i, Object obj, Object obj2) {
        SpanSize tileViewSize;
        super(viewGroup, i, obj, obj2);
        OplusQSResizeableTileView oplusQSResizeableTileView = viewGroup instanceof OplusQSResizeableTileView ? (OplusQSResizeableTileView) viewGroup : null;
        this.curSpanSize = (oplusQSResizeableTileView == null || (tileViewSize = oplusQSResizeableTileView.getTileViewSize()) == null) ? SIZE_1X1 : tileViewSize;
        this.tilesViewMap = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void captureValues(List<? extends ViewGroup> list) throws NoSuchFieldException {
        super.captureValues(list);
        for (ViewGroup viewGroup : list) {
            if (viewGroup instanceof OplusQSResizeableTileView) {
                OplusQSResizeableTileView oplusQSResizeableTileView = (OplusQSResizeableTileView) viewGroup;
                this.tilesViewMap.put(oplusQSResizeableTileView.getTileViewSize(), viewGroup);
                SpanSize tileViewSize = oplusQSResizeableTileView.getTileViewSize();
                if (Intrinsics.areEqual(tileViewSize, SIZE_1X1)) {
                    this.size1x1Width = oplusQSResizeableTileView.getWidth();
                    this.size1x1Height = oplusQSResizeableTileView.getHeight();
                } else if (Intrinsics.areEqual(tileViewSize, SIZE_2X1)) {
                    this.size2x1Width = oplusQSResizeableTileView.getWidth();
                } else if (Intrinsics.areEqual(tileViewSize, SIZE_2X2)) {
                    this.size2x2Height = oplusQSResizeableTileView.getHeight();
                    this.supportSize2x2 = true;
                }
            }
        }
    }

    public abstract TileShareTransitionProperty createShareTransitionCopy(ViewGroup viewGroup);

    public final COUISpringAnimation createSpringAnimation(String str, float f, String str2) {
        Spring springSafeSpring$default = OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, str2, str, 0.0f, 0.3f, 0.0f, 0.0f, 0.0f, null, null, null, 1008);
        this.isCreateSpringAnimation = true;
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
        COUISpringForce cOUISpringForce = new COUISpringForce();
        cOUISpringForce.setBounce(springSafeSpring$default.bounce());
        cOUISpringForce.setResponse(springSafeSpring$default.response());
        cOUISpringAnimation.setSpring(cOUISpringForce);
        cOUISpringAnimation.setMinimumVisibleChange(0.00390625f);
        cOUISpringAnimation.setStartValue(f);
        cOUISpringAnimation.setStartVelocity(springSafeSpring$default.velocity());
        return cOUISpringAnimation;
    }

    public final SpanSize getCurSpanSize() {
        return this.curSpanSize;
    }

    public final boolean getSupportSize2x2() {
        return this.supportSize2x2;
    }

    public final OplusQSResizeableTileView getTileViewHost(SpanSize spanSize) {
        return this.tilesViewMap.get(spanSize);
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final ShareTransitionProperty moveTo(ViewGroup viewGroup) throws NoSuchFieldException {
        if (Intrinsics.areEqual(viewGroup, getTargetViewHost())) {
            return this;
        }
        TileShareTransitionProperty tileShareTransitionPropertyCreateShareTransitionCopy = createShareTransitionCopy(viewGroup);
        tileShareTransitionPropertyCreateShareTransitionCopy.getValuesOfDiffState().putAll(getValuesOfDiffState());
        tileShareTransitionPropertyCreateShareTransitionCopy.ensureSharedElementAndInit(getExpectedFromHost());
        Object savedValueWhenEnd = getSavedValueWhenEnd();
        if (savedValueWhenEnd != null) {
            tileShareTransitionPropertyCreateShareTransitionCopy.setValue(savedValueWhenEnd);
        }
        tileShareTransitionPropertyCreateShareTransitionCopy.curSpanSize = this.curSpanSize;
        tileShareTransitionPropertyCreateShareTransitionCopy.tilesViewMap.putAll(this.tilesViewMap);
        tileShareTransitionPropertyCreateShareTransitionCopy.size1x1Width = this.size1x1Width;
        tileShareTransitionPropertyCreateShareTransitionCopy.size1x1Height = this.size1x1Height;
        tileShareTransitionPropertyCreateShareTransitionCopy.size2x1Width = this.size2x1Width;
        tileShareTransitionPropertyCreateShareTransitionCopy.size2x2Height = this.size2x2Height;
        tileShareTransitionPropertyCreateShareTransitionCopy.supportSize2x2 = this.supportSize2x2;
        return tileShareTransitionPropertyCreateShareTransitionCopy;
    }

    public final void setCreateSpringAnimation(boolean z) {
        this.isCreateSpringAnimation = z;
    }

    public final void setCurSpanSize(SpanSize spanSize) {
        this.curSpanSize = spanSize;
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final void setProgress(float f, float f2, Object obj, Object obj2) {
        float f3;
        ViewGroup targetViewHost = getTargetViewHost();
        int width = targetViewHost != null ? targetViewHost.getWidth() : 0;
        ViewGroup targetViewHost2 = getTargetViewHost();
        int height = targetViewHost2 != null ? targetViewHost2.getHeight() : 0;
        float f4 = this.size1x1Width;
        float fCoerceIn = RangesKt___RangesKt.coerceIn((width - f4) / (this.size2x1Width - f4), 0.0f, 1.0f);
        if (this.supportSize2x2) {
            float f5 = this.size1x1Height;
            f3 = (height - f5) / (this.size2x2Height - f5);
        } else {
            f3 = 1.0f;
        }
        float fCoerceIn2 = RangesKt___RangesKt.coerceIn(f3, 0.0f, 1.0f);
        SpanSize spanSize = (this.supportSize2x2 && DEFORM_PROGRESS_RANGE.contains(Float.valueOf(fCoerceIn2))) ? SIZE_2X2 : DEFORM_PROGRESS_RANGE.contains(Float.valueOf(fCoerceIn)) ? SIZE_2X1 : SIZE_1X1;
        setProgress(this.curSpanSize, spanSize, fCoerceIn, fCoerceIn2);
        if (Intrinsics.areEqual(spanSize, this.curSpanSize)) {
            return;
        }
        this.curSpanSize = spanSize;
    }

    public abstract void setProgress(SpanSize spanSize, SpanSize spanSize2, float f, float f2);

    public final void setSupportSize2x2(boolean z) {
        this.supportSize2x2 = z;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SpringAnimParam {
        public float finalPosition;
        public float value;
        public float velocity;

        public SpringAnimParam(float f, float f2, float f3) {
            this.value = f;
            this.velocity = f2;
            this.finalPosition = f3;
        }

        public final SpringAnimParam copy(float f, float f2, float f3) {
            return new SpringAnimParam(f, f2, f3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SpringAnimParam)) {
                return false;
            }
            SpringAnimParam springAnimParam = (SpringAnimParam) obj;
            return Float.compare(this.value, springAnimParam.value) == 0 && Float.compare(this.velocity, springAnimParam.velocity) == 0 && Float.compare(this.finalPosition, springAnimParam.finalPosition) == 0;
        }

        public final float getFinalPosition() {
            return this.finalPosition;
        }

        public final float getValue() {
            return this.value;
        }

        public final float getVelocity() {
            return this.velocity;
        }

        public final int hashCode() {
            return Float.hashCode(this.finalPosition) + ChangeSize$$ExternalSyntheticOutline0.m(this.velocity, Float.hashCode(this.value) * 31, 31);
        }

        public final void setFinalPosition(float f) {
            this.finalPosition = f;
        }

        public final void setValue(float f) {
            this.value = f;
        }

        public final void setVelocity(float f) {
            this.velocity = f;
        }

        public String toString() {
            return DpCornerSize$$ExternalSyntheticOutline0.m(this.finalPosition, ")", MonoSpline$$ExternalSyntheticOutline0.m("SpringAnimParam(value=", this.value, ", velocity=", this.velocity, ", finalPosition="));
        }

        public /* synthetic */ SpringAnimParam() {
            this(0.0f, 0.0f, 0.0f);
        }
    }
}
