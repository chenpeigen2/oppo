package com.oplus.systemui.qs.media;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.IQSSpotLightConfig;
import com.oplus.graphics.OplusPathAdapter;
import com.oplus.posteffect.util.OplusPathAdapterCompatUtils;
import com.oplus.systemui.notification.material.NotificationSpotLightEffectManager;
import com.oplus.systemui.qs.base.spotlight.SharedSpotLightEffect;
import com.oplusos.systemui.common.util.OplusQsSmoothRoundUtil;
import com.oplusos.systemui.common.util.OplusRoundParams;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsMediaCarouselSpotLightLayout extends ConstraintLayout implements IQSSpotLightConfig {
    public static final Companion Companion = new Companion();
    private Path lastPath;
    private Object oplusPathAdapter;
    private final OplusQsMediaCarouselSpotLightLayout$pageScrollCallback$1 pageScrollCallback;
    private final int[] tmpHostLoc;
    private final int[] tmpItemLoc;
    private final RectF tmpRoundRectF;
    private ViewPager2 viewPager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusQsMediaCarouselSpotLightLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.tmpRoundRectF = new RectF();
        this.tmpHostLoc = new int[2];
        this.tmpItemLoc = new int[2];
        OplusQsMediaCarouselSpotLightLayout$pageScrollCallback$1 oplusQsMediaCarouselSpotLightLayout$pageScrollCallback$1 = new OplusQsMediaCarouselSpotLightLayout$pageScrollCallback$1();
        oplusQsMediaCarouselSpotLightLayout$pageScrollCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.pageScrollCallback = oplusQsMediaCarouselSpotLightLayout$pageScrollCallback$1;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) throws NumberFormatException {
        super.dispatchDraw(canvas);
        SharedSpotLightEffect.draw(this, canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        SharedSpotLightEffect.onTouchEvent(this, motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.android.systemui.plugins.qs.IQSSpotLightConfig
    public int getSpotLightType() {
        return 3;
    }

    @Override // com.android.systemui.plugins.qs.IQSSpotLightConfig
    public final boolean isViewSupportSpotLight() {
        return NotificationSpotLightEffectManager.spotLightEnabled;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewPager2 viewPager2 = this.viewPager;
        if (viewPager2 != null) {
            viewPager2.registerOnPageChangeCallback(this.pageScrollCallback);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ViewPager2 viewPager2 = this.viewPager;
        if (viewPager2 != null) {
            viewPager2.mExternalPageChangeCallbacks.mCallbacks.remove(this.pageScrollCallback);
        }
        SharedSpotLightEffect.detach(this, "detached");
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.viewPager = (ViewPager2) findViewById(R.id.oplus_media_carousel);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        SharedSpotLightEffect.updateBounds(this, i, i2);
    }

    @Override // com.android.systemui.plugins.qs.IQSSpotLightConfig
    public void updateSpotLightPath(Path path, Object obj) throws Resources.NotFoundException {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        float dimension = getResources().getDimension(R.dimen.oplus_media_panel_container_photo_radius);
        OplusRoundParams roundParams = OplusQsSmoothRoundUtil.getRoundParams(getContext(), dimension);
        if (roundParams != null) {
            dimension = roundParams.getRadius();
        }
        View view = null;
        Float fValueOf = roundParams != null ? Float.valueOf(roundParams.getWeight()) : null;
        RectF rectF = this.tmpRoundRectF;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        ViewPager2 viewPager2 = this.viewPager;
        if (viewPager2 != null) {
            View childAt = viewPager2.getChildAt(0);
            RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
            if (recyclerView != null && (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(viewPager2.getCurrentItem())) != null) {
                view = viewHolderFindViewHolderForAdapterPosition.itemView;
            }
        }
        if (view != null && view.getWidth() > 0 && view.getHeight() > 0) {
            getLocationInWindow(this.tmpHostLoc);
            view.getLocationInWindow(this.tmpItemLoc);
            int[] iArr = this.tmpItemLoc;
            int i = iArr[0];
            int[] iArr2 = this.tmpHostLoc;
            float f = i - iArr2[0];
            float f2 = iArr[1] - iArr2[1];
            rectF.set(f, f2, view.getWidth() + f, view.getHeight() + f2);
        }
        path.reset();
        if (fValueOf == null) {
            path.addRoundRect(this.tmpRoundRectF, dimension, dimension, Path.Direction.CW);
            return;
        }
        if (obj != null) {
            this.oplusPathAdapter = obj;
        } else {
            obj = this.oplusPathAdapter;
            if (obj == null || this.lastPath != path) {
                this.lastPath = path;
                obj = new OplusPathAdapter(path, 1);
                this.oplusPathAdapter = obj;
            }
        }
        Object obj2 = obj;
        float[] fArr = new float[8];
        for (int i2 = 0; i2 < 8; i2++) {
            fArr[i2] = dimension;
        }
        OplusPathAdapterCompatUtils.INSTANCE.addSmoothRoundRect(obj2, this.tmpRoundRectF, fArr, Path.Direction.CW, fValueOf.floatValue());
    }

    public OplusQsMediaCarouselSpotLightLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ OplusQsMediaCarouselSpotLightLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public OplusQsMediaCarouselSpotLightLayout(Context context) {
        this(context, null, 0, 6, null);
    }
}
