package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.systemui.plugins.qs.customize.view.deformation.DeformationFrameLayout;
import com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import com.oplusos.systemui.common.olivelink.Spring;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class TileFixedShareTransitionProperty extends ShareTransitionProperty {
    public static final Companion Companion = new Companion();
    private static final SpanSize SIZE_1X1;
    private static final SpanSize SIZE_2X1;
    private static final String TAG = "TileFixedShareTransitionProperty";
    private SpanSize curSpanSize;
    public Object endValue;
    public boolean isCreateSpringAnimation;
    public boolean isFirstInit;
    public Object startValue;
    private final Map<SpanSize, OplusQSResizeableTileView> tilesViewMap;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SpanSize getSIZE_1X1() {
            return TileFixedShareTransitionProperty.SIZE_1X1;
        }

        public final SpanSize getSIZE_2X1() {
            return TileFixedShareTransitionProperty.SIZE_2X1;
        }
    }

    static {
        SpanCache spanCache = SpanCache.INSTANCE;
        SIZE_1X1 = spanCache.spanSize(1, 1);
        SIZE_2X1 = spanCache.spanSize(2, 1);
    }

    public TileFixedShareTransitionProperty(ViewGroup viewGroup, int i, Object obj, Object obj2) {
        SpanSize tileViewSize;
        super(viewGroup, i, obj, obj2);
        OplusQSResizeableTileView oplusQSResizeableTileView = viewGroup instanceof OplusQSResizeableTileView ? (OplusQSResizeableTileView) viewGroup : null;
        this.curSpanSize = (oplusQSResizeableTileView == null || (tileViewSize = oplusQSResizeableTileView.getTileViewSize()) == null) ? SIZE_1X1 : tileViewSize;
        this.tilesViewMap = new LinkedHashMap();
        this.startValue = obj;
        this.endValue = obj;
        this.isFirstInit = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void captureValues(List<? extends ViewGroup> list) throws NoSuchFieldException {
        super.captureValues(list);
        for (ViewGroup viewGroup : list) {
            if (viewGroup instanceof OplusQSResizeableTileView) {
                this.tilesViewMap.put(((OplusQSResizeableTileView) viewGroup).getTileViewSize(), viewGroup);
            }
        }
    }

    public abstract TileFixedShareTransitionProperty createShareTransitionCopy(ViewGroup viewGroup);

    public final COUISpringAnimation createSpringAnimation(String str, float f, float f2, float f3, String str2) {
        Spring springSafeSpring$default = OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, str2, str, f2, f3, 0.0f, 0.0f, 0.0f, null, null, null, 1008);
        this.isCreateSpringAnimation = true;
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
        COUISpringForce cOUISpringForce = new COUISpringForce();
        cOUISpringForce.setBounce(springSafeSpring$default.bounce());
        cOUISpringForce.setResponse(springSafeSpring$default.response());
        cOUISpringAnimation.setSpring(cOUISpringForce);
        cOUISpringAnimation.setMinimumVisibleChange(0.002f);
        cOUISpringAnimation.setStartValue(f);
        cOUISpringAnimation.setStartVelocity(springSafeSpring$default.velocity());
        return cOUISpringAnimation;
    }

    public final SpanSize getCurSpanSize() {
        return this.curSpanSize;
    }

    public final Object getEndValue() {
        return this.endValue;
    }

    public final Object getStartValue() {
        return this.startValue;
    }

    public final OplusQSResizeableTileView getTileViewHost(SpanSize spanSize) {
        return this.tilesViewMap.get(spanSize);
    }

    public void initPreView() {
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void initValue(ViewGroup viewGroup, View view, boolean z) {
        if (this.isFirstInit) {
            this.isFirstInit = false;
            initPreView();
        }
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final ShareTransitionProperty moveTo(ViewGroup viewGroup) throws NoSuchFieldException {
        if (Intrinsics.areEqual(viewGroup, getTargetViewHost())) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "TileFixedShareTransitionProperty-->[moveTo] newTargetViewHost == getTargetViewHost()");
            }
            return this;
        }
        TileFixedShareTransitionProperty tileFixedShareTransitionPropertyCreateShareTransitionCopy = createShareTransitionCopy(viewGroup);
        for (Map.Entry<WeakReference<ViewGroup>, Object> entry : getValuesOfDiffState().entrySet()) {
            WeakReference<ViewGroup> key = entry.getKey();
            Object value = entry.getValue();
            ViewGroup viewGroup2 = key.get();
            if (Intrinsics.areEqual(viewGroup2 != null ? DeformationFrameLayout.Companion.getSize(viewGroup2) : null, DeformationFrameLayout.Companion.getSize(viewGroup))) {
                tileFixedShareTransitionPropertyCreateShareTransitionCopy.getValuesOfDiffState().put(new WeakReference<>(viewGroup), value);
            } else {
                tileFixedShareTransitionPropertyCreateShareTransitionCopy.getValuesOfDiffState().put(new WeakReference<>(viewGroup2), value);
            }
        }
        tileFixedShareTransitionPropertyCreateShareTransitionCopy.isFirstInit = this.isFirstInit;
        tileFixedShareTransitionPropertyCreateShareTransitionCopy.ensureSharedElementAndInit(getExpectedFromHost());
        Object savedValueWhenEnd = getSavedValueWhenEnd();
        if (savedValueWhenEnd != null) {
            tileFixedShareTransitionPropertyCreateShareTransitionCopy.setValue(savedValueWhenEnd);
        }
        tileFixedShareTransitionPropertyCreateShareTransitionCopy.curSpanSize = this.curSpanSize;
        tileFixedShareTransitionPropertyCreateShareTransitionCopy.tilesViewMap.putAll(this.tilesViewMap);
        return tileFixedShareTransitionPropertyCreateShareTransitionCopy;
    }

    public final void setCreateSpringAnimation(boolean z) {
        this.isCreateSpringAnimation = z;
    }

    public final void setCurSpanSize(SpanSize spanSize) {
        this.curSpanSize = spanSize;
    }

    public final void setEndValue(Object obj) {
        this.endValue = obj;
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final void setProgress(float f, float f2, Object obj, Object obj2) {
        Context context;
        Resources resources;
        ViewGroup targetViewHost = getTargetViewHost();
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "startTransition: id = " + ((targetViewHost == null || (context = targetViewHost.getContext()) == null || (resources = context.getResources()) == null) ? null : resources.getResourceEntryName(getSharedElementId())) + ", startValue = " + obj2 + ", endValue = " + obj, null, 8);
        this.startValue = obj2;
        this.endValue = obj;
        startTransition(f, f2, obj2, obj);
    }

    public final void setStartValue(Object obj) {
        this.startValue = obj;
    }

    public abstract void startTransition(float f, float f2, Object obj, Object obj2);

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
