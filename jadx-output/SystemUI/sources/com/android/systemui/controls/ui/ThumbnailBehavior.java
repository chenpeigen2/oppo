package com.android.systemui.controls.ui;

import android.content.res.Resources;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.graphics.drawable.LayerDrawable;
import android.service.controls.Control;
import android.service.controls.templates.ControlTemplate;
import android.service.controls.templates.TemperatureControlTemplate;
import android.service.controls.templates.ThumbnailTemplate;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.android.systemui.controls.ui.ControlViewHolder;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.utils.SafeIconLoader;
import com.android.wm.shell.splitscreen.StageCoordinatorExt;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ThumbnailBehavior implements Behavior {
    private final CanUseIconPredicate canUseIconPredicate;
    public Control control;
    public ControlViewHolder cvh;
    private final SafeIconLoader safeIconLoader;
    public int shadowColor;
    public float shadowOffsetX;
    public float shadowOffsetY;
    public float shadowRadius;
    public ThumbnailTemplate template;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.ThumbnailBehavior$bind$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ ClipDrawable $clipLayer;
        public /* synthetic */ int $colorOffset;
        public /* synthetic */ ThumbnailBehavior this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.controls.ui.ThumbnailBehavior$bind$1$1, reason: invalid class name and collision with other inner class name */
        public final class RunnableC01701 implements Runnable {
            public /* synthetic */ ClipDrawable $clipLayer;
            public /* synthetic */ int $colorOffset;
            public /* synthetic */ Drawable $drawable;
            public /* synthetic */ ThumbnailBehavior this$0;

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                float dimensionPixelSize = this.this$0.getCvh().getContext().getResources().getDimensionPixelSize(R.dimen.control_corner_radius);
                Drawable drawable = this.$drawable;
                if (drawable != null) {
                    this.$clipLayer.setDrawable(new CornerDrawable(drawable, dimensionPixelSize));
                }
                this.$clipLayer.setColorFilter(new BlendModeColorFilter(this.this$0.getCvh().getContext().getResources().getColor(R.color.control_thumbnail_tint), BlendMode.LUMINOSITY));
                this.this$0.getCvh().applyRenderInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(this.$colorOffset, this.this$0.getEnabled(), true);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            Icon thumbnail = this.this$0.getTemplate().getThumbnail();
            CanUseIconPredicate canUseIconPredicate = this.this$0.canUseIconPredicate;
            canUseIconPredicate.getClass();
            if (!canUseIconPredicate.invoke(thumbnail).booleanValue()) {
                thumbnail = null;
            }
            Drawable drawableLoad = thumbnail != null ? this.this$0.safeIconLoader.load(thumbnail) : null;
            DelayableExecutor uiExecutor = this.this$0.getCvh().getUiExecutor();
            ThumbnailBehavior thumbnailBehavior = this.this$0;
            ClipDrawable clipDrawable = this.$clipLayer;
            int i = this.$colorOffset;
            RunnableC01701 runnableC01701 = new RunnableC01701();
            runnableC01701.this$0 = thumbnailBehavior;
            runnableC01701.$drawable = drawableLoad;
            runnableC01701.$clipLayer = clipDrawable;
            runnableC01701.$colorOffset = i;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) uiExecutor).execute(runnableC01701);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.ThumbnailBehavior$initialize$1, reason: invalid class name and case insensitive filesystem */
    public final class ViewOnClickListenerC13101 implements View.OnClickListener {
        public /* synthetic */ ControlViewHolder $cvh;
        public /* synthetic */ ThumbnailBehavior this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.$cvh.getControlActionCoordinator().touch(this.$cvh, this.this$0.getTemplate().getTemplateId(), this.this$0.getControl());
        }
    }

    public ThumbnailBehavior(int i, SafeIconLoader safeIconLoader) {
        this.safeIconLoader = safeIconLoader;
        this.canUseIconPredicate = new CanUseIconPredicate(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getEnabled() {
        return getTemplate().isActive();
    }

    @Override // com.android.systemui.controls.ui.Behavior
    public void bind(ControlWithState controlWithState, int i) throws Resources.NotFoundException {
        Control control = controlWithState.getControl();
        control.getClass();
        setControl(control);
        ControlViewHolder cvh = getCvh();
        CharSequence statusText = getControl().getStatusText();
        ControlViewHolder.Companion companion = ControlViewHolder.Companion;
        cvh.setStatusText(statusText, false);
        ControlTemplate controlTemplate = getControl().getControlTemplate();
        ThumbnailTemplate thumbnailTemplate = controlTemplate instanceof ThumbnailTemplate ? (ThumbnailTemplate) controlTemplate : null;
        if (thumbnailTemplate == null) {
            thumbnailTemplate = (ThumbnailTemplate) ((TemperatureControlTemplate) getControl().getControlTemplate()).getTemplate();
        }
        setTemplate(thumbnailTemplate);
        ClipDrawable clipDrawable = (ClipDrawable) ((LayerDrawable) getCvh().getLayout().getBackground()).findDrawableByLayerId(R.id.clip_layer);
        clipDrawable.setLevel(getEnabled() ? StageCoordinatorExt.MIRAGE_ID_BASE : 0);
        if (getTemplate().isActive()) {
            getCvh().getTitle().setVisibility(4);
            getCvh().getSubtitle().setVisibility(4);
            getCvh().getStatus().setShadowLayer(this.shadowOffsetX, this.shadowOffsetY, this.shadowRadius, this.shadowColor);
            DelayableExecutor bgExecutor = getCvh().getBgExecutor();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.$clipLayer = clipDrawable;
            anonymousClass1.$colorOffset = i;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) bgExecutor).execute(anonymousClass1);
        } else {
            getCvh().getTitle().setVisibility(0);
            getCvh().getSubtitle().setVisibility(0);
            getCvh().getStatus().setShadowLayer(0.0f, 0.0f, 0.0f, this.shadowColor);
        }
        getCvh().applyRenderInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(i, getEnabled(), true);
    }

    public final Control getControl() {
        Control control = this.control;
        if (control != null) {
            return control;
        }
        return null;
    }

    public final ControlViewHolder getCvh() {
        ControlViewHolder controlViewHolder = this.cvh;
        if (controlViewHolder != null) {
            return controlViewHolder;
        }
        return null;
    }

    public final ThumbnailTemplate getTemplate() {
        ThumbnailTemplate thumbnailTemplate = this.template;
        if (thumbnailTemplate != null) {
            return thumbnailTemplate;
        }
        return null;
    }

    @Override // com.android.systemui.controls.ui.Behavior
    public void initialize(ControlViewHolder controlViewHolder) throws Resources.NotFoundException {
        setCvh(controlViewHolder);
        TypedValue typedValue = new TypedValue();
        controlViewHolder.getContext().getResources().getValue(R.dimen.controls_thumbnail_shadow_x, typedValue, true);
        this.shadowOffsetX = typedValue.getFloat();
        controlViewHolder.getContext().getResources().getValue(R.dimen.controls_thumbnail_shadow_y, typedValue, true);
        this.shadowOffsetY = typedValue.getFloat();
        controlViewHolder.getContext().getResources().getValue(R.dimen.controls_thumbnail_shadow_radius, typedValue, true);
        this.shadowRadius = typedValue.getFloat();
        this.shadowColor = controlViewHolder.getContext().getResources().getColor(R.color.control_thumbnail_shadow_color);
        ViewGroup layout = controlViewHolder.getLayout();
        ViewOnClickListenerC13101 viewOnClickListenerC13101 = new ViewOnClickListenerC13101();
        viewOnClickListenerC13101.$cvh = controlViewHolder;
        viewOnClickListenerC13101.this$0 = this;
        VarHandle.storeStoreFence();
        layout.setOnClickListener(viewOnClickListenerC13101);
    }

    public final void setControl(Control control) {
        this.control = control;
    }

    public final void setCvh(ControlViewHolder controlViewHolder) {
        this.cvh = controlViewHolder;
    }

    public final void setTemplate(ThumbnailTemplate thumbnailTemplate) {
        this.template = thumbnailTemplate;
    }
}
