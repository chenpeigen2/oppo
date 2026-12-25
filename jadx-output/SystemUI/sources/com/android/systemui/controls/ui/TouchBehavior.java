package com.android.systemui.controls.ui;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.service.controls.Control;
import android.service.controls.templates.ControlTemplate;
import android.service.controls.templates.StatelessTemplate;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.android.systemui.controls.ui.ControlViewHolder;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.wm.shell.splitscreen.StageCoordinatorExt;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TouchBehavior implements Behavior {
    public static final Companion Companion = new Companion();
    public Drawable clipLayer;
    public Control control;
    public ControlViewHolder cvh;
    public int lastColorOffset;
    public boolean statelessTouch;
    public ControlTemplate template;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.TouchBehavior$initialize$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ ControlViewHolder $cvh;
        public /* synthetic */ TouchBehavior this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.controls.ui.TouchBehavior$initialize$1$1, reason: invalid class name and collision with other inner class name */
        public final class RunnableC01711 implements Runnable {
            public /* synthetic */ ControlViewHolder $cvh;
            public /* synthetic */ TouchBehavior this$0;

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                TouchBehavior touchBehavior = this.this$0;
                touchBehavior.statelessTouch = false;
                ControlViewHolder controlViewHolder = this.$cvh;
                boolean enabled = touchBehavior.getEnabled();
                int i = this.this$0.lastColorOffset;
                ControlViewHolder.Companion companion = ControlViewHolder.Companion;
                controlViewHolder.applyRenderInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(i, enabled, true);
            }
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws Resources.NotFoundException {
            this.$cvh.getControlActionCoordinator().touch(this.$cvh, this.this$0.getTemplate().getTemplateId(), this.this$0.getControl());
            if (this.this$0.getTemplate() instanceof StatelessTemplate) {
                TouchBehavior touchBehavior = this.this$0;
                touchBehavior.statelessTouch = true;
                this.$cvh.applyRenderInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(this.this$0.lastColorOffset, touchBehavior.getEnabled(), true);
                DelayableExecutor uiExecutor = this.$cvh.getUiExecutor();
                TouchBehavior touchBehavior2 = this.this$0;
                ControlViewHolder controlViewHolder = this.$cvh;
                RunnableC01711 runnableC01711 = new RunnableC01711();
                runnableC01711.this$0 = touchBehavior2;
                runnableC01711.$cvh = controlViewHolder;
                VarHandle.storeStoreFence();
                uiExecutor.executeDelayed(runnableC01711, 3000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getEnabled() {
        return this.lastColorOffset > 0 || this.statelessTouch;
    }

    @Override // com.android.systemui.controls.ui.Behavior
    public void bind(ControlWithState controlWithState, int i) throws Resources.NotFoundException {
        Control control = controlWithState.getControl();
        control.getClass();
        setControl(control);
        this.lastColorOffset = i;
        ControlViewHolder cvh = getCvh();
        CharSequence statusText = getControl().getStatusText();
        ControlViewHolder.Companion companion = ControlViewHolder.Companion;
        cvh.setStatusText(statusText, false);
        setTemplate(getControl().getControlTemplate());
        setClipLayer(((LayerDrawable) getCvh().getLayout().getBackground()).findDrawableByLayerId(R.id.clip_layer));
        getClipLayer().setLevel(getEnabled() ? StageCoordinatorExt.MIRAGE_ID_BASE : 0);
        getCvh().applyRenderInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(i, getEnabled(), true);
    }

    public final Drawable getClipLayer() {
        Drawable drawable = this.clipLayer;
        if (drawable != null) {
            return drawable;
        }
        return null;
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

    public final ControlTemplate getTemplate() {
        ControlTemplate controlTemplate = this.template;
        if (controlTemplate != null) {
            return controlTemplate;
        }
        return null;
    }

    @Override // com.android.systemui.controls.ui.Behavior
    public void initialize(ControlViewHolder controlViewHolder) {
        setCvh(controlViewHolder);
        ViewGroup layout = controlViewHolder.getLayout();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$cvh = controlViewHolder;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        layout.setOnClickListener(anonymousClass1);
    }

    public final void setClipLayer(Drawable drawable) {
        this.clipLayer = drawable;
    }

    public final void setControl(Control control) {
        this.control = control;
    }

    public final void setCvh(ControlViewHolder controlViewHolder) {
        this.cvh = controlViewHolder;
    }

    public final void setTemplate(ControlTemplate controlTemplate) {
        this.template = controlTemplate;
    }
}
